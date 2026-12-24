package p356x1;

import C1.j;
import C1.k;
import S8.h;
import T8.AbstractC1093y;
import Z0.A;
import Z0.C1276u;
import Z0.Y;
import android.net.Uri;
import p037c1.C1774a;
import p085f1.H;
import p085f1.InterfaceC2176g;
import p085f1.o;

/* JADX INFO: compiled from: SingleSampleMediaSource.java */
/* JADX INFO: loaded from: classes.dex */
public final class g0 extends AbstractC3261a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final o f49072A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final InterfaceC2176g.a f49073B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final C1276u f49074C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final long f49075D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final k f49076E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final boolean f49077F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final Y f49078G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final A f49079H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private H f49080I;

    /* JADX INFO: compiled from: SingleSampleMediaSource.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InterfaceC2176g.a f49081a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private k f49082b = new j();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f49083c = true;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Object f49084d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f49085e;

        public b(InterfaceC2176g.a aVar) {
            this.f49081a = (InterfaceC2176g.a) C1774a.f(aVar);
        }

        public g0 a(A.k kVar, long j10) {
            return new g0(this.f49085e, kVar, this.f49081a, j10, this.f49082b, this.f49083c, this.f49084d);
        }

        public b b(k kVar) {
            if (kVar == null) {
                kVar = new j();
            }
            this.f49082b = kVar;
            return this;
        }
    }

    @Override // p356x1.AbstractC3261a
    protected void D(H h10) {
        this.f49080I = h10;
        E(this.f49078G);
    }

    @Override // p356x1.D
    public C b(D.b bVar, C1.b bVar2, long j10) {
        return new f0(this.f49072A, this.f49073B, this.f49080I, this.f49074C, this.f49075D, this.f49076E, y(bVar), this.f49077F);
    }

    @Override // p356x1.D
    public void e(C c10) {
        ((f0) c10).o();
    }

    @Override // p356x1.D
    public A l() {
        return this.f49079H;
    }

    private g0(String str, A.k kVar, InterfaceC2176g.a aVar, long j10, k kVar2, boolean z10, Object obj) {
        this.f49073B = aVar;
        this.f49075D = j10;
        this.f49076E = kVar2;
        this.f49077F = z10;
        A a10 = new A.c().i(Uri.EMPTY).c(kVar.f11798a.toString()).g(AbstractC1093y.A(kVar)).h(obj).a();
        this.f49079H = a10;
        C1276u.b bVarC0 = new C1276u.b().o0((String) h.a(kVar.f11799b, "text/x-unknown")).e0(kVar.f11800c).q0(kVar.f11801d).m0(kVar.f11802e).c0(kVar.f11803f);
        String str2 = kVar.f11804g;
        this.f49074C = bVarC0.a0(str2 == null ? str : str2).K();
        this.f49072A = new o.b().i(kVar.f11798a).b(1).a();
        this.f49078G = new e0(j10, true, false, false, null, a10);
    }

    @Override // p356x1.AbstractC3261a
    protected void F() {
    }

    @Override // p356x1.D
    public void m() {
    }
}
