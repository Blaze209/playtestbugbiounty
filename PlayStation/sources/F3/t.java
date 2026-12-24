package F3;

import p358x3.C3296k;
import p358x3.L;

/* JADX INFO: compiled from: ShapeTrimPath.java */
/* JADX INFO: loaded from: classes.dex */
public class t implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f2478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final E3.b f2479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final E3.b f2480d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final E3.b f2481e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f2482f;

    /* JADX INFO: compiled from: ShapeTrimPath.java */
    public enum a {
        SIMULTANEOUSLY,
        INDIVIDUALLY;

        public static a d(int i10) {
            if (i10 == 1) {
                return SIMULTANEOUSLY;
            }
            if (i10 == 2) {
                return INDIVIDUALLY;
            }
            throw new IllegalArgumentException("Unknown trim path type " + i10);
        }
    }

    public t(String str, a aVar, E3.b bVar, E3.b bVar2, E3.b bVar3, boolean z10) {
        this.f2477a = str;
        this.f2478b = aVar;
        this.f2479c = bVar;
        this.f2480d = bVar2;
        this.f2481e = bVar3;
        this.f2482f = z10;
    }

    @Override // F3.c
    public p388z3.c a(L l10, C3296k c3296k, G3.b bVar) {
        return new p388z3.u(bVar, this);
    }

    public E3.b b() {
        return this.f2480d;
    }

    public String c() {
        return this.f2477a;
    }

    public E3.b d() {
        return this.f2481e;
    }

    public E3.b e() {
        return this.f2479c;
    }

    public a f() {
        return this.f2478b;
    }

    public boolean g() {
        return this.f2482f;
    }

    public String toString() {
        return "Trim Path: {start: " + this.f2479c + ", end: " + this.f2480d + ", offset: " + this.f2481e + "}";
    }
}
