package X2;

import kotlin.Metadata;
import p148j3.Size;

/* JADX INFO: renamed from: X2.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DecodeUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ7\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ7\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J7\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J7\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001c\u001a\u00020\u0004*\u00020\u001b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"LX2/h;", "", "<init>", "()V", "", "srcWidth", "srcHeight", "dstWidth", "dstHeight", "Lj3/f;", "scale", "a", "(IIIILj3/f;)I", "", "d", "(IIIILj3/f;)D", "", "e", "(FFFFLj3/f;)F", "c", "(DDDDLj3/f;)D", "Lj3/g;", "targetSize", "maxSize", "Lp3/p;", "b", "(IILj3/g;Lj3/f;Lj3/g;)J", "Lj3/a;", "f", "(Lj3/a;Lj3/f;)I", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C1199h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1199h f10635a = new C1199h();

    /* JADX INFO: renamed from: X2.h$a */
    /* JADX INFO: compiled from: DecodeUtils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10636a;

        static {
            int[] iArr = new int[p148j3.f.values().length];
            try {
                iArr[p148j3.f.FILL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p148j3.f.FIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f10636a = iArr;
        }
    }

    private C1199h() {
    }

    public static final int a(int srcWidth, int srcHeight, int dstWidth, int dstHeight, p148j3.f scale) {
        int iMin;
        int iHighestOneBit = Integer.highestOneBit(srcWidth / dstWidth);
        int iHighestOneBit2 = Integer.highestOneBit(srcHeight / dstHeight);
        int i10 = a.f10636a[scale.ordinal()];
        if (i10 == 1) {
            iMin = Math.min(iHighestOneBit, iHighestOneBit2);
        } else {
            if (i10 != 2) {
                throw new p262qc.l();
            }
            iMin = Math.max(iHighestOneBit, iHighestOneBit2);
        }
        return Lc.g.d(iMin, 1);
    }

    public static final long b(int srcWidth, int srcHeight, Size targetSize, p148j3.f scale, Size maxSize) {
        if (!p148j3.h.b(targetSize)) {
            C1199h c1199h = f10635a;
            int iF = c1199h.f(targetSize.getWidth(), scale);
            srcHeight = c1199h.f(targetSize.getHeight(), scale);
            srcWidth = iF;
        }
        if ((maxSize.getWidth() instanceof p148j3.a.C0423a) && !p238p3.E.m(srcWidth)) {
            srcWidth = Lc.g.h(srcWidth, ((p148j3.a.C0423a) maxSize.getWidth()).getPx());
        }
        if ((maxSize.getHeight() instanceof p148j3.a.C0423a) && !p238p3.E.m(srcHeight)) {
            srcHeight = Lc.g.h(srcHeight, ((p148j3.a.C0423a) maxSize.getHeight()).getPx());
        }
        return p238p3.p.a(srcWidth, srcHeight);
    }

    public static final double c(double srcWidth, double srcHeight, double dstWidth, double dstHeight, p148j3.f scale) {
        double d10 = dstWidth / srcWidth;
        double d11 = dstHeight / srcHeight;
        int i10 = a.f10636a[scale.ordinal()];
        if (i10 == 1) {
            return Math.max(d10, d11);
        }
        if (i10 == 2) {
            return Math.min(d10, d11);
        }
        throw new p262qc.l();
    }

    public static final double d(int srcWidth, int srcHeight, int dstWidth, int dstHeight, p148j3.f scale) {
        double d10 = ((double) dstWidth) / ((double) srcWidth);
        double d11 = ((double) dstHeight) / ((double) srcHeight);
        int i10 = a.f10636a[scale.ordinal()];
        if (i10 == 1) {
            return Math.max(d10, d11);
        }
        if (i10 == 2) {
            return Math.min(d10, d11);
        }
        throw new p262qc.l();
    }

    public static final float e(float srcWidth, float srcHeight, float dstWidth, float dstHeight, p148j3.f scale) {
        float f10 = dstWidth / srcWidth;
        float f11 = dstHeight / srcHeight;
        int i10 = a.f10636a[scale.ordinal()];
        if (i10 == 1) {
            return Math.max(f10, f11);
        }
        if (i10 == 2) {
            return Math.min(f10, f11);
        }
        throw new p262qc.l();
    }

    private final int f(p148j3.a aVar, p148j3.f fVar) {
        if (aVar instanceof p148j3.a.C0423a) {
            return ((p148j3.a.C0423a) aVar).getPx();
        }
        int i10 = a.f10636a[fVar.ordinal()];
        if (i10 == 1) {
            return Integer.MIN_VALUE;
        }
        if (i10 == 2) {
            return Integer.MAX_VALUE;
        }
        throw new p262qc.l();
    }
}
