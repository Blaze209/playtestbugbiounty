package R5;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MemoryPooledByteBuffer.java */
/* JADX INFO: loaded from: classes2.dex */
public class x implements O4.h {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f7800q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    P4.a<v> f7801u;

    public x(P4.a<v> aVar, int i10) {
        L4.k.g(aVar);
        L4.k.b(Boolean.valueOf(i10 >= 0 && i10 <= aVar.m0().a()));
        this.f7801u = aVar.clone();
        this.f7800q = i10;
    }

    synchronized void b() {
        if (isClosed()) {
            throw new O4.h.a();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        P4.a.i0(this.f7801u);
        this.f7801u = null;
    }

    @Override // O4.h
    public synchronized ByteBuffer d() {
        L4.k.g(this.f7801u);
        return this.f7801u.m0().d();
    }

    @Override // O4.h
    public synchronized byte i(int i10) {
        b();
        L4.k.b(Boolean.valueOf(i10 >= 0));
        L4.k.b(Boolean.valueOf(i10 < this.f7800q));
        L4.k.g(this.f7801u);
        return this.f7801u.m0().i(i10);
    }

    @Override // O4.h
    public synchronized boolean isClosed() {
        return !P4.a.L0(this.f7801u);
    }

    @Override // O4.h
    public synchronized int k(int i10, byte[] bArr, int i11, int i12) {
        b();
        L4.k.b(Boolean.valueOf(i10 + i12 <= this.f7800q));
        L4.k.g(this.f7801u);
        return this.f7801u.m0().k(i10, bArr, i11, i12);
    }

    @Override // O4.h
    public synchronized long o() {
        b();
        L4.k.g(this.f7801u);
        return this.f7801u.m0().o();
    }

    @Override // O4.h
    public synchronized int size() {
        b();
        return this.f7800q;
    }
}
