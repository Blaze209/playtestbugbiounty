package p192m2;

import G1.O;
import Z0.C1276u;
import p037c1.C;
import p037c1.C1774a;

/* JADX INFO: compiled from: Id3Reader.java */
/* JADX INFO: loaded from: classes.dex */
public final class r implements InterfaceC2985m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private O f40102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f40103c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f40105e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f40106f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C f40101a = new C(10);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f40104d = -9223372036854775807L;

    @Override // p192m2.InterfaceC2985m
    public void b(C c10) {
        C1774a.j(this.f40102b);
        if (this.f40103c) {
            int iA = c10.a();
            int i10 = this.f40106f;
            if (i10 < 10) {
                int iMin = Math.min(iA, 10 - i10);
                System.arraycopy(c10.e(), c10.f(), this.f40101a.e(), this.f40106f, iMin);
                if (this.f40106f + iMin == 10) {
                    this.f40101a.U(0);
                    if (73 != this.f40101a.H() || 68 != this.f40101a.H() || 51 != this.f40101a.H()) {
                        p037c1.r.i("Id3Reader", "Discarding invalid ID3 tag");
                        this.f40103c = false;
                        return;
                    } else {
                        this.f40101a.V(3);
                        this.f40105e = this.f40101a.G() + 10;
                    }
                }
            }
            int iMin2 = Math.min(iA, this.f40105e - this.f40106f);
            this.f40102b.b(c10, iMin2);
            this.f40106f += iMin2;
        }
    }

    @Override // p192m2.InterfaceC2985m
    public void c() {
        this.f40103c = false;
        this.f40104d = -9223372036854775807L;
    }

    @Override // p192m2.InterfaceC2985m
    public void d(G1.r rVar, K.d dVar) {
        dVar.a();
        O oE = rVar.e(dVar.c(), 5);
        this.f40102b = oE;
        oE.f(new C1276u.b().a0(dVar.b()).o0("application/id3").K());
    }

    @Override // p192m2.InterfaceC2985m
    public void e(boolean z10) {
        int i10;
        C1774a.j(this.f40102b);
        if (this.f40103c && (i10 = this.f40105e) != 0 && this.f40106f == i10) {
            C1774a.h(this.f40104d != -9223372036854775807L);
            this.f40102b.a(this.f40104d, 1, this.f40105e, 0, null);
            this.f40103c = false;
        }
    }

    @Override // p192m2.InterfaceC2985m
    public void f(long j10, int i10) {
        if ((i10 & 4) == 0) {
            return;
        }
        this.f40103c = true;
        this.f40104d = j10;
        this.f40105e = 0;
        this.f40106f = 0;
    }
}
