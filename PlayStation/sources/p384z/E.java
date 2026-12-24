package p384z;

import D.g;
import D.t;
import L.A;
import L.B;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Rect;
import java.io.IOException;
import java.util.Objects;
import p354x.Y;

/* JADX INFO: compiled from: JpegBytes2CroppedBitmap.java */
/* JADX INFO: loaded from: classes.dex */
final class E implements A<B<byte[]>, B<Bitmap>> {
    E() {
    }

    private Bitmap b(byte[] bArr, Rect rect) throws Y {
        try {
            return BitmapRegionDecoder.newInstance(bArr, 0, bArr.length, false).decodeRegion(rect, new BitmapFactory.Options());
        } catch (IOException e10) {
            throw new Y(1, "Failed to decode JPEG.", e10);
        }
    }

    @Override // L.A
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public B<Bitmap> apply(B<byte[]> b10) throws Y {
        Rect rectB = b10.b();
        Bitmap bitmapB = b(b10.c(), rectB);
        g gVarD = b10.d();
        Objects.requireNonNull(gVarD);
        return B.j(bitmapB, gVarD, new Rect(0, 0, bitmapB.getWidth(), bitmapB.getHeight()), b10.f(), t.u(b10.g(), rectB), b10.a());
    }
}
