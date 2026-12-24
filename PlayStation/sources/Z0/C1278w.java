package Z0;

import p037c1.C1774a;

/* JADX INFO: renamed from: Z0.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FrameInfo.java */
/* JADX INFO: loaded from: classes.dex */
public class C1278w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1266j f12389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f12391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f12392d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f12393e;

    /* JADX INFO: renamed from: Z0.w$b */
    /* JADX INFO: compiled from: FrameInfo.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private C1266j f12394a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f12395b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f12396c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f12397d = 1.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f12398e;

        public b(C1266j c1266j, int i10, int i11) {
            this.f12394a = c1266j;
            this.f12395b = i10;
            this.f12396c = i11;
        }

        public C1278w a() {
            return new C1278w(this.f12394a, this.f12395b, this.f12396c, this.f12397d, this.f12398e);
        }

        public b b(float f10) {
            this.f12397d = f10;
            return this;
        }
    }

    private C1278w(C1266j c1266j, int i10, int i11, float f10, long j10) {
        C1774a.b(i10 > 0, "width must be positive, but is: " + i10);
        C1774a.b(i11 > 0, "height must be positive, but is: " + i11);
        this.f12389a = c1266j;
        this.f12390b = i10;
        this.f12391c = i11;
        this.f12392d = f10;
        this.f12393e = j10;
    }
}
