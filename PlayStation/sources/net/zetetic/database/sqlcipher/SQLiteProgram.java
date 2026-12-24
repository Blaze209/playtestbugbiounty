package net.zetetic.database.sqlcipher;

import android.database.DatabaseUtils;
import android.os.CancellationSignal;
import java.util.Arrays;
import p357x2.i;

/* JADX INFO: loaded from: classes3.dex */
public abstract class SQLiteProgram extends SQLiteClosable implements i {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final String[] f41258A = new String[0];

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final SQLiteDatabase f41259u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final String f41260v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final boolean f41261w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final String[] f41262x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final int f41263y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Object[] f41264z;

    SQLiteProgram(SQLiteDatabase sQLiteDatabase, String str, Object[] objArr, CancellationSignal cancellationSignal) {
        this.f41259u = sQLiteDatabase;
        String strTrim = str.trim();
        this.f41260v = strTrim;
        int sqlStatementType = DatabaseUtils.getSqlStatementType(strTrim);
        if (sqlStatementType == 4 || sqlStatementType == 5 || sqlStatementType == 6) {
            this.f41261w = false;
            this.f41262x = f41258A;
            this.f41263y = 0;
        } else {
            boolean z10 = sqlStatementType == 1;
            SQLiteStatementInfo sQLiteStatementInfo = new SQLiteStatementInfo();
            sQLiteDatabase.B0().m(strTrim, sQLiteDatabase.v0(z10), cancellationSignal, sQLiteStatementInfo);
            this.f41261w = sQLiteStatementInfo.f41285c;
            this.f41262x = sQLiteStatementInfo.f41284b;
            this.f41263y = sQLiteStatementInfo.f41283a;
        }
        if (objArr != null && objArr.length > this.f41263y) {
            throw new IllegalArgumentException("Too many bind arguments.  " + objArr.length + " arguments were provided but the statement needs " + this.f41263y + " arguments.");
        }
        int i10 = this.f41263y;
        if (i10 == 0) {
            this.f41264z = null;
            return;
        }
        Object[] objArr2 = new Object[i10];
        this.f41264z = objArr2;
        if (objArr != null) {
            System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
        }
    }

    private void t(int i10, Object obj) {
        if (i10 >= 1 && i10 <= this.f41263y) {
            this.f41264z[i10 - 1] = obj;
            return;
        }
        throw new IllegalArgumentException("Cannot bind argument at index " + i10 + " because the index is out of range.  The statement has " + this.f41263y + " parameters.");
    }

    public void A(Object... objArr) {
        if (objArr != null) {
            for (int length = objArr.length; length != 0; length--) {
                t(length, objArr[length - 1]);
            }
        }
    }

    public void D(String[] strArr) {
        if (strArr != null) {
            for (int length = strArr.length; length != 0; length--) {
                F(length, strArr[length - 1]);
            }
        }
    }

    @Override // p357x2.i
    public void F(int i10, String str) {
        if (str != null) {
            t(i10, str);
            return;
        }
        throw new IllegalArgumentException("the bind value at index " + i10 + " is null");
    }

    public void I() {
        Object[] objArr = this.f41264z;
        if (objArr != null) {
            Arrays.fill(objArr, (Object) null);
        }
    }

    final Object[] S() {
        return this.f41264z;
    }

    protected final int T() {
        return this.f41259u.v0(this.f41261w);
    }

    @Override // p357x2.i
    public void V(int i10, double d10) {
        t(i10, Double.valueOf(d10));
    }

    @Override // p357x2.i
    public void Z0(int i10) {
        t(i10, null);
    }

    final SQLiteDatabase b0() {
        return this.f41259u;
    }

    @Override // net.zetetic.database.sqlcipher.SQLiteClosable
    protected void c() {
        I();
    }

    protected final SQLiteSession e0() {
        return this.f41259u.B0();
    }

    final String[] getColumnNames() {
        return this.f41262x;
    }

    String i0() {
        return this.f41260v;
    }

    protected final void j0() {
        this.f41259u.d1();
    }

    @Override // p357x2.i
    public void n0(int i10, long j10) {
        t(i10, Long.valueOf(j10));
    }

    @Override // p357x2.i
    public void y0(int i10, byte[] bArr) {
        if (bArr != null) {
            t(i10, bArr);
            return;
        }
        throw new IllegalArgumentException("the bind value at index " + i10 + " is null");
    }
}
