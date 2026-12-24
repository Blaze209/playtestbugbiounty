package R5;

import android.annotation.TargetApi;
import android.os.SharedMemory;
import android.system.ErrnoException;
import android.util.Log;
import java.io.Closeable;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: R5.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AshmemMemoryChunk.java */
/* JADX INFO: loaded from: classes2.dex */
@TargetApi(27)
public class C1065f implements v, Closeable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private SharedMemory f7761q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ByteBuffer f7762u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final long f7763v;

    public C1065f(int i10) {
        L4.k.b(Boolean.valueOf(i10 > 0));
        try {
            SharedMemory sharedMemoryCreate = SharedMemory.create("AshmemMemoryChunk", i10);
            this.f7761q = sharedMemoryCreate;
            this.f7762u = sharedMemoryCreate.mapReadWrite();
            this.f7763v = System.identityHashCode(this);
        } catch (ErrnoException e10) {
            throw new RuntimeException("Fail to create AshmemMemory", e10);
        }
    }

    private void t(int i10, v vVar, int i11, int i12) {
        if (!(vVar instanceof C1065f)) {
            throw new IllegalArgumentException("Cannot copy two incompatible MemoryChunks");
        }
        L4.k.i(!isClosed());
        L4.k.i(!vVar.isClosed());
        L4.k.g(this.f7762u);
        L4.k.g(vVar.d());
        w.b(i10, vVar.a(), i11, i12, a());
        this.f7762u.position(i10);
        vVar.d().position(i11);
        byte[] bArr = new byte[i12];
        this.f7762u.get(bArr, 0, i12);
        vVar.d().put(bArr, 0, i12);
    }

    @Override // R5.v
    public int a() {
        L4.k.g(this.f7761q);
        return this.f7761q.getSize();
    }

    @Override // R5.v
    public long b() {
        return this.f7763v;
    }

    @Override // R5.v
    public synchronized int c(int i10, byte[] bArr, int i11, int i12) {
        int iA;
        L4.k.g(bArr);
        L4.k.g(this.f7762u);
        iA = w.a(i10, i12, a());
        w.b(i10, bArr.length, i11, iA, a());
        this.f7762u.position(i10);
        this.f7762u.put(bArr, i11, iA);
        return iA;
    }

    @Override // R5.v, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        try {
            if (!isClosed()) {
                SharedMemory sharedMemory = this.f7761q;
                if (sharedMemory != null) {
                    sharedMemory.close();
                }
                ByteBuffer byteBuffer = this.f7762u;
                if (byteBuffer != null) {
                    SharedMemory.unmap(byteBuffer);
                }
                this.f7762u = null;
                this.f7761q = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // R5.v
    public ByteBuffer d() {
        return this.f7762u;
    }

    @Override // R5.v
    public synchronized byte i(int i10) {
        L4.k.i(!isClosed());
        L4.k.b(Boolean.valueOf(i10 >= 0));
        L4.k.b(Boolean.valueOf(i10 < a()));
        L4.k.g(this.f7762u);
        return this.f7762u.get(i10);
    }

    @Override // R5.v
    public synchronized boolean isClosed() {
        return this.f7762u == null || this.f7761q == null;
    }

    @Override // R5.v
    public synchronized int k(int i10, byte[] bArr, int i11, int i12) {
        int iA;
        L4.k.g(bArr);
        L4.k.g(this.f7762u);
        iA = w.a(i10, i12, a());
        w.b(i10, bArr.length, i11, iA, a());
        this.f7762u.position(i10);
        this.f7762u.get(bArr, i11, iA);
        return iA;
    }

    @Override // R5.v
    public long o() {
        throw new UnsupportedOperationException("Cannot get the pointer of an  AshmemMemoryChunk");
    }

    @Override // R5.v
    public void p(int i10, v vVar, int i11, int i12) {
        L4.k.g(vVar);
        if (vVar.b() == b()) {
            Log.w("AshmemMemoryChunk", "Copying from AshmemMemoryChunk " + Long.toHexString(b()) + " to AshmemMemoryChunk " + Long.toHexString(vVar.b()) + " which are the same ");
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
