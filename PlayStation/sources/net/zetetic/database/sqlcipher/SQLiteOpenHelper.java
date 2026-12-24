package net.zetetic.database.sqlcipher;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import net.zetetic.database.DatabaseErrorHandler;
import p357x2.h;

/* JADX INFO: loaded from: classes3.dex */
public abstract class SQLiteOpenHelper implements h {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final String f41246E = "SQLiteOpenHelper";

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f41247A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f41248B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final DatabaseErrorHandler f41249C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final SQLiteDatabaseHook f41250D;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Context f41251q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f41252u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final SQLiteDatabase.CursorFactory f41253v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final int f41254w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int f41255x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private SQLiteDatabase f41256y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private byte[] f41257z;

    public SQLiteOpenHelper(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i10) {
        this(context, str, cursorFactory, i10, null);
    }

    private static byte[] b(String str) {
        if (str == null || str.length() == 0) {
            return new byte[0];
        }
        ByteBuffer byteBufferEncode = Charset.forName("UTF-8").encode(CharBuffer.wrap(str));
        byte[] bArr = new byte[byteBufferEncode.limit()];
        byteBufferEncode.get(bArr);
        return bArr;
    }

    private SQLiteDatabase c(boolean z10) {
        SQLiteDatabase sQLiteDatabase = this.f41256y;
        if (sQLiteDatabase != null) {
            if (!sQLiteDatabase.isOpen()) {
                this.f41256y = null;
            } else if (!z10 || !this.f41256y.Y0()) {
                return this.f41256y;
            }
        }
        if (this.f41247A) {
            throw new IllegalStateException("getDatabase called recursively");
        }
        SQLiteDatabase sQLiteDatabaseJ1 = this.f41256y;
        try {
            this.f41247A = true;
            if (sQLiteDatabaseJ1 == null) {
                String path = this.f41252u;
                if (path == null) {
                    sQLiteDatabaseJ1 = SQLiteDatabase.D(null);
                } else {
                    try {
                        if (!path.startsWith("file:")) {
                            path = this.f41251q.getDatabasePath(path).getPath();
                        }
                        String str = path;
                        File file = new File(new File(str).getParent());
                        if (!file.exists()) {
                            file.mkdirs();
                        }
                        sQLiteDatabaseJ1 = SQLiteDatabase.J1(str, this.f41257z, this.f41253v, this.f41248B ? 805306368 : 268435456, this.f41249C, this.f41250D);
                    } catch (SQLiteException e10) {
                        if (z10) {
                            throw e10;
                        }
                        Log.e(f41246E, "Couldn't open " + this.f41252u + " for writing (will try read-only):", e10);
                        sQLiteDatabaseJ1 = SQLiteDatabase.J1(this.f41251q.getDatabasePath(this.f41252u).getPath(), this.f41257z, this.f41253v, 1, this.f41249C, this.f41250D);
                    }
                }
            } else if (z10 && sQLiteDatabaseJ1.Y0()) {
                sQLiteDatabaseJ1.O1();
            }
            A(sQLiteDatabaseJ1);
            int iL0 = sQLiteDatabaseJ1.L0();
            if (iL0 != this.f41254w) {
                if (sQLiteDatabaseJ1.Y0()) {
                    throw new SQLiteException("Can't upgrade read-only database from version " + sQLiteDatabaseJ1.L0() + " to " + this.f41254w + ": " + this.f41252u);
                }
                if (iL0 > 0 && iL0 < this.f41255x) {
                    File file2 = new File(sQLiteDatabaseJ1.m());
                    t(sQLiteDatabaseJ1);
                    sQLiteDatabaseJ1.close();
                    if (SQLiteDatabase.S(file2)) {
                        this.f41247A = false;
                        SQLiteDatabase sQLiteDatabaseC = c(z10);
                        this.f41247A = false;
                        if (sQLiteDatabaseJ1 != this.f41256y) {
                            sQLiteDatabaseJ1.close();
                        }
                        return sQLiteDatabaseC;
                    }
                    throw new IllegalStateException("Unable to delete obsolete database " + this.f41252u + " with version " + iL0);
                }
                sQLiteDatabaseJ1.s();
                try {
                    if (iL0 == 0) {
                        D(sQLiteDatabaseJ1);
                    } else {
                        int i10 = this.f41254w;
                        if (iL0 > i10) {
                            I(sQLiteDatabaseJ1, iL0, i10);
                        } else {
                            T(sQLiteDatabaseJ1, iL0, i10);
                        }
                    }
                    sQLiteDatabaseJ1.P1(this.f41254w);
                    sQLiteDatabaseJ1.q0();
                    sQLiteDatabaseJ1.H0();
                } catch (Throwable th) {
                    sQLiteDatabaseJ1.H0();
                    throw th;
                }
            }
            S(sQLiteDatabaseJ1);
            if (sQLiteDatabaseJ1.Y0()) {
                Log.w(f41246E, "Opened " + this.f41252u + " in read-only mode");
            }
            this.f41256y = sQLiteDatabaseJ1;
            this.f41247A = false;
            return sQLiteDatabaseJ1;
        } catch (Throwable th2) {
            this.f41247A = false;
            if (sQLiteDatabaseJ1 != null && sQLiteDatabaseJ1 != this.f41256y) {
                sQLiteDatabaseJ1.close();
            }
            throw th2;
        }
    }

