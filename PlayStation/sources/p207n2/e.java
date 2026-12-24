package p207n2;

import G1.J;
import G1.K;
import p037c1.S;

/* JADX INFO: compiled from: WavSeekMap.java */
/* JADX INFO: loaded from: classes.dex */
final class e implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f40644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f40645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f40646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f40647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f40648e;

    public e(c cVar, int i10, long j10, long j11) {
        this.f40644a = cVar;
        this.f40645b = i10;
        this.f40646c = j10;
        long j12 = (j11 - j10) / ((long) cVar.f40639e);
        this.f40647d = j12;
        this.f40648e = b(j12);
    }

    private long b(long j10) {
        return S.r1(j10 * ((long) this.f40645b), 1000000L, this.f40644a.f40637c);
    }

    @Override // G1.J
    public boolean f() {
        return true;
    }

    @Override // G1.J
    public J.a j(long j10) {
        long jT = S.t((((long) this.f40644a.f40637c) * j10) / (((long) this.f40645b) * 1000000), 0L, this.f40647d - 1);
        long j11 = this.f40646c + (((long) this.f40644a.f40639e) * jT);
        long jB = b(jT);
        K k10 = new K(jB, j11);
        if (jB >= j10 || jT == this.f40647d - 1) {
            return new J.a(k10);
        }
        long j12 = jT + 1;
        return new J.a(k10, new K(b(j12), this.f40646c + (((long) this.f40644a.f40639e) * j12)));
    }

    @Override // G1.J
    public long l() {
        return this.f40648e;
    }
}
