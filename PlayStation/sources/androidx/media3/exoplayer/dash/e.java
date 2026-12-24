package androidx.media3.exoplayer.dash;

import Z0.C1276u;
import p037c1.S;
import p146j1.r;
import p356x1.b0;

/* JADX INFO: compiled from: EventSampleStream.java */
/* JADX INFO: loaded from: classes.dex */
final class e implements b0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C1276u f17729q;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long[] f17731v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f17732w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private p206n1.f f17733x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f17734y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f17735z;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final R1.c f17730u = new R1.c();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f17728A = -9223372036854775807L;

    public e(p206n1.f fVar, C1276u c1276u, boolean z10) {
        this.f17729q = c1276u;
        this.f17733x = fVar;
        this.f17731v = fVar.f40545b;
        d(fVar, z10);
    }

    public String b() {
        return this.f17733x.a();
    }

    public void c(long j10) {
        int iG = S.g(this.f17731v, j10, true, false);
        this.f17735z = iG;
        if (!this.f17732w || iG != this.f17731v.length) {
            j10 = -9223372036854775807L;
        }
        this.f17728A = j10;
    }

    public void d(p206n1.f fVar, boolean z10) {
        int i10 = this.f17735z;
        long j10 = i10 == 0 ? -9223372036854775807L : this.f17731v[i10 - 1];
        this.f17732w = z10;
        this.f17733x = fVar;
        long[] jArr = fVar.f40545b;
        this.f17731v = jArr;
        long j11 = this.f17728A;
        if (j11 != -9223372036854775807L) {
            c(j11);
        } else if (j10 != -9223372036854775807L) {
            this.f17735z = S.g(jArr, j10, false, false);
        }
    }

    @Override // p356x1.b0
    public int e(r rVar, p131i1.f fVar, int i10) {
        int i11 = this.f17735z;
        boolean z10 = i11 == this.f17731v.length;
        if (z10 && !this.f17732w) {
            fVar.q(4);
            return -4;
        }
        if ((i10 & 2) != 0 || !this.f17734y) {
            rVar.f37512b = this.f17729q;
            this.f17734y = true;
            return -5;
        }
        if (z10) {
            return -3;
        }
        if ((i10 & 1) == 0) {
            this.f17735z = i11 + 1;
        }
        if ((i10 & 4) == 0) {
            byte[] bArrA = this.f17730u.a(this.f17733x.f40544a[i11]);
            fVar.u(bArrA.length);
            fVar.f36815w.put(bArrA);
        }
        fVar.f36817y = this.f17731v[i11];
        fVar.q(1);
        return -4;
    }

    @Override // p356x1.b0
    public boolean g() {
        return true;
    }

    @Override // p356x1.b0
    public int o(long j10) {
        int iMax = Math.max(this.f17735z, S.g(this.f17731v, j10, true, false));
        int i10 = iMax - this.f17735z;
        this.f17735z = iMax;
        return i10;
    }

    @Override // p356x1.b0
    public void a() {
    }
}
