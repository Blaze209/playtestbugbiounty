package p022b2;

import G1.I;
import G1.InterfaceC0715p;
import G1.InterfaceC0716q;
import G1.O;
import G1.r;
import G1.u;
import Z0.J;
import p037c1.C;
import p037c1.C1774a;

/* JADX INFO: compiled from: OggExtractor.java */
/* JADX INFO: loaded from: classes.dex */
public class d implements InterfaceC0715p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u f21819d = new u() { // from class: b2.c
        @Override // G1.u
        public final InterfaceC0715p[] d() {
            return d.e();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private r f21820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private i f21821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f21822c;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ InterfaceC0715p[] e() {
        return new InterfaceC0715p[]{new d()};
    }

    private static C f(C c10) {
        c10.U(0);
        return c10;
    }

    private boolean j(InterfaceC0716q interfaceC0716q) {
        f fVar = new f();
        if (fVar.a(interfaceC0716q, true) && (fVar.f21829b & 2) == 2) {
            int iMin = Math.min(fVar.f21836i, 8);
            C c10 = new C(iMin);
            interfaceC0716q.n(c10.e(), 0, iMin);
            if (b.p(f(c10))) {
                this.f21821b = new b();
            } else if (j.r(f(c10))) {
                this.f21821b = new j();
            } else if (h.o(f(c10))) {
                this.f21821b = new h();
            }
            return true;
        }
        return false;
    }

    @Override // G1.InterfaceC0715p
    public void b(r rVar) {
        this.f21820a = rVar;
    }

    @Override // G1.InterfaceC0715p
    public void c(long j10, long j11) {
        i iVar = this.f21821b;
        if (iVar != null) {
            iVar.m(j10, j11);
        }
    }

    @Override // G1.InterfaceC0715p
    public int g(InterfaceC0716q interfaceC0716q, I i10) throws J {
        C1774a.j(this.f21820a);
        if (this.f21821b == null) {
            if (!j(interfaceC0716q)) {
                throw J.a("Failed to determine bitstream type", null);
            }
            interfaceC0716q.i();
        }
        if (!this.f21822c) {
            O oE = this.f21820a.e(0, 1);
            this.f21820a.g();
            this.f21821b.d(this.f21820a, oE);
            this.f21822c = true;
        }
        return this.f21821b.g(interfaceC0716q, i10);
    }

    @Override // G1.InterfaceC0715p
    public boolean h(InterfaceC0716q interfaceC0716q) {
        try {
            return j(interfaceC0716q);
        } catch (J unused) {
            return false;
        }
    }

    @Override // G1.InterfaceC0715p
    public void release() {
    }
}
