package androidx.media3.exoplayer.hls;

import p037c1.C1774a;
import p146j1.r;
import p356x1.b0;

/* JADX INFO: compiled from: HlsSampleStream.java */
/* JADX INFO: loaded from: classes.dex */
final class h implements b0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f17952q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final l f17953u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f17954v = -1;

    public h(l lVar, int i10) {
        this.f17953u = lVar;
        this.f17952q = i10;
    }

    private boolean c() {
        int i10 = this.f17954v;
        return (i10 == -1 || i10 == -3 || i10 == -2) ? false : true;
    }

    @Override // p356x1.b0
    public void a() throws p236p1.i {
        int i10 = this.f17954v;
        if (i10 == -2) {
            throw new p236p1.i(this.f17953u.t().b(this.f17952q).c(0).f12337n);
        }
        if (i10 == -1) {
            this.f17953u.W();
        } else if (i10 != -3) {
            this.f17953u.X(i10);
        }
    }

    public void b() {
        C1774a.a(this.f17954v == -1);
        this.f17954v = this.f17953u.z(this.f17952q);
    }

    public void d() {
        if (this.f17954v != -1) {
            this.f17953u.r0(this.f17952q);
            this.f17954v = -1;
        }
    }

    @Override // p356x1.b0
    public int e(r rVar, p131i1.f fVar, int i10) {
        if (this.f17954v == -3) {
            fVar.h(4);
            return -4;
        }
        if (c()) {
            return this.f17953u.g0(this.f17954v, rVar, fVar, i10);
        }
        return -3;
    }

    @Override // p356x1.b0
    public boolean g() {
        return this.f17954v == -3 || (c() && this.f17953u.R(this.f17954v));
    }

    @Override // p356x1.b0
    public int o(long j10) {
        if (c()) {
            return this.f17953u.q0(this.f17954v, j10);
        }
        return 0;
    }
}
