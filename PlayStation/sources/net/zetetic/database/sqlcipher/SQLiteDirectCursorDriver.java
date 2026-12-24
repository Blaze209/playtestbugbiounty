package net.zetetic.database.sqlcipher;

import android.database.Cursor;
import android.os.CancellationSignal;

/* JADX INFO: loaded from: classes3.dex */
public final class SQLiteDirectCursorDriver implements SQLiteCursorDriver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SQLiteDatabase f41239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f41240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f41241c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CancellationSignal f41242d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SQLiteQuery f41243e;

    public SQLiteDirectCursorDriver(SQLiteDatabase sQLiteDatabase, String str, String str2, CancellationSignal cancellationSignal) {
        this.f41239a = sQLiteDatabase;
        this.f41240b = str2;
        this.f41241c = str;
        this.f41242d = cancellationSignal;
    }

    @Override // net.zetetic.database.sqlcipher.SQLiteCursorDriver
    public Cursor b(SQLiteDatabase.CursorFactory cursorFactory, String[] strArr) {
        SQLiteQuery sQLiteQuery = new SQLiteQuery(this.f41239a, this.f41241c, this.f41242d);
        try {
            sQLiteQuery.D(strArr);
            Cursor sQLiteCursor = cursorFactory == null ? new SQLiteCursor(this, this.f41240b, sQLiteQuery) : cursorFactory.a(this.f41239a, this, this.f41240b, sQLiteQuery);
            this.f41243e = sQLiteQuery;
            return sQLiteCursor;
        } catch (RuntimeException e10) {
            sQLiteQuery.close();
            throw e10;
        }
    }

    public Cursor e(SQLiteDatabase.CursorFactory cursorFactory, Object... objArr) {
        SQLiteQuery sQLiteQuery = new SQLiteQuery(this.f41239a, this.f41241c, this.f41242d);
        try {
            sQLiteQuery.A(objArr);
            Cursor sQLiteCursor = cursorFactory == null ? new SQLiteCursor(this, this.f41240b, sQLiteQuery) : cursorFactory.a(this.f41239a, this, this.f41240b, sQLiteQuery);
            this.f41243e = sQLiteQuery;
            return sQLiteCursor;
        } catch (RuntimeException e10) {
            sQLiteQuery.close();
            throw e10;
        }
    }

    public String toString() {
        return "SQLiteDirectCursorDriver: " + this.f41241c;
    }

    @Override // net.zetetic.database.sqlcipher.SQLiteCursorDriver
    public void c() {
    }

    @Override // net.zetetic.database.sqlcipher.SQLiteCursorDriver
    public void d() {
    }

    @Override // net.zetetic.database.sqlcipher.SQLiteCursorDriver
    public void a(Cursor cursor) {
    }
}
