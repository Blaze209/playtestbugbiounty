package net.zetetic.database.sqlcipher;

import android.database.sqlite.SQLiteDatabaseCorruptException;
import p357x2.k;

/* JADX INFO: loaded from: classes3.dex */
public final class SQLiteStatement extends SQLiteProgram implements k {
    SQLiteStatement(SQLiteDatabase sQLiteDatabase, String str, Object[] objArr) {
        super(sQLiteDatabase, str, objArr, null);
    }

    @Override // p357x2.k
    public long C1() {
        b();
        try {
            try {
                long jH = e0().h(i0(), S(), T(), null);
                p();
                return jH;
            } catch (SQLiteDatabaseCorruptException e10) {
                j0();
                throw e10;
            }
        } catch (Throwable th) {
            p();
            throw th;
        }
    }

    @Override // p357x2.k
    public int O() {
        b();
        try {
            try {
                int iF = e0().f(i0(), S(), T(), null);
                p();
                return iF;
            } catch (SQLiteDatabaseCorruptException e10) {
                j0();
                throw e10;
            }
        } catch (Throwable th) {
            p();
            throw th;
        }
    }

    public long m0() {
        b();
        try {
            try {
                long jI = e0().i(i0(), S(), T(), null);
                p();
                return jI;
            } catch (SQLiteDatabaseCorruptException e10) {
                j0();
                throw e10;
            }
        } catch (Throwable th) {
            p();
            throw th;
        }
    }

    public String toString() {
        return "SQLiteProgram: " + i0();
    }
}
