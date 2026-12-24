package F3;

import android.graphics.PointF;
import p358x3.C3296k;
import p358x3.L;

/* JADX INFO: compiled from: RectangleShape.java */
/* JADX INFO: loaded from: classes.dex */
public class l implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final E3.o<PointF, PointF> f2430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final E3.o<PointF, PointF> f2431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final E3.b f2432d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f2433e;

    public l(String str, E3.o<PointF, PointF> oVar, E3.o<PointF, PointF> oVar2, E3.b bVar, boolean z10) {
        this.f2429a = str;
        this.f2430b = oVar;
        this.f2431c = oVar2;
        this.f2432d = bVar;
        this.f2433e = z10;
    }

    @Override // F3.c
    public p388z3.c a(L l10, C3296k c3296k, G3.b bVar) {
        return new p388z3.o(l10, bVar, this);
    }

    public E3.b b() {
        return this.f2432d;
    }

    public String c() {
        return this.f2429a;
    }

    public E3.o<PointF, PointF> d() {
        return this.f2430b;
    }

    public E3.o<PointF, PointF> e() {
        return this.f2431c;
    }

    public boolean f() {
        return this.f2433e;
    }

    public String toString() {
        return "RectangleShape{position=" + this.f2430b + ", size=" + this.f2431c + '}';
    }
}
