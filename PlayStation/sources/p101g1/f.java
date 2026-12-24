package p101g1;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p037c1.C1774a;
import p069e1.a;
import p069e1.b;
import p069e1.d;

/* JADX INFO: compiled from: CacheFileMetadataIndex.java */
/* JADX INFO: loaded from: classes.dex */
final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String[] f33728c = {"name", "length", "last_touch_timestamp"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f33729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f33730b;

    public f(b bVar) {
        this.f33729a = bVar;
    }

    private static void a(SQLiteDatabase sQLiteDatabase, String str) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
    }

    private Cursor c() {
        C1774a.f(this.f33730b);
        return this.f33729a.getReadableDatabase().query(this.f33730b, f33728c, null, null, null, null, null);
    }

    private static String d(String str) {
        return "ExoPlayerCacheFileMetadata" + str;
    }

    public Map<String, e> b() throws a {
        try {
            Cursor cursorC = c();
            try {
                HashMap map = new HashMap(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    map.put((String) C1774a.f(cursorC.getString(0)), new e(cursorC.getLong(1), cursorC.getLong(2)));
                }
                cursorC.close();
                return map;
            } catch (Throwable th) {
                if (cursorC != null) {
                    try {
                        cursorC.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (SQLException e10) {
            throw new a(e10);
        }
    }

    public void e(long j10) throws a {
        try {
            String hexString = Long.toHexString(j10);
            this.f33730b = d(hexString);
            if (d.b(this.f33729a.getReadableDatabase(), 2, hexString) != 1) {
                SQLiteDatabase writableDatabase = this.f33729a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    d.d(writableDatabase, 2, hexString, 1);
                    a(writableDatabase, this.f33730b);
                    writableDatabase.execSQL("CREATE TABLE " + this.f33730b + " (name TEXT PRIMARY KEY NOT NULL,length INTEGER NOT NULL,last_touch_timestamp INTEGER NOT NULL)");
                    writableDatabase.setTransactionSuccessful();
                } finally {
                    writableDatabase.endTransaction();
                }
            }
        } catch (SQLException e10) {
            throw new a(e10);
        }
    }

    public void f(String str) throws a {
        C1774a.f(this.f33730b);
        try {
            this.f33729a.getWritableDatabase().delete(this.f33730b, "name = ?", new String[]{str});
        } catch (SQLException e10) {
            throw new a(e10);
        }
    }

    public void g(Set<String> set) throws a {
        C1774a.f(this.f33730b);
        try {
            SQLiteDatabase writableDatabase = this.f33729a.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                Iterator<String> it = set.iterator();
                while (it.hasNext()) {
                    writableDatabase.delete(this.f33730b, "name = ?", new String[]{it.next()});
                }
                writableDatabase.setTransactionSuccessful();
            } finally {
                writableDatabase.endTransaction();
            }
        } catch (SQLException e10) {
            throw new a(e10);
        }
    }

    public void h(String str, long j10, long j11) throws a {
        C1774a.f(this.f33730b);
        try {
            SQLiteDatabase writableDatabase = this.f33729a.getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("name", str);
            contentValues.put("length", Long.valueOf(j10));
            contentValues.put("last_touch_timestamp", Long.valueOf(j11));
            writableDatabase.replaceOrThrow(this.f33730b, null, contentValues);
        } catch (SQLException e10) {
            throw new a(e10);
        }
    }
}
