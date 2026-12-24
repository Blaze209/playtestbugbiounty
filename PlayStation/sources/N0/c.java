package N0;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Table.java */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f6266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected ByteBuffer f6267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6268c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6269d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    d f6270e = d.a();

    protected int a(int i10) {
        return i10 + this.f6267b.getInt(i10);
    }

    protected int b(int i10) {
        if (i10 < this.f6269d) {
            return this.f6267b.getShort(this.f6268c + i10);
        }
        return 0;
    }

    protected void c(int i10, ByteBuffer byteBuffer) {
        this.f6267b = byteBuffer;
        if (byteBuffer == null) {
            this.f6266a = 0;
            this.f6268c = 0;
            this.f6269d = 0;
        } else {
            this.f6266a = i10;
            int i11 = i10 - byteBuffer.getInt(i10);
            this.f6268c = i11;
            this.f6269d = this.f6267b.getShort(i11);
        }
    }

    protected int d(int i10) {
        int i11 = i10 + this.f6266a;
        return i11 + this.f6267b.getInt(i11) + 4;
    }

    protected int e(int i10) {
        int i11 = i10 + this.f6266a;
        return this.f6267b.getInt(i11 + this.f6267b.getInt(i11));
    }
}
