package p192m2;

import G1.C0702c;
import G1.I;
import G1.InterfaceC0715p;
import G1.InterfaceC0716q;
import G1.J;
import G1.r;
import G1.u;
import p037c1.C;

/* JADX INFO: renamed from: m2.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Ac4Extractor.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2977e implements InterfaceC0715p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u f39898d = new u() { // from class: m2.d
        @Override // G1.u
        public final InterfaceC0715p[] d() {
            return C2977e.e();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2978f f39899a = new C2978f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C f39900b = new C(16384);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f39901c;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ InterfaceC0715p[] e() {
        return new InterfaceC0715p[]{new C2977e()};
    }

    @Override // G1.InterfaceC0715p
    public void b(r rVar) {
        this.f39899a.d(rVar, new K.d(0, 1));
        rVar.g();
        rVar.o(new J.b(-9223372036854775807L));
    }

    @Override // G1.InterfaceC0715p
    public void c(long j10, long j11) {
        this.f39901c = false;
        this.f39899a.c();
    }

    @Override // G1.InterfaceC0715p
    public int g(InterfaceC0716q interfaceC0716q, I i10) {
        int i11 = interfaceC0716q.read(this.f39900b.e(), 0, 16384);
        if (i11 == -1) {
            return -1;
        }
        this.f39900b.U(0);
        this.f39900b.T(i11);
        if (!this.f39901c) {
            this.f39899a.f(0L, 4);
            this.f39901c = true;
        }
        this.f39899a.b(this.f39900b);
        return 0;
    }

    @Override // G1.InterfaceC0715p
    public boolean h(InterfaceC0716q interfaceC0716q) {
        C c10 = new C(10);
        int i10 = 0;
        while (true) {
            interfaceC0716q.n(c10.e(), 0, 10);
            c10.U(0);
            if (c10.K() != 4801587) {
                break;
            }
            c10.V(3);
            int iG = c10.G();
            i10 += iG + 10;
            interfaceC0716q.f(iG);
        }
        interfaceC0716q.i();
        interfaceC0716q.f(i10);
        int i11 = 0;
        int i12 = i10;
        while (true) {
            interfaceC0716q.n(c10.e(), 0, 7);
            c10.U(0);
            int iN = c10.N();
            if (iN == 44096 || iN == 44097) {
                i11++;
                if (i11 >= 4) {
                    return true;
                }
                int iE = C0702c.e(c10.e(), iN);
                if (iE == -1) {
                    return false;
                }
                interfaceC0716q.f(iE - 7);
            } else {
                interfaceC0716q.i();
                i12++;
                if (i12 - i10 >= 8192) {
                    return false;
                }
                interfaceC0716q.f(i12);
                i11 = 0;
            }
        }
    }

    @Override // G1.InterfaceC0715p
    public void release() {
    }
}
