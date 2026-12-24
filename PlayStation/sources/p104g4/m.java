package p104g4;

import X3.h;

/* JADX INFO: compiled from: DownsampleStrategy.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f33838a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m f33839b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m f33840c = new e();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m f33841d = new c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final m f33842e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final m f33843f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final m f33844g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final h<m> f33845h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final boolean f33846i;

    /* JADX INFO: compiled from: DownsampleStrategy.java */
    private static class a extends m {
        a() {
        }

        @Override // p104g4.m
        public g a(int i10, int i11, int i12, int i13) {
            return g.QUALITY;
        }

        @Override // p104g4.m
        public float b(int i10, int i11, int i12, int i13) {
            int iMin = Math.min(i11 / i13, i10 / i12);
            if (iMin == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(iMin);
        }
    }

    /* JADX INFO: compiled from: DownsampleStrategy.java */
    private static class b extends m {
        b() {
        }

        @Override // p104g4.m
        public g a(int i10, int i11, int i12, int i13) {
            return g.MEMORY;
        }

        @Override // p104g4.m
        public float b(int i10, int i11, int i12, int i13) {
            int iCeil = (int) Math.ceil(Math.max(i11 / i13, i10 / i12));
            int iMax = Math.max(1, Integer.highestOneBit(iCeil));
            return 1.0f / (iMax << (iMax >= iCeil ? 0 : 1));
        }
    }

    /* JADX INFO: compiled from: DownsampleStrategy.java */
    private static class c extends m {
        c() {
        }

        @Override // p104g4.m
        public g a(int i10, int i11, int i12, int i13) {
            return b(i10, i11, i12, i13) == 1.0f ? g.QUALITY : m.f33840c.a(i10, i11, i12, i13);
        }

        @Override // p104g4.m
        public float b(int i10, int i11, int i12, int i13) {
            return Math.min(1.0f, m.f33840c.b(i10, i11, i12, i13));
        }
    }

    /* JADX INFO: compiled from: DownsampleStrategy.java */
    private static class d extends m {
        d() {
        }

        @Override // p104g4.m
        public g a(int i10, int i11, int i12, int i13) {
            return g.QUALITY;
        }

        @Override // p104g4.m
        public float b(int i10, int i11, int i12, int i13) {
            return Math.max(i12 / i10, i13 / i11);
        }
    }

    /* JADX INFO: compiled from: DownsampleStrategy.java */
    private static class e extends m {
        e() {
        }

        @Override // p104g4.m
        public g a(int i10, int i11, int i12, int i13) {
            return m.f33846i ? g.QUALITY : g.MEMORY;
        }

        @Override // p104g4.m
        public float b(int i10, int i11, int i12, int i13) {
            if (m.f33846i) {
                return Math.min(i12 / i10, i13 / i11);
            }
            int iMax = Math.max(i11 / i13, i10 / i12);
            if (iMax == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(iMax);
        }
    }

    /* JADX INFO: compiled from: DownsampleStrategy.java */
    private static class f extends m {
        f() {
        }

        @Override // p104g4.m
        public g a(int i10, int i11, int i12, int i13) {
            return g.QUALITY;
        }

        @Override // p104g4.m
        public float b(int i10, int i11, int i12, int i13) {
            return 1.0f;
        }
    }

    /* JADX INFO: compiled from: DownsampleStrategy.java */
    public enum g {
        MEMORY,
        QUALITY
    }

    static {
        d dVar = new d();
        f33842e = dVar;
        f33843f = new f();
        f33844g = dVar;
        f33845h = h.f("com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy", dVar);
        f33846i = true;
    }

    public abstract g a(int i10, int i11, int i12, int i13);

    public abstract float b(int i10, int i11, int i12, int i13);
}
