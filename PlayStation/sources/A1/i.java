package A1;

import T8.AbstractC1093y;
import Z0.C1276u;
import Z0.I;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.exoplayer.AbstractC1453d;
import androidx.media3.exoplayer.v0;
import java.nio.ByteBuffer;
import java.util.Objects;
import p037c1.C1774a;
import p037c1.S;
import p054d2.k;
import p054d2.l;
import p054d2.o;
import p054d2.p;
import p146j1.r;
import p356x1.D;

/* JADX INFO: compiled from: TextRenderer.java */
/* JADX INFO: loaded from: classes.dex */
public final class i extends AbstractC1453d implements Handler.Callback {

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final p054d2.a f434K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final p131i1.f f435L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private a f436M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private final g f437N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private boolean f438O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private int f439P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private k f440Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private o f441R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private p f442S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private p f443T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private int f444U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private final Handler f445V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private final h f446W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private final r f447X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private boolean f448Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private boolean f449Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private C1276u f450a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private long f451b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private long f452c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private long f453d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private boolean f454e0;

    public i(h hVar, Looper looper) {
        this(hVar, looper, g.f432a);
    }

    private void A0() {
        z0();
        ((k) C1774a.f(this.f440Q)).release();
        this.f440Q = null;
        this.f439P = 0;
    }

    private void B0(long j10) {
        boolean zY0 = y0(j10);
        long jA = this.f436M.a(this.f452c0);
        if (jA == Long.MIN_VALUE && this.f448Y && !zY0) {
            this.f449Z = true;
        }
        if (jA != Long.MIN_VALUE && jA <= j10) {
            zY0 = true;
        }
        if (zY0) {
            AbstractC1093y<p021b1.a> abstractC1093yB = this.f436M.b(j10);
            long jD = this.f436M.d(j10);
            F0(new p021b1.d(abstractC1093yB, t0(jD)));
            this.f436M.e(jD);
        }
        this.f452c0 = j10;
    }

    private void C0(long j10) {
        boolean z10;
        this.f452c0 = j10;
        if (this.f443T == null) {
            ((k) C1774a.f(this.f440Q)).d(j10);
            try {
                this.f443T = ((k) C1774a.f(this.f440Q)).a();
            } catch (l e10) {
                u0(e10);
                return;
            }
        }
        if (getState() != 2) {
            return;
        }
        if (this.f442S != null) {
            long jS0 = s0();
            z10 = false;
            while (jS0 <= j10) {
                this.f444U++;
                jS0 = s0();
                z10 = true;
            }
        } else {
            z10 = false;
        }
        p pVar = this.f443T;
        if (pVar != null) {
            if (pVar.m()) {
                if (!z10 && s0() == Long.MAX_VALUE) {
                    if (this.f439P == 2) {
                        D0();
                    } else {
                        z0();
                        this.f449Z = true;
                    }
                }
            } else if (pVar.f36821u <= j10) {
                p pVar2 = this.f442S;
                if (pVar2 != null) {
                    pVar2.t();
                }
                this.f444U = pVar.b(j10);
                this.f442S = pVar;
                this.f443T = null;
                z10 = true;
            }
        }
        if (z10) {
            C1774a.f(this.f442S);
            F0(new p021b1.d(this.f442S.e(j10), t0(r0(j10))));
        }
        if (this.f439P == 2) {
            return;
        }
        while (!this.f448Y) {
            try {
                o oVarE = this.f441R;
                if (oVarE == null) {
                    oVarE = ((k) C1774a.f(this.f440Q)).e();
                    if (oVarE == null) {
                        return;
                    } else {
                        this.f441R = oVarE;
                    }
                }
                if (this.f439P == 1) {
                    oVarE.q(4);
                    ((k) C1774a.f(this.f440Q)).f(oVarE);
                    this.f441R = null;
                    this.f439P = 2;
                    return;
                }
                int iM0 = m0(this.f447X, oVarE, 0);
                if (iM0 == -4) {
                    if (oVarE.m()) {
                        this.f448Y = true;
                        this.f438O = false;
                    } else {
                        C1276u c1276u = this.f447X.f37512b;
                        if (c1276u == null) {
                            return;
                        }
                        oVarE.f30799C = c1276u.f12342s;
                        oVarE.v();
                        this.f438O &= !oVarE.o();
                    }
                    if (!this.f438O) {
                        ((k) C1774a.f(this.f440Q)).f(oVarE);
                        this.f441R = null;
                    }
                } else if (iM0 == -3) {
                    return;
                }
            } catch (l e11) {
                u0(e11);
                return;
            }
        }
    }

    private void D0() {
        A0();
        v0();
    }

    private void F0(p021b1.d dVar) {
        Handler handler = this.f445V;
        if (handler != null) {
            handler.obtainMessage(1, dVar).sendToTarget();
        } else {
            w0(dVar);
        }
    }

    private void p0() {
        C1774a.i(this.f454e0 || Objects.equals(this.f450a0.f12337n, "application/cea-608") || Objects.equals(this.f450a0.f12337n, "application/x-mp4-cea-608") || Objects.equals(this.f450a0.f12337n, "application/cea-708"), "Legacy decoding is disabled, can't handle " + this.f450a0.f12337n + " samples (expected application/x-media3-cues).");
    }

    private void q0() {
        F0(new p021b1.d(AbstractC1093y.z(), t0(this.f452c0)));
    }

