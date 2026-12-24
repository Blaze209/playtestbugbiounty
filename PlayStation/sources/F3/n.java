package F3;

import p358x3.C3296k;
import p358x3.L;

/* JADX INFO: compiled from: RoundedCorners.java */
/* JADX INFO: loaded from: classes.dex */
public class n implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final E3.o<Float, Float> f2440b;

    public n(String str, E3.o<Float, Float> oVar) {
        this.f2439a = str;
        this.f2440b = oVar;
    }

    @Override // F3.c
    public p388z3.c a(L l10, C3296k c3296k, G3.b bVar) {
        return new p388z3.q(l10, bVar, this);
    }

    public E3.o<Float, Float> b() {
        return this.f2440b;
    }

    public String c() {
        return this.f2439a;
    }
}
