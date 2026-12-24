package com.facebook.animated.gif;

import C5.b;
import C5.c;
import L4.d;
import L4.k;
import U6.a;
import android.graphics.Bitmap;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
@d
public class GifImage implements c, D5.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile boolean f23470b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Bitmap.Config f23471a = null;

    @d
    private long mNativeContext;

    @d
    public GifImage() {
    }

    public static GifImage f(ByteBuffer byteBuffer, J5.c cVar) {
        h();
        byteBuffer.rewind();
        GifImage gifImageNativeCreateFromDirectByteBuffer = nativeCreateFromDirectByteBuffer(byteBuffer, cVar.f4203b, cVar.f4208g);
        gifImageNativeCreateFromDirectByteBuffer.f23471a = cVar.f4210i;
        return gifImageNativeCreateFromDirectByteBuffer;
    }

    public static GifImage g(long j10, int i10, J5.c cVar) {
        h();
        k.b(Boolean.valueOf(j10 != 0));
        GifImage gifImageNativeCreateFromNativeMemory = nativeCreateFromNativeMemory(j10, i10, cVar.f4203b, cVar.f4208g);
        gifImageNativeCreateFromNativeMemory.f23471a = cVar.f4210i;
        return gifImageNativeCreateFromNativeMemory;
    }

    private static synchronized void h() {
        if (!f23470b) {
            f23470b = true;
            a.d("gifimage");
        }
    }

    private static b.EnumC0019b i(int i10) {
        if (i10 == 0) {
            return b.EnumC0019b.DISPOSE_DO_NOT;
        }
        if (i10 == 1) {
            return b.EnumC0019b.DISPOSE_DO_NOT;
        }
        if (i10 == 2) {
            return b.EnumC0019b.DISPOSE_TO_BACKGROUND;
        }
        return i10 == 3 ? b.EnumC0019b.DISPOSE_TO_PREVIOUS : b.EnumC0019b.DISPOSE_DO_NOT;
    }

    @d
    private static native GifImage nativeCreateFromDirectByteBuffer(ByteBuffer byteBuffer, int i10, boolean z10);

    @d
    private static native GifImage nativeCreateFromFileDescriptor(int i10, int i11, boolean z10);

    @d
    private static native GifImage nativeCreateFromNativeMemory(long j10, int i10, int i11, boolean z10);

    @d
    private native void nativeDispose();

    @d
    private native void nativeFinalize();

    @d
    private native int nativeGetDuration();

    @d
    private native GifFrame nativeGetFrame(int i10);

    @d
    private native int nativeGetFrameCount();

    @d
    private native int[] nativeGetFrameDurations();

    @d
    private native int nativeGetHeight();

    @d
    private native int nativeGetLoopCount();

    @d
    private native int nativeGetSizeInBytes();

    @d
    private native int nativeGetWidth();

    @d
    private native boolean nativeIsAnimated();

    @Override // C5.c
    public int a() {
        return nativeGetFrameCount();
    }

    @Override // C5.c
    public int b() {
        int iNativeGetLoopCount = nativeGetLoopCount();
        if (iNativeGetLoopCount == -1) {
            return 1;
        }
        if (iNativeGetLoopCount != 0) {
            return iNativeGetLoopCount + 1;
        }
        return 0;
    }

    @Override // C5.c
    public b c(int i10) {
        GifFrame gifFrameS = s(i10);
        try {
            return new b(i10, gifFrameS.b(), gifFrameS.c(), gifFrameS.getWidth(), gifFrameS.getHeight(), b.a.BLEND_WITH_PREVIOUS, i(gifFrameS.d()));
        } finally {
            gifFrameS.dispose();
        }
    }

    @Override // D5.c
    public c d(ByteBuffer byteBuffer, J5.c cVar) {
        return f(byteBuffer, cVar);
    }

    @Override // D5.c
    public c e(long j10, int i10, J5.c cVar) {
        return g(j10, i10, cVar);
    }

    protected void finalize() {
        nativeFinalize();
    }

    @Override // C5.c
    public int getHeight() {
        return nativeGetHeight();
    }

    @Override // C5.c
    public int getWidth() {
        return nativeGetWidth();
    }

    @Override // C5.c
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public GifFrame s(int i10) {
        return nativeGetFrame(i10);
    }

    @Override // C5.c
    public int q() {
        return nativeGetSizeInBytes();
    }

    @Override // C5.c
    public Bitmap.Config r() {
        return this.f23471a;
    }

    @Override // C5.c
    public boolean t() {
        return false;
    }

    @Override // C5.c
    public int[] u() {
        return nativeGetFrameDurations();
    }

    @d
    GifImage(long j10) {
        this.mNativeContext = j10;
    }
}
