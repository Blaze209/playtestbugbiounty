package p281s1;

import Z0.C1265i;
import Z0.C1276u;
import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Bundle;
import androidx.media3.exoplayer.AbstractC1453d;
import androidx.media3.exoplayer.C1457h;
import androidx.media3.exoplayer.u0;
import com.bugsnag.android.repackaged.dslplatform.json.JsonWriter;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import p037c1.C1774a;
import p037c1.H;
import p037c1.J;
import p037c1.S;
import p146j1.r;
import p161k1.B1;
import p176l1.W;
import p221o1.B;
import p221o1.InterfaceC3052m;

/* JADX INFO: compiled from: MediaCodecRenderer.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class t extends AbstractC1453d {

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    private static final byte[] f46008Z0 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, JsonWriter.ARRAY_END, 120};

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private int f46009A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    private ByteBuffer f46010B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    private boolean f46011C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    private boolean f46012D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    private boolean f46013E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    private boolean f46014F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    private boolean f46015G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    private boolean f46016H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    private int f46017I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    private int f46018J0;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final j.b f46019K;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    private int f46020K0;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final w f46021L;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    private boolean f46022L0;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private final boolean f46023M;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    private boolean f46024M0;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private final float f46025N;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    private boolean f46026N0;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private final p131i1.f f46027O;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    private long f46028O0;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private final p131i1.f f46029P;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    private long f46030P0;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private final p131i1.f f46031Q;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    private boolean f46032Q0;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private final C3194h f46033R;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    private boolean f46034R0;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private final MediaCodec.BufferInfo f46035S;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    private boolean f46036S0;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private final ArrayDeque<f> f46037T;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    private boolean f46038T0;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private final W f46039U;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    private C1457h f46040U0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private C1276u f46041V;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    protected p146j1.b f46042V0;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private C1276u f46043W;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    private f f46044W0;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private InterfaceC3052m f46045X;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    private long f46046X0;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private InterfaceC3052m f46047Y;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    private boolean f46048Y0;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private u0.a f46049Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private MediaCrypto f46050a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private long f46051b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private float f46052c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private float f46053d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private j f46054e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private C1276u f46055f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private MediaFormat f46056g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private boolean f46057h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private float f46058i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private ArrayDeque<m> f46059j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private d f46060k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private m f46061l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private int f46062m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private boolean f46063n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private boolean f46064o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f46065p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private boolean f46066q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private boolean f46067r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private boolean f46068s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private boolean f46069t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private boolean f46070u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private boolean f46071v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private boolean f46072w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private boolean f46073x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private long f46074y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private int f46075z0;

    /* JADX INFO: compiled from: MediaCodecRenderer.java */
    private static final class b {
        public static boolean a(j jVar, e eVar) {
            return jVar.o(eVar);
        }
    }

    /* JADX INFO: compiled from: MediaCodecRenderer.java */
    private static final class c {
        public static void a(j.a aVar, B1 b10) {
            LogSessionId logSessionIdA = b10.a();
            if (logSessionIdA.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            aVar.f45988b.setString("log-session-id", logSessionIdA.getStringId());
        }
    }

    /* JADX INFO: compiled from: MediaCodecRenderer.java */
    private final class e implements j.c {
        private e() {
        }

        @Override // s1.j.c
        public void a() {
            if (t.this.f46049Z != null) {
                t.this.f46049Z.b();
            }
        }

        @Override // s1.j.c
        public void b() {
            if (t.this.f46049Z != null) {
                t.this.f46049Z.b();
            }
        }
    }

    /* JADX INFO: compiled from: MediaCodecRenderer.java */
    private static final class f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final f f46082e = new f(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f46083a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f46084b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f46085c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final H<C1276u> f46086d = new H<>();

        public f(long j10, long j11, long j12) {
            this.f46083a = j10;
            this.f46084b = j11;
            this.f46085c = j12;
        }
    }

    public t(int i10, j.b bVar, w wVar, boolean z10, float f10) {
        super(i10);
        this.f46019K = bVar;
        this.f46021L = (w) C1774a.f(wVar);
        this.f46023M = z10;
        this.f46025N = f10;
        this.f46027O = p131i1.f.x();
        this.f46029P = new p131i1.f(0);
        this.f46031Q = new p131i1.f(2);
        C3194h c3194h = new C3194h();
        this.f46033R = c3194h;
        this.f46035S = new MediaCodec.BufferInfo();
        this.f46052c0 = 1.0f;
        this.f46053d0 = 1.0f;
        this.f46051b0 = -9223372036854775807L;
        this.f46037T = new ArrayDeque<>();
        this.f46044W0 = f.f46082e;
        c3194h.u(0);
        c3194h.f36815w.order(ByteOrder.nativeOrder());
        this.f46039U = new W();
        this.f46058i0 = -1.0f;
        this.f46062m0 = 0;
        this.f46017I0 = 0;
        this.f46075z0 = -1;
        this.f46009A0 = -1;
        this.f46074y0 = -9223372036854775807L;
        this.f46028O0 = -9223372036854775807L;
        this.f46030P0 = -9223372036854775807L;
        this.f46046X0 = -9223372036854775807L;
        this.f46018J0 = 0;
        this.f46020K0 = 0;
        this.f46042V0 = new p146j1.b();
    }

    private static boolean A0(String str) {
        return S.f22447a == 29 && "c2.android.aac.decoder".equals(str);
    }

    private void B1() {
        this.f46026N0 = true;
        MediaFormat mediaFormatE = ((j) C1774a.f(this.f46054e0)).e();
        if (this.f46062m0 != 0 && mediaFormatE.getInteger(Snapshot.WIDTH) == 32 && mediaFormatE.getInteger(Snapshot.HEIGHT) == 32) {
            this.f46071v0 = true;
            return;
        }
        if (this.f46069t0) {
            mediaFormatE.setInteger("channel-count", 1);
        }
        this.f46056g0 = mediaFormatE;
        this.f46057h0 = true;
    }

    private void C0() {
        this.f46015G0 = false;
        this.f46033R.j();
        this.f46031Q.j();
        this.f46014F0 = false;
        this.f46013E0 = false;
        this.f46039U.d();
    }

    private boolean C1(int i10) throws C1457h {
        r rVarV = V();
        this.f46027O.j();
        int iM0 = m0(rVarV, this.f46027O, i10 | 4);
        if (iM0 == -5) {
            s1(rVarV);
            return true;
        }
        if (iM0 != -4 || !this.f46027O.m()) {
            return false;
        }
        this.f46032Q0 = true;
        z1();
        return false;
    }

    private boolean D0() {
        if (this.f46022L0) {
            this.f46018J0 = 1;
            if (this.f46064o0 || this.f46066q0) {
                this.f46020K0 = 3;
                return false;
            }
            this.f46020K0 = 1;
        }
        return true;
    }

    private void D1() throws C1457h {
        E1();
        n1();
    }

    private void E0() throws C1457h {
        if (!this.f46022L0) {
            D1();
        } else {
            this.f46018J0 = 1;
            this.f46020K0 = 3;
        }
    }

    @TargetApi(23)
    private boolean F0() throws C1457h {
        if (this.f46022L0) {
            this.f46018J0 = 1;
            if (this.f46064o0 || this.f46066q0) {
                this.f46020K0 = 3;
                return false;
            }
            this.f46020K0 = 2;
        } else {
            W1();
        }
        return true;
    }

    private boolean G0(long j10, long j11) throws C1457h {
        boolean z10;
        boolean zA1;
        int i10;
        j jVar = (j) C1774a.f(this.f46054e0);
        if (!c1()) {
            if (this.f46067r0 && this.f46024M0) {
                try {
                    i10 = jVar.i(this.f46035S);
                } catch (IllegalStateException unused) {
                    z1();
                    if (this.f46034R0) {
                        E1();
                    }
                    return false;
                }
            } else {
                i10 = jVar.i(this.f46035S);
            }
            if (i10 < 0) {
                if (i10 == -2) {
                    B1();
                    return true;
                }
                if (this.f46072w0 && (this.f46032Q0 || this.f46018J0 == 2)) {
                    z1();
                }
                return false;
            }
            if (this.f46071v0) {
                this.f46071v0 = false;
                jVar.j(i10, false);
                return true;
            }
            MediaCodec.BufferInfo bufferInfo = this.f46035S;
            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                z1();
                return false;
            }
            this.f46009A0 = i10;
            ByteBuffer byteBufferN = jVar.n(i10);
            this.f46010B0 = byteBufferN;
            if (byteBufferN != null) {
                byteBufferN.position(this.f46035S.offset);
                ByteBuffer byteBuffer = this.f46010B0;
                MediaCodec.BufferInfo bufferInfo2 = this.f46035S;
                byteBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
            }
            if (this.f46068s0) {
                MediaCodec.BufferInfo bufferInfo3 = this.f46035S;
                if (bufferInfo3.presentationTimeUs == 0 && (bufferInfo3.flags & 4) != 0 && this.f46028O0 != -9223372036854775807L) {
                    bufferInfo3.presentationTimeUs = this.f46030P0;
                }
            }
            this.f46011C0 = this.f46035S.presentationTimeUs < X();
            long j12 = this.f46030P0;
            this.f46012D0 = j12 != -9223372036854775807L && j12 <= this.f46035S.presentationTimeUs;
            X1(this.f46035S.presentationTimeUs);
        }
        if (this.f46067r0 && this.f46024M0) {
            try {
                ByteBuffer byteBuffer2 = this.f46010B0;
                int i11 = this.f46009A0;
                MediaCodec.BufferInfo bufferInfo4 = this.f46035S;
                z10 = false;
                try {
                    zA1 = A1(j10, j11, jVar, byteBuffer2, i11, bufferInfo4.flags, 1, bufferInfo4.presentationTimeUs, this.f46011C0, this.f46012D0, (C1276u) C1774a.f(this.f46043W));
                } catch (IllegalStateException unused2) {
                    z1();
                    if (this.f46034R0) {
                        E1();
                    }
                    return z10;
                }
            } catch (IllegalStateException unused3) {
                z10 = false;
            }
        } else {
            z10 = false;
            ByteBuffer byteBuffer3 = this.f46010B0;
            int i12 = this.f46009A0;
            MediaCodec.BufferInfo bufferInfo5 = this.f46035S;
            zA1 = A1(j10, j11, jVar, byteBuffer3, i12, bufferInfo5.flags, 1, bufferInfo5.presentationTimeUs, this.f46011C0, this.f46012D0, (C1276u) C1774a.f(this.f46043W));
        }
        if (zA1) {
            v1(this.f46035S.presentationTimeUs);
            boolean z11 = (this.f46035S.flags & 4) != 0 ? true : z10;
            J1();
            if (!z11) {
                return true;
            }
            z1();
        }
        return z10;
    }

    private boolean H0(m mVar, C1276u c1276u, InterfaceC3052m interfaceC3052m, InterfaceC3052m interfaceC3052m2) {
        p131i1.b bVarI;
        p131i1.b bVarI2;
        if (interfaceC3052m == interfaceC3052m2) {
            return false;
        }
        if (interfaceC3052m2 != null && interfaceC3052m != null && (bVarI = interfaceC3052m2.i()) != null && (bVarI2 = interfaceC3052m.i()) != null && bVarI.getClass().equals(bVarI2.getClass())) {
            if (!(bVarI instanceof B)) {
                return false;
            }
            if (!interfaceC3052m2.c().equals(interfaceC3052m.c()) || S.f22447a < 23) {
                return true;
            }
            UUID uuid = C1265i.f12220e;
            if (!uuid.equals(interfaceC3052m.c()) && !uuid.equals(interfaceC3052m2.c())) {
                return !mVar.f46002g && interfaceC3052m2.h((String) C1774a.f(c1276u.f12337n));
            }
        }
        return true;
    }

    private boolean I0() throws C1457h {
        int i10;
        if (this.f46054e0 == null || (i10 = this.f46018J0) == 2 || this.f46032Q0) {
            return false;
        }
        if (i10 == 0 && R1()) {
            E0();
        }
        j jVar = (j) C1774a.f(this.f46054e0);
        if (this.f46075z0 < 0) {
            int iH = jVar.h();
            this.f46075z0 = iH;
            if (iH < 0) {
                return false;
            }
            this.f46029P.f36815w = jVar.l(iH);
            this.f46029P.j();
        }
        if (this.f46018J0 == 1) {
            if (!this.f46072w0) {
                this.f46024M0 = true;
                jVar.c(this.f46075z0, 0, 0, 0L, 4);
                I1();
            }
            this.f46018J0 = 2;
            return false;
        }
        if (this.f46070u0) {
            this.f46070u0 = false;
            ByteBuffer byteBuffer = (ByteBuffer) C1774a.f(this.f46029P.f36815w);
            byte[] bArr = f46008Z0;
            byteBuffer.put(bArr);
            jVar.c(this.f46075z0, 0, bArr.length, 0L, 0);
            I1();
            this.f46022L0 = true;
            return true;
        }
        if (this.f46017I0 == 1) {
            for (int i11 = 0; i11 < ((C1276u) C1774a.f(this.f46055f0)).f12340q.size(); i11++) {
                ((ByteBuffer) C1774a.f(this.f46029P.f36815w)).put(this.f46055f0.f12340q.get(i11));
            }
            this.f46017I0 = 2;
        }
        int iPosition = ((ByteBuffer) C1774a.f(this.f46029P.f36815w)).position();
        r rVarV = V();
        try {
            int iM0 = m0(rVarV, this.f46029P, 0);
            if (iM0 == -3) {
                if (h()) {
                    this.f46030P0 = this.f46028O0;
                }
                return false;
            }
            if (iM0 == -5) {
                if (this.f46017I0 == 2) {
                    this.f46029P.j();
                    this.f46017I0 = 1;
                }
                s1(rVarV);
                return true;
            }
            if (this.f46029P.m()) {
                this.f46030P0 = this.f46028O0;
                if (this.f46017I0 == 2) {
                    this.f46029P.j();
                    this.f46017I0 = 1;
                }
                this.f46032Q0 = true;
                if (!this.f46022L0) {
                    z1();
                    return false;
                }
                try {
                    if (!this.f46072w0) {
                        this.f46024M0 = true;
                        jVar.c(this.f46075z0, 0, 0, 0L, 4);
                        I1();
                    }
                    return false;
                } catch (MediaCodec.CryptoException e10) {
                    throw R(e10, this.f46041V, S.g0(e10.getErrorCode()));
                }
            }
            if (!this.f46022L0 && !this.f46029P.o()) {
                this.f46029P.j();
                if (this.f46017I0 == 2) {
                    this.f46017I0 = 1;
                }
                return true;
            }
            boolean zW = this.f46029P.w();
            if (zW) {
                this.f46029P.f36814v.b(iPosition);
            }
            if (this.f46063n0 && !zW) {
                p053d1.d.b((ByteBuffer) C1774a.f(this.f46029P.f36815w));
                if (((ByteBuffer) C1774a.f(this.f46029P.f36815w)).position() == 0) {
                    return true;
                }
                this.f46063n0 = false;
            }
            long j10 = this.f46029P.f36817y;
            if (this.f46036S0) {
                if (this.f46037T.isEmpty()) {
                    this.f46044W0.f46086d.a(j10, (C1276u) C1774a.f(this.f46041V));
                } else {
                    this.f46037T.peekLast().f46086d.a(j10, (C1276u) C1774a.f(this.f46041V));
                }
                this.f46036S0 = false;
            }
            this.f46028O0 = Math.max(this.f46028O0, j10);
            if (h() || this.f46029P.p()) {
                this.f46030P0 = this.f46028O0;
            }
            this.f46029P.v();
            if (this.f46029P.l()) {
                b1(this.f46029P);
            }
            x1(this.f46029P);
            int iO0 = O0(this.f46029P);
            try {
                if (zW) {
                    ((j) C1774a.f(jVar)).b(this.f46075z0, 0, this.f46029P.f36814v, j10, iO0);
                } else {
                    ((j) C1774a.f(jVar)).c(this.f46075z0, 0, ((ByteBuffer) C1774a.f(this.f46029P.f36815w)).limit(), j10, iO0);
                }
                I1();
                this.f46022L0 = true;
                this.f46017I0 = 0;
                this.f46042V0.f37479c++;
                return true;
            } catch (MediaCodec.CryptoException e11) {
                throw R(e11, this.f46041V, S.g0(e11.getErrorCode()));
            }
        } catch (i1.f.a e12) {
            p1(e12);
            C1(0);
            J0();
            return true;
        }
    }

    private void I1() {
        this.f46075z0 = -1;
        this.f46029P.f36815w = null;
    }

    private void J0() {
        try {
            ((j) C1774a.j(this.f46054e0)).flush();
        } finally {
            G1();
        }
    }

    private void J1() {
        this.f46009A0 = -1;
        this.f46010B0 = null;
    }

    private void K1(InterfaceC3052m interfaceC3052m) {
        InterfaceC3052m.e(this.f46045X, interfaceC3052m);
        this.f46045X = interfaceC3052m;
    }

    private void L1(f fVar) {
        this.f46044W0 = fVar;
        long j10 = fVar.f46085c;
        if (j10 != -9223372036854775807L) {
            this.f46048Y0 = true;
            u1(j10);
        }
    }

    private List<m> M0(boolean z10) {
        C1276u c1276u = (C1276u) C1774a.f(this.f46041V);
        List<m> listT0 = T0(this.f46021L, c1276u, z10);
        if (listT0.isEmpty() && z10) {
            listT0 = T0(this.f46021L, c1276u, false);
            if (!listT0.isEmpty()) {
                p037c1.r.i("MediaCodecRenderer", "Drm session requires secure decoder for " + c1276u.f12337n + ", but no secure decoder available. Trying to proceed with " + listT0 + ".");
            }
        }
        return listT0;
    }

    private void O1(InterfaceC3052m interfaceC3052m) {
        InterfaceC3052m.e(this.f46047Y, interfaceC3052m);
        this.f46047Y = interfaceC3052m;
    }

    private boolean P1(long j10) {
        return this.f46051b0 == -9223372036854775807L || T().b() - j10 < this.f46051b0;
    }

    protected static boolean U1(C1276u c1276u) {
        int i10 = c1276u.f12322K;
        return i10 == 0 || i10 == 2;
    }

    private boolean V1(C1276u c1276u) throws C1457h {
        if (S.f22447a >= 23 && this.f46054e0 != null && this.f46020K0 != 3 && getState() != 0) {
            float fR0 = R0(this.f46053d0, (C1276u) C1774a.f(c1276u), Z());
            float f10 = this.f46058i0;
            if (f10 == fR0) {
                return true;
            }
            if (fR0 == -1.0f) {
                E0();
                return false;
            }
            if (f10 == -1.0f && fR0 <= this.f46025N) {
                return true;
            }
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", fR0);
            ((j) C1774a.f(this.f46054e0)).a(bundle);
            this.f46058i0 = fR0;
        }
        return true;
    }

    private void W1() throws C1457h {
        p131i1.b bVarI = ((InterfaceC3052m) C1774a.f(this.f46047Y)).i();
        if (bVarI instanceof B) {
            try {
                ((MediaCrypto) C1774a.f(this.f46050a0)).setMediaDrmSession(((B) bVarI).f41514b);
            } catch (MediaCryptoException e10) {
                throw R(e10, this.f46041V, 6006);
            }
        }
        K1(this.f46047Y);
        this.f46018J0 = 0;
        this.f46020K0 = 0;
    }

    private boolean c1() {
        return this.f46009A0 >= 0;
    }

    private boolean d1() {
        if (!this.f46033R.E()) {
            return true;
        }
        long jX = X();
        return j1(jX, this.f46033R.C()) == j1(jX, this.f46031Q.f36817y);
    }

    private void e1(C1276u c1276u) {
        C0();
        String str = c1276u.f12337n;
        if ("audio/mp4a-latm".equals(str) || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
            this.f46033R.F(32);
        } else {
            this.f46033R.F(1);
        }
        this.f46013E0 = true;
    }

    private void f1(m mVar, MediaCrypto mediaCrypto) {
        C1276u c1276u = (C1276u) C1774a.f(this.f46041V);
        String str = mVar.f45996a;
        int i10 = S.f22447a;
        float fR0 = i10 < 23 ? -1.0f : R0(this.f46053d0, c1276u, Z());
        float f10 = fR0 > this.f46025N ? fR0 : -1.0f;
        y1(c1276u);
        long jB = T().b();
        j.a aVarW0 = W0(mVar, c1276u, mediaCrypto, f10);
        if (i10 >= 31) {
            c.a(aVarW0, Y());
        }
        try {
            J.a("createCodec:" + str);
            j jVarA = this.f46019K.a(aVarW0);
            this.f46054e0 = jVarA;
            this.f46073x0 = i10 >= 21 && b.a(jVarA, new e());
            J.b();
            long jB2 = T().b();
            if (!mVar.m(c1276u)) {
                p037c1.r.i("MediaCodecRenderer", S.K("Format exceeds selected codec's capabilities [%s, %s]", C1276u.k(c1276u), str));
            }
            this.f46061l0 = mVar;
            this.f46058i0 = f10;
            this.f46055f0 = c1276u;
            this.f46062m0 = t0(str);
            this.f46063n0 = u0(str, (C1276u) C1774a.f(this.f46055f0));
            this.f46064o0 = z0(str);
            this.f46065p0 = A0(str);
            this.f46066q0 = w0(str);
            this.f46067r0 = x0(str);
            this.f46068s0 = v0(str);
            this.f46069t0 = false;
            this.f46072w0 = y0(mVar) || Q0();
            if (((j) C1774a.f(this.f46054e0)).d()) {
                this.f46016H0 = true;
                this.f46017I0 = 1;
                this.f46070u0 = this.f46062m0 != 0;
            }
            if (getState() == 2) {
                this.f46074y0 = T().b() + 1000;
            }
            this.f46042V0.f37477a++;
            q1(str, aVarW0, jB2, jB2 - jB);
        } catch (Throwable th) {
            J.b();
            throw th;
        }
    }

    private boolean g1() throws C1457h {
        C1774a.h(this.f46050a0 == null);
        InterfaceC3052m interfaceC3052m = this.f46045X;
        p131i1.b bVarI = interfaceC3052m.i();
        if (B.f41512d && (bVarI instanceof B)) {
            int state = interfaceC3052m.getState();
            if (state == 1) {
                InterfaceC3052m.a aVar = (InterfaceC3052m.a) C1774a.f(interfaceC3052m.a());
                throw R(aVar, this.f46041V, aVar.f41618q);
            }
            if (state != 4) {
                return false;
            }
        }
        if (bVarI == null) {
            return interfaceC3052m.a() != null;
        }
        if (bVarI instanceof B) {
            B b10 = (B) bVarI;
            try {
                this.f46050a0 = new MediaCrypto(b10.f41513a, b10.f41514b);
            } catch (MediaCryptoException e10) {
                throw R(e10, this.f46041V, 6006);
            }
        }
        return true;
    }

    private boolean j1(long j10, long j11) {
        C1276u c1276u;
        return j11 < j10 && !((c1276u = this.f46043W) != null && Objects.equals(c1276u.f12337n, "audio/opus") && G1.H.g(j10, j11));
    }

    private static boolean k1(IllegalStateException illegalStateException) {
        if (S.f22447a >= 21 && l1(illegalStateException)) {
            return true;
        }
        StackTraceElement[] stackTrace = illegalStateException.getStackTrace();
        return stackTrace.length > 0 && stackTrace[0].getClassName().equals("android.media.MediaCodec");
    }

    private static boolean l1(IllegalStateException illegalStateException) {
        return illegalStateException instanceof MediaCodec.CodecException;
    }

    private static boolean m1(IllegalStateException illegalStateException) {
        if (illegalStateException instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) illegalStateException).isRecoverable();
        }
        return false;
    }

    private void o1(MediaCrypto mediaCrypto, boolean z10) throws d {
        C1276u c1276u = (C1276u) C1774a.f(this.f46041V);
        if (this.f46059j0 == null) {
            try {
                List<m> listM0 = M0(z10);
                ArrayDeque<m> arrayDeque = new ArrayDeque<>();
                this.f46059j0 = arrayDeque;
                if (this.f46023M) {
                    arrayDeque.addAll(listM0);
                } else if (!listM0.isEmpty()) {
                    this.f46059j0.add(listM0.get(0));
                }
                this.f46060k0 = null;
            } catch (F.c e10) {
                throw new d(c1276u, e10, z10, -49998);
            }
        }
        if (this.f46059j0.isEmpty()) {
            throw new d(c1276u, (Throwable) null, z10, -49999);
        }
        ArrayDeque arrayDeque2 = (ArrayDeque) C1774a.f(this.f46059j0);
        while (this.f46054e0 == null) {
            m mVar = (m) C1774a.f((m) arrayDeque2.peekFirst());
            if (!Q1(mVar)) {
                return;
            }
            try {
                f1(mVar, mediaCrypto);
            } catch (Exception e11) {
                p037c1.r.j("MediaCodecRenderer", "Failed to initialize decoder: " + mVar, e11);
                arrayDeque2.removeFirst();
                d dVar = new d(c1276u, e11, z10, mVar);
                p1(dVar);
                if (this.f46060k0 == null) {
                    this.f46060k0 = dVar;
                } else {
                    this.f46060k0 = this.f46060k0.c(dVar);
                }
                if (arrayDeque2.isEmpty()) {
                    throw this.f46060k0;
                }
            }
        }
        this.f46059j0 = null;
    }

    private void q0() throws C1457h {
        C1774a.h(!this.f46032Q0);
        r rVarV = V();
        this.f46031Q.j();
        do {
            this.f46031Q.j();
            int iM0 = m0(rVarV, this.f46031Q, 0);
            if (iM0 == -5) {
                s1(rVarV);
                return;
            }
            if (iM0 == -4) {
                if (!this.f46031Q.m()) {
                    this.f46028O0 = Math.max(this.f46028O0, this.f46031Q.f36817y);
                    if (h() || this.f46029P.p()) {
                        this.f46030P0 = this.f46028O0;
                    }
                    if (this.f46036S0) {
                        C1276u c1276u = (C1276u) C1774a.f(this.f46041V);
                        this.f46043W = c1276u;
                        if (Objects.equals(c1276u.f12337n, "audio/opus") && !this.f46043W.f12340q.isEmpty()) {
                            this.f46043W = ((C1276u) C1774a.f(this.f46043W)).a().V(G1.H.f(this.f46043W.f12340q.get(0))).K();
                        }
                        t1(this.f46043W, null);
                        this.f46036S0 = false;
                    }
                    this.f46031Q.v();
                    C1276u c1276u2 = this.f46043W;
                    if (c1276u2 != null && Objects.equals(c1276u2.f12337n, "audio/opus")) {
                        if (this.f46031Q.l()) {
                            p131i1.f fVar = this.f46031Q;
                            fVar.f36813u = this.f46043W;
                            b1(fVar);
                        }
                        if (G1.H.g(X(), this.f46031Q.f36817y)) {
                            this.f46039U.a(this.f46031Q, ((C1276u) C1774a.f(this.f46043W)).f12340q);
                        }
                    }
                    if (!d1()) {
                        break;
                    }
                } else {
                    this.f46032Q0 = true;
                    this.f46030P0 = this.f46028O0;
                    return;
                }
            } else {
                if (iM0 != -3) {
                    throw new IllegalStateException();
                }
                if (h()) {
                    this.f46030P0 = this.f46028O0;
                    return;
                }
                return;
            }
        } while (this.f46033R.z(this.f46031Q));
        this.f46014F0 = true;
    }

    private boolean r0(long j10, long j11) throws C1457h {
        boolean z10;
        C1774a.h(!this.f46034R0);
        if (this.f46033R.E()) {
            C3194h c3194h = this.f46033R;
            if (!A1(j10, j11, null, c3194h.f36815w, this.f46009A0, 0, c3194h.D(), this.f46033R.B(), j1(X(), this.f46033R.C()), this.f46033R.m(), (C1276u) C1774a.f(this.f46043W))) {
                return false;
            }
            v1(this.f46033R.C());
            this.f46033R.j();
            z10 = false;
        } else {
            z10 = false;
        }
        if (this.f46032Q0) {
            this.f46034R0 = true;
            return z10;
        }
        if (this.f46014F0) {
            C1774a.h(this.f46033R.z(this.f46031Q));
            this.f46014F0 = z10;
        }
        if (this.f46015G0) {
            if (this.f46033R.E()) {
                return true;
            }
            C0();
            this.f46015G0 = z10;
            n1();
            if (!this.f46013E0) {
                return z10;
            }
        }
        q0();
        if (this.f46033R.E()) {
            this.f46033R.v();
        }
        if (this.f46033R.E() || this.f46032Q0 || this.f46015G0) {
            return true;
        }
        return z10;
    }

    private int t0(String str) {
        int i10 = S.f22447a;
        if (i10 <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
            String str2 = S.f22450d;
            if (str2.startsWith("SM-T585") || str2.startsWith("SM-A510") || str2.startsWith("SM-A520") || str2.startsWith("SM-J700")) {
                return 2;
            }
        }
        if (i10 >= 24) {
            return 0;
        }
        if (!"OMX.Nvidia.h264.decode".equals(str) && !"OMX.Nvidia.h264.decode.secure".equals(str)) {
            return 0;
        }
        String str3 = S.f22448b;
        return ("flounder".equals(str3) || "flounder_lte".equals(str3) || "grouper".equals(str3) || "tilapia".equals(str3)) ? 1 : 0;
    }

    private static boolean u0(String str, C1276u c1276u) {
        return S.f22447a < 21 && c1276u.f12340q.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str);
    }

    private static boolean v0(String str) {
        if (S.f22447a < 21 && "OMX.SEC.mp3.dec".equals(str) && "samsung".equals(S.f22449c)) {
            String str2 = S.f22448b;
            if (str2.startsWith("baffin") || str2.startsWith("grand") || str2.startsWith("fortuna") || str2.startsWith("gprimelte") || str2.startsWith("j2y18lte") || str2.startsWith("ms01")) {
                return true;
            }
        }
        return false;
    }

    private static boolean w0(String str) {
        int i10 = S.f22447a;
        if (i10 > 23 || !"OMX.google.vorbis.decoder".equals(str)) {
            if (i10 == 19) {
                String str2 = S.f22448b;
                if (("hb2000".equals(str2) || "stvm8".equals(str2)) && ("OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str))) {
                }
            }
            return false;
        }
        return true;
    }

    private static boolean x0(String str) {
        return S.f22447a == 21 && "OMX.google.aac.decoder".equals(str);
    }

    private static boolean y0(m mVar) {
        String str = mVar.f45996a;
        int i10 = S.f22447a;
        return (i10 <= 25 && "OMX.rk.video_decoder.avc".equals(str)) || (i10 <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str) || "OMX.bcm.vdec.avc.tunnel".equals(str) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str) || "OMX.bcm.vdec.hevc.tunnel".equals(str) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str))) || ("Amazon".equals(S.f22449c) && "AFTS".equals(S.f22450d) && mVar.f46002g);
    }

    private static boolean z0(String str) {
        return S.f22447a == 19 && S.f22450d.startsWith("SM-G800") && ("OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str));
    }

    @TargetApi(23)
    private void z1() throws C1457h {
        int i10 = this.f46020K0;
        if (i10 == 1) {
            J0();
            return;
        }
        if (i10 == 2) {
            J0();
            W1();
        } else if (i10 == 3) {
            D1();
        } else {
            this.f46034R0 = true;
            F1();
        }
    }

    protected abstract boolean A1(long j10, long j11, j jVar, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, C1276u c1276u);

    protected l B0(Throwable th, m mVar) {
        return new l(th, mVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void E1() {
        try {
            j jVar = this.f46054e0;
            if (jVar != null) {
                jVar.release();
                this.f46042V0.f37478b++;
                r1(((m) C1774a.f(this.f46061l0)).f45996a);
            }
            this.f46054e0 = null;
            try {
                MediaCrypto mediaCrypto = this.f46050a0;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
                this.f46050a0 = null;
                K1(null);
                H1();
            }
        } catch (Throwable th) {
            this.f46054e0 = null;
            try {
                MediaCrypto mediaCrypto2 = this.f46050a0;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
                this.f46050a0 = null;
                K1(null);
                H1();
            }
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC1453d, androidx.media3.exoplayer.v0
    public final int F() {
        return 8;
    }

    @Override // androidx.media3.exoplayer.AbstractC1453d, androidx.media3.exoplayer.s0.b
    public void G(int i10, Object obj) {
        if (i10 == 11) {
            this.f46049Z = (u0.a) obj;
        } else {
            super.G(i10, obj);
        }
    }

    protected void G1() {
        I1();
        J1();
        this.f46074y0 = -9223372036854775807L;
        this.f46024M0 = false;
        this.f46022L0 = false;
        this.f46070u0 = false;
        this.f46071v0 = false;
        this.f46011C0 = false;
        this.f46012D0 = false;
        this.f46028O0 = -9223372036854775807L;
        this.f46030P0 = -9223372036854775807L;
        this.f46046X0 = -9223372036854775807L;
        this.f46018J0 = 0;
        this.f46020K0 = 0;
        this.f46017I0 = this.f46016H0 ? 1 : 0;
    }

    protected void H1() {
        G1();
        this.f46040U0 = null;
        this.f46059j0 = null;
        this.f46061l0 = null;
        this.f46055f0 = null;
        this.f46056g0 = null;
        this.f46057h0 = false;
        this.f46026N0 = false;
        this.f46058i0 = -1.0f;
        this.f46062m0 = 0;
        this.f46063n0 = false;
        this.f46064o0 = false;
        this.f46065p0 = false;
        this.f46066q0 = false;
        this.f46067r0 = false;
        this.f46068s0 = false;
        this.f46069t0 = false;
        this.f46072w0 = false;
        this.f46073x0 = false;
        this.f46016H0 = false;
        this.f46017I0 = 0;
    }

    protected final boolean K0() throws C1457h {
        boolean zL0 = L0();
        if (zL0) {
            n1();
        }
        return zL0;
    }

    protected boolean L0() {
        if (this.f46054e0 == null) {
            return false;
        }
        int i10 = this.f46020K0;
        if (i10 == 3 || this.f46064o0 || ((this.f46065p0 && !this.f46026N0) || (this.f46066q0 && this.f46024M0))) {
            E1();
            return true;
        }
        if (i10 == 2) {
            int i11 = S.f22447a;
            C1774a.h(i11 >= 23);
            if (i11 >= 23) {
                try {
                    W1();
                } catch (C1457h e10) {
                    p037c1.r.j("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e10);
                    E1();
                    return true;
                }
            }
        }
        J0();
        return false;
    }

    protected final void M1() {
        this.f46038T0 = true;
    }

    protected final j N0() {
        return this.f46054e0;
    }

    protected final void N1(C1457h c1457h) {
        this.f46040U0 = c1457h;
    }

    protected int O0(p131i1.f fVar) {
        return 0;
    }

    protected final m P0() {
        return this.f46061l0;
    }

    protected boolean Q0() {
        return false;
    }

    protected boolean Q1(m mVar) {
        return true;
    }

    protected abstract float R0(float f10, C1276u c1276u, C1276u[] c1276uArr);

    protected boolean R1() {
        return false;
    }

    protected final MediaFormat S0() {
        return this.f46056g0;
    }

    protected boolean S1(C1276u c1276u) {
        return false;
    }

    protected abstract List<m> T0(w wVar, C1276u c1276u, boolean z10);

    protected abstract int T1(w wVar, C1276u c1276u);

    protected long U0(boolean z10, long j10, long j11) {
        return super.n(j10, j11);
    }

    protected long V0() {
        return this.f46030P0;
    }

    protected abstract j.a W0(m mVar, C1276u c1276u, MediaCrypto mediaCrypto, float f10);

    protected final long X0() {
        return this.f46044W0.f46085c;
    }

    protected final void X1(long j10) {
        C1276u c1276uJ = this.f46044W0.f46086d.j(j10);
        if (c1276uJ == null && this.f46048Y0 && this.f46056g0 != null) {
            c1276uJ = this.f46044W0.f46086d.i();
        }
        if (c1276uJ != null) {
            this.f46043W = c1276uJ;
        } else if (!this.f46057h0 || this.f46043W == null) {
            return;
        }
        t1((C1276u) C1774a.f(this.f46043W), this.f46056g0);
        this.f46057h0 = false;
        this.f46048Y0 = false;
    }

    protected final long Y0() {
        return this.f46044W0.f46084b;
    }

    protected float Z0() {
        return this.f46052c0;
    }

    protected final u0.a a1() {
        return this.f46049Z;
    }

    @Override // androidx.media3.exoplayer.v0
    public final int b(C1276u c1276u) throws C1457h {
        try {
            return T1(this.f46021L, c1276u);
        } catch (F.c e10) {
            throw R(e10, c1276u, 4002);
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC1453d
    protected void b0() {
        this.f46041V = null;
        L1(f.f46082e);
        this.f46037T.clear();
        L0();
    }

    protected abstract void b1(p131i1.f fVar);

    @Override // androidx.media3.exoplayer.AbstractC1453d
    protected void c0(boolean z10, boolean z11) {
        this.f46042V0 = new p146j1.b();
    }

    @Override // androidx.media3.exoplayer.AbstractC1453d
    protected void e0(long j10, boolean z10) throws C1457h {
        this.f46032Q0 = false;
        this.f46034R0 = false;
        this.f46038T0 = false;
        if (this.f46013E0) {
            this.f46033R.j();
            this.f46031Q.j();
            this.f46014F0 = false;
            this.f46039U.d();
        } else {
            K0();
        }
        if (this.f46044W0.f46086d.l() > 0) {
            this.f46036S0 = true;
        }
        this.f46044W0.f46086d.c();
        this.f46037T.clear();
    }

    @Override // androidx.media3.exoplayer.u0
    public boolean f() {
        return this.f46034R0;
    }

    @Override // androidx.media3.exoplayer.u0
    public boolean g() {
        return this.f46041V != null && (a0() || c1() || (this.f46074y0 != -9223372036854775807L && T().b() < this.f46074y0));
    }

    @Override // androidx.media3.exoplayer.AbstractC1453d
    protected void h0() {
        try {
            C0();
            E1();
        } finally {
            O1(null);
        }
    }

    protected final boolean h1() {
        return this.f46013E0;
    }

    protected final boolean i1(C1276u c1276u) {
        return this.f46047Y == null && S1(c1276u);
    }

    @Override // androidx.media3.exoplayer.u0
    public void k(long j10, long j11) throws C1457h {
        boolean z10 = false;
        if (this.f46038T0) {
            this.f46038T0 = false;
            z1();
        }
        C1457h c1457h = this.f46040U0;
        if (c1457h != null) {
            this.f46040U0 = null;
            throw c1457h;
        }
        try {
            if (this.f46034R0) {
                F1();
                return;
            }
            if (this.f46041V != null || C1(2)) {
                n1();
                if (this.f46013E0) {
                    J.a("bypassRender");
                    while (r0(j10, j11)) {
                    }
                    J.b();
                } else if (this.f46054e0 != null) {
                    long jB = T().b();
                    J.a("drainAndFeed");
                    while (G0(j10, j11) && P1(jB)) {
                    }
                    while (I0() && P1(jB)) {
                    }
                    J.b();
                } else {
                    this.f46042V0.f37480d += o0(j10);
                    C1(1);
                }
                this.f46042V0.c();
            }
        } catch (IllegalStateException e10) {
            if (!k1(e10)) {
                throw e10;
            }
            p1(e10);
            if (S.f22447a >= 21 && m1(e10)) {
                z10 = true;
            }
            if (z10) {
                E1();
            }
            l lVarB0 = B0(e10, P0());
            throw S(lVarB0, this.f46041V, z10, lVarB0.f45995v == 1101 ? 4006 : 4003);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0036, code lost:
    
        if (r5 >= r1) goto L13;
     */
    @Override // androidx.media3.exoplayer.AbstractC1453d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void k0(Z0.C1276u[] r13, long r14, long r16, x1.D.b r18) {
        /*
            r12 = this;
            r0 = r12
            s1.t$f r1 = r0.f46044W0
            long r1 = r1.f46085c
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L20
            s1.t$f r1 = new s1.t$f
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5 = r1
            r8 = r14
            r10 = r16
            r5.<init>(r6, r8, r10)
            r12.L1(r1)
            goto L65
        L20:
            java.util.ArrayDeque<s1.t$f> r1 = r0.f46037T
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L55
            long r1 = r0.f46028O0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L38
            long r5 = r0.f46046X0
            int r7 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r7 == 0) goto L55
            int r1 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r1 < 0) goto L55
        L38:
            s1.t$f r1 = new s1.t$f
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5 = r1
            r8 = r14
            r10 = r16
            r5.<init>(r6, r8, r10)
            r12.L1(r1)
            s1.t$f r1 = r0.f46044W0
            long r1 = r1.f46085c
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L65
            r12.w1()
            goto L65
        L55:
            java.util.ArrayDeque<s1.t$f> r1 = r0.f46037T
            s1.t$f r9 = new s1.t$f
            long r3 = r0.f46028O0
            r2 = r9
            r5 = r14
            r7 = r16
            r2.<init>(r3, r5, r7)
            r1.add(r9)
        L65:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p281s1.t.k0(Z0.u[], long, long, x1.D$b):void");
    }

    @Override // androidx.media3.exoplayer.u0
    public final long n(long j10, long j11) {
        return U0(this.f46073x0, j10, j11);
    }

    protected final void n1() throws C1457h {
        C1276u c1276u;
        if (this.f46054e0 != null || this.f46013E0 || (c1276u = this.f46041V) == null) {
            return;
        }
        if (i1(c1276u)) {
            e1(c1276u);
            return;
        }
        K1(this.f46047Y);
        if (this.f46045X == null || g1()) {
            try {
                InterfaceC3052m interfaceC3052m = this.f46045X;
                o1(this.f46050a0, interfaceC3052m != null && interfaceC3052m.h((String) C1774a.j(c1276u.f12337n)));
            } catch (d e10) {
                throw R(e10, c1276u, 4001);
            }
        }
        MediaCrypto mediaCrypto = this.f46050a0;
        if (mediaCrypto == null || this.f46054e0 != null) {
            return;
        }
        mediaCrypto.release();
        this.f46050a0 = null;
    }

    protected abstract void p1(Exception exc);

    protected abstract void q1(String str, j.a aVar, long j10, long j11);

    protected abstract void r1(String str);

    protected abstract p146j1.c s0(m mVar, C1276u c1276u, C1276u c1276u2);

    /* JADX WARN: Code duplicated, block: B:44:0x00ab  */
    protected p146j1.c s1(r rVar) throws C1457h {
        int i10;
        boolean z10 = true;
        this.f46036S0 = true;
        C1276u c1276uK = (C1276u) C1774a.f(rVar.f37512b);
        String str = c1276uK.f12337n;
        if (str == null) {
            throw R(new IllegalArgumentException("Sample MIME type is null."), c1276uK, 4005);
        }
        if (Objects.equals(str, "video/av01") && !c1276uK.f12340q.isEmpty()) {
            c1276uK = c1276uK.a().b0(null).K();
        }
        C1276u c1276u = c1276uK;
        O1(rVar.f37511a);
        this.f46041V = c1276u;
        if (this.f46013E0) {
            this.f46015G0 = true;
            return null;
        }
        j jVar = this.f46054e0;
        if (jVar == null) {
            this.f46059j0 = null;
            n1();
            return null;
        }
        m mVar = (m) C1774a.f(this.f46061l0);
        C1276u c1276u2 = (C1276u) C1774a.f(this.f46055f0);
        if (H0(mVar, c1276u, this.f46045X, this.f46047Y)) {
            E0();
            return new p146j1.c(mVar.f45996a, c1276u2, c1276u, 0, 128);
        }
        boolean z11 = this.f46047Y != this.f46045X;
        C1774a.h(!z11 || S.f22447a >= 23);
        p146j1.c cVarS0 = s0(mVar, c1276u2, c1276u);
        int i11 = cVarS0.f37492d;
        if (i11 != 0) {
            i10 = 16;
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        throw new IllegalStateException();
                    }
                    if (V1(c1276u)) {
                        this.f46055f0 = c1276u;
                        if (z11 && !F0()) {
                            i10 = 2;
                        }
                    }
                } else if (V1(c1276u)) {
                    this.f46016H0 = true;
                    this.f46017I0 = 1;
                    int i12 = this.f46062m0;
                    if (i12 != 2 && (i12 != 1 || c1276u.f12343t != c1276u2.f12343t || c1276u.f12344u != c1276u2.f12344u)) {
                        z10 = false;
                    }
                    this.f46070u0 = z10;
                    this.f46055f0 = c1276u;
                    if (z11 && !F0()) {
                        i10 = 2;
                    }
                }
            } else if (V1(c1276u)) {
                this.f46055f0 = c1276u;
                if (!z11 ? !D0() : !F0()) {
                    i10 = 2;
                }
            }
            return (cVarS0.f37492d != 0 || (this.f46054e0 == jVar && this.f46020K0 != 3)) ? cVarS0 : new p146j1.c(mVar.f45996a, c1276u2, c1276u, 0, i10);
        }
        E0();
        i10 = 0;
        if (cVarS0.f37492d != 0) {
        }
    }

    protected abstract void t1(C1276u c1276u, MediaFormat mediaFormat);

    protected void v1(long j10) {
        this.f46046X0 = j10;
        while (!this.f46037T.isEmpty() && j10 >= this.f46037T.peek().f46083a) {
            L1((f) C1774a.f(this.f46037T.poll()));
            w1();
        }
    }

    @Override // androidx.media3.exoplayer.u0
    public void y(float f10, float f11) throws C1457h {
        this.f46052c0 = f10;
        this.f46053d0 = f11;
        V1(this.f46055f0);
    }

    /* JADX INFO: compiled from: MediaCodecRenderer.java */
    public static class d extends Exception {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final String f46076q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final boolean f46077u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final m f46078v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final String f46079w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final d f46080x;

        public d(C1276u c1276u, Throwable th, boolean z10, int i10) {
            this("Decoder init failed: [" + i10 + "], " + c1276u, th, c1276u.f12337n, z10, null, b(i10), null);
        }

        private static String b(int i10) {
            return "androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_" + (i10 < 0 ? "neg_" : "") + Math.abs(i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public d c(d dVar) {
            return new d(getMessage(), getCause(), this.f46076q, this.f46077u, this.f46078v, this.f46079w, dVar);
        }

        private static String d(Throwable th) {
            if (th instanceof MediaCodec.CodecException) {
                return ((MediaCodec.CodecException) th).getDiagnosticInfo();
            }
            return null;
        }

        public d(C1276u c1276u, Throwable th, boolean z10, m mVar) {
            this("Decoder init failed: " + mVar.f45996a + ", " + c1276u, th, c1276u.f12337n, z10, mVar, S.f22447a >= 21 ? d(th) : null, null);
        }

        private d(String str, Throwable th, String str2, boolean z10, m mVar, String str3, d dVar) {
            super(str, th);
            this.f46076q = str2;
            this.f46077u = z10;
            this.f46078v = mVar;
            this.f46079w = str3;
            this.f46080x = dVar;
        }
    }

    protected void F1() {
    }

    @Override // androidx.media3.exoplayer.AbstractC1453d
    protected void i0() {
    }

    @Override // androidx.media3.exoplayer.AbstractC1453d
    protected void j0() {
    }

    protected void w1() {
    }

    protected void u1(long j10) {
    }

    protected void x1(p131i1.f fVar) {
    }

    protected void y1(C1276u c1276u) {
    }
}
