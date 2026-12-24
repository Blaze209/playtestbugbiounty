package net.zetetic.database.sqlcipher;

import android.os.CancellationSignal;
import android.os.OperationCanceledException;
import android.os.SystemClock;
import android.util.Log;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes3.dex */
public final class SQLiteConnectionPool implements Closeable {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private ConnectionWaiter f41167A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private ConnectionWaiter f41168B;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private SQLiteConnection f41170D;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final SQLiteDatabaseConfiguration f41175w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f41176x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f41177y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f41178z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final CloseGuard f41172q = CloseGuard.b();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Object f41173u = new Object();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final AtomicBoolean f41174v = new AtomicBoolean();

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final ArrayList<SQLiteConnection> f41169C = new ArrayList<>();

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final WeakHashMap<SQLiteConnection, AcquiredConnectionStatus> f41171E = new WeakHashMap<>();

    enum AcquiredConnectionStatus {
        NORMAL,
        RECONFIGURE,
        DISCARD
    }

    private static final class ConnectionWaiter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ConnectionWaiter f41186a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Thread f41187b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f41188c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f41189d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f41190e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f41191f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f41192g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public SQLiteConnection f41193h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public RuntimeException f41194i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f41195j;

        private ConnectionWaiter() {
        }
    }

    private SQLiteConnectionPool(SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration) {
        this.f41175w = new SQLiteDatabaseConfiguration(sQLiteDatabaseConfiguration);
        u1();
    }

    private void A() {
        D();
        SQLiteConnection sQLiteConnection = this.f41170D;
        if (sQLiteConnection != null) {
            I(sQLiteConnection);
            this.f41170D = null;
        }
    }

    private void D() {
        int size = this.f41169C.size();
        for (int i10 = 0; i10 < size; i10++) {
            I(this.f41169C.get(i10));
        }
        this.f41169C.clear();
    }

    private void I(SQLiteConnection sQLiteConnection) {
        try {
            sQLiteConnection.j();
        } catch (RuntimeException e10) {
            Log.e("SQLiteConnectionPool", "Failed to close connection, its fate is now in the hands of the merciful GC: " + sQLiteConnection, e10);
        }
    }

    private SQLiteConnection J1(String str, int i10) {
        int size = this.f41169C.size();
        if (size > 1 && str != null) {
            for (int i11 = 0; i11 < size; i11++) {
                SQLiteConnection sQLiteConnection = this.f41169C.get(i11);
                if (sQLiteConnection.w(str)) {
                    this.f41169C.remove(i11);
                    e0(sQLiteConnection, i10);
                    return sQLiteConnection;
                }
            }
        }
        if (size > 0) {
            SQLiteConnection sQLiteConnectionRemove = this.f41169C.remove(size - 1);
            e0(sQLiteConnectionRemove, i10);
            return sQLiteConnectionRemove;
        }
        int size2 = this.f41171E.size();
        if (this.f41170D != null) {
            size2++;
        }
        if (size2 >= this.f41176x) {
            return null;
        }
        SQLiteConnection sQLiteConnectionV0 = V0(this.f41175w, false);
        e0(sQLiteConnectionV0, i10);
        return sQLiteConnectionV0;
    }

    private SQLiteConnection K1(int i10) {
        SQLiteConnection sQLiteConnection = this.f41170D;
        if (sQLiteConnection != null) {
            this.f41170D = null;
            e0(sQLiteConnection, i10);
            return sQLiteConnection;
        }
        Iterator<SQLiteConnection> it = this.f41171E.keySet().iterator();
        while (it.hasNext()) {
            if (it.next().x()) {
                return null;
            }
        }
        SQLiteConnection sQLiteConnectionV0 = V0(this.f41175w, true);
        e0(sQLiteConnectionV0, i10);
        return sQLiteConnectionV0;
    }

    public static SQLiteConnectionPool L0(SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration) {
        if (sQLiteDatabaseConfiguration == null) {
            throw new IllegalArgumentException("configuration must not be null.");
        }
        SQLiteConnectionPool sQLiteConnectionPool = new SQLiteConnectionPool(sQLiteDatabaseConfiguration);
        sQLiteConnectionPool.T0();
        return sQLiteConnectionPool;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x00c5  */
    private SQLiteConnection L1(String str, int i10, CancellationSignal cancellationSignal) {
        SQLiteConnection sQLiteConnection;
        RuntimeException runtimeException;
        long j10;
        boolean z10 = (i10 & 2) != 0;
        synchronized (this.f41173u) {
            try {
                w1();
                if (cancellationSignal != null) {
                    cancellationSignal.throwIfCanceled();
                }
                SQLiteConnection sQLiteConnectionJ1 = !z10 ? J1(str, i10) : null;
                if (sQLiteConnectionJ1 == null) {
                    sQLiteConnectionJ1 = K1(i10);
                }
                if (sQLiteConnectionJ1 != null) {
                    return sQLiteConnectionJ1;
                }
                int iI0 = i0(i10);
                final ConnectionWaiter connectionWaiterV0 = v0(Thread.currentThread(), SystemClock.uptimeMillis(), iI0, z10, str, i10);
                ConnectionWaiter connectionWaiter = null;
                for (ConnectionWaiter connectionWaiter2 = this.f41168B; connectionWaiter2 != null; connectionWaiter2 = connectionWaiter2.f41186a) {
                    if (iI0 > connectionWaiter2.f41189d) {
                        connectionWaiterV0.f41186a = connectionWaiter2;
                        break;
                    }
                    connectionWaiter = connectionWaiter2;
                }
                if (connectionWaiter != null) {
                    connectionWaiter.f41186a = connectionWaiterV0;
                } else {
                    this.f41168B = connectionWaiterV0;
                }
                final int i11 = connectionWaiterV0.f41195j;
                if (cancellationSignal != null) {
                    cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: net.zetetic.database.sqlcipher.SQLiteConnectionPool.1
                        @Override // android.os.CancellationSignal.OnCancelListener
                        public void onCancel() {
                            synchronized (SQLiteConnectionPool.this.f41173u) {
                                try {
                                    ConnectionWaiter connectionWaiter3 = connectionWaiterV0;
                                    if (connectionWaiter3.f41195j == i11) {
                                        SQLiteConnectionPool.this.t(connectionWaiter3);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                    });
                }
                try {
                    long j11 = connectionWaiterV0.f41188c + 30000;
                    long j12 = 30000;
                    while (true) {
                        if (this.f41174v.compareAndSet(true, false)) {
                            synchronized (this.f41173u) {
                                M1();
                            }
                        }
                        LockSupport.parkNanos(this, j12 * 1000000);
                        Thread.interrupted();
                        synchronized (this.f41173u) {
                            try {
                                w1();
                                sQLiteConnection = connectionWaiterV0.f41193h;
                                runtimeException = connectionWaiterV0.f41194i;
                                if (sQLiteConnection != null || runtimeException != null) {
                                    break;
                                    break;
                                }
                                long jUptimeMillis = SystemClock.uptimeMillis();
                                if (jUptimeMillis < j11) {
                                    j10 = jUptimeMillis - j11;
                                } else {
                                    j0(jUptimeMillis - connectionWaiterV0.f41188c, i10);
                                    j11 = jUptimeMillis + 30000;
                                    j10 = 30000;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (cancellationSignal != null) {
                            cancellationSignal.setOnCancelListener(null);
                        }
                        return sQLiteConnection;
                        j12 = j10;
                    }
                    n1(connectionWaiterV0);
                    if (sQLiteConnection == null) {
                        throw runtimeException;
                    }
                    if (cancellationSignal != null) {
                        cancellationSignal.setOnCancelListener(null);
                    }
                    return sQLiteConnection;
                } catch (Throwable th2) {
                    if (cancellationSignal != null) {
                        cancellationSignal.setOnCancelListener(null);
                    }
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    private void M1() {
        SQLiteConnection sQLiteConnectionK1;
        ConnectionWaiter connectionWaiter = this.f41168B;
        ConnectionWaiter connectionWaiter2 = null;
        boolean z10 = false;
        boolean z11 = false;
        while (connectionWaiter != null) {
            boolean z12 = true;
            if (this.f41177y) {
                try {
                    if (connectionWaiter.f41190e || z10) {
                        sQLiteConnectionK1 = null;
                    } else {
                        sQLiteConnectionK1 = J1(connectionWaiter.f41191f, connectionWaiter.f41192g);
                        if (sQLiteConnectionK1 == null) {
                            z10 = true;
                        }
                    }
                    if (sQLiteConnectionK1 == null && !z11 && (sQLiteConnectionK1 = K1(connectionWaiter.f41192g)) == null) {
                        z11 = true;
                    }
                    if (sQLiteConnectionK1 != null) {
                        connectionWaiter.f41193h = sQLiteConnectionK1;
                    } else if (z10 && z11) {
                        return;
                    } else {
                        z12 = false;
                    }
                } catch (RuntimeException e10) {
                    connectionWaiter.f41194i = e10;
                }
            }
            ConnectionWaiter connectionWaiter3 = connectionWaiter.f41186a;
            if (z12) {
                if (connectionWaiter2 != null) {
                    connectionWaiter2.f41186a = connectionWaiter3;
                } else {
                    this.f41168B = connectionWaiter3;
                }
                connectionWaiter.f41186a = null;
                LockSupport.unpark(connectionWaiter.f41187b);
            } else {
                connectionWaiter2 = connectionWaiter;
            }
            connectionWaiter = connectionWaiter3;
        }
    }

    private void S() {
        int size = this.f41169C.size();
        while (true) {
            int i10 = size - 1;
            if (size <= this.f41176x - 1) {
                return;
            }
            I(this.f41169C.remove(i10));
            size = i10;
        }
    }

    private void T() {
        m0(AcquiredConnectionStatus.DISCARD);
    }

    private void T0() {
        this.f41170D = V0(this.f41175w, true);
        this.f41177y = true;
        this.f41172q.c("close");
    }

    private SQLiteConnection V0(SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration, boolean z10) {
        int i10 = this.f41178z;
        this.f41178z = i10 + 1;
        return SQLiteConnection.z(this, sQLiteDatabaseConfiguration, i10, z10);
    }

    private void b0(boolean z10) {
        CloseGuard closeGuard = this.f41172q;
        if (closeGuard != null) {
            if (z10) {
                closeGuard.d();
            }
            this.f41172q.a();
        }
        if (z10) {
            return;
        }
        synchronized (this.f41173u) {
            try {
                w1();
                this.f41177y = false;
                A();
                int size = this.f41171E.size();
                if (size != 0) {
                    Log.i("SQLiteConnectionPool", "The connection pool for " + this.f41175w.f41223b + " has been closed but there are still " + size + " connections in use.  They will be closed as they are released back to the pool.");
                }
                M1();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void b1() {
        SQLiteConnection sQLiteConnection = this.f41170D;
        if (sQLiteConnection != null) {
            try {
                sQLiteConnection.C(this.f41175w);
            } catch (RuntimeException e10) {
                Log.e("SQLiteConnectionPool", "Failed to reconfigure available primary connection, closing it: " + this.f41170D, e10);
                I(this.f41170D);
                this.f41170D = null;
            }
        }
        int size = this.f41169C.size();
        int i10 = 0;
        while (i10 < size) {
            SQLiteConnection sQLiteConnection2 = this.f41169C.get(i10);
            try {
                sQLiteConnection2.C(this.f41175w);
            } catch (RuntimeException e11) {
                Log.e("SQLiteConnectionPool", "Failed to reconfigure available non-primary connection, closing it: " + sQLiteConnection2, e11);
                I(sQLiteConnection2);
                this.f41169C.remove(i10);
                size += -1;
                i10--;
            }
            i10++;
        }
        m0(AcquiredConnectionStatus.RECONFIGURE);
    }

    private boolean d1(SQLiteConnection sQLiteConnection, AcquiredConnectionStatus acquiredConnectionStatus) {
        if (acquiredConnectionStatus == AcquiredConnectionStatus.RECONFIGURE) {
            try {
                sQLiteConnection.C(this.f41175w);
            } catch (RuntimeException e10) {
                Log.e("SQLiteConnectionPool", "Failed to reconfigure released connection, closing it: " + sQLiteConnection, e10);
                acquiredConnectionStatus = AcquiredConnectionStatus.DISCARD;
            }
        }
        if (acquiredConnectionStatus != AcquiredConnectionStatus.DISCARD) {
            return true;
        }
        I(sQLiteConnection);
        return false;
    }

    private void e0(SQLiteConnection sQLiteConnection, int i10) {
        try {
            sQLiteConnection.K((i10 & 1) != 0);
            this.f41171E.put(sQLiteConnection, AcquiredConnectionStatus.NORMAL);
        } catch (RuntimeException e10) {
            Log.e("SQLiteConnectionPool", "Failed to prepare acquired connection for session, closing it: " + sQLiteConnection + ", connectionFlags=" + i10);
            I(sQLiteConnection);
            throw e10;
        }
    }

    private static int i0(int i10) {
        return (i10 & 4) != 0 ? 1 : 0;
    }

    private void j0(long j10, int i10) {
        int i11;
        Thread threadCurrentThread = Thread.currentThread();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("The connection pool for database '");
        sb2.append(this.f41175w.f41223b);
        sb2.append("' has been unable to grant a connection to thread ");
        sb2.append(threadCurrentThread.getId());
        sb2.append(" (");
        sb2.append(threadCurrentThread.getName());
        sb2.append(") ");
        sb2.append("with flags 0x");
        sb2.append(Integer.toHexString(i10));
        sb2.append(" for ");
        sb2.append(j10 * 0.001f);
        sb2.append(" seconds.\n");
        ArrayList<String> arrayList = new ArrayList();
        int i12 = 0;
        if (this.f41171E.isEmpty()) {
            i11 = 0;
        } else {
            Iterator<SQLiteConnection> it = this.f41171E.keySet().iterator();
            i11 = 0;
            while (it.hasNext()) {
                String strK = it.next().k();
                if (strK != null) {
                    arrayList.add(strK);
                    i12++;
                } else {
                    i11++;
                }
            }
        }
        int size = this.f41169C.size();
        if (this.f41170D != null) {
            size++;
        }
        sb2.append("Connections: ");
        sb2.append(i12);
        sb2.append(" active, ");
        sb2.append(i11);
        sb2.append(" idle, ");
        sb2.append(size);
        sb2.append(" available.\n");
        if (!arrayList.isEmpty()) {
            sb2.append("\nRequests in progress:\n");
            for (String str : arrayList) {
                sb2.append("  ");
                sb2.append(str);
                sb2.append("\n");
            }
        }
        Log.w("SQLiteConnectionPool", sb2.toString());
    }

    private void m0(AcquiredConnectionStatus acquiredConnectionStatus) {
        if (this.f41171E.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.f41171E.size());
        for (Map.Entry<SQLiteConnection, AcquiredConnectionStatus> entry : this.f41171E.entrySet()) {
            AcquiredConnectionStatus value = entry.getValue();
            if (acquiredConnectionStatus != value && value != AcquiredConnectionStatus.DISCARD) {
                arrayList.add(entry.getKey());
            }
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f41171E.put((SQLiteConnection) arrayList.get(i10), acquiredConnectionStatus);
        }
    }

    private void n1(ConnectionWaiter connectionWaiter) {
        connectionWaiter.f41186a = this.f41167A;
        connectionWaiter.f41187b = null;
        connectionWaiter.f41191f = null;
        connectionWaiter.f41193h = null;
        connectionWaiter.f41194i = null;
        connectionWaiter.f41195j++;
        this.f41167A = connectionWaiter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t(ConnectionWaiter connectionWaiter) {
        if (connectionWaiter.f41193h == null && connectionWaiter.f41194i == null) {
            ConnectionWaiter connectionWaiter2 = null;
            for (ConnectionWaiter connectionWaiter3 = this.f41168B; connectionWaiter3 != connectionWaiter; connectionWaiter3 = connectionWaiter3.f41186a) {
                connectionWaiter2 = connectionWaiter3;
            }
            if (connectionWaiter2 != null) {
                connectionWaiter2.f41186a = connectionWaiter.f41186a;
            } else {
                this.f41168B = connectionWaiter.f41186a;
            }
            connectionWaiter.f41194i = new OperationCanceledException();
            LockSupport.unpark(connectionWaiter.f41187b);
            M1();
        }
    }

    private void u1() {
        if ((this.f41175w.f41224c & 536870912) != 0) {
            this.f41176x = SQLiteGlobal.f();
        } else {
            this.f41176x = 1;
        }
    }

    private ConnectionWaiter v0(Thread thread, long j10, int i10, boolean z10, String str, int i11) {
        ConnectionWaiter connectionWaiter = this.f41167A;
        if (connectionWaiter != null) {
            this.f41167A = connectionWaiter.f41186a;
            connectionWaiter.f41186a = null;
        } else {
            connectionWaiter = new ConnectionWaiter();
        }
        connectionWaiter.f41187b = thread;
        connectionWaiter.f41188c = j10;
        connectionWaiter.f41189d = i10;
        connectionWaiter.f41190e = z10;
        connectionWaiter.f41191f = str;
        connectionWaiter.f41192g = i11;
        return connectionWaiter;
    }

    private void w1() {
        if (!this.f41177y) {
            throw new IllegalStateException("Cannot perform this operation because the connection pool has been closed.");
        }
    }

    void B0() {
        Log.w("SQLiteConnectionPool", "A SQLiteConnection object for database '" + this.f41175w.f41223b + "' was leaked!  Please fix your application to end transactions in progress properly and to close the database when it is no longer needed.");
        this.f41174v.set(true);
    }

    public void Y0(SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration) {
        if (sQLiteDatabaseConfiguration == null) {
            throw new IllegalArgumentException("configuration must not be null.");
        }
        synchronized (this.f41173u) {
            try {
                w1();
                boolean z10 = ((sQLiteDatabaseConfiguration.f41224c ^ this.f41175w.f41224c) & 536870912) != 0;
                if (z10) {
                    if (!this.f41171E.isEmpty()) {
                        throw new IllegalStateException("Write Ahead Logging (WAL) mode cannot be enabled or disabled while there are transactions in progress.  Finish all transactions and release all active database connections first.");
                    }
                    D();
                }
                if (sQLiteDatabaseConfiguration.f41227f != this.f41175w.f41227f && !this.f41171E.isEmpty()) {
                    throw new IllegalStateException("Foreign Key Constraints cannot be enabled or disabled while there are transactions in progress.  Finish all transactions and release all active database connections first.");
                }
                if (!Arrays.equals(sQLiteDatabaseConfiguration.f41228g, this.f41175w.f41228g)) {
                    this.f41170D.i(sQLiteDatabaseConfiguration.f41228g);
                    this.f41175w.c(sQLiteDatabaseConfiguration);
                    D();
                    b1();
                }
                SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration2 = this.f41175w;
                if (sQLiteDatabaseConfiguration2.f41224c != sQLiteDatabaseConfiguration.f41224c) {
                    if (z10) {
                        A();
                    }
                    SQLiteConnection sQLiteConnectionV0 = V0(sQLiteDatabaseConfiguration, true);
                    A();
                    T();
                    this.f41170D = sQLiteConnectionV0;
                    this.f41175w.c(sQLiteDatabaseConfiguration);
                    u1();
                } else {
                    sQLiteDatabaseConfiguration2.c(sQLiteDatabaseConfiguration);
                    u1();
                    S();
                    b1();
                }
                M1();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        b0(false);
    }

    protected void finalize() throws Throwable {
        try {
            b0(true);
        } finally {
            super.finalize();
        }
    }

    public SQLiteConnection p(String str, int i10, CancellationSignal cancellationSignal) {
        return L1(str, i10, cancellationSignal);
    }

    public void t1(SQLiteConnection sQLiteConnection) {
        synchronized (this.f41173u) {
            try {
                AcquiredConnectionStatus acquiredConnectionStatusRemove = this.f41171E.remove(sQLiteConnection);
                if (acquiredConnectionStatusRemove == null) {
                    throw new IllegalStateException("Cannot perform this operation because the specified connection was not acquired from this pool or has already been released.");
                }
                if (!this.f41177y) {
                    I(sQLiteConnection);
                } else if (sQLiteConnection.x()) {
                    if (d1(sQLiteConnection, acquiredConnectionStatusRemove)) {
                        this.f41170D = sQLiteConnection;
                    }
                    M1();
                } else if (this.f41169C.size() >= this.f41176x - 1) {
                    I(sQLiteConnection);
                } else {
                    if (d1(sQLiteConnection, acquiredConnectionStatusRemove)) {
                        this.f41169C.add(sQLiteConnection);
                    }
                    M1();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        return "SQLiteConnectionPool: " + this.f41175w.f41222a;
    }
}
