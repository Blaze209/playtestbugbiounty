package net.zetetic.database.sqlcipher;

import android.database.CursorWindow;
import android.database.DatabaseUtils;
import android.os.CancellationSignal;

/* JADX INFO: loaded from: classes3.dex */
public final class SQLiteSession {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SQLiteConnectionPool f41272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SQLiteConnection f41273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f41274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f41275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Transaction f41276e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Transaction f41277f;

    private static final class Transaction {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Transaction f41278a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f41279b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public SQLiteTransactionListener f41280c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f41281d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f41282e;

        private Transaction() {
        }
    }

    public SQLiteSession(SQLiteConnectionPool sQLiteConnectionPool) {
        if (sQLiteConnectionPool == null) {
            throw new IllegalArgumentException("connectionPool must not be null");
        }
        this.f41272a = sQLiteConnectionPool;
    }

    private void a(String str, int i10, CancellationSignal cancellationSignal) {
        if (this.f41273b == null) {
            this.f41273b = this.f41272a.p(str, i10, cancellationSignal);
            this.f41274c = i10;
        }
        this.f41275d++;
    }

    private void c(int i10, SQLiteTransactionListener sQLiteTransactionListener, int i11, CancellationSignal cancellationSignal) {
        if (cancellationSignal != null) {
            cancellationSignal.throwIfCanceled();
        }
        if (this.f41277f == null) {
            a(null, i11, cancellationSignal);
        }
        try {
            if (this.f41277f == null) {
                if (i10 == 1) {
                    this.f41273b.n("BEGIN IMMEDIATE;", null, cancellationSignal);
                } else if (i10 != 2) {
                    this.f41273b.n("BEGIN;", null, cancellationSignal);
                } else {
                    this.f41273b.n("BEGIN EXCLUSIVE;", null, cancellationSignal);
                }
            }
            if (sQLiteTransactionListener != null) {
                try {
                    sQLiteTransactionListener.b();
                } catch (RuntimeException e10) {
                    if (this.f41277f == null) {
                        this.f41273b.n("ROLLBACK;", null, cancellationSignal);
                    }
                    throw e10;
                }
            }
            Transaction transactionL = l(i10, sQLiteTransactionListener);
            transactionL.f41278a = this.f41277f;
            this.f41277f = transactionL;
        } catch (Throwable th) {
            if (this.f41277f == null) {
                o();
            }
            throw th;
        }
    }

    private void e(CancellationSignal cancellationSignal, boolean z10) {
        if (cancellationSignal != null) {
            cancellationSignal.throwIfCanceled();
        }
        Transaction transaction = this.f41277f;
        boolean z11 = false;
        boolean z12 = (transaction.f41281d || z10) && !transaction.f41282e;
        SQLiteTransactionListener sQLiteTransactionListener = transaction.f41280c;
        if (sQLiteTransactionListener != null) {
            try {
                if (z12) {
                    sQLiteTransactionListener.a();
                } else {
                    sQLiteTransactionListener.c();
                }
            } catch (RuntimeException e10) {
                e = e10;
            }
        }
        z11 = z12;
        e = null;
        this.f41277f = transaction.f41278a;
        n(transaction);
        Transaction transaction2 = this.f41277f;
        if (transaction2 == null) {
            try {
                if (z11) {
                    this.f41273b.n("COMMIT;", null, cancellationSignal);
                } else {
                    this.f41273b.n("ROLLBACK;", null, cancellationSignal);
                }
                o();
            } catch (Throwable th) {
                o();
                throw th;
            }
        } else if (!z11) {
            transaction2.f41282e = true;
        }
        if (e != null) {
            throw e;
        }
    }

