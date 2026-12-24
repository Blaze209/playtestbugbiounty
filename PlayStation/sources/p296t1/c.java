package p296t1;

import P1.a;
import P1.b;
import Z0.C1276u;
import Z0.H;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.exoplayer.AbstractC1453d;
import androidx.media3.exoplayer.v0;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import p037c1.C1774a;
import p037c1.S;
import p146j1.r;
import p356x1.D;

/* JADX INFO: compiled from: MetadataRenderer.java */
/* JADX INFO: loaded from: classes.dex */
public final class c extends AbstractC1453d implements Handler.Callback {

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final a f46577K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final b f46578L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private final Handler f46579M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private final b f46580N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private final boolean f46581O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private a f46582P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private boolean f46583Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private boolean f46584R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private long f46585S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private H f46586T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private long f46587U;

    public c(b bVar, Looper looper) {
        this(bVar, looper, a.f46576a);
    }

    private void p0(H h10, List<H.b> list) {
        for (int i10 = 0; i10 < h10.i(); i10++) {
            C1276u c1276uH = h10.g(i10).h();
            if (c1276uH == null || !this.f46577K.b(c1276uH)) {
                list.add(h10.g(i10));
            } else {
                a aVarC = this.f46577K.c(c1276uH);
                byte[] bArr = (byte[]) C1774a.f(h10.g(i10).u());
                this.f46580N.j();
                this.f46580N.u(bArr.length);
                ((ByteBuffer) S.l(this.f46580N.f36815w)).put(bArr);
                this.f46580N.v();
                H hA = aVarC.a(this.f46580N);
                if (hA != null) {
                    p0(hA, list);
                }
            }
        }
    }

    private long q0(long j10) {
        C1774a.h(j10 != -9223372036854775807L);
        C1774a.h(this.f46587U != -9223372036854775807L);
        return j10 - this.f46587U;
    }

    private void r0(H h10) {
        Handler handler = this.f46579M;
        if (handler != null) {
            handler.obtainMessage(1, h10).sendToTarget();
        } else {
            s0(h10);
        }
    }

    private void s0(H h10) {
        this.f46578L.A(h10);
    }

    private boolean t0(long j10) {
        boolean z10;
        H h10 = this.f46586T;
        if (h10 == null || (!this.f46581O && h10.f11919u > q0(j10))) {
            z10 = false;
        } else {
            r0(this.f46586T);
            this.f46586T = null;
            z10 = true;
        }
        if (this.f46583Q && this.f46586T == null) {
            this.f46584R = true;
        }
        return z10;
    }

    private void u0() {
        if (this.f46583Q || this.f46586T != null) {
            return;
        }
        this.f46580N.j();
        r rVarV = V();
        int iM0 = m0(rVarV, this.f46580N, 0);
        if (iM0 != -4) {
            if (iM0 == -5) {
                this.f46585S = ((C1276u) C1774a.f(rVarV.f37512b)).f12342s;
                return;
            }
            return;
        }
        if (this.f46580N.m()) {
            this.f46583Q = true;
            return;
        }
        if (this.f46580N.f36817y >= X()) {
            b bVar = this.f46580N;
            bVar.f6908C = this.f46585S;
            bVar.v();
            H hA = ((a) S.l(this.f46582P)).a(this.f46580N);
            if (hA != null) {
                ArrayList arrayList = new ArrayList(hA.i());
                p0(hA, arrayList);
                if (arrayList.isEmpty()) {
                    return;
                }
                this.f46586T = new H(q0(this.f46580N.f36817y), arrayList);
            }
        }
    }

    @Override // androidx.media3.exoplayer.v0
    public int b(C1276u c1276u) {
        if (this.f46577K.b(c1276u)) {
            return v0.B(c1276u.f12322K == 0 ? 4 : 2);
        }
        return v0.B(0);
    }

    @Override // androidx.media3.exoplayer.AbstractC1453d
    protected void b0() {
        this.f46586T = null;
        this.f46582P = null;
        this.f46587U = -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.AbstractC1453d
    protected void e0(long j10, boolean z10) {
        this.f46586T = null;
        this.f46583Q = false;
        this.f46584R = false;
    }

    @Override // androidx.media3.exoplayer.u0
    public boolean f() {
        return this.f46584R;
    }

    @Override // androidx.media3.exoplayer.u0
    public boolean g() {
        return true;
    }

    @Override // androidx.media3.exoplayer.u0, androidx.media3.exoplayer.v0
    public String getName() {
        return "MetadataRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        s0((H) message.obj);
        return true;
    }

    @Override // androidx.media3.exoplayer.u0
    public void k(long j10, long j11) {
        boolean zT0 = true;
        while (zT0) {
            u0();
            zT0 = t0(j10);
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC1453d
    protected void k0(C1276u[] c1276uArr, long j10, long j11, D.b bVar) {
        this.f46582P = this.f46577K.c(c1276uArr[0]);
        H h10 = this.f46586T;
        if (h10 != null) {
            this.f46586T = h10.c((h10.f11919u + this.f46587U) - j11);
        }
        this.f46587U = j11;
    }

    public c(b bVar, Looper looper, a aVar) {
        this(bVar, looper, aVar, false);
    }

    public c(b bVar, Looper looper, a aVar, boolean z10) {
        super(5);
        this.f46578L = (b) C1774a.f(bVar);
        this.f46579M = looper == null ? null : S.C(looper, this);
        this.f46577K = (a) C1774a.f(aVar);
        this.f46581O = z10;
        this.f46580N = new b();
        this.f46587U = -9223372036854775807L;
    }
}
