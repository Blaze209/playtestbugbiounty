package androidx.media3.exoplayer.hls;

import G1.C0708i;
import G1.InterfaceC0716q;
import T8.AbstractC1093y;
import Z0.C1271o;
import Z0.C1276u;
import Z0.H;
import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import p037c1.C;
import p037c1.C1774a;
import p037c1.I;
import p037c1.K;
import p085f1.InterfaceC2176g;
import p085f1.n;
import p085f1.o;
import p161k1.B1;
import p386z1.m;

/* JADX INFO: compiled from: HlsMediaChunk.java */
/* JADX INFO: loaded from: classes.dex */
final class e extends m {

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private static final AtomicInteger f17894N = new AtomicInteger();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final boolean f17895A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final boolean f17896B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final B1 f17897C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final long f17898D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private p236p1.f f17899E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private l f17900F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f17901G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f17902H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private volatile boolean f17903I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f17904J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private AbstractC1093y<Integer> f17905K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private boolean f17906L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f17907M;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f17908k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f17909l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Uri f17910m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f17911n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f17912o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final InterfaceC2176g f17913p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final o f17914q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final p236p1.f f17915r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f17916s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final boolean f17917t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final I f17918u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final p236p1.e f17919v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final List<C1276u> f17920w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final C1271o f17921x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final U1.h f17922y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final C f17923z;

    private e(p236p1.e eVar, InterfaceC2176g interfaceC2176g, o oVar, C1276u c1276u, boolean z10, InterfaceC2176g interfaceC2176g2, o oVar2, boolean z11, Uri uri, List<C1276u> list, int i10, Object obj, long j10, long j11, long j12, int i11, boolean z12, int i12, boolean z13, boolean z14, I i13, long j13, C1271o c1271o, p236p1.f fVar, U1.h hVar, C c10, boolean z15, B1 b10) {
        super(interfaceC2176g, oVar, c1276u, i10, obj, j10, j11, j12);
        this.f17895A = z10;
        this.f17912o = i11;
        this.f17907M = z12;
        this.f17909l = i12;
        this.f17914q = oVar2;
        this.f17913p = interfaceC2176g2;
        this.f17902H = oVar2 != null;
        this.f17896B = z11;
        this.f17910m = uri;
        this.f17916s = z14;
        this.f17918u = i13;
        this.f17898D = j13;
        this.f17917t = z13;
        this.f17919v = eVar;
        this.f17920w = list;
        this.f17921x = c1271o;
        this.f17915r = fVar;
        this.f17922y = hVar;
        this.f17923z = c10;
        this.f17911n = z15;
        this.f17897C = b10;
        this.f17905K = AbstractC1093y.z();
        this.f17908k = f17894N.getAndIncrement();
    }