    private boolean j(String str, Object[] objArr, int i10, CancellationSignal cancellationSignal) {
        if (cancellationSignal != null) {
            cancellationSignal.throwIfCanceled();
        }
        int sqlStatementType = DatabaseUtils.getSqlStatementType(str);
        if (sqlStatementType == 4) {
            b(2, null, i10, cancellationSignal);
            return true;
        }
        if (sqlStatementType == 5) {
            p();
            d(cancellationSignal);
            return true;
        }
        if (sqlStatementType != 6) {
            return false;
        }
        d(cancellationSignal);
        return true;
    }

    private Transaction l(int i10, SQLiteTransactionListener sQLiteTransactionListener) {
        Transaction transaction = this.f41276e;
        if (transaction != null) {
            this.f41276e = transaction.f41278a;
            transaction.f41278a = null;
            transaction.f41281d = false;
            transaction.f41282e = false;
        } else {
            transaction = new Transaction();
        }
        transaction.f41279b = i10;
        transaction.f41280c = sQLiteTransactionListener;
        return transaction;
    }

    private void n(Transaction transaction) {
        transaction.f41278a = this.f41276e;
        transaction.f41280c = null;
        this.f41276e = transaction;
    }

    private void o() {
        int i10 = this.f41275d - 1;
        this.f41275d = i10;
        if (i10 == 0) {
            try {
                this.f41272a.t1(this.f41273b);
            } finally {
                this.f41273b = null;
            }
        }
    }

    private void q() {
        if (this.f41277f == null) {
            throw new IllegalStateException("Cannot perform this operation because there is no current transaction.");
        }
    }

    private void r() {
        Transaction transaction = this.f41277f;
        if (transaction != null && transaction.f41281d) {
            throw new IllegalStateException("Cannot perform this operation because the transaction has already been marked successful.  The only thing you can do now is call endTransaction().");
        }
    }

    public void b(int i10, SQLiteTransactionListener sQLiteTransactionListener, int i11, CancellationSignal cancellationSignal) {
        r();
        c(i10, sQLiteTransactionListener, i11, cancellationSignal);
    }

    public void d(CancellationSignal cancellationSignal) {
        q();
        e(cancellationSignal, false);
    }

    public int f(String str, Object[] objArr, int i10, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        if (j(str, objArr, i10, cancellationSignal)) {
            return 0;
        }
        a(str, i10, cancellationSignal);
        try {
            return this.f41273b.o(str, objArr, cancellationSignal);
        } finally {
            o();
        }
    }

    public int g(String str, Object[] objArr, CursorWindow cursorWindow, int i10, int i11, boolean z10, int i12, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        if (cursorWindow == null) {
            throw new IllegalArgumentException("window must not be null.");
        }
        if (j(str, objArr, i12, cancellationSignal)) {
            cursorWindow.clear();
            return 0;
        }
        a(str, i12, cancellationSignal);
        try {
            return this.f41273b.p(str, objArr, cursorWindow, i10, i11, z10, cancellationSignal);
        } finally {
            o();
        }
    }

    public long h(String str, Object[] objArr, int i10, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        if (j(str, objArr, i10, cancellationSignal)) {
            return 0L;
        }
        a(str, i10, cancellationSignal);
        try {
            return this.f41273b.q(str, objArr, cancellationSignal);
        } finally {
            o();
        }
    }

    public long i(String str, Object[] objArr, int i10, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        if (j(str, objArr, i10, cancellationSignal)) {
            return 0L;
        }
        a(str, i10, cancellationSignal);
        try {
            return this.f41273b.r(str, objArr, cancellationSignal);
        } finally {
            o();
        }
    }

    public boolean k() {
        return this.f41277f != null;
    }

    public void m(String str, int i10, CancellationSignal cancellationSignal, SQLiteStatementInfo sQLiteStatementInfo) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        if (cancellationSignal != null) {
            cancellationSignal.throwIfCanceled();
        }
        a(str, i10, cancellationSignal);
        try {
            this.f41273b.B(str, sQLiteStatementInfo);
        } finally {
            o();
        }
    }

    public void p() {
        q();
        r();
        this.f41277f.f41281d = true;
    }
}
