package net.zetetic.database.sqlcipher;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteException;
import android.os.CancellationSignal;
import android.os.Looper;
import android.text.TextUtils;
import android.util.EventLog;
import android.util.Log;
import android.util.Pair;
import java.io.File;
import java.io.FileFilter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import net.zetetic.database.DatabaseErrorHandler;
import net.zetetic.database.DatabaseUtils;
import net.zetetic.database.DefaultDatabaseErrorHandler;
import p357x2.g;
import p357x2.j;

/* JADX INFO: loaded from: classes3.dex */
public final class SQLiteDatabase extends SQLiteClosable implements g {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static WeakHashMap<SQLiteDatabase, Object> f41207C = new WeakHashMap<>();

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final String[] f41208D = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private SQLiteConnectionPool f41209A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f41210B;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final CursorFactory f41212v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final DatabaseErrorHandler f41213w;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final SQLiteDatabaseConfiguration f41216z;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final ThreadLocal<SQLiteSession> f41211u = new ThreadLocal<SQLiteSession>() { // from class: net.zetetic.database.sqlcipher.SQLiteDatabase.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SQLiteSession initialValue() {
            return SQLiteDatabase.this.I();
        }
    };

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Object f41214x = new Object();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final CloseGuard f41215y = CloseGuard.b();

    /* JADX INFO: renamed from: net.zetetic.database.sqlcipher.SQLiteDatabase$2, reason: invalid class name */
    class AnonymousClass2 implements SQLiteTransactionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ android.database.sqlite.SQLiteTransactionListener f41218a;

        @Override // net.zetetic.database.sqlcipher.SQLiteTransactionListener
        public void a() {
            this.f41218a.onCommit();
        }

        @Override // net.zetetic.database.sqlcipher.SQLiteTransactionListener
        public void b() {
            this.f41218a.onBegin();
        }

        @Override // net.zetetic.database.sqlcipher.SQLiteTransactionListener
        public void c() {
            this.f41218a.onRollback();
        }
    }

    /* JADX INFO: renamed from: net.zetetic.database.sqlcipher.SQLiteDatabase$3, reason: invalid class name */
    class AnonymousClass3 implements SQLiteTransactionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ android.database.sqlite.SQLiteTransactionListener f41219a;

        @Override // net.zetetic.database.sqlcipher.SQLiteTransactionListener
        public void a() {
            this.f41219a.onCommit();
        }

        @Override // net.zetetic.database.sqlcipher.SQLiteTransactionListener
        public void b() {
            this.f41219a.onBegin();
        }

        @Override // net.zetetic.database.sqlcipher.SQLiteTransactionListener
        public void c() {
            this.f41219a.onRollback();
        }
    }

    public interface CursorFactory {
        Cursor a(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery);
    }

    public interface CustomFunction {
        void a(String[] strArr);
    }

    private SQLiteDatabase(String str, byte[] bArr, int i10, CursorFactory cursorFactory, DatabaseErrorHandler databaseErrorHandler, SQLiteDatabaseHook sQLiteDatabaseHook) {
        this.f41212v = cursorFactory;
        this.f41213w = databaseErrorHandler == null ? new DefaultDatabaseErrorHandler() : databaseErrorHandler;
        this.f41216z = new SQLiteDatabaseConfiguration(str, i10, bArr, sQLiteDatabaseHook);
    }

    public static SQLiteDatabase D(CursorFactory cursorFactory) {
        return u1(":memory:", cursorFactory, 268435456);
    }

    public static SQLiteDatabase J1(String str, byte[] bArr, CursorFactory cursorFactory, int i10, DatabaseErrorHandler databaseErrorHandler, SQLiteDatabaseHook sQLiteDatabaseHook) {
        SQLiteDatabase sQLiteDatabase = new SQLiteDatabase(str, bArr, i10, cursorFactory, databaseErrorHandler, sQLiteDatabaseHook);
        sQLiteDatabase.n1();
        return sQLiteDatabase;
    }

    private void K1() {
        synchronized (this.f41214x) {
            this.f41209A = SQLiteConnectionPool.L0(this.f41216z);
            this.f41215y.c("close");
        }
        synchronized (f41207C) {
            f41207C.put(this, null);
        }
    }

    private void Q1() {
        if (this.f41209A != null) {
            return;
        }
        throw new IllegalStateException("The database '" + this.f41216z.f41223b + "' is not open.");
    }

    public static boolean S(File file) {
        if (file == null) {
            throw new IllegalArgumentException("file must not be null");
        }
        boolean zDelete = file.delete() | new File(file.getPath() + "-journal").delete() | new File(file.getPath() + "-shm").delete() | new File(file.getPath() + "-wal").delete();
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            final String str = file.getName() + "-mj";
            File[] fileArrListFiles = parentFile.listFiles(new FileFilter() { // from class: net.zetetic.database.sqlcipher.SQLiteDatabase.4
                @Override // java.io.FileFilter
                public boolean accept(File file2) {
                    return file2.getName().startsWith(str);
                }
            });
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    zDelete |= file2.delete();
                }
            }
        }
        return zDelete;
    }

    public static boolean T0() {
        return SQLiteConnection.u();
    }

    private static boolean V0() {
        Looper looperMyLooper = Looper.myLooper();
        return looperMyLooper != null && looperMyLooper == Looper.getMainLooper();
    }

    private void b0(boolean z10) {
        SQLiteConnectionPool sQLiteConnectionPool;
        synchronized (this.f41214x) {
            try {
                CloseGuard closeGuard = this.f41215y;
                if (closeGuard != null) {
                    if (z10) {
                        closeGuard.d();
                    }
                    this.f41215y.a();
                }
                sQLiteConnectionPool = this.f41209A;
                this.f41209A = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            return;
        }
        synchronized (f41207C) {
            f41207C.remove(this);
        }
        if (sQLiteConnectionPool != null) {
            sQLiteConnectionPool.close();
        }
    }

    private boolean b1() {
        return (this.f41216z.f41224c & 1) == 1;
    }

    private int i0(String str, Object[] objArr) {
        boolean z10;
        b();
        try {
            if (DatabaseUtils.b(str) == 3) {
                synchronized (this.f41214x) {
                    try {
                        if (this.f41210B) {
                            z10 = false;
                        } else {
                            z10 = true;
                            this.f41210B = true;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z10) {
                    T();
                }
            }
            SQLiteStatement sQLiteStatement = new SQLiteStatement(this, str, objArr);
            try {
                int iO = sQLiteStatement.O();
                sQLiteStatement.close();
                p();
                return iO;
            } catch (Throwable th2) {
                sQLiteStatement.close();
                throw th2;
            }
        } catch (Throwable th3) {
            p();
            throw th3;
        }
    }

    private static byte[] j0(String str) {
        return (str == null || str.length() == 0) ? new byte[0] : str.getBytes(Charset.forName("UTF-8"));
    }

    private void n1() {
        try {
            try {
                K1();
            } catch (SQLiteDatabaseCorruptException unused) {
                d1();
                K1();
            }
        } catch (SQLiteException e10) {
            Log.e("SQLiteDatabase", "Failed to open database '" + m0() + "'.", e10);
            close();
            throw e10;
        }
    }

    private void t(SQLiteTransactionListener sQLiteTransactionListener, boolean z10) {
        b();
        try {
            B0().b(z10 ? 2 : 1, sQLiteTransactionListener, v0(false), null);
        } finally {
            p();
        }
    }

    public static SQLiteDatabase t1(String str, String str2, CursorFactory cursorFactory, int i10, SQLiteDatabaseHook sQLiteDatabaseHook) {
        return J1(str, j0(str2), cursorFactory, i10, null, sQLiteDatabaseHook);
    }

    public static SQLiteDatabase u1(String str, CursorFactory cursorFactory, int i10) {
        return w1(str, cursorFactory, i10, null);
    }

    public static SQLiteDatabase w1(String str, CursorFactory cursorFactory, int i10, DatabaseErrorHandler databaseErrorHandler) {
        return J1(str, new byte[0], cursorFactory, i10, databaseErrorHandler, null);
    }

    @Override // p357x2.g
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public SQLiteStatement P(String str) {
        b();
        try {
            return new SQLiteStatement(this, str, null);
        } finally {
            p();
        }
    }

    SQLiteSession B0() {
        return this.f41211u.get();
    }

    @Override // p357x2.g
    public Cursor D0(String str) {
        return L1(str, new Object[0]);
    }

    @Override // p357x2.g
    public void E(String str) {
        i0(str, null);
    }

    @Override // p357x2.g
    public Cursor G1(j jVar, CancellationSignal cancellationSignal) {
        b();
        try {
            String strB = jVar.getQuery();
            SQLiteDirectCursorDriver sQLiteDirectCursorDriver = new SQLiteDirectCursorDriver(this, strB, "", cancellationSignal);
            SQLiteQuery sQLiteQuery = new SQLiteQuery(this, strB, cancellationSignal);
            jVar.c(sQLiteQuery);
            return new SQLiteCursor(sQLiteDirectCursorDriver, "", sQLiteQuery);
        } finally {
            p();
        }
    }

    @Override // p357x2.g
    public void H0() {
        b();
        try {
            B0().d(null);
        } finally {
            p();
        }
    }

    SQLiteSession I() {
        SQLiteConnectionPool sQLiteConnectionPool;
        synchronized (this.f41214x) {
            Q1();
            sQLiteConnectionPool = this.f41209A;
        }
        return new SQLiteSession(sQLiteConnectionPool);
    }

    public int L0() {
        return Long.valueOf(DatabaseUtils.d(this, "PRAGMA user_version;", null)).intValue();
    }

    public Cursor L1(String str, Object... objArr) {
        b();
        try {
            return new SQLiteDirectCursorDriver(this, str, null, null).e(this.f41212v, objArr);
        } finally {
            p();
        }
    }

    public Cursor M1(String str, String[] strArr) {
        return N1(null, str, strArr, null, null);
    }

    public Cursor N1(CursorFactory cursorFactory, String str, String[] strArr, String str2, CancellationSignal cancellationSignal) {
        b();
        try {
            SQLiteDirectCursorDriver sQLiteDirectCursorDriver = new SQLiteDirectCursorDriver(this, str, str2, cancellationSignal);
            if (cursorFactory == null) {
                cursorFactory = this.f41212v;
            }
            return sQLiteDirectCursorDriver.b(cursorFactory, strArr);
        } finally {
            p();
        }
    }

    public void O1() {
        synchronized (this.f41214x) {
            try {
                Q1();
                if (b1()) {
                    SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration = this.f41216z;
                    int i10 = sQLiteDatabaseConfiguration.f41224c;
                    sQLiteDatabaseConfiguration.f41224c = i10 & (-2);
                    try {
                        this.f41209A.Y0(sQLiteDatabaseConfiguration);
                    } catch (RuntimeException e10) {
                        this.f41216z.f41224c = i10;
                        throw e10;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void P1(int i10) {
        E("PRAGMA user_version = " + i10);
    }

    public int R1(String str, ContentValues contentValues, String str2, String[] strArr, int i10) {
        if (contentValues == null || contentValues.size() == 0) {
            throw new IllegalArgumentException("Empty values");
        }
        b();
        try {
            StringBuilder sb2 = new StringBuilder(120);
            sb2.append("UPDATE ");
            sb2.append(f41208D[i10]);
            sb2.append(str);
            sb2.append(" SET ");
            int size = contentValues.size();
            int length = strArr == null ? size : strArr.length + size;
            Object[] objArr = new Object[length];
            int i11 = 0;
            for (String str3 : contentValues.keySet()) {
                sb2.append(i11 > 0 ? "," : "");
                sb2.append(str3);
                objArr[i11] = contentValues.get(str3);
                sb2.append("=?");
                i11++;
            }
            if (strArr != null) {
                for (int i12 = size; i12 < length; i12++) {
                    objArr[i12] = strArr[i12 - size];
                }
            }
            if (!TextUtils.isEmpty(str2)) {
                sb2.append(" WHERE ");
                sb2.append(str2);
            }
            SQLiteStatement sQLiteStatement = new SQLiteStatement(this, sb2.toString(), objArr);
            try {
                int iO = sQLiteStatement.O();
                sQLiteStatement.close();
                p();
                return iO;
            } catch (Throwable th) {
                sQLiteStatement.close();
                throw th;
            }
        } catch (Throwable th2) {
            p();
            throw th2;
        }
    }

    public void T() {
        synchronized (this.f41214x) {
            try {
                Q1();
                SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration = this.f41216z;
                int i10 = sQLiteDatabaseConfiguration.f41224c;
                if ((i10 & 536870912) == 0) {
                    return;
                }
                sQLiteDatabaseConfiguration.f41224c = i10 & (-536870913);
                try {
                    this.f41209A.Y0(sQLiteDatabaseConfiguration);
                } catch (RuntimeException e10) {
                    SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration2 = this.f41216z;
                    sQLiteDatabaseConfiguration2.f41224c = 536870912 | sQLiteDatabaseConfiguration2.f41224c;
                    throw e10;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean Y0() {
        boolean zB1;
        synchronized (this.f41214x) {
            zB1 = b1();
        }
        return zB1;
    }

    @Override // net.zetetic.database.sqlcipher.SQLiteClosable
    protected void c() {
        b0(false);
    }

    void d1() {
        EventLog.writeEvent(75004, m0());
        this.f41213w.a(this);
    }

    public boolean e0() {
        synchronized (this.f41214x) {
            try {
                Q1();
                if ((this.f41216z.f41224c & 536870912) != 0) {
                    return true;
                }
                if (b1()) {
                    return false;
                }
                if (this.f41216z.a()) {
                    Log.i("SQLiteDatabase", "can't enable WAL for memory databases.");
                    return false;
                }
                if (this.f41210B) {
                    if (Log.isLoggable("SQLiteDatabase", 3)) {
                        Log.d("SQLiteDatabase", "this database: " + this.f41216z.f41223b + " has attached databases. can't  enable WAL.");
                    }
                    return false;
                }
                SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration = this.f41216z;
                sQLiteDatabaseConfiguration.f41224c = 536870912 | sQLiteDatabaseConfiguration.f41224c;
                try {
                    this.f41209A.Y0(sQLiteDatabaseConfiguration);
                    return true;
                } catch (RuntimeException e10) {
                    this.f41216z.f41224c &= -536870913;
                    throw e10;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected void finalize() throws Throwable {
        try {
            b0(true);
        } finally {
            super.finalize();
        }
    }

    @Override // p357x2.g
    public boolean g1() {
        b();
        try {
            return B0().k();
        } finally {
            p();
        }
    }

    @Override // p357x2.g
    public boolean isOpen() {
        boolean z10;
        synchronized (this.f41214x) {
            z10 = this.f41209A != null;
        }
        return z10;
    }

    @Override // p357x2.g
    public final String m() {
        String str;
        synchronized (this.f41214x) {
            str = this.f41216z.f41222a;
        }
        return str;
    }

    String m0() {
        String str;
        synchronized (this.f41214x) {
            str = this.f41216z.f41223b;
        }
        return str;
    }

    @Override // p357x2.g
    public Cursor m1(j jVar) {
        return G1(jVar, null);
    }

    @Override // p357x2.g
    public void q0() {
        b();
        try {
            B0().p();
        } finally {
            p();
        }
    }

    @Override // p357x2.g
    public boolean q1() {
        boolean z10;
        synchronized (this.f41214x) {
            Q1();
            z10 = (this.f41216z.f41224c & 536870912) != 0;
        }
        return z10;
    }

    @Override // p357x2.g
    public void s() {
        t(null, true);
    }

    @Override // p357x2.g
    public void s0(String str, Object[] objArr) {
        if (objArr == null) {
            throw new IllegalArgumentException("Empty bindArgs");
        }
        i0(str, objArr);
    }

    @Override // p357x2.g
    public void t0() {
        t(null, false);
    }

    public String toString() {
        return "SQLiteDatabase: " + m();
    }

    @Override // p357x2.g
    public int u0(String str, int i10, ContentValues contentValues, String str2, Object[] objArr) {
        String[] strArr = new String[objArr.length];
        for (int i11 = 0; i11 < objArr.length; i11++) {
            strArr[i11] = objArr[i11].toString();
        }
        return R1(str, contentValues, str2, strArr, i10);
    }

    int v0(boolean z10) {
        int i10 = z10 ? 1 : 2;
        return V0() ? i10 | 4 : i10;
    }

    @Override // p357x2.g
    public List<Pair<String, String>> y() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f41214x) {
            try {
                Cursor cursorM1 = null;
                if (this.f41209A == null) {
                    return null;
                }
                if (!this.f41210B) {
                    arrayList.add(new Pair("main", this.f41216z.f41222a));
                    return arrayList;
                }
                b();
                try {
                    try {
                        cursorM1 = M1("pragma database_list;", null);
                        while (cursorM1.moveToNext()) {
                            arrayList.add(new Pair(cursorM1.getString(1), cursorM1.getString(2)));
                        }
                        cursorM1.close();
                        p();
                        return arrayList;
                    } catch (Throwable th) {
                        if (cursorM1 != null) {
                            cursorM1.close();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    p();
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
