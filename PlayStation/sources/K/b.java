package K;

import D.i;
import D.j;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.n;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import p354x.C3236g0;

/* JADX INFO: compiled from: ImageUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: compiled from: ImageUtil.java */
    public static final class a extends Exception {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final EnumC0063a f4499q;

        /* JADX INFO: renamed from: K.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ImageUtil.java */
        public enum EnumC0063a {
            ENCODE_FAILED,
            DECODE_FAILED,
            UNKNOWN
        }

        a(String str, EnumC0063a enumC0063a) {
            super(str);
            this.f4499q = enumC0063a;
        }
    }

    public static Rect a(Size size, Rational rational) {
        int i10;
        if (!i(rational)) {
            C3236g0.l("ImageUtil", "Invalid view ratio.");
            return null;
        }
        int width = size.getWidth();
        int height = size.getHeight();
        float f10 = width;
        float f11 = height;
        float f12 = f10 / f11;
        int numerator = rational.getNumerator();
        int denominator = rational.getDenominator();
        int i11 = 0;
        if (rational.floatValue() > f12) {
            int iRound = Math.round((f10 / numerator) * denominator);
            i10 = (height - iRound) / 2;
            height = iRound;
        } else {
            int iRound2 = Math.round((f11 / denominator) * numerator);
            int i12 = (width - iRound2) / 2;
            width = iRound2;
            i10 = 0;
            i11 = i12;
        }
        return new Rect(i11, i10, width + i11, height + i10);
    }

    public static Bitmap b(n nVar) {
        int iF = nVar.f();
        if (iF == 1) {
            return e(nVar);
        }
        if (iF == 35) {
            return ImageProcessingUtil.f(nVar);
        }
        if (iF == 256 || iF == 4101) {
            return c(nVar);
        }
        throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + nVar.f() + ", only ImageFormat.YUV_420_888 and PixelFormat.RGBA_8888 are supported");
    }

    private static Bitmap c(n nVar) {
        byte[] bArrL = l(nVar);
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrL, 0, bArrL.length, null);
        if (bitmapDecodeByteArray != null) {
            return bitmapDecodeByteArray;
        }
        throw new UnsupportedOperationException("Decode jpeg byte array failed");
    }

    public static Bitmap d(n.a[] aVarArr, int i10, int i11) {
        p340w0.f.b(aVarArr.length == 1, "Expect a single plane");
        p340w0.f.b(aVarArr[0].g() == 4, "Expect pixelStride=4");
        p340w0.f.b(aVarArr[0].f() == i10 * 4, "Expect rowStride=width*4");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
        aVarArr[0].e().rewind();
        ImageProcessingUtil.j(bitmapCreateBitmap, aVarArr[0].e(), aVarArr[0].f());
        return bitmapCreateBitmap;
    }

    private static Bitmap e(n nVar) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(nVar.getWidth(), nVar.getHeight(), Bitmap.Config.ARGB_8888);
        nVar.v()[0].e().rewind();
        ImageProcessingUtil.j(bitmapCreateBitmap, nVar.v()[0].e(), nVar.v()[0].f());
        return bitmapCreateBitmap;
    }

    public static ByteBuffer f(Bitmap bitmap) {
        p340w0.f.b(bitmap.getConfig() == Bitmap.Config.ARGB_8888, "Only accept Bitmap with ARGB_8888 format for now.");
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bitmap.getAllocationByteCount());
        ImageProcessingUtil.i(bitmap, byteBufferAllocateDirect, bitmap.getRowBytes());
        byteBufferAllocateDirect.rewind();
        return byteBufferAllocateDirect;
    }

    public static Rational g(int i10, Rational rational) {
        return (i10 == 90 || i10 == 270) ? h(rational) : new Rational(rational.getNumerator(), rational.getDenominator());
    }

    private static Rational h(Rational rational) {
        return rational == null ? rational : new Rational(rational.getDenominator(), rational.getNumerator());
    }

    public static boolean i(Rational rational) {
        return (rational == null || rational.floatValue() <= 0.0f || rational.isNaN()) ? false : true;
    }

    public static boolean j(int i10) {
        return i10 == 256 || i10 == 4101;
    }

    public static boolean k(int i10) {
        return i10 == 32;
    }

    public static byte[] l(n nVar) {
        if (!j(nVar.f())) {
            throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + nVar.f());
        }
        ByteBuffer byteBufferE = nVar.v()[0].e();
        byte[] bArr = new byte[byteBufferE.capacity()];
        byteBufferE.rewind();
        byteBufferE.get(bArr);
        return bArr;
    }

    public static Bitmap m(Bitmap bitmap, int i10) {
        Matrix matrix = new Matrix();
        matrix.postRotate(i10);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    public static byte[] n(n nVar, Rect rect, int i10, int i11) throws a {
        if (nVar.f() != 35) {
            throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + nVar.f());
        }
        YuvImage yuvImage = new YuvImage(o(nVar), 17, nVar.getWidth(), nVar.getHeight(), null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        j jVar = new j(byteArrayOutputStream, i.c(nVar, i11));
        if (rect == null) {
            rect = new Rect(0, 0, nVar.getWidth(), nVar.getHeight());
        }
        if (yuvImage.compressToJpeg(rect, i10, jVar)) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new a("YuvImage failed to encode jpeg.", a.EnumC0063a.ENCODE_FAILED);
    }

    public static byte[] o(n nVar) {
        n.a aVar = nVar.v()[0];
        n.a aVar2 = nVar.v()[1];
        n.a aVar3 = nVar.v()[2];
        ByteBuffer byteBufferE = aVar.e();
        ByteBuffer byteBufferE2 = aVar2.e();
        ByteBuffer byteBufferE3 = aVar3.e();
        byteBufferE.rewind();
        byteBufferE2.rewind();
        byteBufferE3.rewind();
        int iRemaining = byteBufferE.remaining();
        byte[] bArr = new byte[((nVar.getWidth() * nVar.getHeight()) / 2) + iRemaining];
        int width = 0;
        for (int i10 = 0; i10 < nVar.getHeight(); i10++) {
            byteBufferE.get(bArr, width, nVar.getWidth());
            width += nVar.getWidth();
            byteBufferE.position(Math.min(iRemaining, (byteBufferE.position() - nVar.getWidth()) + aVar.f()));
        }
        int height = nVar.getHeight() / 2;
        int width2 = nVar.getWidth() / 2;
        int iF = aVar3.f();
        int iF2 = aVar2.f();
        int iG = aVar3.g();
        int iG2 = aVar2.g();
        byte[] bArr2 = new byte[iF];
        byte[] bArr3 = new byte[iF2];
        for (int i11 = 0; i11 < height; i11++) {
            byteBufferE3.get(bArr2, 0, Math.min(iF, byteBufferE3.remaining()));
            byteBufferE2.get(bArr3, 0, Math.min(iF2, byteBufferE2.remaining()));
            int i12 = 0;
            int i13 = 0;
            for (int i14 = 0; i14 < width2; i14++) {
                int i15 = width + 1;
                bArr[width] = bArr2[i12];
                width += 2;
                bArr[i15] = bArr3[i13];
                i12 += iG;
                i13 += iG2;
            }
        }
        return bArr;
    }
}
