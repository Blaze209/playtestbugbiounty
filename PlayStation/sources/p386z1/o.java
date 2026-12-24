package p386z1;

import G1.C0708i;
import G1.O;
import Z0.C1276u;
import p085f1.InterfaceC2176g;
import p085f1.n;

/* JADX INFO: compiled from: SingleSampleMediaChunk.java */
/* JADX INFO: loaded from: classes.dex */
public final class o extends a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f50457o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final C1276u f50458p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f50459q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f50460r;

    public o(InterfaceC2176g interfaceC2176g, p085f1.o oVar, C1276u c1276u, int i10, Object obj, long j10, long j11, long j12, int i11, C1276u c1276u2) {
        super(interfaceC2176g, oVar, c1276u, i10, obj, j10, j11, -9223372036854775807L, -9223372036854775807L, j12);
        this.f50457o = i11;
        this.f50458p = c1276u2;
    }

    @Override // C1.l.e
    public void b() {
        c cVarJ = j();
        cVarJ.b(0L);
        O oE = cVarJ.e(0, this.f50457o);
        oE.f(this.f50458p);
        try {
            long jA = this.f50412i.a(this.f50405b.e(this.f50459q));
            if (jA != -1) {
                jA += this.f50459q;
            }
            C0708i c0708i = new C0708i(this.f50412i, this.f50459q, jA);
            for (int iD = 0; iD != -1; iD = oE.d(c0708i, Integer.MAX_VALUE, true)) {
                this.f50459q += (long) iD;
            }
            oE.a(this.f50410g, 1, (int) this.f50459q, 0, null);
            n.a(this.f50412i);
            this.f50460r = true;
        } catch (Throwable th) {
            n.a(this.f50412i);
            throw th;
        }
    }

    @Override // p386z1.m
    public boolean h() {
        return this.f50460r;
    }

    @Override // C1.l.e
    public void c() {
    }
}
