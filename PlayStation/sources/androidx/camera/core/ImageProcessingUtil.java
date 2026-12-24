package androidx.camera.core;

import A.InterfaceC0645v0;
import android.graphics.Bitmap;
import android.media.Image;
import android.media.ImageWriter;
import android.util.Log;
import android.view.Surface;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.n;
import java.nio.ByteBuffer;
import java.util.Locale;
import p354x.C3236g0;

/* JADX INFO: loaded from: classes.dex */
public final class ImageProcessingUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f15067a;

    enum a {
        UNKNOWN,
        SUCCESS,
        ERROR_CONVERSION
    }

    static {
        System.loadLibrary("image_processing_util_jni");
    }

    public static boolean c(n nVar) {
        if (!l(nVar)) {
            C3236g0.c("ImageProcessingUtil", "Unsupported format for YUV to RGB");
            return false;
        }
        if (d(nVar) != a.ERROR_CONVERSION) {
            return true;
        }
        C3236g0.c("ImageProcessingUtil", "One pixel shift for YUV failure");
        return false;
    }

    private static a d(n nVar) {
        int width = nVar.getWidth();
        int height = nVar.getHeight();
        int iF = nVar.v()[0].f();
        int iF2 = nVar.v()[1].f();
        int iF3 = nVar.v()[2].f();
        int iG = nVar.v()[0].g();
        int iG2 = nVar.v()[1].g();
        return nativeShiftPixel(nVar.v()[0].e(), iF, nVar.v()[1].e(), iF2, nVar.v()[2].e(), iF3, iG, iG2, width, height, iG, iG2, iG2) != 0 ? a.ERROR_CONVERSION : a.SUCCESS;
    }

    public static n e(InterfaceC0645v0 interfaceC0645v0, byte[] bArr) {
        p340w0.f.a(interfaceC0645v0.d() == 256);
        p340w0.f.g(bArr);
        Surface surfaceA = interfaceC0645v0.a();
        p340w0.f.g(surfaceA);
        if (nativeWriteJpegToSurface(bArr, surfaceA) != 0) {
            C3236g0.c("ImageProcessingUtil", "Failed to enqueue JPEG image.");
            return null;
        }
        n nVarB = interfaceC0645v0.b();
        if (nVarB == null) {
            C3236g0.c("ImageProcessingUtil", "Failed to get acquire JPEG image.");
        }
        return nVarB;
    }

    public static Bitmap f(n nVar) {
        if (nVar.f() != 35) {
            throw new IllegalArgumentException("Input image format must be YUV_420_888");
        }
        int width = nVar.getWidth();
        int height = nVar.getHeight();
        int iF = nVar.v()[0].f();
        int iF2 = nVar.v()[1].f();
        int iF3 = nVar.v()[2].f();
        int iG = nVar.v()[0].g();
        int iG2 = nVar.v()[1].g();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(nVar.getWidth(), nVar.getHeight(), Bitmap.Config.ARGB_8888);
        if (nativeConvertAndroid420ToBitmap(nVar.v()[0].e(), iF, nVar.v()[1].e(), iF2, nVar.v()[2].e(), iF3, iG, iG2, bitmapCreateBitmap, bitmapCreateBitmap.getRowBytes(), width, height) == 0) {
            return bitmapCreateBitmap;
        }
        throw new UnsupportedOperationException("YUV to RGB conversion failed");
    }

    public static n g(final n nVar, InterfaceC0645v0 interfaceC0645v0, ByteBuffer byteBuffer, int i10, boolean z10) {
        if (!l(nVar)) {
            C3236g0.c("ImageProcessingUtil", "Unsupported format for YUV to RGB");
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!k(i10)) {
            C3236g0.c("ImageProcessingUtil", "Unsupported rotation degrees for rotate RGB");
            return null;
        }
        if (h(nVar, interfaceC0645v0.a(), byteBuffer, i10, z10) == a.ERROR_CONVERSION) {
            C3236g0.c("ImageProcessingUtil", "YUV to RGB conversion failure");
            return null;
        }
        if (Log.isLoggable("MH", 3)) {
            C3236g0.a("ImageProcessingUtil", String.format(Locale.US, "Image processing performance profiling, duration: [%d], image count: %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Integer.valueOf(f15067a)));
            f15067a++;
        }
        final n nVarB = interfaceC0645v0.b();
        if (nVarB == null) {
            C3236g0.c("ImageProcessingUtil", "YUV to RGB acquireLatestImage failure");
            return null;
        }
        s sVar = new s(nVarB);
        sVar.b(new e.a() { // from class: x.a0
            @Override // androidx.camera.core.e.a
            public final void c(n nVar2) {
                ImageProcessingUtil.m(nVarB, nVar, nVar2);
            }
        });
        return sVar;
    }

    private static a h(n nVar, Surface surface, ByteBuffer byteBuffer, int i10, boolean z10) {
        int width = nVar.getWidth();
        int height = nVar.getHeight();
        int iF = nVar.v()[0].f();
        int iF2 = nVar.v()[1].f();
        int iF3 = nVar.v()[2].f();
        int iG = nVar.v()[0].g();
        int iG2 = nVar.v()[1].g();
        return nativeConvertAndroid420ToABGR(nVar.v()[0].e(), iF, nVar.v()[1].e(), iF2, nVar.v()[2].e(), iF3, iG, iG2, surface, byteBuffer, width, height, z10 ? iG : 0, z10 ? iG2 : 0, z10 ? iG2 : 0, i10) != 0 ? a.ERROR_CONVERSION : a.SUCCESS;
    }

    public static void i(Bitmap bitmap, ByteBuffer byteBuffer, int i10) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, bitmap.getRowBytes(), i10, bitmap.getWidth(), bitmap.getHeight(), false);
    }

    public static void j(Bitmap bitmap, ByteBuffer byteBuffer, int i10) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, i10, bitmap.getRowBytes(), bitmap.getWidth(), bitmap.getHeight(), true);
    }

    private static boolean k(int i10) {
        return i10 == 0 || i10 == 90 || i10 == 180 || i10 == 270;
    }

    private static boolean l(n nVar) {
        return nVar.f() == 35 && nVar.v().length == 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void m(n nVar, n nVar2, n nVar3) {
        if (nVar == null || nVar2 == null) {
            return;
        }
        nVar2.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void n(n nVar, n nVar2, n nVar3) {
        if (nVar == null || nVar2 == null) {
            return;
        }
        nVar2.close();
    }

    private static native int nativeConvertAndroid420ToABGR(ByteBuffer byteBuffer, int i10, ByteBuffer byteBuffer2, int i11, ByteBuffer byteBuffer3, int i12, int i13, int i14, Surface surface, ByteBuffer byteBuffer4, int i15, int i16, int i17, int i18, int i19, int i20);

    private static native int nativeConvertAndroid420ToBitmap(ByteBuffer byteBuffer, int i10, ByteBuffer byteBuffer2, int i11, ByteBuffer byteBuffer3, int i12, int i13, int i14, Bitmap bitmap, int i15, int i16, int i17);

    private static native int nativeCopyBetweenByteBufferAndBitmap(Bitmap bitmap, ByteBuffer byteBuffer, int i10, int i11, int i12, int i13, boolean z10);

    private static native int nativeRotateYUV(ByteBuffer byteBuffer, int i10, ByteBuffer byteBuffer2, int i11, ByteBuffer byteBuffer3, int i12, int i13, ByteBuffer byteBuffer4, int i14, int i15, ByteBuffer byteBuffer5, int i16, int i17, ByteBuffer byteBuffer6, int i18, int i19, ByteBuffer byteBuffer7, ByteBuffer byteBuffer8, ByteBuffer byteBuffer9, int i20, int i21, int i22);

    private static native int nativeShiftPixel(ByteBuffer byteBuffer, int i10, ByteBuffer byteBuffer2, int i11, ByteBuffer byteBuffer3, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19);

    private static native int nativeWriteJpegToSurface(byte[] bArr, Surface surface);

    public static n o(final n nVar, InterfaceC0645v0 interfaceC0645v0, ImageWriter imageWriter, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i10) {
        if (!l(nVar)) {
            C3236g0.c("ImageProcessingUtil", "Unsupported format for rotate YUV");
            return null;
        }
        if (!k(i10)) {
            C3236g0.c("ImageProcessingUtil", "Unsupported rotation degrees for rotate YUV");
            return null;
        }
        a aVar = a.ERROR_CONVERSION;
        if ((i10 > 0 ? p(nVar, imageWriter, byteBuffer, byteBuffer2, byteBuffer3, i10) : aVar) == aVar) {
            C3236g0.c("ImageProcessingUtil", "rotate YUV failure");
            return null;
        }
        final n nVarB = interfaceC0645v0.b();
        if (nVarB == null) {
            C3236g0.c("ImageProcessingUtil", "YUV rotation acquireLatestImage failure");
            return null;
        }
        s sVar = new s(nVarB);
        sVar.b(new e.a() { // from class: x.b0
            @Override // androidx.camera.core.e.a
            public final void c(n nVar2) {
                ImageProcessingUtil.n(nVarB, nVar, nVar2);
            }
        });
        return sVar;
    }

    private static a p(n nVar, ImageWriter imageWriter, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i10) {
        int width = nVar.getWidth();
        int height = nVar.getHeight();
        int iF = nVar.v()[0].f();
        int iF2 = nVar.v()[1].f();
        int iF3 = nVar.v()[2].f();
        int iG = nVar.v()[1].g();
        Image imageB = H.a.b(imageWriter);
        if (imageB == null) {
            return a.ERROR_CONVERSION;
        }
        if (nativeRotateYUV(nVar.v()[0].e(), iF, nVar.v()[1].e(), iF2, nVar.v()[2].e(), iF3, iG, imageB.getPlanes()[0].getBuffer(), imageB.getPlanes()[0].getRowStride(), imageB.getPlanes()[0].getPixelStride(), imageB.getPlanes()[1].getBuffer(), imageB.getPlanes()[1].getRowStride(), imageB.getPlanes()[1].getPixelStride(), imageB.getPlanes()[2].getBuffer(), imageB.getPlanes()[2].getRowStride(), imageB.getPlanes()[2].getPixelStride(), byteBuffer, byteBuffer2, byteBuffer3, width, height, i10) != 0) {
            return a.ERROR_CONVERSION;
        }
        H.a.d(imageWriter, imageB);
        return a.SUCCESS;
    }

    public static boolean q(Surface surface, byte[] bArr) {
        p340w0.f.g(bArr);
        p340w0.f.g(surface);
        if (nativeWriteJpegToSurface(bArr, surface) == 0) {
            return true;
        }
        C3236g0.c("ImageProcessingUtil", "Failed to enqueue JPEG image.");
        return false;
    }
}
