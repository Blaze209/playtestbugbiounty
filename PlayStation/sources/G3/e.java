package G3;

import E3.j;
import E3.k;
import E3.n;
import I3.C0740j;
import java.util.List;
import java.util.Locale;
import p358x3.C3296k;

/* JADX INFO: compiled from: Layer.java */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<F3.c> f3037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C3296k f3038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f3039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f3040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f3041e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f3042f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f3043g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<F3.i> f3044h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final n f3045i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f3046j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f3047k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f3048l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final float f3049m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final float f3050n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final float f3051o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final float f3052p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final j f3053q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final k f3054r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final E3.b f3055s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final List<L3.a<Float>> f3056t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final b f3057u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f3058v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final F3.a f3059w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final C0740j f3060x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final F3.h f3061y;

    /* JADX INFO: compiled from: Layer.java */
    public enum a {
        PRE_COMP,
        SOLID,
        IMAGE,
        NULL,
        SHAPE,
        TEXT,
        UNKNOWN
    }

    /* JADX INFO: compiled from: Layer.java */
    public enum b {
        NONE,
        ADD,
        INVERT,
        LUMA,
        LUMA_INVERTED,
        UNKNOWN
    }

    public e(List<F3.c> list, C3296k c3296k, String str, long j10, a aVar, long j11, String str2, List<F3.i> list2, n nVar, int i10, int i11, int i12, float f10, float f11, float f12, float f13, j jVar, k kVar, List<L3.a<Float>> list3, b bVar, E3.b bVar2, boolean z10, F3.a aVar2, C0740j c0740j, F3.h hVar) {
        this.f3037a = list;
        this.f3038b = c3296k;
        this.f3039c = str;
        this.f3040d = j10;
        this.f3041e = aVar;
        this.f3042f = j11;
        this.f3043g = str2;
        this.f3044h = list2;
        this.f3045i = nVar;
        this.f3046j = i10;
        this.f3047k = i11;
        this.f3048l = i12;
        this.f3049m = f10;
        this.f3050n = f11;
        this.f3051o = f12;
        this.f3052p = f13;
        this.f3053q = jVar;
        this.f3054r = kVar;
        this.f3056t = list3;
        this.f3057u = bVar;
        this.f3055s = bVar2;
        this.f3058v = z10;
        this.f3059w = aVar2;
        this.f3060x = c0740j;
        this.f3061y = hVar;
    }

    public F3.h a() {
        return this.f3061y;
    }

    public F3.a b() {
        return this.f3059w;
    }

    C3296k c() {
        return this.f3038b;
    }

    public C0740j d() {
        return this.f3060x;
    }

    public long e() {
        return this.f3040d;
    }

    List<L3.a<Float>> f() {
        return this.f3056t;
    }

    public a g() {
        return this.f3041e;
    }

    List<F3.i> h() {
        return this.f3044h;
    }

    b i() {
        return this.f3057u;
    }

    public String j() {
        return this.f3039c;
    }

    long k() {
        return this.f3042f;
    }

    float l() {
        return this.f3052p;
    }

    float m() {
        return this.f3051o;
    }

    public String n() {
        return this.f3043g;
    }

    List<F3.c> o() {
        return this.f3037a;
    }

    int p() {
        return this.f3048l;
    }

    int q() {
        return this.f3047k;
    }

    int r() {
        return this.f3046j;
    }

    float s() {
        return this.f3050n / this.f3038b.e();
    }

    j t() {
        return this.f3053q;
    }

    public String toString() {
        return z("");
    }

    k u() {
        return this.f3054r;
    }

    E3.b v() {
        return this.f3055s;
    }

    float w() {
        return this.f3049m;
    }

    n x() {
        return this.f3045i;
    }

    public boolean y() {
        return this.f3058v;
    }

    public String z(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(j());
        sb2.append("\n");
        e eVarT = this.f3038b.t(k());
        if (eVarT != null) {
            sb2.append("\t\tParents: ");
            sb2.append(eVarT.j());
            e eVarT2 = this.f3038b.t(eVarT.k());
            while (eVarT2 != null) {
                sb2.append("->");
                sb2.append(eVarT2.j());
                eVarT2 = this.f3038b.t(eVarT2.k());
            }
            sb2.append(str);
            sb2.append("\n");
        }
        if (!h().isEmpty()) {
            sb2.append(str);
            sb2.append("\tMasks: ");
            sb2.append(h().size());
            sb2.append("\n");
        }
        if (r() != 0 && q() != 0) {
            sb2.append(str);
            sb2.append("\tBackground: ");
            sb2.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(r()), Integer.valueOf(q()), Integer.valueOf(p())));
        }
        if (!this.f3037a.isEmpty()) {
            sb2.append(str);
            sb2.append("\tShapes:\n");
            for (F3.c cVar : this.f3037a) {
                sb2.append(str);
                sb2.append("\t\t");
                sb2.append(cVar);
                sb2.append("\n");
            }
        }
        return sb2.toString();
    }
}
