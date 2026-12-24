package p192m2;

import G1.C0701b;
import G1.I;
import G1.InterfaceC0715p;
import G1.InterfaceC0716q;
import G1.J;
import G1.r;
import G1.u;
import p037c1.C;

/* JADX INFO: renamed from: m2.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Ac3Extractor.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2974b implements InterfaceC0715p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u f39881d = new u() { // from class: m2.a
        @Override // G1.u
        public final InterfaceC0715p[] d() {
            return C2974b.e();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2975c f39882a = new C2975c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C f39883b = new C(2786);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f39884c;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ InterfaceC0715p[] e() {
        return new InterfaceC0715p[]{new C2974b()};
    }

    @Override // G1.InterfaceC0715p
    public void b(r rVar) {
        this.f39882a.d(rVar, new K.d(0, 1));
        rVar.g();
        rVar.o(new J.b(-9223372036854775807L));
    }

    @Override // G1.InterfaceC0715p
    public void c(long j10, long j11) {
        this.f39884c = false;
        this.f39882a.c();
    }

    @Override // G1.InterfaceC0715p
    public int g(InterfaceC0716q interfaceC0716q, I i10) {
        int i11 = interfaceC0716q.read(this.f39883b.e(), 0, 2786);
        if (i11 == -1) {
            return -1;
        }
        this.f39883b.U(0);
        this.f39883b.T(i11);
        if (!this.f39884c) {
            this.f39882a.f(0L, 4);
            this.f39884c = true;
        }
        this.f39882a.b(this.f39883b);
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
            interfaceC0716q.n(c10.e(), 0, 6);
            c10.U(0);
            if (c10.N() != 2935) {
                interfaceC0716q.i();
                i12++;
                if (i12 - i10 >= 8192) {
                    return false;
                }
                interfaceC0716q.f(i12);
                i11 = 0;
            } else {
                i11++;
                if (i11 >= 4) {
                    return true;
                }
                int iG2 = C0701b.g(c10.e());
                if (iG2 == -1) {
                    return false;
                }
                interfaceC0716q.f(iG2 - 6);
            }
        }
    }

    @Override // G1.InterfaceC0715p
    public void release() {
    }
}
