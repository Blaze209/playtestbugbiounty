package P9;

import G9.InterfaceC0727h;
import M7.C0860j;
import Q9.c;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.Image;
import android.os.SystemClock;
import java.nio.ByteBuffer;
import p123h8.G5;
import p123h8.I5;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public class a implements InterfaceC0727h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Bitmap f7186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile ByteBuffer f7187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile b f7188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f7189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f7190e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f7191f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f7192g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Matrix f7193h;

    private a(Bitmap bitmap, int i10) {
        this.f7186a = (Bitmap) C0860j.l(bitmap);
        this.f7189d = bitmap.getWidth();
        this.f7190e = bitmap.getHeight();
        k(i10);
        this.f7191f = i10;
        this.f7192g = -1;
        this.f7193h = null;
    }

    public static a a(Image image, int i10) {
        return l(image, i10, null);
    }

    private static int k(int i10) {
        boolean z10 = true;
        if (i10 != 0 && i10 != 90 && i10 != 180) {
            if (i10 == 270) {
                i10 = 270;
            } else {
                z10 = false;
            }
        }
        C0860j.b(z10, "Invalid rotation. Only 0, 90, 180, 270 are supported currently.");
        return i10;
    }

    private static a l(Image image, int i10, Matrix matrix) {
        a aVar;
        int iLimit;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C0860j.m(image, "Please provide a valid image");
        k(i10);
        boolean z10 = true;
        if (image.getFormat() != 256 && image.getFormat() != 35) {
            z10 = false;
        }
        C0860j.b(z10, "Only JPEG and YUV_420_888 are supported now");
        Image.Plane[] planes = image.getPlanes();
        if (image.getFormat() == 256) {
            iLimit = image.getPlanes()[0].getBuffer().limit();
            aVar = new a(c.d().b(image, i10), 0);
        } else {
            for (Image.Plane plane : planes) {
                if (plane.getBuffer() != null) {
                    plane.getBuffer().rewind();
                }
            }
            aVar = new a(image, image.getWidth(), image.getHeight(), i10, matrix);
            iLimit = (image.getPlanes()[0].getBuffer().limit() * 3) / 2;
        }
        int i11 = iLimit;
        a aVar2 = aVar;
        m(image.getFormat(), 5, jElapsedRealtime, image.getHeight(), image.getWidth(), i11, i10);
        return aVar2;
    }

    private static void m(int i10, int i11, long j10, int i12, int i13, int i14, int i15) {
        I5.a(G5.b("vision-common"), i10, i11, j10, i12, i13, i14, i15);
    }

    public Bitmap b() {
        return this.f7186a;
    }

    public ByteBuffer c() {
        return this.f7187b;
    }

    public Matrix d() {
        return this.f7193h;
    }

    public int e() {
        return this.f7192g;
    }

    public int f() {
        return this.f7190e;
    }

    public Image g() {
        if (this.f7188c == null) {
            return null;
        }
        return this.f7188c.a();
    }

    public Image.Plane[] h() {
        if (this.f7188c == null) {
            return null;
        }
        return this.f7188c.b();
    }

    public int i() {
        return this.f7191f;
    }

    public int j() {
        return this.f7189d;
    }

    private a(Image image, int i10, int i11, int i12, Matrix matrix) {
        C0860j.l(image);
        this.f7188c = new b(image);
        this.f7189d = i10;
        this.f7190e = i11;
        k(i12);
        this.f7191f = i12;
        this.f7192g = 35;
        this.f7193h = matrix;
    }
}
