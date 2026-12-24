package androidx.media3.exoplayer;

import T8.AbstractC1093y;
import android.os.SystemClock;
import java.util.List;

/* JADX INFO: compiled from: PlaybackInfo.java */
/* JADX INFO: loaded from: classes.dex */
final class r0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final x1.D.b f18081u = new x1.D.b(new Object());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z0.Y f18082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x1.D.b f18083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f18084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f18085d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f18086e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C1457h f18087f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f18088g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p356x1.m0 f18089h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final B1.G f18090i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List<Z0.H> f18091j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final x1.D.b f18092k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f18093l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f18094m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f18095n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Z0.M f18096o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f18097p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile long f18098q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile long f18099r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile long f18100s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile long f18101t;

    public r0(Z0.Y y10, x1.D.b bVar, long j10, long j11, int i10, C1457h c1457h, boolean z10, p356x1.m0 m0Var, B1.G g10, List<Z0.H> list, x1.D.b bVar2, boolean z11, int i11, int i12, Z0.M m10, long j12, long j13, long j14, long j15, boolean z12) {
        this.f18082a = y10;
        this.f18083b = bVar;
        this.f18084c = j10;
        this.f18085d = j11;
        this.f18086e = i10;
        this.f18087f = c1457h;
        this.f18088g = z10;
        this.f18089h = m0Var;
        this.f18090i = g10;
        this.f18091j = list;
        this.f18092k = bVar2;
        this.f18093l = z11;
        this.f18094m = i11;
        this.f18095n = i12;
        this.f18096o = m10;
        this.f18098q = j12;
        this.f18099r = j13;
        this.f18100s = j14;
        this.f18101t = j15;
        this.f18097p = z12;
    }

    public static r0 k(B1.G g10) {
        Z0.Y y10 = Z0.Y.f11991a;
        x1.D.b bVar = f18081u;
        return new r0(y10, bVar, -9223372036854775807L, 0L, 1, null, false, p356x1.m0.f49113d, g10, AbstractC1093y.z(), bVar, false, 1, 0, Z0.M.f11940d, 0L, 0L, 0L, 0L, false);
    }

    public static x1.D.b l() {
        return f18081u;
    }

    public r0 a() {
        return new r0(this.f18082a, this.f18083b, this.f18084c, this.f18085d, this.f18086e, this.f18087f, this.f18088g, this.f18089h, this.f18090i, this.f18091j, this.f18092k, this.f18093l, this.f18094m, this.f18095n, this.f18096o, this.f18098q, this.f18099r, m(), SystemClock.elapsedRealtime(), this.f18097p);
    }

    public r0 b(boolean z10) {
        return new r0(this.f18082a, this.f18083b, this.f18084c, this.f18085d, this.f18086e, this.f18087f, z10, this.f18089h, this.f18090i, this.f18091j, this.f18092k, this.f18093l, this.f18094m, this.f18095n, this.f18096o, this.f18098q, this.f18099r, this.f18100s, this.f18101t, this.f18097p);
    }

    public r0 c(x1.D.b bVar) {
        return new r0(this.f18082a, this.f18083b, this.f18084c, this.f18085d, this.f18086e, this.f18087f, this.f18088g, this.f18089h, this.f18090i, this.f18091j, bVar, this.f18093l, this.f18094m, this.f18095n, this.f18096o, this.f18098q, this.f18099r, this.f18100s, this.f18101t, this.f18097p);
    }

    public r0 d(x1.D.b bVar, long j10, long j11, long j12, long j13, p356x1.m0 m0Var, B1.G g10, List<Z0.H> list) {
        return new r0(this.f18082a, bVar, j11, j12, this.f18086e, this.f18087f, this.f18088g, m0Var, g10, list, this.f18092k, this.f18093l, this.f18094m, this.f18095n, this.f18096o, this.f18098q, j13, j10, SystemClock.elapsedRealtime(), this.f18097p);
    }

    public r0 e(boolean z10, int i10, int i11) {
        return new r0(this.f18082a, this.f18083b, this.f18084c, this.f18085d, this.f18086e, this.f18087f, this.f18088g, this.f18089h, this.f18090i, this.f18091j, this.f18092k, z10, i10, i11, this.f18096o, this.f18098q, this.f18099r, this.f18100s, this.f18101t, this.f18097p);
    }

    public r0 f(C1457h c1457h) {
        return new r0(this.f18082a, this.f18083b, this.f18084c, this.f18085d, this.f18086e, c1457h, this.f18088g, this.f18089h, this.f18090i, this.f18091j, this.f18092k, this.f18093l, this.f18094m, this.f18095n, this.f18096o, this.f18098q, this.f18099r, this.f18100s, this.f18101t, this.f18097p);
    }

    public r0 g(Z0.M m10) {
        return new r0(this.f18082a, this.f18083b, this.f18084c, this.f18085d, this.f18086e, this.f18087f, this.f18088g, this.f18089h, this.f18090i, this.f18091j, this.f18092k, this.f18093l, this.f18094m, this.f18095n, m10, this.f18098q, this.f18099r, this.f18100s, this.f18101t, this.f18097p);
    }

    public r0 h(int i10) {
        return new r0(this.f18082a, this.f18083b, this.f18084c, this.f18085d, i10, this.f18087f, this.f18088g, this.f18089h, this.f18090i, this.f18091j, this.f18092k, this.f18093l, this.f18094m, this.f18095n, this.f18096o, this.f18098q, this.f18099r, this.f18100s, this.f18101t, this.f18097p);
    }

    public r0 i(boolean z10) {
        return new r0(this.f18082a, this.f18083b, this.f18084c, this.f18085d, this.f18086e, this.f18087f, this.f18088g, this.f18089h, this.f18090i, this.f18091j, this.f18092k, this.f18093l, this.f18094m, this.f18095n, this.f18096o, this.f18098q, this.f18099r, this.f18100s, this.f18101t, z10);
    }

    public r0 j(Z0.Y y10) {
        return new r0(y10, this.f18083b, this.f18084c, this.f18085d, this.f18086e, this.f18087f, this.f18088g, this.f18089h, this.f18090i, this.f18091j, this.f18092k, this.f18093l, this.f18094m, this.f18095n, this.f18096o, this.f18098q, this.f18099r, this.f18100s, this.f18101t, this.f18097p);
    }

    public long m() {
        long j10;
        long j11;
        if (!n()) {
            return this.f18100s;
        }
        do {
            j10 = this.f18101t;
            j11 = this.f18100s;
        } while (j10 != this.f18101t);
        return p037c1.S.c1(p037c1.S.M1(j11) + ((long) ((SystemClock.elapsedRealtime() - j10) * this.f18096o.f11943a)));
    }

    public boolean n() {
        return this.f18086e == 3 && this.f18093l && this.f18095n == 0;
    }

    public void o(long j10) {
        this.f18100s = j10;
        this.f18101t = SystemClock.elapsedRealtime();
    }
}
