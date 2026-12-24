package p309u;

import A.Z0;
import android.hardware.camera2.CaptureRequest;
import android.util.Rational;
import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.PreviewPixelHDRnetQuirk;
import androidx.camera.camera2.internal.compat.quirk.b;
import p234p.a;

/* JADX INFO: compiled from: PreviewPixelHDRnet.java */
/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Rational f46901a = new Rational(16, 9);

    private static boolean a(Size size, Rational rational) {
        return rational.equals(new Rational(size.getWidth(), size.getHeight()));
    }

    public static void b(Size size, Z0.b bVar) {
        if (((PreviewPixelHDRnetQuirk) b.b(PreviewPixelHDRnetQuirk.class)) == null || a(size, f46901a)) {
            return;
        }
        a.C0479a c0479a = new a.C0479a();
        c0479a.f(CaptureRequest.TONEMAP_MODE, 2);
        bVar.g(c0479a.a());
    }
}
