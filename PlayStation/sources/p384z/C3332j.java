package p384z;

import D.g;
import L.A;
import L.B;
import android.graphics.Bitmap;
import android.os.Build;
import java.io.ByteArrayOutputStream;
import java.util.Objects;

/* JADX INFO: renamed from: z.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Bitmap2JpegBytes.java */
/* JADX INFO: loaded from: classes.dex */
public class C3332j implements A<b, B<byte[]>> {

    /* JADX INFO: renamed from: z.j$a */
    /* JADX INFO: compiled from: Bitmap2JpegBytes.java */
    private static class a {
        static boolean a(Bitmap bitmap) {
            return bitmap.hasGainmap();
        }
    }

    /* JADX INFO: renamed from: z.j$b */
    /* JADX INFO: compiled from: Bitmap2JpegBytes.java */
    public static abstract class b {
        public static b c(B<Bitmap> b10, int i10) {
            return new C3323a(b10, i10);
        }

        abstract int a();

        abstract B<Bitmap> b();
    }

    private static int b(Bitmap bitmap) {
        return (Build.VERSION.SDK_INT < 34 || !a.a(bitmap)) ? 256 : 4101;
    }

    @Override // L.A
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public B<byte[]> apply(b bVar) {
        B<Bitmap> b10 = bVar.b();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        b10.c().compress(Bitmap.CompressFormat.JPEG, bVar.a(), byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        g gVarD = b10.d();
        Objects.requireNonNull(gVarD);
        return B.m(byteArray, gVarD, b(b10.c()), b10.h(), b10.b(), b10.f(), b10.g(), b10.a());
    }
}
