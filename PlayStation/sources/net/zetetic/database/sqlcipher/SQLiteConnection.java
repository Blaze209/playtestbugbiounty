package net.zetetic.database.sqlcipher;

import android.database.CursorWindow;
import android.database.sqlite.SQLiteBindOrColumnIndexOutOfRangeException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.os.CancellationSignal;
import android.os.SystemClock;
import android.util.Log;
import android.util.LruCache;
import java.util.ArrayList;
import net.zetetic.database.DatabaseUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class SQLiteConnection implements CancellationSignal.OnCancelListener {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String[] f41132m = new String[0];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final byte[] f41133n = new byte[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CloseGuard f41134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SQLiteConnectionPool f41135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SQLiteDatabaseConfiguration f41136c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f41137d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f41138e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f41139f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final PreparedStatementCache f41140g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private PreparedStatement f41141h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final OperationLog f41142i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f41143j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f41144k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f41145l;

    private static final class Operation {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f41146a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f41147b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f41148c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f41149d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f41150e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public ArrayList<Object> f41151f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f41152g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Exception f41153h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f41154i;

        private Operation() {
        }

        private String b() {
            if (this.f41152g) {
                return this.f41153h != null ? "failed" : "succeeded";
            }
            return "running";
        }

        public void a(StringBuilder sb2, boolean z10) {
            ArrayList<Object> arrayList;
            sb2.append(this.f41149d);
            if (this.f41152g) {
                sb2.append(" took ");
                sb2.append(this.f41148c - this.f41147b);
                sb2.append("ms");
            } else {
                sb2.append(" started ");
                sb2.append(System.currentTimeMillis() - this.f41146a);
                sb2.append("ms ago");
            }
            sb2.append(" - ");
            sb2.append(b());
            if (this.f41150e != null) {
                sb2.append(", sql=\"");
                sb2.append(SQLiteConnection.P(this.f41150e));
                sb2.append("\"");
            }
            if (z10 && (arrayList = this.f41151f) != null && arrayList.size() != 0) {
                sb2.append(", bindArgs=[");
                int size = this.f41151f.size();
                for (int i10 = 0; i10 < size; i10++) {
                    Object obj = this.f41151f.get(i10);
                    if (i10 != 0) {
                        sb2.append(", ");
                    }
                    if (obj == null) {
                        sb2.append("null");
                    } else if (obj instanceof byte[]) {
                        sb2.append("<byte[]>");
                    } else if (obj instanceof String) {
                        sb2.append("\"");
                        sb2.append((String) obj);
                        sb2.append("\"");
                    } else {
                        sb2.append(obj);
                    }
                }
                sb2.append("]");
            }
            if (this.f41153h != null) {
                sb2.append(", exception=\"");
                sb2.append(this.f41153h.getMessage());
                sb2.append("\"");
            }
        }
    }

    private static final class OperationLog {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Operation[] f41155a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f41156b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f41157c;

        private OperationLog() {
            this.f41155a = new Operation[20];
        }

        private boolean e(int i10) {
            Operation operationG = g(i10);
            if (operationG != null) {
                operationG.f41148c = SystemClock.uptimeMillis();
                operationG.f41152g = true;
            }
            return false;
        }

        private Operation g(int i10) {
            Operation operation = this.f41155a[i10 & 255];
            if (operation.f41154i == i10) {
                return operation;
            }
            return null;
        }

        private void i(int i10, String str) {
            Operation operationG = g(i10);
            StringBuilder sb2 = new StringBuilder();
            operationG.a(sb2, false);
            if (str != null) {
                sb2.append(", ");
                sb2.append(str);
            }
            Log.d("SQLiteConnection", sb2.toString());
        }

        private int j(int i10) {
            int i11 = this.f41157c;
            this.f41157c = i11 + 1;
            return i10 | (i11 << 8);
        }

        public int a(String str, String str2, Object[] objArr) {
            int iJ;
            synchronized (this.f41155a) {
                try {
                    int i10 = (this.f41156b + 1) % 20;
                    Operation operation = this.f41155a[i10];
                    if (operation == null) {
                        operation = new Operation();
                        this.f41155a[i10] = operation;
                    } else {
                        operation.f41152g = false;
                        operation.f41153h = null;
                        ArrayList<Object> arrayList = operation.f41151f;
                        if (arrayList != null) {
                            arrayList.clear();
                        }
                    }
                    operation.f41146a = System.currentTimeMillis();
                    operation.f41147b = SystemClock.uptimeMillis();
                    operation.f41149d = str;
                    operation.f41150e = str2;
                    if (objArr != null) {
                        ArrayList<Object> arrayList2 = operation.f41151f;
                        if (arrayList2 == null) {
                            operation.f41151f = new ArrayList<>();
                        } else {
                            arrayList2.clear();
                        }
                        for (Object obj : objArr) {
                            if (obj == null || !(obj instanceof byte[])) {
                                operation.f41151f.add(obj);
                            } else {
                                operation.f41151f.add(SQLiteConnection.f41133n);
                            }
                        }
                    }
                    iJ = j(i10);
                    operation.f41154i = iJ;
                    this.f41156b = i10;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return iJ;
        }

        public String b() {
            synchronized (this.f41155a) {
                try {
                    Operation operation = this.f41155a[this.f41156b];
                    if (operation == null || operation.f41152g) {
                        return null;
                    }
                    StringBuilder sb2 = new StringBuilder();
                    operation.a(sb2, false);
                    return sb2.toString();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void c(int i10) {
            synchronized (this.f41155a) {
                try {
                    if (e(i10)) {
                        i(i10, null);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public boolean d(int i10) {
            boolean zE;
            synchronized (this.f41155a) {
                zE = e(i10);
            }
            return zE;
        }

        public void f(int i10, Exception exc) {
            synchronized (this.f41155a) {
                try {
                    Operation operationG = g(i10);
                    if (operationG != null) {
                        operationG.f41153h = exc;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void h(int i10, String str) {
            synchronized (this.f41155a) {
                i(i10, str);
            }
        }
    }

    private static final class PreparedStatement {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public PreparedStatement f41158a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f41159b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f41160c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f41161d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f41162e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f41163f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f41164g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f41165h;

        private PreparedStatement() {
        }
    }

    private final class PreparedStatementCache extends LruCache<String, PreparedStatement> {
        public PreparedStatementCache(int i10) {
            super(i10);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.util.LruCache
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void entryRemoved(boolean z10, String str, PreparedStatement preparedStatement, PreparedStatement preparedStatement2) {
            preparedStatement.f41164g = false;
            if (preparedStatement.f41165h) {
                return;
            }
            SQLiteConnection.this.t(preparedStatement);
        }
    }

    private SQLiteConnection(SQLiteConnectionPool sQLiteConnectionPool, SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration, int i10, boolean z10) {
        CloseGuard closeGuardB = CloseGuard.b();
        this.f41134a = closeGuardB;
        this.f41142i = new OperationLog();
        this.f41135b = sQLiteConnectionPool;
        SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration2 = new SQLiteDatabaseConfiguration(sQLiteDatabaseConfiguration);
        this.f41136c = sQLiteDatabaseConfiguration2;
        this.f41137d = i10;
        this.f41138e = z10;
        this.f41139f = (sQLiteDatabaseConfiguration.f41224c & 1) != 0;
        this.f41140g = new PreparedStatementCache(sQLiteDatabaseConfiguration2.f41225d);
        closeGuardB.c("close");
    }

    private void A() {
        SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration = this.f41136c;
        this.f41143j = nativeOpen(sQLiteDatabaseConfiguration.f41222a, sQLiteDatabaseConfiguration.f41224c, sQLiteDatabaseConfiguration.f41223b, SQLiteDebug.f41232b, SQLiteDebug.f41233c);
        SQLiteDatabaseHook sQLiteDatabaseHook = this.f41136c.f41229h;
        if (sQLiteDatabaseHook != null) {
            sQLiteDatabaseHook.b(this);
        }
        byte[] bArr = this.f41136c.f41228g;
        if (bArr != null && bArr.length > 0) {
            Log.i("SQLiteConnection", String.format("Database keying operation returned:%s", Integer.valueOf(nativeKey(this.f41143j, bArr))));
        }
        SQLiteDatabaseHook sQLiteDatabaseHook2 = this.f41136c.f41229h;
        if (sQLiteDatabaseHook2 != null) {
            sQLiteDatabaseHook2.a(this);
        }
        byte[] bArr2 = this.f41136c.f41228g;
        if (bArr2 != null && bArr2.length > 0) {
            r("SELECT COUNT(*) FROM sqlite_schema;", null, null);
        }
        L();
        G();
        I();
        F();
        N();
        if (!nativeHasCodec()) {
            J();
        }
        int size = this.f41136c.f41230i.size();
        for (int i10 = 0; i10 < size; i10++) {
            nativeRegisterCustomFunction(this.f41143j, this.f41136c.f41230i.get(i10));
        }
    }

    private void D(PreparedStatement preparedStatement) {
        preparedStatement.f41159b = null;
        preparedStatement.f41158a = this.f41141h;
        this.f41141h = preparedStatement;
    }

    private void E(PreparedStatement preparedStatement) {
        preparedStatement.f41165h = false;
        if (!preparedStatement.f41164g) {
            t(preparedStatement);
            return;
        }
        try {
            nativeResetStatementAndClearBindings(this.f41143j, preparedStatement.f41160c);
        } catch (SQLiteException unused) {
            this.f41140g.remove(preparedStatement.f41159b);
        }
    }

    private void F() {
        if (this.f41136c.a() || this.f41139f) {
            return;
        }
        long jE = SQLiteGlobal.e();
        if (r("PRAGMA wal_autocheckpoint", null, null) != jE) {
            r("PRAGMA wal_autocheckpoint=" + jE, null, null);
        }
    }

    private void G() {
        if (this.f41139f) {
            return;
        }
        long j10 = this.f41136c.f41227f ? 1L : 0L;
        if (r("PRAGMA foreign_keys", null, null) != j10) {
            n("PRAGMA foreign_keys=" + j10, null, null);
        }
    }

    private void H(String str) {
        String strS = s("PRAGMA journal_mode", null, null);
        if (strS.equalsIgnoreCase(str)) {
            return;
        }
        try {
            if (s("PRAGMA journal_mode=" + str, null, null).equalsIgnoreCase(str)) {
                return;
            }
        } catch (SQLiteDatabaseLockedException unused) {
        }
        Log.w("SQLiteConnection", "Could not change the database journal mode of '" + this.f41136c.f41223b + "' from '" + strS + "' to '" + str + "' because the database is locked.  This usually means that there are other open connections to the database which prevents the database from enabling or disabling write-ahead logging mode.  Proceeding without changing the journal mode.");
    }

    private void I() {
        if (this.f41136c.a() || this.f41139f) {
            return;
        }
        long jD = SQLiteGlobal.d();
        if (r("PRAGMA journal_size_limit", null, null) != jD) {
            r("PRAGMA journal_size_limit=" + jD, null, null);
        }
    }

    private void J() {
        SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration = this.f41136c;
        if ((sQLiteDatabaseConfiguration.f41224c & 16) != 0) {
            return;
        }
        String string = sQLiteDatabaseConfiguration.f41226e.toString();
        nativeRegisterLocalizedCollators(this.f41143j, string);
        if (this.f41139f) {
            return;
        }
        try {
            n("CREATE TABLE IF NOT EXISTS android_metadata (locale TEXT)", null, null);
            String strS = s("SELECT locale FROM android_metadata UNION SELECT NULL ORDER BY locale DESC LIMIT 1", null, null);
            if (strS == null || !strS.equals(string)) {
                n("BEGIN", null, null);
                try {
                    n("DELETE FROM android_metadata", null, null);
                    n("INSERT INTO android_metadata (locale) VALUES(?)", new Object[]{string}, null);
                    n("REINDEX LOCALIZED", null, null);
                    n("COMMIT", null, null);
                } catch (Throwable th) {
                    n("ROLLBACK", null, null);
                    throw th;
                }
            }
        } catch (RuntimeException e10) {
            throw new SQLiteException("Failed to change locale for db '" + this.f41136c.f41223b + "' to '" + string + "'.", e10);
        }
    }

    private void L() {
        if (this.f41136c.a() || this.f41139f || SQLiteDatabase.T0()) {
            return;
        }
        long jB = SQLiteGlobal.b();
        if (r("PRAGMA page_size", null, null) != jB) {
            n("PRAGMA page_size=" + jB, null, null);
        }
    }

    private void M(String str) {
        if (h(s("PRAGMA synchronous", null, null)).equalsIgnoreCase(h(str))) {
            return;
        }
        n("PRAGMA synchronous=" + str, null, null);
    }

    private void N() {
        if (this.f41136c.a() || this.f41139f) {
            return;
        }
        if ((this.f41136c.f41224c & 536870912) != 0) {
            H("WAL");
            M(SQLiteGlobal.g());
        } else {
            H(SQLiteGlobal.a());
            M(SQLiteGlobal.c());
        }
    }

    private void O(PreparedStatement preparedStatement) {
        if (this.f41144k && !preparedStatement.f41163f) {
            throw new SQLiteException("Cannot execute this statement because it might modify the database but the connection is read-only.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String P(String str) {
        return str.replaceAll("[\\s]*\\n+[\\s]*", " ");
    }

    private PreparedStatement d(String str) {
        boolean z10;
        PreparedStatement preparedStatementY = this.f41140g.get(str);
        if (preparedStatementY == null) {
            z10 = false;
        } else {
            if (!preparedStatementY.f41165h) {
                return preparedStatementY;
            }
            z10 = true;
        }
        long jNativePrepareStatement = nativePrepareStatement(this.f41143j, str);
        try {
            int iNativeGetParameterCount = nativeGetParameterCount(this.f41143j, jNativePrepareStatement);
            int iB = DatabaseUtils.b(str);
            preparedStatementY = y(str, jNativePrepareStatement, iNativeGetParameterCount, iB, nativeIsReadOnly(this.f41143j, jNativePrepareStatement));
            if (!z10 && v(iB)) {
                this.f41140g.put(str, preparedStatementY);
                preparedStatementY.f41164g = true;
            }
            preparedStatementY.f41165h = true;
            return preparedStatementY;
        } catch (RuntimeException e10) {
            if (preparedStatementY == null || !preparedStatementY.f41164g) {
                nativeFinalizeStatement(this.f41143j, jNativePrepareStatement);
            }
            throw e10;
        }
    }

    private void f(CancellationSignal cancellationSignal) {
        if (cancellationSignal != null) {
            cancellationSignal.throwIfCanceled();
            int i10 = this.f41145l + 1;
            this.f41145l = i10;
            if (i10 == 1) {
                nativeResetCancel(this.f41143j, true);
                cancellationSignal.setOnCancelListener(this);
            }
        }
    }

    private void g(PreparedStatement preparedStatement, Object[] objArr) {
        int length = objArr != null ? objArr.length : 0;
        if (length != preparedStatement.f41161d) {
            throw new SQLiteBindOrColumnIndexOutOfRangeException("Expected " + preparedStatement.f41161d + " bind arguments but " + length + " were provided.");
        }
        if (length == 0) {
            return;
        }
        long j10 = preparedStatement.f41160c;
        for (int i10 = 0; i10 < length; i10++) {
            Object obj = objArr[i10];
            int iC = DatabaseUtils.c(obj);
            if (iC == 0) {
                nativeBindNull(this.f41143j, j10, i10 + 1);
            } else if (iC == 1) {
                nativeBindLong(this.f41143j, j10, i10 + 1, ((Number) obj).longValue());
            } else if (iC == 2) {
                nativeBindDouble(this.f41143j, j10, i10 + 1, ((Number) obj).doubleValue());
            } else if (iC == 4) {
                nativeBindBlob(this.f41143j, j10, i10 + 1, (byte[]) obj);
            } else if (obj instanceof Boolean) {
                nativeBindLong(this.f41143j, j10, i10 + 1, ((Boolean) obj).booleanValue() ? 1L : 0L);
            } else {
                nativeBindString(this.f41143j, j10, i10 + 1, obj.toString());
            }
        }
    }

    private static String h(String str) {
        if (str.equals("0")) {
            return "OFF";
        }
        if (str.equals("1")) {
            return "NORMAL";
        }
        return str.equals("2") ? "FULL" : str;
    }

    private void l(CancellationSignal cancellationSignal) {
        if (cancellationSignal != null) {
            int i10 = this.f41145l - 1;
            this.f41145l = i10;
            if (i10 == 0) {
                cancellationSignal.setOnCancelListener(null);
                nativeResetCancel(this.f41143j, false);
            }
        }
    }

    private void m(boolean z10) {
        CloseGuard closeGuard = this.f41134a;
        if (closeGuard != null) {
            if (z10) {
                closeGuard.d();
            }
            this.f41134a.a();
        }
        if (this.f41143j != 0) {
            int iA = this.f41142i.a("close", null, null);
            try {
                this.f41140g.evictAll();
                nativeClose(this.f41143j);
                this.f41143j = 0L;
            } finally {
                this.f41142i.c(iA);
            }
        }
    }

    private static native void nativeBindBlob(long j10, long j11, int i10, byte[] bArr);

    private static native void nativeBindDouble(long j10, long j11, int i10, double d10);

    private static native void nativeBindLong(long j10, long j11, int i10, long j12);

    private static native void nativeBindNull(long j10, long j11, int i10);

    private static native void nativeBindString(long j10, long j11, int i10, String str);

    private static native void nativeCancel(long j10);

    private static native void nativeClose(long j10);

    private static native void nativeExecute(long j10, long j11);

    private static native int nativeExecuteForBlobFileDescriptor(long j10, long j11);

    private static native int nativeExecuteForChangedRowCount(long j10, long j11);

    private static native long nativeExecuteForCursorWindow(long j10, long j11, CursorWindow cursorWindow, int i10, int i11, boolean z10);

    private static native long nativeExecuteForLastInsertedRowId(long j10, long j11);

    private static native long nativeExecuteForLong(long j10, long j11);

    private static native String nativeExecuteForString(long j10, long j11);

    private static native void nativeExecuteRaw(long j10, long j11);

    private static native void nativeFinalizeStatement(long j10, long j11);

    private static native int nativeGetColumnCount(long j10, long j11);

    private static native String nativeGetColumnName(long j10, long j11, int i10);

    private static native int nativeGetDbLookaside(long j10);

    private static native int nativeGetParameterCount(long j10, long j11);

    private static native boolean nativeHasCodec();

    private static native boolean nativeIsReadOnly(long j10, long j11);

    private static native int nativeKey(long j10, byte[] bArr);

    private static native long nativeOpen(String str, int i10, String str2, boolean z10, boolean z11);

    private static native long nativePrepareStatement(long j10, String str);

    private static native int nativeReKey(long j10, byte[] bArr);

    private static native void nativeRegisterCustomFunction(long j10, SQLiteCustomFunction sQLiteCustomFunction);

    private static native void nativeRegisterLocalizedCollators(long j10, String str);

    private static native void nativeResetCancel(long j10, boolean z10);

    private static native void nativeResetStatementAndClearBindings(long j10, long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public void t(PreparedStatement preparedStatement) {
        nativeFinalizeStatement(this.f41143j, preparedStatement.f41160c);
        D(preparedStatement);
    }

    public static boolean u() {
        return nativeHasCodec();
    }

    private static boolean v(int i10) {
        return i10 == 2 || i10 == 1;
    }

    private PreparedStatement y(String str, long j10, int i10, int i11, boolean z10) {
        PreparedStatement preparedStatement = this.f41141h;
        if (preparedStatement != null) {
            this.f41141h = preparedStatement.f41158a;
            preparedStatement.f41158a = null;
            preparedStatement.f41164g = false;
        } else {
            preparedStatement = new PreparedStatement();
        }
        preparedStatement.f41159b = str;
        preparedStatement.f41160c = j10;
        preparedStatement.f41161d = i10;
        preparedStatement.f41162e = i11;
        preparedStatement.f41163f = z10;
        return preparedStatement;
    }

    static SQLiteConnection z(SQLiteConnectionPool sQLiteConnectionPool, SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration, int i10, boolean z10) {
        SQLiteConnection sQLiteConnection = new SQLiteConnection(sQLiteConnectionPool, sQLiteDatabaseConfiguration, i10, z10);
        try {
            sQLiteConnection.A();
            return sQLiteConnection;
        } catch (SQLiteException e10) {
            sQLiteConnection.m(false);
            throw e10;
        }
    }

    public void B(String str, SQLiteStatementInfo sQLiteStatementInfo) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        int iA = this.f41142i.a("prepare", str, null);
        try {
            try {
                PreparedStatement preparedStatementD = d(str);
                if (sQLiteStatementInfo != null) {
                    try {
                        sQLiteStatementInfo.f41283a = preparedStatementD.f41161d;
                        sQLiteStatementInfo.f41285c = preparedStatementD.f41163f;
                        int iNativeGetColumnCount = nativeGetColumnCount(this.f41143j, preparedStatementD.f41160c);
                        if (iNativeGetColumnCount == 0) {
                            sQLiteStatementInfo.f41284b = f41132m;
                        } else {
                            sQLiteStatementInfo.f41284b = new String[iNativeGetColumnCount];
                            for (int i10 = 0; i10 < iNativeGetColumnCount; i10++) {
                                sQLiteStatementInfo.f41284b[i10] = nativeGetColumnName(this.f41143j, preparedStatementD.f41160c, i10);
                            }
                        }
                    } catch (Throwable th) {
                        E(preparedStatementD);
                        throw th;
                    }
                }
                E(preparedStatementD);
                this.f41142i.c(iA);
            } catch (RuntimeException e10) {
                this.f41142i.f(iA, e10);
                throw e10;
            }
        } catch (Throwable th2) {
            this.f41142i.c(iA);
            throw th2;
        }
    }

    void C(SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration) {
        this.f41144k = false;
        int size = sQLiteDatabaseConfiguration.f41230i.size();
        for (int i10 = 0; i10 < size; i10++) {
            SQLiteCustomFunction sQLiteCustomFunction = sQLiteDatabaseConfiguration.f41230i.get(i10);
            if (!this.f41136c.f41230i.contains(sQLiteCustomFunction)) {
                nativeRegisterCustomFunction(this.f41143j, sQLiteCustomFunction);
            }
        }
        boolean z10 = sQLiteDatabaseConfiguration.f41227f;
        SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration2 = this.f41136c;
        boolean z11 = z10 != sQLiteDatabaseConfiguration2.f41227f;
        boolean z12 = ((sQLiteDatabaseConfiguration.f41224c ^ sQLiteDatabaseConfiguration2.f41224c) & 536870912) != 0;
        boolean zEquals = sQLiteDatabaseConfiguration.f41226e.equals(sQLiteDatabaseConfiguration2.f41226e);
        this.f41136c.c(sQLiteDatabaseConfiguration);
        if (z11) {
            G();
        }
        if (z12) {
            N();
        }
        if (zEquals) {
            return;
        }
        J();
    }

    void K(boolean z10) {
        this.f41144k = z10;
    }

    protected void finalize() throws Throwable {
        try {
            SQLiteConnectionPool sQLiteConnectionPool = this.f41135b;
            if (sQLiteConnectionPool != null && this.f41143j != 0) {
                sQLiteConnectionPool.B0();
            }
            m(true);
        } finally {
            super.finalize();
        }
    }

    void i(byte[] bArr) {
        int iNativeReKey = nativeReKey(this.f41143j, bArr);
        Log.i("SQLiteConnection", String.format("Database rekey operation returned:%s", Integer.valueOf(iNativeReKey)));
        if (iNativeReKey != 0) {
            throw new SQLiteException(String.format("Failed to rekey database, result code:%s", Integer.valueOf(iNativeReKey)));
        }
    }

    void j() {
        m(false);
    }

    String k() {
        return this.f41142i.b();
    }

    public void n(String str, Object[] objArr, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        int iA = this.f41142i.a("execute", str, objArr);
        try {
            try {
                PreparedStatement preparedStatementD = d(str);
                try {
                    O(preparedStatementD);
                    g(preparedStatementD, objArr);
                    e(preparedStatementD);
                    f(cancellationSignal);
                    try {
                        nativeExecute(this.f41143j, preparedStatementD.f41160c);
                        l(cancellationSignal);
                        E(preparedStatementD);
                        this.f41142i.c(iA);
                    } catch (Throwable th) {
                        l(cancellationSignal);
                        throw th;
                    }
                } catch (Throwable th2) {
                    E(preparedStatementD);
                    throw th2;
                }
            } catch (RuntimeException e10) {
                this.f41142i.f(iA, e10);
                throw e10;
            }
        } catch (Throwable th3) {
            this.f41142i.c(iA);
            throw th3;
        }
    }

    public int o(String str, Object[] objArr, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        int iA = this.f41142i.a("executeForChangedRowCount", str, objArr);
        try {
            try {
                PreparedStatement preparedStatementD = d(str);
                try {
                    O(preparedStatementD);
                    g(preparedStatementD, objArr);
                    e(preparedStatementD);
                    f(cancellationSignal);
                    try {
                        int iNativeExecuteForChangedRowCount = nativeExecuteForChangedRowCount(this.f41143j, preparedStatementD.f41160c);
                        l(cancellationSignal);
                        E(preparedStatementD);
                        if (this.f41142i.d(iA)) {
                            this.f41142i.h(iA, "changedRows=" + iNativeExecuteForChangedRowCount);
                        }
                        return iNativeExecuteForChangedRowCount;
                    } catch (Throwable th) {
                        l(cancellationSignal);
                        throw th;
                    }
                } catch (Throwable th2) {
                    E(preparedStatementD);
                    throw th2;
                }
            } catch (Throwable th3) {
                if (this.f41142i.d(iA)) {
                    this.f41142i.h(iA, "changedRows=0");
                }
                throw th3;
            }
        } catch (RuntimeException e10) {
            this.f41142i.f(iA, e10);
            throw e10;
        }
    }

    @Override // android.os.CancellationSignal.OnCancelListener
    public void onCancel() {
        nativeCancel(this.f41143j);
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0150 A[Catch: all -> 0x00a1, TryCatch #0 {all -> 0x00a1, blocks: (B:6:0x001d, B:18:0x0064, B:20:0x006c, B:60:0x0148, B:62:0x0150, B:63:0x017c), top: B:70:0x001d }] */
    /* JADX WARN: Instruction removed from duplicated block: B:62:0x0150, please report this as an issue */
    public int p(String str, Object[] objArr, CursorWindow cursorWindow, int i10, int i11, boolean z10, CancellationSignal cancellationSignal) {
        String str2;
        String str3;
        int i12;
        String str4;
        String str5;
        String str6;
        int i13;
        int numRows;
        int i14;
        PreparedStatement preparedStatement;
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        if (cursorWindow == null) {
            throw new IllegalArgumentException("window must not be null.");
        }
        cursorWindow.acquireReference();
        try {
            int iA = this.f41142i.a("executeForCursorWindow", str, objArr);
            int i15 = -1;
            try {
                PreparedStatement preparedStatementD = d(str);
                try {
                    O(preparedStatementD);
                    g(preparedStatementD, objArr);
                    e(preparedStatementD);
                    f(cancellationSignal);
                    try {
                        str3 = ", countedRows=";
                        preparedStatement = preparedStatementD;
                        str6 = ", filledRows=";
                        i12 = iA;
                        str4 = ", actualPos=";
                        str5 = "window='";
                        str2 = "', startPos=";
                        try {
                            long jNativeExecuteForCursorWindow = nativeExecuteForCursorWindow(this.f41143j, preparedStatementD.f41160c, cursorWindow, i10, i11, z10);
                            i14 = (int) (jNativeExecuteForCursorWindow >> 32);
                            i13 = (int) jNativeExecuteForCursorWindow;
                            try {
                                numRows = cursorWindow.getNumRows();
                                try {
                                    cursorWindow.setStartPosition(i14);
                                    try {
                                        l(cancellationSignal);
                                        try {
                                            E(preparedStatement);
                                            if (this.f41142i.d(i12)) {
                                                this.f41142i.h(i12, str5 + cursorWindow + str2 + i10 + str4 + i14 + str6 + numRows + str3 + i13);
                                            }
                                            cursorWindow.releaseReference();
                                            return i13;
                                        } catch (RuntimeException e10) {
                                            e = e10;
                                            i10 = i10;
                                            str2 = str2;
                                            str3 = str3;
                                            str6 = str6;
                                            str4 = str4;
                                            i15 = i14;
                                            this.f41142i.f(i12, e);
                                            throw e;
                                        } catch (Throwable th) {
                                            th = th;
                                            i10 = i10;
                                            str2 = str2;
                                            str3 = str3;
                                            str6 = str6;
                                            str4 = str4;
                                            if (this.f41142i.d(i12)) {
                                                this.f41142i.h(i12, str5 + cursorWindow + str2 + i10 + str4 + i14 + str6 + numRows + str3 + i13);
                                            }
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        i10 = i10;
                                        str2 = str2;
                                        str3 = str3;
                                        str6 = str6;
                                        str4 = str4;
                                        i15 = i14;
                                        try {
                                            try {
                                                E(preparedStatement);
                                                throw th;
                                            } catch (RuntimeException e11) {
                                                e = e11;
                                                this.f41142i.f(i12, e);
                                                throw e;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            i14 = i15;
                                            if (this.f41142i.d(i12)) {
                                                this.f41142i.h(i12, str5 + cursorWindow + str2 + i10 + str4 + i14 + str6 + numRows + str3 + i13);
                                            }
                                            throw th;
                                        }
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    i15 = i14;
                                    try {
                                        l(cancellationSignal);
                                        throw th;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        E(preparedStatement);
                                        throw th;
                                    }
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                numRows = -1;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            i10 = i10;
                            str2 = str2;
                            str3 = str3;
                            str6 = str6;
                            str4 = str4;
                            i13 = -1;
                            numRows = -1;
                            l(cancellationSignal);
                            throw th;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        str2 = "', startPos=";
                        str3 = ", countedRows=";
                        preparedStatement = preparedStatementD;
                        i10 = i10;
                        i12 = iA;
                        str4 = ", actualPos=";
                        str5 = "window='";
                        str6 = ", filledRows=";
                    }
                } catch (Throwable th9) {
                    th = th9;
                    str2 = "', startPos=";
                    str3 = ", countedRows=";
                    preparedStatement = preparedStatementD;
                    i10 = i10;
                    i12 = iA;
                    str4 = ", actualPos=";
                    str5 = "window='";
                    str6 = ", filledRows=";
                    i13 = -1;
                    numRows = -1;
                }
            } catch (RuntimeException e12) {
                e = e12;
                str2 = "', startPos=";
                i10 = i10;
                str3 = ", countedRows=";
                i12 = iA;
                str4 = ", actualPos=";
                str5 = "window='";
                str6 = ", filledRows=";
                i13 = -1;
                numRows = -1;
            } catch (Throwable th10) {
                th = th10;
                str2 = "', startPos=";
                i10 = i10;
                str3 = ", countedRows=";
                i12 = iA;
                str4 = ", actualPos=";
                str5 = "window='";
                str6 = ", filledRows=";
                i13 = -1;
                numRows = -1;
                i14 = -1;
            }
        } catch (Throwable th11) {
            cursorWindow.releaseReference();
            throw th11;
        }
    }

    public long q(String str, Object[] objArr, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        int iA = this.f41142i.a("executeForLastInsertedRowId", str, objArr);
        try {
            try {
                PreparedStatement preparedStatementD = d(str);
                try {
                    O(preparedStatementD);
                    g(preparedStatementD, objArr);
                    e(preparedStatementD);
                    f(cancellationSignal);
                    try {
                        long jNativeExecuteForLastInsertedRowId = nativeExecuteForLastInsertedRowId(this.f41143j, preparedStatementD.f41160c);
                        l(cancellationSignal);
                        E(preparedStatementD);
                        this.f41142i.c(iA);
                        return jNativeExecuteForLastInsertedRowId;
                    } catch (Throwable th) {
                        l(cancellationSignal);
                        throw th;
                    }
                } catch (Throwable th2) {
                    E(preparedStatementD);
                    throw th2;
                }
            } catch (RuntimeException e10) {
                this.f41142i.f(iA, e10);
                throw e10;
            }
        } catch (Throwable th3) {
            this.f41142i.c(iA);
            throw th3;
        }
    }

    public long r(String str, Object[] objArr, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        int iA = this.f41142i.a("executeForLong", str, objArr);
        try {
            try {
                PreparedStatement preparedStatementD = d(str);
                try {
                    O(preparedStatementD);
                    g(preparedStatementD, objArr);
                    e(preparedStatementD);
                    f(cancellationSignal);
                    try {
                        long jNativeExecuteForLong = nativeExecuteForLong(this.f41143j, preparedStatementD.f41160c);
                        l(cancellationSignal);
                        E(preparedStatementD);
                        this.f41142i.c(iA);
                        return jNativeExecuteForLong;
                    } catch (Throwable th) {
                        l(cancellationSignal);
                        throw th;
                    }
                } catch (Throwable th2) {
                    E(preparedStatementD);
                    throw th2;
                }
            } catch (RuntimeException e10) {
                this.f41142i.f(iA, e10);
                throw e10;
            }
        } catch (Throwable th3) {
            this.f41142i.c(iA);
            throw th3;
        }
    }

    public String s(String str, Object[] objArr, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        int iA = this.f41142i.a("executeForString", str, objArr);
        try {
            try {
                PreparedStatement preparedStatementD = d(str);
                try {
                    O(preparedStatementD);
                    g(preparedStatementD, objArr);
                    e(preparedStatementD);
                    f(cancellationSignal);
                    try {
                        String strNativeExecuteForString = nativeExecuteForString(this.f41143j, preparedStatementD.f41160c);
                        l(cancellationSignal);
                        E(preparedStatementD);
                        this.f41142i.c(iA);
                        return strNativeExecuteForString;
                    } catch (Throwable th) {
                        l(cancellationSignal);
                        throw th;
                    }
                } catch (Throwable th2) {
                    E(preparedStatementD);
                    throw th2;
                }
            } catch (RuntimeException e10) {
                this.f41142i.f(iA, e10);
                throw e10;
            }
        } catch (Throwable th3) {
            this.f41142i.c(iA);
            throw th3;
        }
    }

    public String toString() {
        return "SQLiteConnection: " + this.f41136c.f41222a + " (" + this.f41137d + ")";
    }

    boolean w(String str) {
        return this.f41140g.get(str) != null;
    }

    public boolean x() {
        return this.f41138e;
    }

    private void e(PreparedStatement preparedStatement) {
    }
}
