package net.zetetic.database.sqlcipher;

import p357x2.g;
import p357x2.h;

/* JADX INFO: loaded from: classes3.dex */
public class SupportHelper implements h {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private SQLiteOpenHelper f41286q;

    public SupportHelper(h.b bVar, byte[] bArr, SQLiteDatabaseHook sQLiteDatabaseHook, boolean z10) {
        this(bVar, bArr, sQLiteDatabaseHook, z10, 0);
    }

    @Override // p357x2.h, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f41286q.close();
    }

    @Override // p357x2.h
    public String getDatabaseName() {
        return this.f41286q.getDatabaseName();
    }

    @Override // p357x2.h
    public g getWritableDatabase() {
        return this.f41286q.getWritableDatabase();
    }

    @Override // p357x2.h
    public void setWriteAheadLoggingEnabled(boolean z10) {
        this.f41286q.setWriteAheadLoggingEnabled(z10);
    }

    public SupportHelper(final h.b bVar, byte[] bArr, SQLiteDatabaseHook sQLiteDatabaseHook, boolean z10, int i10) {
        this.f41286q = new SQLiteOpenHelper(bVar.context, bVar.name, bArr, null, bVar.callback.version, i10, null, sQLiteDatabaseHook, z10) { // from class: net.zetetic.database.sqlcipher.SupportHelper.1
            @Override // net.zetetic.database.sqlcipher.SQLiteOpenHelper
            public void A(SQLiteDatabase sQLiteDatabase) {
                bVar.callback.b(sQLiteDatabase);
            }

            @Override // net.zetetic.database.sqlcipher.SQLiteOpenHelper
            public void D(SQLiteDatabase sQLiteDatabase) {
                bVar.callback.d(sQLiteDatabase);
            }

            @Override // net.zetetic.database.sqlcipher.SQLiteOpenHelper
            public void I(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
                bVar.callback.e(sQLiteDatabase, i11, i12);
            }

            @Override // net.zetetic.database.sqlcipher.SQLiteOpenHelper
            public void S(SQLiteDatabase sQLiteDatabase) {
                bVar.callback.f(sQLiteDatabase);
            }

            @Override // net.zetetic.database.sqlcipher.SQLiteOpenHelper
            public void T(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
                bVar.callback.g(sQLiteDatabase, i11, i12);
            }
        };
    }
}
