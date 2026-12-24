package net.zetetic.database.sqlcipher;

import android.database.CursorWindow;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteException;
import android.os.CancellationSignal;
import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
public final class SQLiteQuery extends SQLiteProgram {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final CancellationSignal f41265B;

    SQLiteQuery(SQLiteDatabase sQLiteDatabase, String str, CancellationSignal cancellationSignal) {
        super(sQLiteDatabase, str, null, cancellationSignal);
        this.f41265B = cancellationSignal;
    }

    int m0(CursorWindow cursorWindow, int i10, int i11, boolean z10) {
        b();
        try {
            cursorWindow.acquireReference();
            try {
                try {
                    try {
                        int iG = e0().g(i0(), S(), cursorWindow, i10, i11, z10, T(), this.f41265B);
                        cursorWindow.releaseReference();
                        p();
                        return iG;
                    } catch (SQLiteDatabaseCorruptException e10) {
                        j0();
                        throw e10;
                    }
                } catch (SQLiteException e11) {
                    Log.e("SQLiteQuery", "exception: " + e11.getMessage() + "; query: " + i0());
                    throw e11;
                }
            } catch (Throwable th) {
                cursorWindow.releaseReference();
                throw th;
            }
        } catch (Throwable th2) {
            p();
            throw th2;
        }
    }

    public String toString() {
        return "SQLiteQuery: " + i0();
    }
}
