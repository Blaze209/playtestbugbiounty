package net.zetetic.database.sqlcipher;

import android.database.Cursor;

/* JADX INFO: loaded from: classes3.dex */
public interface SQLiteCursorDriver {
    void a(Cursor cursor);

    Cursor b(SQLiteDatabase.CursorFactory cursorFactory, String[] strArr);

    void c();

    void d();
}
