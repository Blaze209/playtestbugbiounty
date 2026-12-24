package A;

import android.util.Size;

/* JADX INFO: compiled from: SurfaceConfig.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class g1 {

    /* JADX INFO: compiled from: SurfaceConfig.java */
    public enum a {
        VGA(0),
        s720p(1),
        PREVIEW(2),
        s1440p(3),
        RECORD(4),
        MAXIMUM(5),
        ULTRA_MAXIMUM(6),
        NOT_SUPPORT(7);


        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final int f232q;

        a(int i10) {
            this.f232q = i10;
        }

        int d() {
            return this.f232q;
        }
    }

    /* JADX INFO: compiled from: SurfaceConfig.java */
    public enum b {
        PRIV,
        YUV,
        JPEG,
        JPEG_R,
        RAW
    }

    g1() {
    }

    public static g1 a(b bVar, a aVar) {
        return new C0629n(bVar, aVar, 0L);
    }

    public static g1 b(b bVar, a aVar, long j10) {
        return new C0629n(bVar, aVar, j10);
    }

    public static b e(int i10) {
        if (i10 == 35) {
            return b.YUV;
        }
        if (i10 == 256) {
            return b.JPEG;
        }
        if (i10 == 4101) {
            return b.JPEG_R;
        }
        return i10 == 32 ? b.RAW : b.PRIV;
    }

    public static g1 h(int i10, int i11, Size size, h1 h1Var) {
        b bVarE = e(i11);
        a aVar = a.NOT_SUPPORT;
        int iC = K.d.c(size);
        if (i10 == 1) {
            if (iC <= K.d.c(h1Var.i(i11))) {
                aVar = a.s720p;
            } else if (iC <= K.d.c(h1Var.g(i11))) {
                aVar = a.s1440p;
            }
        } else if (iC <= K.d.c(h1Var.b())) {
            aVar = a.VGA;
        } else if (iC <= K.d.c(h1Var.e())) {
            aVar = a.PREVIEW;
        } else if (iC <= K.d.c(h1Var.f())) {
            aVar = a.RECORD;
        } else if (iC <= K.d.c(h1Var.c(i11))) {
            aVar = a.MAXIMUM;
        } else {
            Size sizeK = h1Var.k(i11);
            if (sizeK != null && iC <= K.d.c(sizeK)) {
                aVar = a.ULTRA_MAXIMUM;
            }
        }
        return a(bVarE, aVar);
    }

    public abstract a c();

    public abstract b d();

    public abstract long f();

    public final boolean g(g1 g1Var) {
        return g1Var.c().d() <= c().d() && g1Var.d() == d();
    }
}
