package p266r1;

import Z0.C1276u;
import android.graphics.Bitmap;
import androidx.media3.exoplayer.AbstractC1453d;
import androidx.media3.exoplayer.C1457h;
import androidx.media3.exoplayer.image.ImageOutput;
import androidx.media3.exoplayer.v0;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import p037c1.C1774a;
import p037c1.J;
import p146j1.r;

/* JADX INFO: compiled from: ImageRenderer.java */
/* JADX INFO: loaded from: classes.dex */
public class f extends AbstractC1453d {

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final c.a f45566K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final p131i1.f f45567L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private final ArrayDeque<a> f45568M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private boolean f45569N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private boolean f45570O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private a f45571P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private long f45572Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private long f45573R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private int f45574S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private int f45575T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private C1276u f45576U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private c f45577V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private p131i1.f f45578W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private ImageOutput f45579X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private Bitmap f45580Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private boolean f45581Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private b f45582a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private b f45583b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private int f45584c0;

    /* JADX INFO: compiled from: ImageRenderer.java */
    private static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f45585c = new a(-9223372036854775807L, -9223372036854775807L);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f45586a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f45587b;

        public a(long j10, long j11) {
            this.f45586a = j10;
            this.f45587b = j11;
        }
    }

    /* JADX INFO: compiled from: ImageRenderer.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f45588a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f45589b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Bitmap f45590c;

        public b(int i10, long j10) {
            this.f45588a = i10;
            this.f45589b = j10;
        }

        public long a() {
            return this.f45589b;
        }

        public Bitmap b() {
            return this.f45590c;
        }

        public int c() {
            return this.f45588a;
        }

        public boolean d() {
            return this.f45590c != null;
        }

        public void e(Bitmap bitmap) {
            this.f45590c = bitmap;
        }
    }

    public f(c.a aVar, ImageOutput imageOutput) {
        super(4);
        this.f45566K = aVar;
        this.f45579X = t0(imageOutput);
        this.f45567L = p131i1.f.x();
        this.f45571P = a.f45585c;
        this.f45568M = new ArrayDeque<>();
        this.f45573R = -9223372036854775807L;
        this.f45572Q = -9223372036854775807L;
        this.f45574S = 0;
        this.f45575T = 1;
    }

    private void A0() {
        this.f45578W = null;
        this.f45574S = 0;
        this.f45573R = -9223372036854775807L;
        c cVar = this.f45577V;
        if (cVar != null) {
            cVar.release();
            this.f45577V = null;
        }
    }

    private void B0(ImageOutput imageOutput) {
        this.f45579X = t0(imageOutput);
    }

    private boolean C0() {
        boolean z10 = getState() == 2;
        int i10 = this.f45575T;
        if (i10 == 0) {
            return z10;
        }
        if (i10 == 1) {
            return true;
        }
        if (i10 == 3) {
            return false;
        }
        throw new IllegalStateException();
    }

    private boolean p0(C1276u c1276u) {
        int iB = this.f45566K.b(c1276u);
        return iB == v0.B(4) || iB == v0.B(3);
    }

    private Bitmap q0(int i10) {
        C1774a.j(this.f45580Y);
        int width = this.f45580Y.getWidth() / ((C1276u) C1774a.j(this.f45576U)).f12320I;
        int height = this.f45580Y.getHeight() / ((C1276u) C1774a.j(this.f45576U)).f12321J;
        int i11 = this.f45576U.f12320I;
        return Bitmap.createBitmap(this.f45580Y, (i10 % i11) * width, (i10 / i11) * height, width, height);
    }

    private boolean r0(long j10, long j11) throws C1457h {
        if (this.f45580Y != null && this.f45582a0 == null) {
            return false;
        }
        if (this.f45575T == 0 && getState() != 2) {
            return false;
        }
        if (this.f45580Y == null) {
            C1774a.j(this.f45577V);
            e eVarA = this.f45577V.a();
            if (eVarA == null) {
                return false;
            }
            if (((e) C1774a.j(eVarA)).m()) {
                if (this.f45574S == 3) {
                    A0();
                    C1774a.j(this.f45576U);
                    u0();
                } else {
                    ((e) C1774a.j(eVarA)).t();
                    if (this.f45568M.isEmpty()) {
                        this.f45570O = true;
                    }
                }
                return false;
            }
            C1774a.k(eVarA.f45565x, "Non-EOS buffer came back from the decoder without bitmap.");
            this.f45580Y = eVarA.f45565x;
            ((e) C1774a.j(eVarA)).t();
        }
        if (!this.f45581Z || this.f45580Y == null || this.f45582a0 == null) {
            return false;
        }
        C1774a.j(this.f45576U);
        C1276u c1276u = this.f45576U;
        int i10 = c1276u.f12320I;
        boolean z10 = ((i10 == 1 && c1276u.f12321J == 1) || i10 == -1 || c1276u.f12321J == -1) ? false : true;
        if (!this.f45582a0.d()) {
            b bVar = this.f45582a0;
            bVar.e(z10 ? q0(bVar.c()) : (Bitmap) C1774a.j(this.f45580Y));
        }
        if (!z0(j10, j11, (Bitmap) C1774a.j(this.f45582a0.b()), this.f45582a0.a())) {
            return false;
        }
        y0(((b) C1774a.j(this.f45582a0)).a());
        this.f45575T = 3;
        if (!z10 || ((b) C1774a.j(this.f45582a0)).c() == (((C1276u) C1774a.j(this.f45576U)).f12321J * ((C1276u) C1774a.j(this.f45576U)).f12320I) - 1) {
            this.f45580Y = null;
        }
        this.f45582a0 = this.f45583b0;
        this.f45583b0 = null;
        return true;
    }

    private boolean s0(long j10) {
        if (this.f45581Z && this.f45582a0 != null) {
            return false;
        }
        r rVarV = V();
        c cVar = this.f45577V;
        if (cVar == null || this.f45574S == 3 || this.f45569N) {
            return false;
        }
        if (this.f45578W == null) {
            p131i1.f fVarE = cVar.e();
            this.f45578W = fVarE;
            if (fVarE == null) {
                return false;
            }
        }
        if (this.f45574S == 2) {
            C1774a.j(this.f45578W);
            this.f45578W.q(4);
            ((c) C1774a.j(this.f45577V)).b(this.f45578W);
            this.f45578W = null;
            this.f45574S = 3;
            return false;
        }
        int iM0 = m0(rVarV, this.f45578W, 0);
        if (iM0 == -5) {
            this.f45576U = (C1276u) C1774a.j(rVarV.f37512b);
            this.f45574S = 2;
            return true;
        }
        if (iM0 != -4) {
            if (iM0 == -3) {
                return false;
            }
            throw new IllegalStateException();
        }
        this.f45578W.v();
        boolean z10 = ((ByteBuffer) C1774a.j(this.f45578W.f36815w)).remaining() > 0 || ((p131i1.f) C1774a.j(this.f45578W)).m();
        if (z10) {
            ((c) C1774a.j(this.f45577V)).b((p131i1.f) C1774a.j(this.f45578W));
            this.f45584c0 = 0;
        }
        x0(j10, (p131i1.f) C1774a.j(this.f45578W));
        if (((p131i1.f) C1774a.j(this.f45578W)).m()) {
            this.f45569N = true;
            this.f45578W = null;
            return false;
        }
        this.f45573R = Math.max(this.f45573R, ((p131i1.f) C1774a.j(this.f45578W)).f36817y);
        if (z10) {
            this.f45578W = null;
        } else {
            ((p131i1.f) C1774a.j(this.f45578W)).j();
        }
        return !this.f45581Z;
    }

    private static ImageOutput t0(ImageOutput imageOutput) {
        return imageOutput == null ? ImageOutput.f18025a : imageOutput;
    }

    private void u0() throws C1457h {
        if (!p0(this.f45576U)) {
            throw R(new d("Provided decoder factory can't create decoder for format."), this.f45576U, 4005);
        }
        c cVar = this.f45577V;
        if (cVar != null) {
            cVar.release();
        }
        this.f45577V = this.f45566K.a();
    }

    private boolean v0(b bVar) {
        return ((C1276u) C1774a.j(this.f45576U)).f12320I == -1 || this.f45576U.f12321J == -1 || bVar.c() == (((C1276u) C1774a.j(this.f45576U)).f12321J * this.f45576U.f12320I) - 1;
    }

    private void w0(int i10) {
        this.f45575T = Math.min(this.f45575T, i10);
    }

    private void x0(long j10, p131i1.f fVar) {
        boolean z10 = true;
        if (fVar.m()) {
            this.f45581Z = true;
            return;
        }
        b bVar = new b(this.f45584c0, fVar.f36817y);
        this.f45583b0 = bVar;
        this.f45584c0++;
        if (!this.f45581Z) {
            long jA = bVar.a();
            boolean z11 = jA - 30000 <= j10 && j10 <= 30000 + jA;
            b bVar2 = this.f45582a0;
            boolean z12 = bVar2 != null && bVar2.a() <= j10 && j10 < jA;
            boolean zV0 = v0((b) C1774a.j(this.f45583b0));
            if (!z11 && !z12 && !zV0) {
                z10 = false;
            }
            this.f45581Z = z10;
            if (z12 && !z11) {
                return;
            }
        }
        this.f45582a0 = this.f45583b0;
        this.f45583b0 = null;
    }

    private void y0(long j10) {
        this.f45572Q = j10;
        while (!this.f45568M.isEmpty() && j10 >= this.f45568M.peek().f45586a) {
            this.f45571P = this.f45568M.removeFirst();
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC1453d, androidx.media3.exoplayer.s0.b
    public void G(int i10, Object obj) {
        if (i10 != 15) {
            super.G(i10, obj);
        } else {
            B0(obj instanceof ImageOutput ? (ImageOutput) obj : null);
        }
    }

    @Override // androidx.media3.exoplayer.v0
    public int b(C1276u c1276u) {
        return this.f45566K.b(c1276u);
    }

    @Override // androidx.media3.exoplayer.AbstractC1453d
    protected void b0() {
        this.f45576U = null;
        this.f45571P = a.f45585c;
        this.f45568M.clear();
        A0();
        this.f45579X.a();
    }

    @Override // androidx.media3.exoplayer.AbstractC1453d
    protected void c0(boolean z10, boolean z11) {
        this.f45575T = z11 ? 1 : 0;
    }

    @Override // androidx.media3.exoplayer.AbstractC1453d
    protected void e0(long j10, boolean z10) {
        w0(1);
        this.f45570O = false;
        this.f45569N = false;
        this.f45580Y = null;
        this.f45582a0 = null;
        this.f45583b0 = null;
        this.f45581Z = false;
        this.f45578W = null;
        c cVar = this.f45577V;
        if (cVar != null) {
            cVar.flush();
        }
        this.f45568M.clear();
    }

    @Override // androidx.media3.exoplayer.u0
    public boolean f() {
        return this.f45570O;
    }

    @Override // androidx.media3.exoplayer.AbstractC1453d
    protected void f0() {
        A0();
    }

    @Override // androidx.media3.exoplayer.u0
    public boolean g() {
        int i10 = this.f45575T;
        return i10 == 3 || (i10 == 0 && this.f45581Z);
    }

    @Override // androidx.media3.exoplayer.u0, androidx.media3.exoplayer.v0
    public String getName() {
        return "ImageRenderer";
    }

    @Override // androidx.media3.exoplayer.AbstractC1453d
    protected void h0() {
        A0();
        w0(1);
    }

    @Override // androidx.media3.exoplayer.u0
    public void k(long j10, long j11) throws C1457h {
        if (this.f45570O) {
            return;
        }
        if (this.f45576U == null) {
            r rVarV = V();
            this.f45567L.j();
            int iM0 = m0(rVarV, this.f45567L, 2);
            if (iM0 != -5) {
                if (iM0 == -4) {
                    C1774a.h(this.f45567L.m());
                    this.f45569N = true;
                    this.f45570O = true;
                    return;
                }
                return;
            }
            this.f45576U = (C1276u) C1774a.j(rVarV.f37512b);
            u0();
        }
        try {
            J.a("drainAndFeedDecoder");
            while (r0(j10, j11)) {
            }
            while (s0(j10)) {
            }
            J.b();
        } catch (d e10) {
            throw R(e10, null, 4003);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0026, code lost:
    
        if (r2 >= r5) goto L14;
     */
    @Override // androidx.media3.exoplayer.AbstractC1453d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void k0(Z0.C1276u[] r5, long r6, long r8, x1.D.b r10) {
        /*
            r4 = this;
            super.k0(r5, r6, r8, r10)
            r1.f$a r5 = r4.f45571P
            long r5 = r5.f45587b
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r5 == 0) goto L36
            java.util.ArrayDeque<r1.f$a> r5 = r4.f45568M
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L29
            long r5 = r4.f45573R
            int r7 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r7 == 0) goto L36
            long r2 = r4.f45572Q
            int r7 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r7 == 0) goto L29
            int r5 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r5 < 0) goto L29
            goto L36
        L29:
            java.util.ArrayDeque<r1.f$a> r5 = r4.f45568M
            r1.f$a r6 = new r1.f$a
            long r0 = r4.f45573R
            r6.<init>(r0, r8)
            r5.add(r6)
            goto L3d
        L36:
            r1.f$a r5 = new r1.f$a
            r5.<init>(r0, r8)
            r4.f45571P = r5
        L3d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p266r1.f.k0(Z0.u[], long, long, x1.D$b):void");
    }

    protected boolean z0(long j10, long j11, Bitmap bitmap, long j12) {
        long j13 = j12 - j10;
        if (!C0() && j13 >= 30000) {
            return false;
        }
        this.f45579X.onImageAvailable(j12 - this.f45571P.f45587b, bitmap);
        return true;
    }
}
