package org.pgsqlite;

import M4.a;
import android.annotation.SuppressLint;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.util.Base64;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import io.branch.rnbranch.RNBranchModule;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.zetetic.database.sqlcipher.SQLiteCursor;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import net.zetetic.database.sqlcipher.SQLiteStatement;

/* JADX INFO: loaded from: classes3.dex */
public class SQLitePlugin extends ReactContextBaseJavaModule {
    private static final Pattern FIRST_WORD;
    private static final String PLUGIN_NAME = "SQLite";
    public static final String TAG;
    static ConcurrentHashMap<String, DBRunner> dbrmap;
    protected Context context;
    protected ExecutorService threadPool;

    /* JADX INFO: renamed from: org.pgsqlite.SQLitePlugin$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$pgsqlite$SQLitePlugin$Action;

        static {
            int[] iArr = new int[Action.values().length];
            $SwitchMap$org$pgsqlite$SQLitePlugin$Action = iArr;
            try {
                iArr[Action.echoStringValue.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$pgsqlite$SQLitePlugin$Action[Action.open.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$pgsqlite$SQLitePlugin$Action[Action.close.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$pgsqlite$SQLitePlugin$Action[Action.attach.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$org$pgsqlite$SQLitePlugin$Action[Action.delete.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$org$pgsqlite$SQLitePlugin$Action[Action.executeSqlBatch.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$org$pgsqlite$SQLitePlugin$Action[Action.backgroundExecuteSqlBatch.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private enum Action {
        open,
        close,
        attach,
        delete,
        executeSqlBatch,
        backgroundExecuteSqlBatch,
        echoStringValue
    }

    private class DBRunner implements Runnable {
        private boolean androidLockWorkaround;
        private String assetFilename;
        final String dbname;
        final String key;
        SQLiteDatabase mydb;
        final CallbackContext openCbc;
        final int openFlags;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final BlockingQueue<DBQuery> f42153q;

        DBRunner(String str, ReadableMap readableMap, CallbackContext callbackContext) {
            this.dbname = str;
            this.key = readableMap.getString("key");
            int i10 = 268435456;
            try {
                String string = SQLitePluginConverter.getString(readableMap, "assetFilename", (String) null);
                this.assetFilename = string;
                if (string != null && string.length() > 0 && SQLitePluginConverter.getBoolean(readableMap, "readOnly", false)) {
                    i10 = 1;
                }
            } catch (Exception e10) {
                a.n(SQLitePlugin.TAG, "Error retrieving assetFilename or mode from options:", e10);
            }
            this.openFlags = i10;
            boolean z10 = SQLitePluginConverter.getBoolean(readableMap, "androidLockWorkaround", false);
            this.androidLockWorkaround = z10;
            if (z10) {
                a.s(SQLitePlugin.TAG, "Android db closing/locking workaround applied");
            }
            this.f42153q = new LinkedBlockingQueue();
            this.openCbc = callbackContext;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            try {
                this.mydb = SQLitePlugin.this.openDatabase(this.dbname, this.key, this.assetFilename, this.openFlags, this.openCbc);
                DBQuery dBQuery = null;
                try {
                    DBQuery dBQueryTake = this.f42153q.take();
                    while (true) {
                        dBQuery = dBQueryTake;
                        if (dBQuery.stop) {
                            break;
                        }
                        SQLitePlugin.this.executeSqlBatch(this.dbname, dBQuery.queries, dBQuery.queryParams, dBQuery.queryIDs, dBQuery.cbc);
                        if (this.androidLockWorkaround) {
                            String[] strArr = dBQuery.queries;
                            if (strArr.length == 1 && strArr[0].equals("COMMIT")) {
                                SQLitePlugin.this.closeDatabaseNow(this.dbname);
                                this.mydb = SQLitePlugin.this.openDatabase(this.dbname, this.key, "", this.openFlags, null);
                            }
                        }
                        dBQueryTake = this.f42153q.take();
                    }
                } catch (Exception e10) {
                    a.n(SQLitePlugin.TAG, "unexpected error", e10);
                }
                if (dBQuery == null || !dBQuery.close) {
                    return;
                }
                try {
                    SQLitePlugin.this.closeDatabaseNow(this.dbname);
                    SQLitePlugin.dbrmap.remove(this.dbname);
                    if (dBQuery.delete) {
                        try {
                            if (SQLitePlugin.this.deleteDatabaseNow(this.dbname)) {
                                dBQuery.cbc.success("database removed");
                            } else {
                                dBQuery.cbc.error("couldn't delete database");
                            }
                        } catch (Exception e11) {
                            a.n(SQLitePlugin.TAG, "couldn't delete database", e11);
                            dBQuery.cbc.error("couldn't delete database: " + e11);
                        }
                    } else {
                        dBQuery.cbc.success("database removed");
                    }
                } catch (Exception e12) {
                    a.n(SQLitePlugin.TAG, "couldn't close database", e12);
                    CallbackContext callbackContext = dBQuery.cbc;
                    if (callbackContext != null) {
                        callbackContext.error("couldn't close database: " + e12);
                    }
                }
            } catch (SQLiteException e13) {
                a.n(SQLitePlugin.TAG, "SQLite error opening database, stopping db thread", e13);
                CallbackContext callbackContext2 = this.openCbc;
                if (callbackContext2 != null) {
                    callbackContext2.error("Can't open database." + e13);
                }
                SQLitePlugin.dbrmap.remove(this.dbname);
            } catch (Exception e14) {
                a.n(SQLitePlugin.TAG, "Unexpected error opening database, stopping db thread", e14);
                CallbackContext callbackContext3 = this.openCbc;
                if (callbackContext3 != null) {
                    callbackContext3.error("Can't open database." + e14);
                }
                SQLitePlugin.dbrmap.remove(this.dbname);
            }
        }
    }

    private enum QueryType {
        update,
        insert,
        delete,
        select,
        begin,
        commit,
        rollback,
        other
    }

    static {
        System.loadLibrary("sqlcipher");
        TAG = SQLitePlugin.class.getSimpleName();
        FIRST_WORD = Pattern.compile("^\\s*(\\S+)", 2);
        dbrmap = new ConcurrentHashMap<>();
    }

    public SQLitePlugin(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.context = null;
        this.context = reactApplicationContext.getApplicationContext();
        this.threadPool = Executors.newCachedThreadPool();
    }

    private void attachDatabase(String str, String str2, String str3, CallbackContext callbackContext) {
        DBRunner dBRunner = dbrmap.get(str);
        if (dBRunner == null) {
            callbackContext.error("Database " + str + "i s not created yet");
            return;
        }
        try {
            dBRunner.f42153q.put(new DBQuery(new String[]{"ATTACH DATABASE '" + getContext().getDatabasePath(str2).getAbsolutePath() + "' AS " + str3}, new String[]{"1111"}, null, callbackContext));
        } catch (InterruptedException unused) {
            callbackContext.error("Can't put query in the queue. Interrupted.");
        }
    }

    private void bindArgsToStatement(SQLiteStatement sQLiteStatement, ReadableArray readableArray) {
        for (int i10 = 0; i10 < readableArray.size(); i10++) {
            if (readableArray.getType(i10) == ReadableType.Number) {
                double d10 = readableArray.getDouble(i10);
                long j10 = (long) d10;
                if (d10 == j10) {
                    sQLiteStatement.n0(i10 + 1, j10);
                } else {
                    sQLiteStatement.V(i10 + 1, d10);
                }
            } else if (readableArray.isNull(i10)) {
                sQLiteStatement.Z0(i10 + 1);
            } else {
                sQLiteStatement.F(i10 + 1, SQLitePluginConverter.getString(readableArray, i10, ""));
            }
        }
    }

    @SuppressLint({"NewApi"})
    private void bindRow(WritableMap writableMap, String str, Cursor cursor, int i10) {
        int type = cursor.getType(i10);
        if (type == 0) {
            writableMap.putNull(str);
            return;
        }
        if (type == 1) {
            writableMap.putDouble(str, cursor.getLong(i10));
            return;
        }
        if (type == 2) {
            writableMap.putDouble(str, cursor.getDouble(i10));
        } else if (type != 4) {
            writableMap.putString(str, cursor.getString(i10));
        } else {
            writableMap.putString(str, new String(Base64.encode(cursor.getBlob(i10), 0)));
        }
    }

    private void closeDatabase(String str, CallbackContext callbackContext) {
        DBRunner dBRunner = dbrmap.get(str);
        if (dBRunner == null) {
            if (callbackContext != null) {
                callbackContext.success("database closed");
                return;
            }
            return;
        }
        try {
            dBRunner.f42153q.put(new DBQuery(false, callbackContext));
        } catch (Exception e10) {
            if (callbackContext != null) {
                callbackContext.error("couldn't close database" + e10);
            }
            a.n(TAG, "couldn't close database", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeDatabaseNow(String str) {
        SQLiteDatabase database = getDatabase(str);
        if (database != null) {
            database.close();
        }
    }

    private void closeQuietly(SQLiteCursor sQLiteCursor) {
        sQLiteCursor.close();
    }

    private void createFromAssets(String str, File file, InputStream inputStream) throws Throwable {
        Closeable closeable = null;
        try {
            a.D(TAG, "Copying pre-populated DB content");
            String absolutePath = file.getAbsolutePath();
            String strSubstring = absolutePath.substring(0, absolutePath.lastIndexOf("/") + 1);
            File file2 = new File(strSubstring);
            if (!file2.exists()) {
                file2.mkdirs();
            }
            File file3 = new File(strSubstring + str);
            FileOutputStream fileOutputStream = new FileOutputStream(file3);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i10 = inputStream.read(bArr);
                    if (i10 <= 0) {
                        a.D(TAG, "Copied pre-populated DB asset to: " + file3.getAbsolutePath());
                        closeQuietly(fileOutputStream);
                        return;
                    }
                    fileOutputStream.write(bArr, 0, i10);
                }
            } catch (Throwable th) {
                closeable = fileOutputStream;
                th = th;
                closeQuietly(closeable);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private void deleteDatabase(String str, CallbackContext callbackContext) {
        DBRunner dBRunner = dbrmap.get(str);
        if (dBRunner == null) {
            if (deleteDatabaseNow(str)) {
                callbackContext.success("database deleted");
                return;
            } else {
                callbackContext.error("couldn't delete database");
                return;
            }
        }
        try {
            dBRunner.f42153q.put(new DBQuery(true, callbackContext));
        } catch (Exception e10) {
            if (callbackContext != null) {
                callbackContext.error("couldn't close database" + e10);
            }
            a.n(TAG, "couldn't close database", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"NewApi"})
    public boolean deleteDatabaseNow(String str) {
        return android.database.sqlite.SQLiteDatabase.deleteDatabase(getContext().getDatabasePath(str));
    }

    private boolean executeAndPossiblyThrow(Action action, ReadableMap readableMap, CallbackContext callbackContext) {
        String[] strArr;
        String[] strArr2;
        ReadableArray[] readableArrayArr;
        switch (AnonymousClass1.$SwitchMap$org$pgsqlite$SQLitePlugin$Action[action.ordinal()]) {
            case 1:
                callbackContext.success(SQLitePluginConverter.getString(readableMap, "value", ""));
                break;
            case 2:
                startDatabase(SQLitePluginConverter.getString(readableMap, "name", ""), readableMap, callbackContext);
                break;
            case 3:
                closeDatabase(SQLitePluginConverter.getString(readableMap, "path", ""), callbackContext);
                break;
            case 4:
                attachDatabase(SQLitePluginConverter.getString(readableMap, "path", ""), SQLitePluginConverter.getString(readableMap, "dbName", ""), SQLitePluginConverter.getString(readableMap, "dbAlias", ""), callbackContext);
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                deleteDatabase(SQLitePluginConverter.getString(readableMap, "path", ""), callbackContext);
                break;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                String string = SQLitePluginConverter.getString((ReadableMap) SQLitePluginConverter.get(readableMap, "dbargs", (Object) null), "dbname", "");
                ReadableArray readableArray = (ReadableArray) SQLitePluginConverter.get(readableMap, "executes", (Object) null);
                if (readableArray.isNull(0)) {
                    strArr = new String[0];
                    strArr2 = null;
                    readableArrayArr = null;
                } else {
                    int size = readableArray.size();
                    String[] strArr3 = new String[size];
                    String[] strArr4 = new String[size];
                    ReadableArray[] readableArrayArr2 = new ReadableArray[size];
                    for (int i10 = 0; i10 < size; i10++) {
                        ReadableMap readableMap2 = (ReadableMap) SQLitePluginConverter.get(readableArray, i10, (Object) null);
                        strArr3[i10] = SQLitePluginConverter.getString(readableMap2, "sql", "");
                        strArr4[i10] = SQLitePluginConverter.getString(readableMap2, "qid", "");
                        readableArrayArr2[i10] = (ReadableArray) SQLitePluginConverter.get(readableMap2, RNBranchModule.NATIVE_INIT_SESSION_FINISHED_EVENT_PARAMS, (Object) null);
                    }
                    strArr = strArr3;
                    strArr2 = strArr4;
                    readableArrayArr = readableArrayArr2;
                }
                DBQuery dBQuery = new DBQuery(strArr, strArr2, readableArrayArr, callbackContext);
                DBRunner dBRunner = dbrmap.get(string);
                if (dBRunner == null) {
                    callbackContext.error("database not open");
                } else {
                    try {
                        dBRunner.f42153q.put(dBQuery);
                    } catch (Exception e10) {
                        a.n(TAG, "couldn't add to queue", e10);
                        callbackContext.error("couldn't add to queue");
                        return true;
                    }
                }
                break;
        }
        return true;
    }

    private WritableMap executeSqlStatementQuery(SQLiteDatabase sQLiteDatabase, String str, ReadableArray readableArray, CallbackContext callbackContext) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        try {
            try {
                String[] strArr = new String[0];
                if (readableArray != null) {
                    int size = readableArray.size();
                    String[] strArr2 = new String[size];
                    for (int i10 = 0; i10 < size; i10++) {
                        if (readableArray.isNull(i10)) {
                            strArr2[i10] = "";
                        } else {
                            strArr2[i10] = SQLitePluginConverter.getString(readableArray, i10, "");
                        }
                    }
                    strArr = strArr2;
                }
                Cursor cursorM1 = sQLiteDatabase.M1(str, strArr);
                if (cursorM1 != null && cursorM1.moveToFirst()) {
                    WritableArray writableArrayCreateArray = Arguments.createArray();
                    int columnCount = cursorM1.getColumnCount();
                    do {
                        WritableMap writableMapCreateMap2 = Arguments.createMap();
                        for (int i11 = 0; i11 < columnCount; i11++) {
                            bindRow(writableMapCreateMap2, cursorM1.getColumnName(i11), cursorM1, i11);
                        }
                        writableArrayCreateArray.pushMap(writableMapCreateMap2);
                    } while (cursorM1.moveToNext());
                    writableMapCreateMap.putArray("rows", writableArrayCreateArray);
                }
                closeQuietly(cursorM1);
                return writableMapCreateMap;
            } catch (Exception e10) {
                a.n(TAG, "SQLitePlugin.executeSql[Batch]() failed", e10);
                throw e10;
            }
        } catch (Throwable th) {
            closeQuietly((Closeable) null);
            throw th;
        }
    }

    private SQLiteDatabase getDatabase(String str) {
        DBRunner dBRunner = dbrmap.get(str);
        if (dBRunner == null) {
            return null;
        }
        return dBRunner.mydb;
    }

    private QueryType getQueryType(String str) {
        Matcher matcher = FIRST_WORD.matcher(str);
        if (matcher.find()) {
            try {
                return QueryType.valueOf(matcher.group(1).toLowerCase(Locale.US));
            } catch (IllegalArgumentException unused) {
            }
        }
        return QueryType.other;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SQLiteDatabase openDatabase(String str, String str2, String str3, int i10, CallbackContext callbackContext) throws Throwable {
        int i11;
        InputStream fileInputStream;
        File databasePath;
        String strSubstring = str3;
        Closeable closeable = null;
        try {
            SQLiteDatabase database = getDatabase(str);
            if (database != null && database.isOpen()) {
                throw new Exception("Database already open");
            }
            boolean z10 = false;
            boolean z11 = strSubstring != null && str3.length() > 0;
            try {
                if (!z11) {
                    i11 = i10;
                    fileInputStream = null;
                    databasePath = null;
                } else if (strSubstring.compareTo("1") == 0) {
                    String str4 = "www/" + str;
                    try {
                        fileInputStream = getContext().getAssets().open(str4);
                        try {
                            a.D(TAG, "Pre-populated DB asset FOUND  in app bundle www subdirectory: " + str4);
                            i11 = i10;
                            databasePath = null;
                        } catch (Exception unused) {
                            a.m(TAG, "pre-populated DB asset NOT FOUND in app bundle www subdirectory: " + str4);
                            i11 = i10;
                            databasePath = null;
                            z10 = true;
                        }
                    } catch (Exception unused2) {
                        fileInputStream = null;
                    }
                } else if (strSubstring.charAt(0) == '~') {
                    String strSubstring2 = strSubstring.startsWith("~/") ? strSubstring.substring(2) : strSubstring.substring(1);
                    try {
                        fileInputStream = getContext().getAssets().open(strSubstring2);
                        try {
                            a.D(TAG, "Pre-populated DB asset FOUND in app bundle subdirectory: " + strSubstring2);
                            i11 = i10;
                            databasePath = null;
                        } catch (Exception unused3) {
                            a.m(TAG, "pre-populated DB asset NOT FOUND in app bundle www subdirectory: " + strSubstring2);
                            i11 = i10;
                            databasePath = null;
                            z10 = true;
                        }
                    } catch (Exception unused4) {
                        fileInputStream = null;
                    }
                } else {
                    File filesDir = getContext().getFilesDir();
                    if (strSubstring.startsWith("/")) {
                        strSubstring = strSubstring.substring(1);
                    }
                    try {
                        databasePath = new File(filesDir, strSubstring);
                        fileInputStream = new FileInputStream(databasePath);
                        try {
                            String str5 = TAG;
                            a.D(str5, "Pre-populated DB asset FOUND in Files subdirectory: " + databasePath.getCanonicalPath());
                            i11 = i10;
                            if (i11 == 1) {
                                try {
                                    a.D(str5, "Detected read-only mode request for external asset.");
                                } catch (Exception unused5) {
                                    a.m(TAG, "Error opening pre-populated DB asset in app bundle www subdirectory: " + strSubstring);
                                    z10 = true;
                                }
                            } else {
                                databasePath = null;
                            }
                        } catch (Exception unused6) {
                            i11 = i10;
                            databasePath = null;
                        }
                    } catch (Exception unused7) {
                        i11 = i10;
                        fileInputStream = null;
                        databasePath = null;
                    }
                }
                if (databasePath == null) {
                    databasePath = getContext().getDatabasePath(str);
                    if (!databasePath.exists() && z11) {
                        if (z10 || fileInputStream == null) {
                            a.m(TAG, "Unable to import pre-populated db asset");
                            throw new Exception("Unable to import pre-populated db asset");
                        }
                        a.D(TAG, "Copying pre-populated db asset to destination");
                        try {
                            createFromAssets(str, databasePath, fileInputStream);
                        } catch (Exception e10) {
                            a.n(TAG, "Error importing pre-populated DB asset", e10);
                            throw new Exception("Error importing pre-populated DB asset");
                        }
                    }
                    if (!databasePath.exists()) {
                        databasePath.getParentFile().mkdirs();
                    }
                    i11 = 268435456;
                }
                a.D(TAG, "DB file is ready, proceeding to OPEN SQLite DB: " + databasePath.getAbsolutePath());
                SQLiteDatabase sQLiteDatabaseT1 = SQLiteDatabase.t1(databasePath.getAbsolutePath(), str2, null, i11, null);
                if (callbackContext != null) {
                    callbackContext.success("Database opened");
                }
                closeQuietly(fileInputStream);
                return sQLiteDatabaseT1;
            } catch (Throwable th) {
                th = th;
                closeable = fileInputStream;
                closeQuietly(closeable);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private void startDatabase(String str, ReadableMap readableMap, CallbackContext callbackContext) {
        if (dbrmap.get(str) != null) {
            callbackContext.success("database started");
            return;
        }
        DBRunner dBRunner = new DBRunner(str, readableMap, callbackContext);
        dbrmap.put(str, dBRunner);
        getThreadPool().execute(dBRunner);
    }

    @ReactMethod
    public void attach(ReadableMap readableMap, Callback callback, Callback callback2) {
        try {
            execute("attach", readableMap, new CallbackContext(callback, callback2));
        } catch (Exception e10) {
            callback2.invoke("Unexpected error" + e10.getMessage());
        }
    }

    @ReactMethod
    public void backgroundExecuteSqlBatch(ReadableMap readableMap, Callback callback, Callback callback2) {
        try {
            execute("backgroundExecuteSqlBatch", readableMap, new CallbackContext(callback, callback2));
        } catch (Exception e10) {
            callback2.invoke("Unexpected error" + e10.getMessage());
        }
    }

    @ReactMethod
    public void close(ReadableMap readableMap, Callback callback, Callback callback2) {
        try {
            execute("close", readableMap, new CallbackContext(callback, callback2));
        } catch (Exception e10) {
            callback2.invoke("Unexpected error" + e10.getMessage());
        }
    }

    public void closeAllOpenDatabases() {
        while (!dbrmap.isEmpty()) {
            String next = dbrmap.keySet().iterator().next();
            closeDatabaseNow(next);
            try {
                dbrmap.get(next).f42153q.put(new DBQuery());
            } catch (Exception e10) {
                a.n(TAG, "couldn't stop db thread for db: " + next, e10);
            }
            dbrmap.remove(next);
        }
    }

    @ReactMethod
    public void delete(ReadableMap readableMap, Callback callback, Callback callback2) {
        try {
            execute("delete", readableMap, new CallbackContext(callback, callback2));
        } catch (Exception e10) {
            callback2.invoke("Unexpected error" + e10.getMessage());
        }
    }

    @ReactMethod
    public void echoStringValue(ReadableMap readableMap, Callback callback, Callback callback2) {
        try {
            execute("echoStringValue", readableMap, new CallbackContext(callback, callback2));
        } catch (Exception unused) {
            callback2.invoke("Unexpected error");
        }
    }

    protected boolean execute(String str, ReadableMap readableMap, CallbackContext callbackContext) throws Exception {
        try {
            try {
                return executeAndPossiblyThrow(Action.valueOf(str), readableMap, callbackContext);
            } catch (Exception e10) {
                a.n(TAG, "unexpected error", e10);
                callbackContext.error("Unexpected error executing processing SQLite query");
                throw e10;
            }
        } catch (IllegalArgumentException e11) {
            a.n(TAG, "unexpected error", e11);
            callbackContext.error("Unexpected error executing processing SQLite query");
            throw e11;
        }
    }

    @ReactMethod
    public void executeSqlBatch(ReadableMap readableMap, Callback callback, Callback callback2) {
        try {
            execute("executeSqlBatch", readableMap, new CallbackContext(callback, callback2));
        } catch (Exception unused) {
            callback2.invoke("Unexpected error");
        }
    }

    protected Context getContext() {
        return this.context;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return PLUGIN_NAME;
    }

    protected ExecutorService getThreadPool() {
        return this.threadPool;
    }

    @ReactMethod
    public void open(ReadableMap readableMap, Callback callback, Callback callback2) {
        try {
            execute("open", readableMap, new CallbackContext(callback, callback2));
        } catch (Exception e10) {
            callback2.invoke("Unexpected error:" + e10.getMessage());
        }
    }

    private void closeQuietly(SQLiteStatement sQLiteStatement) {
        sQLiteStatement.close();
    }

    private void closeQuietly(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:106:0x0137 A[Catch: Exception -> 0x0092, TRY_LEAVE, TryCatch #7 {Exception -> 0x0092, blocks: (B:9:0x001c, B:19:0x003a, B:51:0x009c, B:63:0x00bc, B:97:0x011d, B:106:0x0137, B:115:0x0150, B:116:0x0153, B:104:0x0131), top: B:134:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0140  */
    /* JADX WARN: Code duplicated, block: B:120:0x0168  */
    /* JADX WARN: Code duplicated, block: B:121:0x017b  */
    /* JADX WARN: Code duplicated, block: B:127:0x010f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x002e  */
    @SuppressLint({"NewApi"})
    public void executeSqlBatch(String str, String[] strArr, ReadableArray[] readableArrayArr, String[] strArr2, CallbackContext callbackContext) throws Throwable {
        WritableMap writableMap;
        String message;
        WritableMap writableMapCreateMap;
        boolean z10;
        String str2;
        boolean z11;
        String str3;
        SQLiteStatement sQLiteStatementP;
        int iO;
        SQLiteDatabase database = getDatabase(str);
        if (database == null) {
            callbackContext.error("database has been closed");
            return;
        }
        int length = strArr.length;
        WritableArray writableArrayCreateArray = Arguments.createArray();
        for (int i10 = 0; i10 < length; i10++) {
            String str4 = strArr2[i10];
            try {
                String str5 = strArr[i10];
                QueryType queryType = getQueryType(str5);
                message = "unknown";
                if (queryType == QueryType.update) {
                    str3 = str5;
                    sQLiteStatementP = database.P(str3);
                    if (readableArrayArr != null) {
                        bindArgsToStatement(sQLiteStatementP, readableArrayArr[i10]);
                    }
                    iO = sQLiteStatementP.O();
                    closeQuietly(sQLiteStatementP);
                    if (iO != -1) {
                        writableMapCreateMap = Arguments.createMap();
                        writableMapCreateMap.putInt("rowsAffected", iO);
                    } else {
                        writableMapCreateMap = null;
                    }
                    z10 = false;
                } else {
                    try {
                        if (queryType != QueryType.delete) {
                            z10 = true;
                            if (queryType == QueryType.insert && readableArrayArr != null) {
                                a.b("executeSqlBatch", "INSERT");
                                SQLiteStatement sQLiteStatementP2 = database.P(str5);
                                bindArgsToStatement(sQLiteStatementP2, readableArrayArr[i10]);
                                str2 = str5;
                                try {
                                    long jC1 = sQLiteStatementP2.C1();
                                    writableMapCreateMap = Arguments.createMap();
                                    if (jC1 != -1) {
                                        try {
                                            try {
                                                writableMapCreateMap.putDouble("insertId", jC1);
                                                writableMapCreateMap.putInt("rowsAffected", 1);
                                            } catch (Throwable th) {
                                                th = th;
                                                writableMap = writableMapCreateMap;
                                                try {
                                                    closeQuietly(sQLiteStatementP2);
                                                    throw th;
                                                } catch (Exception e10) {
                                                    e = e10;
                                                    message = e.getMessage();
                                                    a.n(TAG, "SQLitePlugin.executeSql[Batch](): failed", e);
                                                    writableMapCreateMap = writableMap;
                                                    if (writableMapCreateMap != null) {
                                                        WritableMap writableMapCreateMap2 = Arguments.createMap();
                                                        writableMapCreateMap2.putString("qid", str4);
                                                        writableMapCreateMap2.putString("type", "success");
                                                        writableMapCreateMap2.putMap("result", writableMapCreateMap);
                                                        writableArrayCreateArray.pushMap(writableMapCreateMap2);
                                                    } else {
                                                        WritableMap writableMapCreateMap3 = Arguments.createMap();
                                                        writableMapCreateMap3.putString("qid", str4);
                                                        writableMapCreateMap3.putString("type", "error");
                                                        WritableMap writableMapCreateMap4 = Arguments.createMap();
                                                        writableMapCreateMap4.putString("message", message);
                                                        writableMapCreateMap3.putMap("result", writableMapCreateMap4);
                                                        writableArrayCreateArray.pushMap(writableMapCreateMap3);
                                                    }
                                                }
                                            }
                                        } catch (SQLiteException e11) {
                                            e = e11;
                                            message = e.getMessage();
                                            a.n(TAG, "SQLiteDatabase.executeInsert() failed", e);
                                        }
                                    } else {
                                        writableMapCreateMap.putInt("rowsAffected", 0);
                                    }
                                } catch (SQLiteException e12) {
                                    e = e12;
                                    writableMapCreateMap = null;
                                } catch (Throwable th2) {
                                    th = th2;
                                    writableMap = null;
                                }
                                try {
                                    closeQuietly(sQLiteStatementP2);
                                } catch (Exception e13) {
                                    e = e13;
                                    writableMap = writableMapCreateMap;
                                    message = e.getMessage();
                                    a.n(TAG, "SQLitePlugin.executeSql[Batch](): failed", e);
                                    writableMapCreateMap = writableMap;
                                }
                            } else {
                                str2 = str5;
                                if (queryType == QueryType.begin) {
                                    try {
                                        database.s();
                                        writableMapCreateMap = Arguments.createMap();
                                        try {
                                            writableMapCreateMap.putInt("rowsAffected", 0);
                                        } catch (SQLiteException e14) {
                                            e = e14;
                                            message = e.getMessage();
                                            a.n(TAG, "SQLiteDatabase.beginTransaction() failed", e);
                                        }
                                    } catch (SQLiteException e15) {
                                        e = e15;
                                        writableMapCreateMap = null;
                                    }
                                } else if (queryType == QueryType.commit) {
                                    try {
                                        database.q0();
                                        database.H0();
                                        writableMapCreateMap = Arguments.createMap();
                                        try {
                                            writableMapCreateMap.putInt("rowsAffected", 0);
                                        } catch (SQLiteException e16) {
                                            e = e16;
                                            message = e.getMessage();
                                            a.n(TAG, "SQLiteDatabase.setTransactionSuccessful/endTransaction() failed", e);
                                        }
                                    } catch (SQLiteException e17) {
                                        e = e17;
                                        writableMapCreateMap = null;
                                    }
                                } else if (queryType == QueryType.rollback) {
                                    try {
                                        database.H0();
                                        writableMapCreateMap = Arguments.createMap();
                                        z11 = false;
                                        try {
                                            writableMapCreateMap.putInt("rowsAffected", 0);
                                        } catch (SQLiteException e18) {
                                            e = e18;
                                            message = e.getMessage();
                                            a.n(TAG, "SQLiteDatabase.endTransaction() failed", e);
                                        }
                                    } catch (SQLiteException e19) {
                                        e = e19;
                                        z11 = false;
                                        writableMapCreateMap = null;
                                    }
                                    z10 = z11;
                                    str3 = str2;
                                } else {
                                    str3 = str2;
                                    writableMapCreateMap = null;
                                }
                            }
                            str3 = str2;
                        } else {
                            str3 = str5;
                            try {
                                sQLiteStatementP = database.P(str3);
                                if (readableArrayArr != null) {
                                    try {
                                        try {
                                            bindArgsToStatement(sQLiteStatementP, readableArrayArr[i10]);
                                        } catch (SQLiteException e20) {
                                            e = e20;
                                            message = e.getMessage();
                                            a.n(TAG, "SQLiteStatement.executeUpdateDelete() failed", e);
                                            closeQuietly(sQLiteStatementP);
                                            iO = -1;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        closeQuietly(sQLiteStatementP);
                                        throw th;
                                    }
                                }
                                iO = sQLiteStatementP.O();
                                closeQuietly(sQLiteStatementP);
                            } catch (SQLiteException e21) {
                                e = e21;
                                sQLiteStatementP = null;
                            } catch (Throwable th4) {
                                th = th4;
                                sQLiteStatementP = null;
                            }
                            if (iO != -1) {
                                writableMapCreateMap = Arguments.createMap();
                                writableMapCreateMap.putInt("rowsAffected", iO);
                            } else {
                                writableMapCreateMap = null;
                            }
                        }
                        z10 = false;
                    } catch (Exception e22) {
                        e = e22;
                        writableMap = null;
                        message = e.getMessage();
                        a.n(TAG, "SQLitePlugin.executeSql[Batch](): failed", e);
                        writableMapCreateMap = writableMap;
                        if (writableMapCreateMap != null) {
                            WritableMap writableMapCreateMap5 = Arguments.createMap();
                            writableMapCreateMap5.putString("qid", str4);
                            writableMapCreateMap5.putString("type", "success");
                            writableMapCreateMap5.putMap("result", writableMapCreateMap);
                            writableArrayCreateArray.pushMap(writableMapCreateMap5);
                        } else {
                            WritableMap writableMapCreateMap6 = Arguments.createMap();
                            writableMapCreateMap6.putString("qid", str4);
                            writableMapCreateMap6.putString("type", "error");
                            WritableMap writableMapCreateMap7 = Arguments.createMap();
                            writableMapCreateMap7.putString("message", message);
                            writableMapCreateMap6.putMap("result", writableMapCreateMap7);
                            writableArrayCreateArray.pushMap(writableMapCreateMap6);
                        }
                    }
                }
                if (z10) {
                    writableMapCreateMap = executeSqlStatementQuery(database, str3, readableArrayArr != null ? readableArrayArr[i10] : null, callbackContext);
                }
            } catch (Exception e23) {
                e = e23;
            }
            if (writableMapCreateMap != null) {
                WritableMap writableMapCreateMap8 = Arguments.createMap();
                writableMapCreateMap8.putString("qid", str4);
                writableMapCreateMap8.putString("type", "success");
                writableMapCreateMap8.putMap("result", writableMapCreateMap);
                writableArrayCreateArray.pushMap(writableMapCreateMap8);
            } else {
                WritableMap writableMapCreateMap9 = Arguments.createMap();
                writableMapCreateMap9.putString("qid", str4);
                writableMapCreateMap9.putString("type", "error");
                WritableMap writableMapCreateMap10 = Arguments.createMap();
                writableMapCreateMap10.putString("message", message);
                writableMapCreateMap9.putMap("result", writableMapCreateMap10);
                writableArrayCreateArray.pushMap(writableMapCreateMap9);
            }
        }
        callbackContext.success(writableArrayCreateArray);
    }

    private final class DBQuery {
        final CallbackContext cbc;
        final boolean close;
        final boolean delete;
        final String[] queries;
        final String[] queryIDs;
        final ReadableArray[] queryParams;
        final boolean stop;

        DBQuery(String[] strArr, String[] strArr2, ReadableArray[] readableArrayArr, CallbackContext callbackContext) {
            this.stop = false;
            this.close = false;
            this.delete = false;
            this.queries = strArr;
            this.queryIDs = strArr2;
            this.queryParams = readableArrayArr;
            this.cbc = callbackContext;
        }

        DBQuery(boolean z10, CallbackContext callbackContext) {
            this.stop = true;
            this.close = true;
            this.delete = z10;
            this.queries = null;
            this.queryIDs = null;
            this.queryParams = null;
            this.cbc = callbackContext;
        }

        DBQuery() {
            this.stop = true;
            this.close = false;
            this.delete = false;
            this.queries = null;
            this.queryIDs = null;
            this.queryParams = null;
            this.cbc = null;
        }
    }
}
