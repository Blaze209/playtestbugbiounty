package F3;

import p358x3.C3296k;
import p358x3.L;

/* JADX INFO: compiled from: ShapePath.java */
/* JADX INFO: loaded from: classes.dex */
public class r implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final E3.h f2455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f2456d;

    public r(String str, int i10, E3.h hVar, boolean z10) {
        this.f2453a = str;
        this.f2454b = i10;
        this.f2455c = hVar;
        this.f2456d = z10;
    }

    @Override // F3.c
    public p388z3.c a(L l10, C3296k c3296k, G3.b bVar) {
        return new p388z3.r(l10, bVar, this);
    }

    public String b() {
        return this.f2453a;
    }

    public E3.h c() {
        return this.f2455c;
    }

    public boolean d() {
        return this.f2456d;
    }

    public String toString() {
        return "ShapePath{name=" + this.f2453a + ", index=" + this.f2454b + '}';
    }
}
