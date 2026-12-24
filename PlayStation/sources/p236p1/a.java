package p236p1;

import G1.I;
import G1.InterfaceC0715p;
import G1.InterfaceC0716q;
import Z0.C1276u;
import Z1.f;
import p005a2.h;
import p037c1.C1774a;
import p054d2.r;
import p192m2.C2974b;
import p192m2.C2977e;
import p192m2.C2980h;
import p192m2.J;

/* JADX INFO: compiled from: BundledHlsMediaChunkExtractor.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final I f42247f = new I();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final InterfaceC0715p f42248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C1276u f42249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p037c1.I f42250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final r.a f42251d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f42252e;

    a(InterfaceC0715p interfaceC0715p, C1276u c1276u, p037c1.I i10, r.a aVar, boolean z10) {
        this.f42248a = interfaceC0715p;
        this.f42249b = c1276u;
        this.f42250c = i10;
        this.f42251d = aVar;
        this.f42252e = z10;
    }

    @Override // p236p1.f
    public boolean a(InterfaceC0716q interfaceC0716q) {
        return this.f42248a.g(interfaceC0716q, f42247f) == 0;
    }

    @Override // p236p1.f
    public void b(G1.r rVar) {
        this.f42248a.b(rVar);
    }

    @Override // p236p1.f
    public void c() {
        this.f42248a.c(0L, 0L);
    }

    @Override // p236p1.f
    public boolean d() {
        InterfaceC0715p interfaceC0715pD = this.f42248a.d();
        return (interfaceC0715pD instanceof C2980h) || (interfaceC0715pD instanceof C2974b) || (interfaceC0715pD instanceof C2977e) || (interfaceC0715pD instanceof f);
    }

    @Override // p236p1.f
    public boolean e() {
        InterfaceC0715p interfaceC0715pD = this.f42248a.d();
        return (interfaceC0715pD instanceof J) || (interfaceC0715pD instanceof h);
    }

    @Override // p236p1.f
    public f f() {
        InterfaceC0715p fVar;
        C1774a.h(!e());
        C1774a.i(this.f42248a.d() == this.f42248a, "Can't recreate wrapped extractors. Outer type: " + this.f42248a.getClass());
        InterfaceC0715p interfaceC0715p = this.f42248a;
        if (interfaceC0715p instanceof k) {
            fVar = new k(this.f42249b.f12327d, this.f42250c, this.f42251d, this.f42252e);
        } else if (interfaceC0715p instanceof C2980h) {
            fVar = new C2980h();
        } else if (interfaceC0715p instanceof C2974b) {
            fVar = new C2974b();
        } else if (interfaceC0715p instanceof C2977e) {
            fVar = new C2977e();
        } else {
            if (!(interfaceC0715p instanceof f)) {
                throw new IllegalStateException("Unexpected extractor type for recreation: " + this.f42248a.getClass().getSimpleName());
            }
            fVar = new f();
        }
        return new a(fVar, this.f42249b, this.f42250c, this.f42251d, this.f42252e);
    }
}
