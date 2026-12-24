package p085f1;

import java.io.InputStream;
import p037c1.C1774a;

/* JADX INFO: compiled from: DataSourceInputStream.java */
/* JADX INFO: loaded from: classes.dex */
public final class m extends InputStream {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final InterfaceC2176g f32402q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final o f32403u;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f32407y;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f32405w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f32406x = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final byte[] f32404v = new byte[1];

    public m(InterfaceC2176g interfaceC2176g, o oVar) {
        this.f32402q = interfaceC2176g;
        this.f32403u = oVar;
    }

    private void b() {
        if (this.f32405w) {
            return;
        }
        this.f32402q.a(this.f32403u);
        this.f32405w = true;
    }

    public void c() {
        b();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f32406x) {
            return;
        }
        this.f32402q.close();
        this.f32406x = true;
    }

    @Override // java.io.InputStream
    public int read() {
        if (read(this.f32404v) == -1) {
            return -1;
        }
        return this.f32404v[0] & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) {
        C1774a.h(!this.f32406x);
        b();
        int i12 = this.f32402q.read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        this.f32407y += (long) i12;
        return i12;
    }
}
