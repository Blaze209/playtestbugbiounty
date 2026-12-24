package com.facebook.imagepipeline.nativecode;

import J5.f;
import J5.g;
import L4.k;
import O5.j;
import W5.e;
import android.graphics.ColorSpace;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes2.dex */
@L4.d
public class NativeJpegTranscoder implements W5.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f23768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f23769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f23770c;

    public NativeJpegTranscoder(boolean z10, int i10, boolean z11, boolean z12) {
        this.f23768a = z10;
        this.f23769b = i10;
        this.f23770c = z11;
        if (z12) {
            d.a();
        }
    }

    public static void e(InputStream inputStream, OutputStream outputStream, int i10, int i11, int i12) {
        d.a();
        k.b(Boolean.valueOf(i11 >= 1));
        k.b(Boolean.valueOf(i11 <= 16));
        k.b(Boolean.valueOf(i12 >= 0));
        k.b(Boolean.valueOf(i12 <= 100));
        k.b(Boolean.valueOf(e.j(i10)));
        k.c((i11 == 8 && i10 == 0) ? false : true, "no transformation requested");
        nativeTranscodeJpeg((InputStream) k.g(inputStream), (OutputStream) k.g(outputStream), i10, i11, i12);
    }

    public static void f(InputStream inputStream, OutputStream outputStream, int i10, int i11, int i12) {
        d.a();
        k.b(Boolean.valueOf(i11 >= 1));
        k.b(Boolean.valueOf(i11 <= 16));
        k.b(Boolean.valueOf(i12 >= 0));
        k.b(Boolean.valueOf(i12 <= 100));
        k.b(Boolean.valueOf(e.i(i10)));
        k.c((i11 == 8 && i10 == 1) ? false : true, "no transformation requested");
        nativeTranscodeJpegWithExifOrientation((InputStream) k.g(inputStream), (OutputStream) k.g(outputStream), i10, i11, i12);
    }

    @L4.d
    private static native void nativeTranscodeJpeg(InputStream inputStream, OutputStream outputStream, int i10, int i11, int i12);

    @L4.d
    private static native void nativeTranscodeJpegWithExifOrientation(InputStream inputStream, OutputStream outputStream, int i10, int i11, int i12);

    @Override // W5.c
    /* JADX INFO: renamed from: a */
    public String getIdentifier() {
        return "NativeJpegTranscoder";
    }

    @Override // W5.c
    public boolean b(B5.c cVar) {
        return cVar == B5.b.JPEG;
    }

    @Override // W5.c
    public boolean c(j jVar, g gVar, f fVar) {
        if (gVar == null) {
            gVar = g.d();
        }
        return e.f(gVar, fVar, jVar, this.f23768a) < 8;
    }

    @Override // W5.c
    public W5.b d(j jVar, OutputStream outputStream, g gVar, f fVar, B5.c cVar, Integer num, ColorSpace colorSpace) {
        if (num == null) {
            num = 85;
        }
        if (gVar == null) {
            gVar = g.d();
        }
        int iB = W5.a.b(gVar, fVar, jVar, this.f23769b);
        try {
            int iF = e.f(gVar, fVar, jVar, this.f23768a);
            int iA = e.a(iB);
            if (this.f23770c) {
                iF = iA;
            }
            InputStream inputStreamB0 = jVar.b0();
            if (e.INVERTED_EXIF_ORIENTATIONS.contains(Integer.valueOf(jVar.I1()))) {
                f((InputStream) k.h(inputStreamB0, "Cannot transcode from null input stream!"), outputStream, e.d(gVar, jVar), iF, num.intValue());
            } else {
                e((InputStream) k.h(inputStreamB0, "Cannot transcode from null input stream!"), outputStream, e.e(gVar, jVar), iF, num.intValue());
            }
            L4.b.b(inputStreamB0);
            return new W5.b(iB != 1 ? 0 : 1);
        } catch (Throwable th) {
            L4.b.b(null);
            throw th;
        }
    }
}
