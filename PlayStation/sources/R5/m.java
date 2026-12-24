package R5;

import android.util.Log;
import java.io.Closeable;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: BufferMemoryChunk.java */
/* JADX INFO: loaded from: classes2.dex */
public class m implements v, Closeable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ByteBuffer f7782q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f7783u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final long f7784v = System.identityHashCode(this);

    public m(int i10) {
        this.f7782q = ByteBuffer.allocateDirect(i10);
        this.f7783u = i10;
    }

    private void t(int i10, v vVar, int i11, int i12) {
        if (!(vVar instanceof m)) {
            throw new IllegalArgumentException("Cannot copy two incompatible MemoryChunks");
        }
        L4.k.i(!isClosed());
        L4.k.i(!vVar.isClosed());
        L4.k.g(this.f7782q);
        w.b(i10, vVar.a(), i11, i12, this.f7783u);
        this.f7782q.position(i10);
        ByteBuffer byteBuffer = (ByteBuffer) L4.k.g(vVar.d());
        byteBuffer.position(i11);
        byte[] bArr = new byte[i12];
        this.f7782q.get(bArr, 0, i12);
        byteBuffer.put(bArr, 0, i12);
    }

    @Override // R5.v
    public int a() {
        return this.f7783u;
    }

    @Override // R5.v
    public long b() {
        return this.f7784v;
    }

    @Override // R5.v
    public synchronized int c(int i10, byte[] bArr, int i11, int i12) {
        int iA;
        L4.k.g(bArr);
        L4.k.i(!isClosed());
        L4.k.g(this.f7782q);
        iA = w.a(i10, i12, this.f7783u);
        w.b(i10, bArr.length, i11, iA, this.f7783u);
        this.f7782q.position(i10);
        this.f7782q.put(bArr, i11, iA);
        return iA;
    }

    @Override // R5.v, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f7782q = null;
    }

    @Override // R5.v
    public synchronized ByteBuffer d() {
        return this.f7782q;
    }

    @Override // R5.v
    public synchronized byte i(int i10) {
        L4.k.i(!isClosed());
        L4.k.b(Boolean.valueOf(i10 >= 0));
        L4.k.b(Boolean.valueOf(i10 < this.f7783u));
        L4.k.g(this.f7782q);
        return this.f7782q.get(i10);
    }

    @Override // R5.v
    public synchronized boolean isClosed() {
        return this.f7782q == null;
    }

    @Override // R5.v
    public synchronized int k(int i10, byte[] bArr, int i11, int i12) {
        int iA;
        L4.k.g(bArr);
        L4.k.i(!isClosed());
        L4.k.g(this.f7782q);
        iA = w.a(i10, i12, this.f7783u);
        w.b(i10, bArr.length, i11, iA, this.f7783u);
        this.f7782q.position(i10);
        this.f7782q.get(bArr, i11, iA);
        return iA;
    }

    @Override // R5.v
    public long o() {
        throw new UnsupportedOperationException("Cannot get the pointer of a BufferMemoryChunk");
    }

    @Override // R5.v
    public void p(int i10, v vVar, int i11, int i12) {
        L4.k.g(vVar);
        if (vVar.b() == b()) {
            Log.w("BufferMemoryChunk", "Copying from BufferMemoryChunk " + Long.toHexString(b()) + " to BufferMemoryChunk " + Long.toHexString(vVar.b()) + " which are the same ");
            L4.k.b(Boolean.FALSE);
        }
        if (vVar.b() < b()) {
            synchronized (vVar) {
                synchronized (this) {
                    t(i10, vVar, i11, i12);
                }
            }
        } else {
            synchronized (this) {
                synchronized (vVar) {
                    t(i10, vVar, i11, i12);
                }
            }
        }
    }
}
