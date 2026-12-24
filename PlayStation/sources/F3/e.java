package F3;

import android.graphics.Path;
import p358x3.C3296k;
import p358x3.L;

/* JADX INFO: compiled from: GradientFill.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f2350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path.FillType f2351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final E3.c f2352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final E3.d f2353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final E3.f f2354e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final E3.f f2355f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f2356g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final E3.b f2357h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final E3.b f2358i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f2359j;

    public e(String str, g gVar, Path.FillType fillType, E3.c cVar, E3.d dVar, E3.f fVar, E3.f fVar2, E3.b bVar, E3.b bVar2, boolean z10) {
        this.f2350a = gVar;
        this.f2351b = fillType;
        this.f2352c = cVar;
        this.f2353d = dVar;
        this.f2354e = fVar;
        this.f2355f = fVar2;
        this.f2356g = str;
        this.f2357h = bVar;
        this.f2358i = bVar2;
        this.f2359j = z10;
    }

    @Override // F3.c
    public p388z3.c a(L l10, C3296k c3296k, G3.b bVar) {
        return new p388z3.h(l10, c3296k, bVar, this);
    }

    public E3.f b() {
        return this.f2355f;
    }

    public Path.FillType c() {
        return this.f2351b;
    }

    public E3.c d() {
        return this.f2352c;
    }

    public g e() {
        return this.f2350a;
    }

    public String f() {
        return this.f2356g;
    }

    public E3.d g() {
        return this.f2353d;
    }

    public E3.f h() {
        return this.f2354e;
    }

    public boolean i() {
        return this.f2359j;
    }
}
