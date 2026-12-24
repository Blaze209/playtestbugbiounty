package E3;

import android.graphics.PointF;
import p358x3.C3296k;
import p358x3.L;

/* JADX INFO: compiled from: AnimatableTransform.java */
/* JADX INFO: loaded from: classes.dex */
public class n implements F3.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f2027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o<PointF, PointF> f2028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f2029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f2030d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f2031e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final b f2032f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b f2033g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final b f2034h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final b f2035i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f2036j;

    public n() {
        this(null, null, null, null, null, null, null, null, null);
    }

    @Override // F3.c
    public p388z3.c a(L l10, C3296k c3296k, G3.b bVar) {
        return null;
    }

    public A3.p b() {
        return new A3.p(this);
    }

    public e c() {
        return this.f2027a;
    }

    public b d() {
        return this.f2035i;
    }

    public d e() {
        return this.f2031e;
    }

    public o<PointF, PointF> f() {
        return this.f2028b;
    }

    public b g() {
        return this.f2030d;
    }

    public g h() {
        return this.f2029c;
    }

    public b i() {
        return this.f2032f;
    }

    public b j() {
        return this.f2033g;
    }

    public b k() {
        return this.f2034h;
    }

    public boolean l() {
        return this.f2036j;
    }

    public void m(boolean z10) {
        this.f2036j = z10;
    }

    public n(e eVar, o<PointF, PointF> oVar, g gVar, b bVar, d dVar, b bVar2, b bVar3, b bVar4, b bVar5) {
        this.f2036j = false;
        this.f2027a = eVar;
        this.f2028b = oVar;
        this.f2029c = gVar;
        this.f2030d = bVar;
        this.f2031e = dVar;
        this.f2034h = bVar2;
        this.f2035i = bVar3;
        this.f2032f = bVar4;
        this.f2033g = bVar5;
    }
}
