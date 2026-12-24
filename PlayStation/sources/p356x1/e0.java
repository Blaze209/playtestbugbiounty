package p356x1;

import Z0.A;
import Z0.Y;
import android.net.Uri;
import p037c1.C1774a;

/* JADX INFO: compiled from: SinglePeriodTimeline.java */
/* JADX INFO: loaded from: classes.dex */
public final class e0 extends Y {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Object f49018r = new Object();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final A f49019s = new A.c().c("SinglePeriodTimeline").i(Uri.EMPTY).a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f49020e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f49021f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f49022g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f49023h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f49024i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f49025j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f49026k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f49027l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f49028m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f49029n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Object f49030o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final A f49031p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final A.g f49032q;

    public e0(long j10, boolean z10, boolean z11, boolean z12, Object obj, A a10) {
        this(j10, j10, 0L, 0L, z10, z11, z12, obj, a10);
    }

    @Override // Z0.Y
    public int f(Object obj) {
        return f49018r.equals(obj) ? 0 : -1;
    }

    @Override // Z0.Y
    public Y.b k(int i10, Y.b bVar, boolean z10) {
        C1774a.c(i10, 0, 1);
        return bVar.v(null, z10 ? f49018r : null, 0, this.f49023h, -this.f49025j);
    }

    @Override // Z0.Y
    public int m() {
        return 1;
    }

    @Override // Z0.Y
    public Object q(int i10) {
        C1774a.c(i10, 0, 1);
        return f49018r;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002e A[PHI: r1
      0x002e: PHI (r1v2 long) = (r1v1 long), (r1v1 long), (r1v1 long), (r1v6 long) binds: [B:3:0x000d, B:5:0x0011, B:7:0x0017, B:12:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // Z0.Y
    public Y.d s(int i10, Y.d dVar, long j10) {
        long j11;
        C1774a.c(i10, 0, 1);
        long j12 = this.f49026k;
        boolean z10 = this.f49028m;
        if (!z10 || this.f49029n || j10 == 0) {
            j11 = j12;
        } else {
            long j13 = this.f49024i;
            if (j13 != -9223372036854775807L) {
                j12 += j10;
                if (j12 <= j13) {
                    j11 = j12;
                }
            }
            j11 = -9223372036854775807L;
        }
        return dVar.h(Y.d.f12017q, this.f49031p, this.f49030o, this.f49020e, this.f49021f, this.f49022g, this.f49027l, z10, this.f49032q, j11, this.f49024i, 0, 0, this.f49025j);
    }

    @Override // Z0.Y
    public int t() {
        return 1;
    }

    public e0(long j10, long j11, long j12, long j13, boolean z10, boolean z11, boolean z12, Object obj, A a10) {
        this(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, j10, j11, j12, j13, z10, z11, false, obj, a10, z12 ? a10.f11675d : null);
    }

    public e0(long j10, long j11, long j12, long j13, long j14, long j15, long j16, boolean z10, boolean z11, boolean z12, Object obj, A a10, A.g gVar) {
        this.f49020e = j10;
        this.f49021f = j11;
        this.f49022g = j12;
        this.f49023h = j13;
        this.f49024i = j14;
        this.f49025j = j15;
        this.f49026k = j16;
        this.f49027l = z10;
        this.f49028m = z11;
        this.f49029n = z12;
        this.f49030o = obj;
        this.f49031p = (A) C1774a.f(a10);
        this.f49032q = gVar;
    }
}
