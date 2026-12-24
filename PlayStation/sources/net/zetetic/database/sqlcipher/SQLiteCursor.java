package net.zetetic.database.sqlcipher;

import android.database.AbstractWindowedCursor;
import android.database.CursorWindow;
import android.os.Build;
import android.util.Log;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import net.zetetic.database.DatabaseUtils;

/* JADX INFO: loaded from: classes3.dex */
public class SQLiteCursor extends AbstractWindowedCursor {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static boolean f41196A = false;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final int f41197B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static int f41198C;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f41199q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String[] f41200u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final SQLiteQuery f41201v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final SQLiteCursorDriver f41202w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f41203x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f41204y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Map<String, Integer> f41205z;

    static {
        int iPow = (int) (Math.pow(1024.0d, 2.0d) * 8.0d);
        f41197B = iPow;
        f41198C = iPow;
    }

    @Deprecated
    public SQLiteCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        this(sQLiteCursorDriver, str, sQLiteQuery);
    }

    private void b(String str) {
        CursorWindow cursorWindow;
        int i10 = f41198C + 512;
        if (f41196A) {
            c();
            f41196A = false;
        }
        CursorWindow window = getWindow();
        if (window != null) {
            window.clear();
            return;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            b.a();
            cursorWindow = a.a(str, i10);
        } else {
            try {
                Field declaredField = CursorWindow.class.getDeclaredField("sCursorWindowSize");
                if (declaredField != null) {
                    declaredField.setAccessible(true);
                    declaredField.set(null, Integer.valueOf(i10));
                    Log.i("SQLiteCursor", String.format("Set CursorWindow allocation size to %s", Integer.valueOf(i10)));
                }
            } catch (Exception e10) {
                Log.e("SQLiteCursor", "Failed to override CursorWindow allocation size", e10);
            }
            cursorWindow = new CursorWindow(str);
        }
        setWindow(cursorWindow);
    }

    private void c() {
        setWindow(null);
    }

    private void p(int i10) {
        b(t().m());
        try {
            if (this.f41203x != -1) {
                this.f41201v.m0(((AbstractWindowedCursor) this).mWindow, DatabaseUtils.a(i10, this.f41204y), i10, false);
                return;
            }
            this.f41203x = this.f41201v.m0(((AbstractWindowedCursor) this).mWindow, DatabaseUtils.a(i10, 0), i10, true);
            this.f41204y = ((AbstractWindowedCursor) this).mWindow.getNumRows();
            if (Log.isLoggable("SQLiteCursor", 3)) {
                Log.d("SQLiteCursor", "received count(*) from native_fill_window: " + this.f41203x);
            }
        } catch (RuntimeException e10) {
            c();
            throw e10;
        }
    }

    @Override // android.database.AbstractCursor, android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        super.close();
        synchronized (this) {
            this.f41201v.close();
            this.f41202w.d();
        }
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public void deactivate() {
        super.deactivate();
        this.f41202w.c();
    }

    @Override // android.database.AbstractCursor
    protected void finalize() throws Throwable {
        try {
            if (((AbstractWindowedCursor) this).mWindow != null) {
                close();
            }
        } finally {
            super.finalize();
        }
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public int getColumnIndex(String str) {
        if (this.f41205z == null) {
            String[] strArr = this.f41200u;
            int length = strArr.length;
            HashMap map = new HashMap(length, 1.0f);
            for (int i10 = 0; i10 < length; i10++) {
                map.put(strArr[i10], Integer.valueOf(i10));
            }
            this.f41205z = map;
        }
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf != -1) {
            Log.e("SQLiteCursor", "requesting column name with table name -- " + str, new Exception());
            str = str.substring(iLastIndexOf + 1);
        }
        Integer num = this.f41205z.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public String[] getColumnNames() {
        return this.f41200u;
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public int getCount() {
        if (this.f41203x == -1) {
            p(0);
        }
        return this.f41203x;
    }

    @Override // android.database.AbstractCursor, android.database.CrossProcessCursor
    public boolean onMove(int i10, int i11) {
        CursorWindow cursorWindow = ((AbstractWindowedCursor) this).mWindow;
        if (cursorWindow != null && i11 >= cursorWindow.getStartPosition() && i11 < ((AbstractWindowedCursor) this).mWindow.getStartPosition() + ((AbstractWindowedCursor) this).mWindow.getNumRows()) {
            return true;
        }
        p(i11);
        return true;
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public boolean requery() {
        if (isClosed()) {
            return false;
        }
        synchronized (this) {
            try {
                if (!this.f41201v.b0().isOpen()) {
                    return false;
                }
                CursorWindow cursorWindow = ((AbstractWindowedCursor) this).mWindow;
                if (cursorWindow != null) {
                    cursorWindow.clear();
                }
                ((AbstractWindowedCursor) this).mPos = -1;
                this.f41203x = -1;
                this.f41202w.a(this);
                try {
                    return super.requery();
                } catch (IllegalStateException e10) {
                    Log.w("SQLiteCursor", "requery() failed " + e10.getMessage(), e10);
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.database.AbstractWindowedCursor
    public void setWindow(CursorWindow cursorWindow) {
        super.setWindow(cursorWindow);
        this.f41203x = -1;
    }

    public SQLiteDatabase t() {
        return this.f41201v.b0();
    }

    public SQLiteCursor(SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        this.f41203x = -1;
        if (sQLiteQuery == null) {
            throw new IllegalArgumentException("query object cannot be null");
        }
        this.f41202w = sQLiteCursorDriver;
        this.f41199q = str;
        this.f41205z = null;
        this.f41201v = sQLiteQuery;
        this.f41200u = sQLiteQuery.getColumnNames();
    }
}
