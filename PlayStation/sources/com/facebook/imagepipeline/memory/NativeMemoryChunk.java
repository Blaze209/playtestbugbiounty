package com.facebook.imagepipeline.memory;

import L4.k;
import R5.v;
import R5.w;
import android.util.Log;
import java.io.Closeable;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
@L4.d
public class NativeMemoryChunk implements v, Closeable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final long f23736q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f23737u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f23738v;

    static {
        U6.a.d("imagepipeline");
    }

    public NativeMemoryChunk(int i10) {
        k.b(Boolean.valueOf(i10 > 0));
        this.f23737u = i10;
        this.f23736q = nativeAllocate(i10);
        this.f23738v = false;
    }

    @L4.d
    private static native long nativeAllocate(int i10);

    @L4.d
    private static native void nativeCopyFromByteArray(long j10, byte[] bArr, int i10, int i11);

    @L4.d
    private static native void nativeCopyToByteArray(long j10, byte[] bArr, int i10, int i11);

    @L4.d
    private static native void nativeFree(long j10);

    @L4.d
    private static native void nativeMemcpy(long j10, long j11, int i10);

    @L4.d
    private static native byte nativeReadByte(long j10);

    private void t(int i10, v vVar, int i11, int i12) {
        if (!(vVar instanceof NativeMemoryChunk)) {
            throw new IllegalArgumentException("Cannot copy two incompatible MemoryChunks");
        }
        k.i(!isClosed());
        k.i(!vVar.isClosed());
        w.b(i10, vVar.a(), i11, i12, this.f23737u);
        nativeMemcpy(vVar.o() + ((long) i11), this.f23736q + ((long) i10), i12);
    }

    @Override // R5.v
    public int a() {
        return this.f23737u;
    }

    @Override // R5.v
    public long b() {
        return this.f23736q;
    }

    @Override // R5.v
    public synchronized int c(int i10, byte[] bArr, int i11, int i12) {
        int iA;
        k.g(bArr);
        k.i(!isClosed());
        iA = w.a(i10, i12, this.f23737u);
        w.b(i10, bArr.length, i11, iA, this.f23737u);
        nativeCopyFromByteArray(this.f23736q + ((long) i10), bArr, i11, iA);
        return iA;
    }

    @Override // R5.v, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (!this.f23738v) {
            this.f23738v = true;
            nativeFree(this.f23736q);
        }
    }

    @Override // R5.v
    public ByteBuffer d() {
        return null;
    }

    protected void finalize() throws Throwable {
        if (isClosed()) {
            return;
        }
        Log.w("NativeMemoryChunk", "finalize: Chunk " + Integer.toHexString(System.identityHashCode(this)) + " still active. ");
        try {
            close();
        } finally {
            super.finalize();
        }
    }

    @Override // R5.v
    public synchronized byte i(int i10) {
        k.i(!isClosed());
        k.b(Boolean.valueOf(i10 >= 0));
        k.b(Boolean.valueOf(i10 < this.f23737u));
        return nativeReadByte(this.f23736q + ((long) i10));
    }

    @Override // R5.v
    public synchronized boolean isClosed() {
        return this.f23738v;
    }

    @Override // R5.v
    public synchronized int k(int i10, byte[] bArr, int i11, int i12) {
        int iA;
        k.g(bArr);
        k.i(!isClosed());
        iA = w.a(i10, i12, this.f23737u);
        w.b(i10, bArr.length, i11, iA, this.f23737u);
        nativeCopyToByteArray(this.f23736q + ((long) i10), bArr, i11, iA);
        return iA;
    }

    @Override // R5.v
    public long o() {
        return this.f23736q;
    }

    @Override // R5.v
    public void p(int i10, v vVar, int i11, int i12) {
        k.g(vVar);
        if (vVar.b() == b()) {
            Log.w("NativeMemoryChunk", "Copying from NativeMemoryChunk " + Integer.toHexString(System.identityHashCode(this)) + " to NativeMemoryChunk " + Integer.toHexString(System.identityHashCode(vVar)) + " which share the same address " + Long.toHexString(this.f23736q));
            k.b(Boolean.FALSE);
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

    public NativeMemoryChunk() {
        this.f23737u = 0;
        this.f23736q = 0L;
        this.f23738v = true;
    }
}
