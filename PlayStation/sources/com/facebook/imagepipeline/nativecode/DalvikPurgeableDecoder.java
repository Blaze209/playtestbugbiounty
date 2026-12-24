package com.facebook.imagepipeline.nativecode;

import L4.k;
import L4.p;
import O5.j;
import R5.g;
import R5.h;
import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.Rect;
import com.facebook.soloader.InterfaceC2010g;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
@L4.d
public abstract class DalvikPurgeableDecoder implements S5.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final byte[] f23766b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f23767a = h.a();

    @InterfaceC2010g
    private static class OreoUtils {
        private OreoUtils() {
        }

        @TargetApi(26)
        static void a(BitmapFactory.Options options, ColorSpace colorSpace) {
            if (colorSpace == null) {
                colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            }
            options.inPreferredColorSpace = colorSpace;
        }
    }

    static {
        a.a();
        f23766b = new byte[]{-1, -39};
    }

    protected DalvikPurgeableDecoder() {
    }

    public static boolean e(P4.a<O4.h> aVar, int i10) {
        O4.h hVarM0 = aVar.m0();
        return i10 >= 2 && hVarM0.i(i10 + (-2)) == -1 && hVarM0.i(i10 - 1) == -39;
    }

    public static BitmapFactory.Options f(int i10, Bitmap.Config config) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDither = true;
        options.inPreferredConfig = config;
        options.inPurgeable = true;
        options.inInputShareable = true;
        options.inSampleSize = i10;
        options.inMutable = true;
        return options;
    }

    @L4.d
    private static native void nativePinBitmap(Bitmap bitmap);

    @Override // S5.c
    public P4.a<Bitmap> a(j jVar, Bitmap.Config config, Rect rect, ColorSpace colorSpace) {
        BitmapFactory.Options optionsF = f(jVar.i0(), config);
        OreoUtils.a(optionsF, colorSpace);
        P4.a<O4.h> aVarA = jVar.A();
        k.g(aVarA);
        try {
            return g(c(aVarA, optionsF));
        } finally {
            P4.a.i0(aVarA);
        }
    }

    @Override // S5.c
    public P4.a<Bitmap> b(j jVar, Bitmap.Config config, Rect rect, int i10, ColorSpace colorSpace) {
        BitmapFactory.Options optionsF = f(jVar.i0(), config);
        OreoUtils.a(optionsF, colorSpace);
        P4.a<O4.h> aVarA = jVar.A();
        k.g(aVarA);
        try {
            return g(d(aVarA, i10, optionsF));
        } finally {
            P4.a.i0(aVarA);
        }
    }

    protected abstract Bitmap c(P4.a<O4.h> aVar, BitmapFactory.Options options);

    protected abstract Bitmap d(P4.a<O4.h> aVar, int i10, BitmapFactory.Options options);

    public P4.a<Bitmap> g(Bitmap bitmap) {
        k.g(bitmap);
        try {
            nativePinBitmap(bitmap);
            if (this.f23767a.g(bitmap)) {
                return P4.a.Y0(bitmap, this.f23767a.e());
            }
            int iJ = Z5.c.j(bitmap);
            bitmap.recycle();
            throw new J5.h(String.format(Locale.US, "Attempted to pin a bitmap of size %d bytes. The current pool count is %d, the current pool size is %d bytes. The current pool max count is %d, the current pool max size is %d bytes.", Integer.valueOf(iJ), Integer.valueOf(this.f23767a.b()), Long.valueOf(this.f23767a.f()), Integer.valueOf(this.f23767a.c()), Integer.valueOf(this.f23767a.d())));
        } catch (Exception e10) {
            bitmap.recycle();
            throw p.a(e10);
        }
    }
}
