package F3;

import android.graphics.PointF;
import p358x3.C3296k;
import p358x3.L;

/* JADX INFO: compiled from: PolystarShape.java */
/* JADX INFO: loaded from: classes.dex */
public class k implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f2415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final E3.b f2416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final E3.o<PointF, PointF> f2417d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final E3.b f2418e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final E3.b f2419f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final E3.b f2420g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final E3.b f2421h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final E3.b f2422i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f2423j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f2424k;

    /* JADX INFO: compiled from: PolystarShape.java */
    public enum a {
        STAR(1),
        POLYGON(2);


        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f2428q;

        a(int i10) {
            this.f2428q = i10;
        }

        public static a d(int i10) {
            for (a aVar : values()) {
                if (aVar.f2428q == i10) {
                    return aVar;
                }
            }
            return null;
        }
    }

    public k(String str, a aVar, E3.b bVar, E3.o<PointF, PointF> oVar, E3.b bVar2, E3.b bVar3, E3.b bVar4, E3.b bVar5, E3.b bVar6, boolean z10, boolean z11) {
        this.f2414a = str;
        this.f2415b = aVar;
        this.f2416c = bVar;
        this.f2417d = oVar;
        this.f2418e = bVar2;
        this.f2419f = bVar3;
        this.f2420g = bVar4;
        this.f2421h = bVar5;
        this.f2422i = bVar6;
        this.f2423j = z10;
        this.f2424k = z11;
    }

    @Override // F3.c
    public p388z3.c a(L l10, C3296k c3296k, G3.b bVar) {
        return new p388z3.n(l10, bVar, this);
    }

    public E3.b b() {
        return this.f2419f;
    }

    public E3.b c() {
        return this.f2421h;
    }

    public String d() {
        return this.f2414a;
    }

    public E3.b e() {
        return this.f2420g;
    }

    public E3.b f() {
        return this.f2422i;
    }

    public E3.b g() {
        return this.f2416c;
    }

    public E3.o<PointF, PointF> h() {
        return this.f2417d;
    }

    public E3.b i() {
        return this.f2418e;
    }

    public a j() {
        return this.f2415b;
    }

    public boolean k() {
        return this.f2423j;
    }

    public boolean l() {
        return this.f2424k;
    }
}
