package O1;

import G1.A;
import G1.J;
import G1.K;
import G1.O;
import G1.r;

/* JADX INFO: compiled from: StartOffsetExtractorOutput.java */
/* JADX INFO: loaded from: classes.dex */
public final class e implements r {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final long f6441q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final r f6442u;

    /* JADX INFO: compiled from: StartOffsetExtractorOutput.java */
    class a extends A {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ J f6443b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(J j10, J j11) {
            super(j10);
            this.f6443b = j11;
        }

        @Override // G1.A, G1.J
        public J.a j(long j10) {
            J.a aVarJ = this.f6443b.j(j10);
            K k10 = aVarJ.f2723a;
            K k11 = new K(k10.f2728a, k10.f2729b + e.this.f6441q);
            K k12 = aVarJ.f2724b;
            return new J.a(k11, new K(k12.f2728a, k12.f2729b + e.this.f6441q));
        }
    }

    public e(long j10, r rVar) {
        this.f6441q = j10;
        this.f6442u = rVar;
    }

    @Override // G1.r
    public O e(int i10, int i11) {
        return this.f6442u.e(i10, i11);
    }

    @Override // G1.r
    public void g() {
        this.f6442u.g();
    }

    @Override // G1.r
    public void o(J j10) {
        this.f6442u.o(new a(j10, j10));
    }
}
