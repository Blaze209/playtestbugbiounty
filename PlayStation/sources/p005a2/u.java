package p005a2;

import G1.InterfaceC0716q;
import p037c1.C;

/* JADX INFO: compiled from: TrackFragment.java */
/* JADX INFO: loaded from: classes.dex */
final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f13231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f13232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f13233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f13234d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13235e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f13236f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f13242l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public t f13244n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f13246p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f13247q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f13248r;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long[] f13237g = new long[0];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f13238h = new int[0];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f13239i = new int[0];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long[] f13240j = new long[0];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean[] f13241k = new boolean[0];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean[] f13243m = new boolean[0];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C f13245o = new C();

    public void a(InterfaceC0716q interfaceC0716q) {
        interfaceC0716q.readFully(this.f13245o.e(), 0, this.f13245o.g());
        this.f13245o.U(0);
        this.f13246p = false;
    }

    public void b(C c10) {
        c10.l(this.f13245o.e(), 0, this.f13245o.g());
        this.f13245o.U(0);
        this.f13246p = false;
    }

    public long c(int i10) {
        return this.f13240j[i10];
    }

    public void d(int i10) {
        this.f13245o.Q(i10);
        this.f13242l = true;
        this.f13246p = true;
    }

    public void e(int i10, int i11) {
        this.f13235e = i10;
        this.f13236f = i11;
        if (this.f13238h.length < i10) {
            this.f13237g = new long[i10];
            this.f13238h = new int[i10];
        }
        if (this.f13239i.length < i11) {
            int i12 = (i11 * 125) / 100;
            this.f13239i = new int[i12];
            this.f13240j = new long[i12];
            this.f13241k = new boolean[i12];
            this.f13243m = new boolean[i12];
        }
    }

    public void f() {
        this.f13235e = 0;
        this.f13247q = 0L;
        this.f13248r = false;
        this.f13242l = false;
        this.f13246p = false;
        this.f13244n = null;
    }

    public boolean g(int i10) {
        return this.f13242l && this.f13243m[i10];
    }
}
