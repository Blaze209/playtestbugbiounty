package p085f1;

import Z0.J;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import androidx.exifinterface.media.a;
import java.io.ByteArrayInputStream;
import java.io.IOException;

/* JADX INFO: renamed from: f1.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BitmapUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2172c {
    public static Bitmap a(byte[] bArr, int i10, BitmapFactory.Options options) throws IOException {
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, i10, options);
        if (bitmapDecodeByteArray == null) {
            throw J.a("Could not decode image data", new IllegalStateException());
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            a aVar = new a(byteArrayInputStream);
            byteArrayInputStream.close();
            int iS = aVar.s();
            if (iS == 0) {
                return bitmapDecodeByteArray;
            }
            Matrix matrix = new Matrix();
            matrix.postRotate(iS);
            return Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), matrix, false);
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
