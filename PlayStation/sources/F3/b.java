package F3;

import android.graphics.PointF;
import p358x3.C3296k;
import p358x3.L;

/* JADX INFO: compiled from: CircleShape.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final E3.o<PointF, PointF> f2344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final E3.f f2345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f2346d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f2347e;

    public b(String str, E3.o<PointF, PointF> oVar, E3.f fVar, boolean z10, boolean z11) {
        this.f2343a = str;
        this.f2344b = oVar;
        this.f2345c = fVar;
        this.f2346d = z10;
        this.f2347e = z11;
    }

    @Override // F3.c
    public p388z3.c a(L l10, C3296k c3296k, G3.b bVar) {
        return new p388z3.f(l10, bVar, this);
    }

    public String b() {
        return this.f2343a;
    }

    public E3.o<PointF, PointF> c() {
        return this.f2344b;
    }

    public E3.f d() {
        return this.f2345c;
    }

    public boolean e() {
        return this.f2347e;
    }

    public boolean f() {
        return this.f2346d;
    }
}
