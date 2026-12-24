package F3;

import android.graphics.Path;
import p358x3.C3296k;
import p358x3.L;

/* JADX INFO: compiled from: ShapeFill.java */
/* JADX INFO: loaded from: classes.dex */
public class p implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f2444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path.FillType f2445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f2446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final E3.a f2447d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final E3.d f2448e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f2449f;

    public p(String str, boolean z10, Path.FillType fillType, E3.a aVar, E3.d dVar, boolean z11) {
        this.f2446c = str;
        this.f2444a = z10;
        this.f2445b = fillType;
        this.f2447d = aVar;
        this.f2448e = dVar;
        this.f2449f = z11;
    }

    @Override // F3.c
    public p388z3.c a(L l10, C3296k c3296k, G3.b bVar) {
        return new p388z3.g(l10, bVar, this);
    }

    public E3.a b() {
        return this.f2447d;
    }

    public Path.FillType c() {
        return this.f2445b;
    }

    public String d() {
        return this.f2446c;
    }

    public E3.d e() {
        return this.f2448e;
    }

    public boolean f() {
        return this.f2449f;
    }

    public String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.f2444a + '}';
    }
}
