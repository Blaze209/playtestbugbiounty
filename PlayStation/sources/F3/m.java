package F3;

import p358x3.C3296k;
import p358x3.L;

/* JADX INFO: compiled from: Repeater.java */
/* JADX INFO: loaded from: classes.dex */
public class m implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final E3.b f2435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final E3.b f2436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final E3.n f2437d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f2438e;

    public m(String str, E3.b bVar, E3.b bVar2, E3.n nVar, boolean z10) {
        this.f2434a = str;
        this.f2435b = bVar;
        this.f2436c = bVar2;
        this.f2437d = nVar;
        this.f2438e = z10;
    }

    @Override // F3.c
    public p388z3.c a(L l10, C3296k c3296k, G3.b bVar) {
        return new p388z3.p(l10, bVar, this);
    }

    public E3.b b() {
        return this.f2435b;
    }

    public String c() {
        return this.f2434a;
    }

    public E3.b d() {
        return this.f2436c;
    }

    public E3.n e() {
        return this.f2437d;
    }

    public boolean f() {
        return this.f2438e;
    }
}