    private static InterfaceC2176g i(InterfaceC2176g interfaceC2176g, byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return interfaceC2176g;
        }
        C1774a.f(bArr2);
        return new a(interfaceC2176g, bArr, bArr2);
    }

    public static e j(p236p1.e eVar, InterfaceC2176g interfaceC2176g, C1276u c1276u, long j10, p251q1.f fVar, c.e eVar2, Uri uri, List<C1276u> list, int i10, Object obj, boolean z10, p236p1.j jVar, long j11, e eVar3, byte[] bArr, byte[] bArr2, boolean z11, B1 b10, C1.f.C0018f c0018f) {
        InterfaceC2176g interfaceC2176gI;
        o oVarA;
        boolean z12;
        U1.h hVar;
        C c10;
        p236p1.f fVar2;
        q1.f.e eVar4 = eVar2.f17888a;
        o oVarA2 = new o.b().i(K.f(fVar.f44702a, eVar4.f44669q)).h(eVar4.f44666B).g(eVar4.f44667C).b(eVar2.f17891d ? 8 : 0).a();
        if (c0018f != null) {
            oVarA2 = c0018f.d(eVar4.f44671v).a().a(oVarA2);
        }
        o oVar = oVarA2;
        boolean z13 = bArr != null;
        InterfaceC2176g interfaceC2176gI2 = i(interfaceC2176g, bArr, z13 ? l((String) C1774a.f(eVar4.f44665A)) : null);
        q1.f.d dVar = eVar4.f44670u;
        if (dVar != null) {
            boolean z14 = bArr2 != null;
            byte[] bArrL = z14 ? l((String) C1774a.f(dVar.f44665A)) : null;
            boolean z15 = z14;
            oVarA = new o.b().i(K.f(fVar.f44702a, dVar.f44669q)).h(dVar.f44666B).g(dVar.f44667C).a();
            if (c0018f != null) {
                oVarA = c0018f.g("i").a().a(oVarA);
            }
            interfaceC2176gI = i(interfaceC2176g, bArr2, bArrL);
            z12 = z15;
        } else {
            interfaceC2176gI = null;
            oVarA = null;
            z12 = false;
        }
        long j12 = j10 + eVar4.f44673x;
        long j13 = j12 + eVar4.f44671v;
        int i11 = fVar.f44645j + eVar4.f44672w;
        if (eVar3 != null) {
            o oVar2 = eVar3.f17914q;
            boolean z16 = oVarA == oVar2 || (oVarA != null && oVar2 != null && oVarA.f32408a.equals(oVar2.f32408a) && oVarA.f32414g == eVar3.f17914q.f32414g);
            boolean z17 = uri.equals(eVar3.f17910m) && eVar3.f17904J;
            hVar = eVar3.f17922y;
            c10 = eVar3.f17923z;
            fVar2 = (z16 && z17 && !eVar3.f17906L && eVar3.f17909l == i11) ? eVar3.f17899E : null;
        } else {
            hVar = new U1.h();
            c10 = new C(10);
            fVar2 = null;
        }
        return new e(eVar, interfaceC2176gI2, oVar, c1276u, z13, interfaceC2176gI, oVarA, z12, uri, list, i10, obj, j12, j13, eVar2.f17889b, eVar2.f17890c, !eVar2.f17891d, i11, eVar4.f44668D, z10, jVar.a(i11), j11, eVar4.f44674y, fVar2, hVar, c10, z11, b10);
    }

    private void k(InterfaceC2176g interfaceC2176g, o oVar, boolean z10, boolean z11) {
        o oVarE;
        long position;
        long j10;
        boolean z12 = false;
        if (z10) {
            z12 = this.f17901G != 0;
            oVarE = oVar;
        } else {
            oVarE = oVar.e(this.f17901G);
        }
        try {
            C0708i c0708iU = u(interfaceC2176g, oVarE, z11);
            if (z12) {
                c0708iU.j(this.f17901G);
            }
            while (!this.f17903I && this.f17899E.a(c0708iU)) {
                try {
                    try {
                    } catch (EOFException e10) {
                        if ((this.f50407d.f12329f & 16384) == 0) {
                            throw e10;
                        }
                        this.f17899E.c();
                        position = c0708iU.getPosition();
                        j10 = oVar.f32414g;
                    }
                } catch (Throwable th) {
                    this.f17901G = (int) (c0708iU.getPosition() - oVar.f32414g);
                    throw th;
                }
            }
            position = c0708iU.getPosition();
            j10 = oVar.f32414g;
            this.f17901G = (int) (position - j10);
            n.a(interfaceC2176g);
        } catch (Throwable th2) {
            n.a(interfaceC2176g);
            throw th2;
        }
    }

    private static byte[] l(String str) {
        if (S8.b.e(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    private static boolean p(c.e eVar, p251q1.f fVar) {
        q1.f.e eVar2 = eVar.f17888a;
        if (eVar2 instanceof q1.f.b) {
            return ((q1.f.b) eVar2).f44658E || (eVar.f17890c == 0 && fVar.f44704c);
        }
        return fVar.f44704c;
    }

    private void r() {
        k(this.f50412i, this.f50405b, this.f17895A, true);
    }

    private void s() {
        if (this.f17902H) {
            C1774a.f(this.f17913p);
            C1774a.f(this.f17914q);
            k(this.f17913p, this.f17914q, this.f17896B, false);
            this.f17901G = 0;
            this.f17902H = false;
        }
    }

    private long t(InterfaceC0716q interfaceC0716q) {
        interfaceC0716q.i();
        try {
            this.f17923z.Q(10);
            interfaceC0716q.n(this.f17923z.e(), 0, 10);
            if (this.f17923z.K() != 4801587) {
                return -9223372036854775807L;
            }
            this.f17923z.V(3);
            int iG = this.f17923z.G();
            int i10 = iG + 10;
            if (i10 > this.f17923z.b()) {
                byte[] bArrE = this.f17923z.e();
                this.f17923z.Q(i10);
                System.arraycopy(bArrE, 0, this.f17923z.e(), 0, 10);
            }
            interfaceC0716q.n(this.f17923z.e(), 10, iG);
            H hE = this.f17922y.e(this.f17923z.e(), iG);
            if (hE == null) {
                return -9223372036854775807L;
            }
            int i11 = hE.i();
            for (int i12 = 0; i12 < i11; i12++) {
                H.b bVarG = hE.g(i12);
                if (bVarG instanceof U1.m) {
                    U1.m mVar = (U1.m) bVarG;
                    if ("com.apple.streaming.transportStreamTimestamp".equals(mVar.f9396u)) {
                        System.arraycopy(mVar.f9397v, 0, this.f17923z.e(), 0, 8);
                        this.f17923z.U(0);
                        this.f17923z.T(8);
                        return this.f17923z.A() & 8589934591L;
                    }
                }
            }
            return -9223372036854775807L;
        } catch (EOFException unused) {
        }
    }

    private C0708i u(InterfaceC2176g interfaceC2176g, o oVar, boolean z10) throws IOException {
        long jA = interfaceC2176g.a(oVar);
        if (z10) {
            try {
                this.f17918u.j(this.f17916s, this.f50410g, this.f17898D);
            } catch (InterruptedException unused) {
                throw new InterruptedIOException();
            } catch (TimeoutException e10) {
                throw new IOException(e10);
            }
        }
        C0708i c0708i = new C0708i(interfaceC2176g, oVar.f32414g, jA);
        if (this.f17899E == null) {
            long jT = t(c0708i);
            c0708i.i();
            p236p1.f fVar = this.f17915r;
            p236p1.f fVarF = fVar != null ? fVar.f() : this.f17919v.d(oVar.f32408a, this.f50407d, this.f17920w, this.f17918u, interfaceC2176g.h(), c0708i, this.f17897C);
            this.f17899E = fVarF;
            if (fVarF.d()) {
                this.f17900F.p0(jT != -9223372036854775807L ? this.f17918u.b(jT) : this.f50410g);
            } else {
                this.f17900F.p0(0L);
            }
            this.f17900F.b0();
            this.f17899E.b(this.f17900F);
        }
        this.f17900F.m0(this.f17921x);
        return c0708i;
    }

    public static boolean w(e eVar, Uri uri, p251q1.f fVar, c.e eVar2, long j10) {
        if (eVar == null) {
            return false;
        }
        if (uri.equals(eVar.f17910m) && eVar.f17904J) {
            return false;
        }
        return !p(eVar2, fVar) || j10 + eVar2.f17888a.f44673x < eVar.f50411h;
    }

    @Override // C1.l.e
    public void b() {
        p236p1.f fVar;
        C1774a.f(this.f17900F);
        if (this.f17899E == null && (fVar = this.f17915r) != null && fVar.e()) {
            this.f17899E = this.f17915r;
            this.f17902H = false;
        }
        s();
        if (this.f17903I) {
            return;
        }
        if (!this.f17917t) {
            r();
        }
        this.f17904J = !this.f17903I;
    }

    @Override // C1.l.e
    public void c() {
        this.f17903I = true;
    }

    @Override // p386z1.m
    public boolean h() {
        return this.f17904J;
    }

    public int m(int i10) {
        C1774a.h(!this.f17911n);
        if (i10 >= this.f17905K.size()) {
            return 0;
        }
        return this.f17905K.get(i10).intValue();
    }

    public void n(l lVar, AbstractC1093y<Integer> abstractC1093y) {
        this.f17900F = lVar;
        this.f17905K = abstractC1093y;
    }

    public void o() {
        this.f17906L = true;
    }

    public boolean q() {
        return this.f17907M;
    }

    public void v() {
        this.f17907M = true;
    }
}
