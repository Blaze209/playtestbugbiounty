package p384z;

import A.T0;
import D.g;
import D.t;
import J.d;
import K.b;
import L.A;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.n;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Objects;
import p354x.Y;

/* JADX INFO: compiled from: Image2JpegBytes.java */
/* JADX INFO: loaded from: classes.dex */
final class B implements A<a, L.B<byte[]>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f50204a;

    /* JADX INFO: compiled from: Image2JpegBytes.java */
    static abstract class a {
        a() {
        }

        static a c(L.B<n> b10, int i10) {
            return new C3326d(b10, i10);
        }

        abstract int a();

        abstract L.B<n> b();
    }

    B(T0 t10) {
        this.f50204a = new d(t10);
    }

    private static g b(byte[] bArr) throws Y {
        try {
            return g.k(new ByteArrayInputStream(bArr));
        } catch (IOException e10) {
            throw new Y(0, "Failed to extract Exif from YUV-generated JPEG", e10);
        }
    }

    private L.B<byte[]> c(a aVar, int i10) {
        L.B<n> b10 = aVar.b();
        byte[] bArrA = this.f50204a.a(b10.c());
        g gVarD = b10.d();
        Objects.requireNonNull(gVarD);
        return L.B.m(bArrA, gVarD, i10, b10.h(), b10.b(), b10.f(), b10.g(), b10.a());
    }

    private L.B<byte[]> d(a aVar) throws Y {
        L.B<n> b10 = aVar.b();
        n nVarC = b10.c();
        Rect rectB = b10.b();
        try {
            byte[] bArrN = b.n(nVarC, rectB, aVar.a(), b10.f());
            return L.B.m(bArrN, b(bArrN), 256, new Size(rectB.width(), rectB.height()), new Rect(0, 0, rectB.width(), rectB.height()), b10.f(), t.u(b10.g(), rectB), b10.a());
        } catch (b.a e10) {
            throw new Y(1, "Failed to encode the image to JPEG.", e10);
        }
    }

    @Override // L.A
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public L.B<byte[]> apply(a aVar) {
        L.B<byte[]> bD;
        try {
            int iE = aVar.b().e();
            if (iE != 35) {
                if (iE != 256 && iE != 4101) {
                    throw new IllegalArgumentException("Unexpected format: " + iE);
                }
                bD = c(aVar, iE);
            } else {
                bD = d(aVar);
            }
            aVar.b().c().close();
            return bD;
        } catch (Throwable th) {
            aVar.b().c().close();
            throw th;
        }
    }
}
