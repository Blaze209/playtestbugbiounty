package com.facebook.animated.gif;

import C5.d;
import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public class GifFrame implements d {

    @L4.d
    private long mNativeContext;

    @L4.d
    GifFrame(long j10) {
        this.mNativeContext = j10;
    }

    @L4.d
    private native void nativeDispose();

    @L4.d
    private native void nativeFinalize();

    @L4.d
    private native int nativeGetDisposalMode();

    @L4.d
    private native int nativeGetDurationMs();

    @L4.d
    private native int nativeGetHeight();

    @L4.d
    private native int nativeGetTransparentPixelColor();

    @L4.d
    private native int nativeGetWidth();

    @L4.d
    private native int nativeGetXOffset();

    @L4.d
    private native int nativeGetYOffset();

    @L4.d
    private native boolean nativeHasTransparency();

    @L4.d
    private native void nativeRenderFrame(int i10, int i11, Bitmap bitmap);

    @Override // C5.d
    public void a(int i10, int i11, Bitmap bitmap) {
        nativeRenderFrame(i10, i11, bitmap);
    }

    @Override // C5.d
    public int b() {
        return nativeGetXOffset();
    }

    @Override // C5.d
    public int c() {
        return nativeGetYOffset();
    }

    public int d() {
        return nativeGetDisposalMode();
    }

    @Override // C5.d
    public void dispose() {
        nativeDispose();
    }

    protected void finalize() {
        nativeFinalize();
    }

    @Override // C5.d
    public int getHeight() {
        return nativeGetHeight();
    }

    @Override // C5.d
    public int getWidth() {
        return nativeGetWidth();
    }
}