    private long r0(long j10) {
        int iB = this.f442S.b(j10);
        if (iB == 0 || this.f442S.f() == 0) {
            return this.f442S.f36821u;
        }
        if (iB != -1) {
            return this.f442S.d(iB - 1);
        }
        p pVar = this.f442S;
        return pVar.d(pVar.f() - 1);
    }

    private long s0() {
        if (this.f444U == -1) {
            return Long.MAX_VALUE;
        }
        C1774a.f(this.f442S);
        if (this.f444U >= this.f442S.f()) {
            return Long.MAX_VALUE;
        }
        return this.f442S.d(this.f444U);
    }

    private long t0(long j10) {
        C1774a.h(j10 != -9223372036854775807L);
        C1774a.h(this.f451b0 != -9223372036854775807L);
        return j10 - this.f451b0;
    }

    private void u0(l lVar) {
        p037c1.r.e("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.f450a0, lVar);
        q0();
        D0();
    }

    private void v0() {
        this.f438O = true;
        k kVarC = this.f437N.c((C1276u) C1774a.f(this.f450a0));
        this.f440Q = kVarC;
        kVarC.c(X());
    }

    private void w0(p021b1.d dVar) {
        this.f446W.u(dVar.f21783a);
        this.f446W.g(dVar);
    }

    private static boolean x0(C1276u c1276u) {
        return Objects.equals(c1276u.f12337n, "application/x-media3-cues");
    }

    private boolean y0(long j10) {
        if (this.f448Y || m0(this.f447X, this.f435L, 0) != -4) {
            return false;
        }
        if (this.f435L.m()) {
            this.f448Y = true;
            return false;
        }
        this.f435L.v();
        ByteBuffer byteBuffer = (ByteBuffer) C1774a.f(this.f435L.f36815w);
        p054d2.d dVarA = this.f434K.a(this.f435L.f36817y, byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.limit());
        this.f435L.j();
        return this.f436M.c(dVarA, j10);
    }

    private void z0() {
        this.f441R = null;
        this.f444U = -1;
        p pVar = this.f442S;
        if (pVar != null) {
            pVar.t();
            this.f442S = null;
        }
        p pVar2 = this.f443T;
        if (pVar2 != null) {
            pVar2.t();
            this.f443T = null;
        }
    }

    public void E0(long j10) {
        C1774a.h(N());
        this.f453d0 = j10;
    }

    @Override // androidx.media3.exoplayer.v0
    public int b(C1276u c1276u) {
        if (x0(c1276u) || this.f437N.b(c1276u)) {
            return v0.B(c1276u.f12322K == 0 ? 4 : 2);
        }
        return I.r(c1276u.f12337n) ? v0.B(1) : v0.B(0);
    }

    @Override // androidx.media3.exoplayer.AbstractC1453d
    protected void b0() {
        this.f450a0 = null;
        this.f453d0 = -9223372036854775807L;
        q0();
        this.f451b0 = -9223372036854775807L;
        this.f452c0 = -9223372036854775807L;
        if (this.f440Q != null) {
            A0();
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC1453d
    protected void e0(long j10, boolean z10) {
        this.f452c0 = j10;
        a aVar = this.f436M;
        if (aVar != null) {
            aVar.clear();
        }
        q0();
        this.f448Y = false;
        this.f449Z = false;
        this.f453d0 = -9223372036854775807L;
        C1276u c1276u = this.f450a0;
        if (c1276u == null || x0(c1276u)) {
            return;
        }
        if (this.f439P != 0) {
            D0();
            return;
        }
        z0();
        k kVar = (k) C1774a.f(this.f440Q);
        kVar.flush();
        kVar.c(X());
    }

    @Override // androidx.media3.exoplayer.u0
    public boolean f() {
        return this.f449Z;
    }

    @Override // androidx.media3.exoplayer.u0
    public boolean g() {
        return true;
    }

    @Override // androidx.media3.exoplayer.u0, androidx.media3.exoplayer.v0
    public String getName() {
        return "TextRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        w0((p021b1.d) message.obj);
        return true;
    }

    @Override // androidx.media3.exoplayer.u0
    public void k(long j10, long j11) {
        if (N()) {
            long j12 = this.f453d0;
            if (j12 != -9223372036854775807L && j10 >= j12) {
                z0();
                this.f449Z = true;
            }
        }
        if (this.f449Z) {
            return;
        }
        if (x0((C1276u) C1774a.f(this.f450a0))) {
            C1774a.f(this.f436M);
            B0(j10);
        } else {
            p0();
            C0(j10);
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC1453d
    protected void k0(C1276u[] c1276uArr, long j10, long j11, D.b bVar) {
        this.f451b0 = j11;
        C1276u c1276u = c1276uArr[0];
        this.f450a0 = c1276u;
        if (x0(c1276u)) {
            this.f436M = this.f450a0.f12319H == 1 ? new e() : new f();
            return;
        }
        p0();
        if (this.f440Q != null) {
            this.f439P = 1;
        } else {
            v0();
        }
    }

    public i(h hVar, Looper looper, g gVar) {
        super(3);
        this.f446W = (h) C1774a.f(hVar);
        this.f445V = looper == null ? null : S.C(looper, this);
        this.f437N = gVar;
        this.f434K = new p054d2.a();
        this.f435L = new p131i1.f(1);
        this.f447X = new r();
        this.f453d0 = -9223372036854775807L;
        this.f451b0 = -9223372036854775807L;
        this.f452c0 = -9223372036854775807L;
        this.f454e0 = false;
    }
}