    public abstract void D(SQLiteDatabase sQLiteDatabase);

    public void I(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        throw new SQLiteException("Can't downgrade database from version " + i10 + " to " + i11);
    }

    public abstract void T(SQLiteDatabase sQLiteDatabase, int i10, int i11);

    @Override // p357x2.h, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (this.f41247A) {
            throw new IllegalStateException("Closed during initialization");
        }
        SQLiteDatabase sQLiteDatabase = this.f41256y;
        if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
            this.f41256y.close();
            this.f41256y = null;
        }
    }

    @Override // p357x2.h
    /* JADX INFO: renamed from: getDatabaseName */
    public String getName() {
        return this.f41252u;
    }

    @Override // p357x2.h
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public SQLiteDatabase getWritableDatabase() {
        SQLiteDatabase sQLiteDatabaseC;
        synchronized (this) {
            sQLiteDatabaseC = c(true);
        }
        return sQLiteDatabaseC;
    }

    @Override // p357x2.h
    public void setWriteAheadLoggingEnabled(boolean z10) {
        synchronized (this) {
            try {
                if (this.f41248B != z10) {
                    SQLiteDatabase sQLiteDatabase = this.f41256y;
                    if (sQLiteDatabase != null && sQLiteDatabase.isOpen() && !this.f41256y.Y0()) {
                        if (z10) {
                            this.f41256y.e0();
                        } else {
                            this.f41256y.T();
                        }
                    }
                    this.f41248B = z10;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public SQLiteOpenHelper(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i10, DatabaseErrorHandler databaseErrorHandler) {
        this(context, str, cursorFactory, i10, 0, databaseErrorHandler);
    }

    public SQLiteOpenHelper(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i10, int i11, DatabaseErrorHandler databaseErrorHandler) {
        this(context, str, new byte[0], cursorFactory, i10, i11, databaseErrorHandler, (SQLiteDatabaseHook) null, false);
    }

    public SQLiteOpenHelper(Context context, String str, String str2, SQLiteDatabase.CursorFactory cursorFactory, int i10, int i11, DatabaseErrorHandler databaseErrorHandler, SQLiteDatabaseHook sQLiteDatabaseHook, boolean z10) {
        this(context, str, b(str2), cursorFactory, i10, i11, databaseErrorHandler, sQLiteDatabaseHook, z10);
    }

    public SQLiteOpenHelper(Context context, String str, byte[] bArr, SQLiteDatabase.CursorFactory cursorFactory, int i10, int i11, DatabaseErrorHandler databaseErrorHandler, SQLiteDatabaseHook sQLiteDatabaseHook, boolean z10) {
        if (i10 >= 1) {
            this.f41251q = context;
            this.f41252u = str;
            this.f41257z = bArr;
            this.f41253v = cursorFactory;
            this.f41254w = i10;
            this.f41249C = databaseErrorHandler;
            this.f41250D = sQLiteDatabaseHook;
            this.f41248B = z10;
            this.f41255x = Math.max(0, i11);
            return;
        }
        throw new IllegalArgumentException("Version must be >= 1, was " + i10);
    }

    public void A(SQLiteDatabase sQLiteDatabase) {
    }

    public void S(SQLiteDatabase sQLiteDatabase) {
    }

    public void t(SQLiteDatabase sQLiteDatabase) {
    }
}
