package p176l1;

import T8.AbstractC1093y;
import Z0.C1259c;
import Z0.C1262f;
import Z0.C1276u;
import Z0.I;
import Z0.M;
import android.annotation.SuppressLint;
import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import androidx.media3.exoplayer.C1457h;
import androidx.media3.exoplayer.u0;
import androidx.media3.exoplayer.v0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import java.util.Objects;
import p037c1.C1774a;
import p037c1.C1793u;
import p037c1.S;
import p037c1.r;
import p131i1.f;
import p281s1.F;
import p281s1.j;
import p281s1.m;
import p281s1.t;
import p281s1.w;

/* JADX INFO: compiled from: MediaCodecAudioRenderer.java */
/* JADX INFO: loaded from: classes.dex */
public class V extends t implements p146j1.t {

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private final Context f38853a1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private final InterfaceC2949x.a f38854b1;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private final InterfaceC2950y f38855c1;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private int f38856d1;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    private boolean f38857e1;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    private boolean f38858f1;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    private C1276u f38859g1;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    private C1276u f38860h1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private long f38861i1;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    private boolean f38862j1;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    private boolean f38863k1;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    private boolean f38864l1;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    private int f38865m1;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    private boolean f38866n1;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    private long f38867o1;

    /* JADX INFO: compiled from: MediaCodecAudioRenderer.java */
    private static final class b {
        public static void a(InterfaceC2950y interfaceC2950y, Object obj) {
            interfaceC2950y.c((AudioDeviceInfo) obj);
        }
    }

    /* JADX INFO: compiled from: MediaCodecAudioRenderer.java */
    private final class c implements InterfaceC2950y.d {
        private c() {
        }

        @Override // p176l1.InterfaceC2950y.d
        public void a(long j10) {
            V.this.f38854b1.H(j10);
        }

        @Override // p176l1.InterfaceC2950y.d
        public void b(InterfaceC2950y.a aVar) {
            V.this.f38854b1.o(aVar);
        }

        @Override // p176l1.InterfaceC2950y.d
        public void c(InterfaceC2950y.a aVar) {
            V.this.f38854b1.p(aVar);
        }

        @Override // p176l1.InterfaceC2950y.d
        public void d(Exception exc) {
            r.e("MediaCodecAudioRenderer", "Audio sink error", exc);
            V.this.f38854b1.n(exc);
        }

        @Override // p176l1.InterfaceC2950y.d
        public void e() {
            V.this.f38864l1 = true;
        }

        @Override // p176l1.InterfaceC2950y.d
        public void f() {
            u0.a aVarA1 = V.this.a1();
            if (aVarA1 != null) {
                aVarA1.a();
            }
        }

        @Override // p176l1.InterfaceC2950y.d
        public void g(int i10, long j10, long j11) {
            V.this.f38854b1.J(i10, j10, j11);
        }

        @Override // p176l1.InterfaceC2950y.d
        public void h() {
            V.this.g0();
        }

        @Override // p176l1.InterfaceC2950y.d
        public void i() {
            V.this.l2();
        }

        @Override // p176l1.InterfaceC2950y.d
        public void j() {
            u0.a aVarA1 = V.this.a1();
            if (aVarA1 != null) {
                aVarA1.b();
            }
        }

        @Override // p176l1.InterfaceC2950y.d
        public void q(boolean z10) {
            V.this.f38854b1.I(z10);
        }
    }

    public V(Context context, j.b bVar, w wVar, boolean z10, Handler handler, InterfaceC2949x interfaceC2949x, InterfaceC2950y interfaceC2950y) {
        super(1, bVar, wVar, z10, 44100.0f);
        this.f38853a1 = context.getApplicationContext();
        this.f38855c1 = interfaceC2950y;
        this.f38865m1 = -1000;
        this.f38854b1 = new InterfaceC2949x.a(handler, interfaceC2949x);
        this.f38867o1 = -9223372036854775807L;
        interfaceC2950y.s(new c());
    }

    private static boolean d2(String str) {
        if (S.f22447a < 24 && "OMX.SEC.aac.dec".equals(str) && "samsung".equals(S.f22449c)) {
            String str2 = S.f22448b;
            if (str2.startsWith("zeroflte") || str2.startsWith("herolte") || str2.startsWith("heroqlte")) {
                return true;
            }
        }
        return false;
    }

    private static boolean e2(String str) {
        return str.equals("OMX.google.opus.decoder") || str.equals("c2.android.opus.decoder") || str.equals("OMX.google.vorbis.decoder") || str.equals("c2.android.vorbis.decoder");
    }

    private static boolean f2() {
        if (S.f22447a == 23) {
            String str = S.f22450d;
            if ("ZTE B2017G".equals(str) || "AXON 7 mini".equals(str)) {
                return true;
            }
        }
        return false;
    }

    private int g2(C1276u c1276u) {
        C2937k c2937kH = this.f38855c1.h(c1276u);
        if (!c2937kH.f38922a) {
            return 0;
        }
        int i10 = c2937kH.f38923b ? 1536 : 512;
        return c2937kH.f38924c ? i10 | 2048 : i10;
    }

    private int h2(m mVar, C1276u c1276u) {
        int i10;
        if (!"OMX.google.raw.decoder".equals(mVar.f45996a) || (i10 = S.f22447a) >= 24 || (i10 == 23 && S.T0(this.f38853a1))) {
            return c1276u.f12338o;
        }
        return -1;
    }

    private static List<m> j2(w wVar, C1276u c1276u, boolean z10, InterfaceC2950y interfaceC2950y) {
        m mVarX;
        if (c1276u.f12337n == null) {
            return AbstractC1093y.z();
        }
        return (!interfaceC2950y.b(c1276u) || (mVarX = F.x()) == null) ? F.v(wVar, c1276u, z10, false) : AbstractC1093y.A(mVarX);
    }

    private void m2() {
        j jVarN0 = N0();
        if (jVarN0 != null && S.f22447a >= 35) {
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.f38865m1));
            jVarN0.a(bundle);
        }
    }

    private void n2() {
        long jO = this.f38855c1.o(f());
        if (jO != Long.MIN_VALUE) {
            if (!this.f38862j1) {
                jO = Math.max(this.f38861i1, jO);
            }
            this.f38861i1 = jO;
            this.f38862j1 = false;
        }
    }

    @Override // p281s1.t
    protected boolean A1(long j10, long j11, j jVar, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, C1276u c1276u) throws C1457h {
        C1774a.f(byteBuffer);
        this.f38867o1 = -9223372036854775807L;
        if (this.f38860h1 != null && (i11 & 2) != 0) {
            ((j) C1774a.f(jVar)).j(i10, false);
            return true;
        }
        if (z10) {
            if (jVar != null) {
                jVar.j(i10, false);
            }
            this.f46042V0.f37482f += i12;
            this.f38855c1.t();
            return true;
        }
        try {
            if (!this.f38855c1.z(byteBuffer, j12, i12)) {
                this.f38867o1 = j12;
                return false;
            }
            if (jVar != null) {
                jVar.j(i10, false);
            }
            this.f46042V0.f37481e += i12;
            return true;
        } catch (InterfaceC2950y.c e10) {
            throw S(e10, this.f38859g1, e10.f38967u, (!h1() || U().f37514a == 0) ? 5001 : 5004);
        } catch (InterfaceC2950y.f e11) {
            throw S(e11, c1276u, e11.f38972u, (!h1() || U().f37514a == 0) ? 5002 : 5003);
        }
    }

    @Override // p146j1.t
    public boolean E() {
        boolean z10 = this.f38864l1;
        this.f38864l1 = false;
        return z10;
    }

    @Override // p281s1.t
    protected void F1() throws C1457h {
        try {
            this.f38855c1.d();
            if (V0() != -9223372036854775807L) {
                this.f38867o1 = V0();
            }
        } catch (InterfaceC2950y.f e10) {
            throw S(e10, e10.f38973v, e10.f38972u, h1() ? 5003 : 5002);
        }
    }

    @Override // p281s1.t, androidx.media3.exoplayer.AbstractC1453d, androidx.media3.exoplayer.s0.b
    public void G(int i10, Object obj) {
        if (i10 == 2) {
            this.f38855c1.n(((Float) C1774a.f(obj)).floatValue());
            return;
        }
        if (i10 == 3) {
            this.f38855c1.x((C1259c) C1774a.f((C1259c) obj));
            return;
        }
        if (i10 == 6) {
            this.f38855c1.A((C1262f) C1774a.f((C1262f) obj));
            return;
        }
        if (i10 == 12) {
            if (S.f22447a >= 23) {
                b.a(this.f38855c1, obj);
            }
        } else if (i10 == 16) {
            this.f38865m1 = ((Integer) C1774a.f(obj)).intValue();
            m2();
        } else if (i10 == 9) {
            this.f38855c1.B(((Boolean) C1774a.f(obj)).booleanValue());
        } else if (i10 != 10) {
            super.G(i10, obj);
        } else {
            this.f38855c1.j(((Integer) C1774a.f(obj)).intValue());
        }
    }

    @Override // p281s1.t
    protected float R0(float f10, C1276u c1276u, C1276u[] c1276uArr) {
        int iMax = -1;
        for (C1276u c1276u2 : c1276uArr) {
            int i10 = c1276u2.f12314C;
            if (i10 != -1) {
                iMax = Math.max(iMax, i10);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return f10 * iMax;
    }

    @Override // p281s1.t
    protected boolean S1(C1276u c1276u) {
        if (U().f37514a != 0) {
            int iG2 = g2(c1276u);
            if ((iG2 & 512) != 0) {
                if (U().f37514a == 2 || (iG2 & 1024) != 0) {
                    return true;
                }
                if (c1276u.f12316E == 0 && c1276u.f12317F == 0) {
                    return true;
                }
            }
        }
        return this.f38855c1.b(c1276u);
    }

    @Override // p281s1.t
    protected List<m> T0(w wVar, C1276u c1276u, boolean z10) {
        return F.w(j2(wVar, c1276u, z10, this.f38855c1), c1276u);
    }

    @Override // p281s1.t
    protected int T1(w wVar, C1276u c1276u) {
        int i10;
        boolean z10;
        if (!I.o(c1276u.f12337n)) {
            return v0.B(0);
        }
        int i11 = S.f22447a >= 21 ? 32 : 0;
        boolean z11 = true;
        boolean z12 = c1276u.f12322K != 0;
        boolean zU1 = t.U1(c1276u);
        if (!zU1 || (z12 && F.x() == null)) {
            i10 = 0;
        } else {
            int iG2 = g2(c1276u);
            if (this.f38855c1.b(c1276u)) {
                return v0.t(4, 8, i11, iG2);
            }
            i10 = iG2;
        }
        if ("audio/raw".equals(c1276u.f12337n) && !this.f38855c1.b(c1276u)) {
            return v0.B(1);
        }
        if (!this.f38855c1.b(S.p0(2, c1276u.f12313B, c1276u.f12314C))) {
            return v0.B(1);
        }
        List<m> listJ2 = j2(wVar, c1276u, false, this.f38855c1);
        if (listJ2.isEmpty()) {
            return v0.B(1);
        }
        if (!zU1) {
            return v0.B(2);
        }
        m mVar = listJ2.get(0);
        boolean zM = mVar.m(c1276u);
        if (!zM) {
            int i12 = 1;
            while (true) {
                if (i12 >= listJ2.size()) {
                    z10 = true;
                    z11 = zM;
                    break;
                }
                m mVar2 = listJ2.get(i12);
                if (mVar2.m(c1276u)) {
                    z10 = false;
                    mVar = mVar2;
                    break;
                }
                i12++;
            }
        } else {
            z10 = true;
            z11 = zM;
            break;
        }
        return v0.e(z11 ? 4 : 3, (z11 && mVar.p(c1276u)) ? 16 : 8, i11, mVar.f46003h ? 64 : 0, z10 ? 128 : 0, i10);
    }

    @Override // p281s1.t
    public long U0(boolean z10, long j10, long j11) {
        long j12 = this.f38867o1;
        if (j12 == -9223372036854775807L) {
            return super.U0(z10, j10, j11);
        }
        long jC1 = (long) (((j12 - j10) / (m() != null ? m().f11943a : 1.0f)) / 2.0f);
        if (this.f38866n1) {
            jC1 -= S.c1(T().b()) - j11;
        }
        return Math.max(10000L, jC1);
    }

    @Override // p281s1.t
    protected j.a W0(m mVar, C1276u c1276u, MediaCrypto mediaCrypto, float f10) {
        this.f38856d1 = i2(mVar, c1276u, Z());
        this.f38857e1 = d2(mVar.f45996a);
        this.f38858f1 = e2(mVar.f45996a);
        MediaFormat mediaFormatK2 = k2(c1276u, mVar.f45998c, this.f38856d1, f10);
        this.f38860h1 = (!"audio/raw".equals(mVar.f45997b) || "audio/raw".equals(c1276u.f12337n)) ? null : c1276u;
        return j.a.a(mVar, mediaFormatK2, c1276u, mediaCrypto);
    }

    @Override // p281s1.t, androidx.media3.exoplayer.AbstractC1453d
    protected void b0() {
        this.f38863k1 = true;
        this.f38859g1 = null;
        try {
            this.f38855c1.flush();
            try {
                super.b0();
            } finally {
                this.f38854b1.s(this.f46042V0);
            }
        } catch (Throwable th) {
            try {
                super.b0();
                throw th;
            } finally {
                this.f38854b1.s(this.f46042V0);
            }
        }
    }

    @Override // p281s1.t
    protected void b1(f fVar) {
        C1276u c1276u;
        if (S.f22447a < 29 || (c1276u = fVar.f36813u) == null || !Objects.equals(c1276u.f12337n, "audio/opus") || !h1()) {
            return;
        }
        ByteBuffer byteBuffer = (ByteBuffer) C1774a.f(fVar.f36818z);
        int i10 = ((C1276u) C1774a.f(fVar.f36813u)).f12316E;
        if (byteBuffer.remaining() == 8) {
            this.f38855c1.k(i10, (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000));
        }
    }

    @Override // p281s1.t, androidx.media3.exoplayer.AbstractC1453d
    protected void c0(boolean z10, boolean z11) {
        super.c0(z10, z11);
        this.f38854b1.t(this.f46042V0);
        if (U().f37515b) {
            this.f38855c1.w();
        } else {
            this.f38855c1.p();
        }
        this.f38855c1.v(Y());
        this.f38855c1.r(T());
    }

    @Override // p281s1.t, androidx.media3.exoplayer.AbstractC1453d
    protected void e0(long j10, boolean z10) throws C1457h {
        super.e0(j10, z10);
        this.f38855c1.flush();
        this.f38861i1 = j10;
        this.f38864l1 = false;
        this.f38862j1 = true;
    }

    @Override // p281s1.t, androidx.media3.exoplayer.u0
    public boolean f() {
        return super.f() && this.f38855c1.f();
    }

    @Override // androidx.media3.exoplayer.AbstractC1453d
    protected void f0() {
        this.f38855c1.release();
    }

    @Override // p281s1.t, androidx.media3.exoplayer.u0
    public boolean g() {
        return this.f38855c1.g() || super.g();
    }

    @Override // androidx.media3.exoplayer.u0, androidx.media3.exoplayer.v0
    public String getName() {
        return "MediaCodecAudioRenderer";
    }

    @Override // p281s1.t, androidx.media3.exoplayer.AbstractC1453d
    protected void h0() {
        this.f38864l1 = false;
        try {
            super.h0();
        } finally {
            if (this.f38863k1) {
                this.f38863k1 = false;
                this.f38855c1.reset();
            }
        }
    }

    @Override // p146j1.t
    public void i(M m10) {
        this.f38855c1.i(m10);
    }

    @Override // p281s1.t, androidx.media3.exoplayer.AbstractC1453d
    protected void i0() {
        super.i0();
        this.f38855c1.e();
        this.f38866n1 = true;
    }

    protected int i2(m mVar, C1276u c1276u, C1276u[] c1276uArr) {
        int iH2 = h2(mVar, c1276u);
        if (c1276uArr.length == 1) {
            return iH2;
        }
        for (C1276u c1276u2 : c1276uArr) {
            if (mVar.e(c1276u, c1276u2).f37492d != 0) {
                iH2 = Math.max(iH2, h2(mVar, c1276u2));
            }
        }
        return iH2;
    }

    @Override // p281s1.t, androidx.media3.exoplayer.AbstractC1453d
    protected void j0() {
        n2();
        this.f38866n1 = false;
        this.f38855c1.a();
        super.j0();
    }

    @SuppressLint({"InlinedApi"})
    protected MediaFormat k2(C1276u c1276u, String str, int i10, float f10) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("channel-count", c1276u.f12313B);
        mediaFormat.setInteger("sample-rate", c1276u.f12314C);
        C1793u.e(mediaFormat, c1276u.f12340q);
        C1793u.d(mediaFormat, "max-input-size", i10);
        int i11 = S.f22447a;
        if (i11 >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f10 != -1.0f && !f2()) {
                mediaFormat.setFloat("operating-rate", f10);
            }
        }
        if (i11 <= 28 && "audio/ac4".equals(c1276u.f12337n)) {
            mediaFormat.setInteger("ac4-is-sync", 1);
        }
        if (i11 >= 24 && this.f38855c1.y(S.p0(4, c1276u.f12313B, c1276u.f12314C)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        if (i11 >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        if (i11 >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.f38865m1));
        }
        return mediaFormat;
    }

    protected void l2() {
        this.f38862j1 = true;
    }

    @Override // p146j1.t
    public M m() {
        return this.f38855c1.m();
    }

    @Override // p281s1.t
    protected void p1(Exception exc) {
        r.e("MediaCodecAudioRenderer", "Audio codec error", exc);
        this.f38854b1.m(exc);
    }

    @Override // p281s1.t
    protected void q1(String str, j.a aVar, long j10, long j11) {
        this.f38854b1.q(str, j10, j11);
    }

    @Override // p281s1.t
    protected void r1(String str) {
        this.f38854b1.r(str);
    }

    @Override // p281s1.t
    protected p146j1.c s0(m mVar, C1276u c1276u, C1276u c1276u2) {
        p146j1.c cVarE = mVar.e(c1276u, c1276u2);
        int i10 = cVarE.f37493e;
        if (i1(c1276u2)) {
            i10 |= 32768;
        }
        if (h2(mVar, c1276u2) > this.f38856d1) {
            i10 |= 64;
        }
        int i11 = i10;
        return new p146j1.c(mVar.f45996a, c1276u, c1276u2, i11 != 0 ? 0 : cVarE.f37492d, i11);
    }

    @Override // p281s1.t
    protected p146j1.c s1(p146j1.r rVar) throws C1457h {
        C1276u c1276u = (C1276u) C1774a.f(rVar.f37512b);
        this.f38859g1 = c1276u;
        p146j1.c cVarS1 = super.s1(rVar);
        this.f38854b1.u(c1276u, cVarS1);
        return cVarS1;
    }

    @Override // p281s1.t
    protected void t1(C1276u c1276u, MediaFormat mediaFormat) throws C1457h {
        int iO0;
        int i10;
        C1276u c1276u2 = this.f38860h1;
        int[] iArrA = null;
        if (c1276u2 != null) {
            c1276u = c1276u2;
        } else if (N0() != null) {
            C1774a.f(mediaFormat);
            if ("audio/raw".equals(c1276u.f12337n)) {
                iO0 = c1276u.f12315D;
            } else if (S.f22447a < 24 || !mediaFormat.containsKey("pcm-encoding")) {
                iO0 = mediaFormat.containsKey("v-bits-per-sample") ? S.o0(mediaFormat.getInteger("v-bits-per-sample")) : 2;
            } else {
                iO0 = mediaFormat.getInteger("pcm-encoding");
            }
            C1276u c1276uK = new C1276u.b().o0("audio/raw").i0(iO0).V(c1276u.f12316E).W(c1276u.f12317F).h0(c1276u.f12334k).T(c1276u.f12335l).a0(c1276u.f12324a).c0(c1276u.f12325b).d0(c1276u.f12326c).e0(c1276u.f12327d).q0(c1276u.f12328e).m0(c1276u.f12329f).N(mediaFormat.getInteger("channel-count")).p0(mediaFormat.getInteger("sample-rate")).K();
            if (this.f38857e1 && c1276uK.f12313B == 6 && (i10 = c1276u.f12313B) < 6) {
                iArrA = new int[i10];
                for (int i11 = 0; i11 < c1276u.f12313B; i11++) {
                    iArrA[i11] = i11;
                }
            } else if (this.f38858f1) {
                iArrA = G1.S.a(c1276uK.f12313B);
            }
            c1276u = c1276uK;
        }
        try {
            if (S.f22447a >= 29) {
                if (!h1() || U().f37514a == 0) {
                    this.f38855c1.l(0);
                } else {
                    this.f38855c1.l(U().f37514a);
                }
            }
            this.f38855c1.u(c1276u, 0, iArrA);
        } catch (InterfaceC2950y.b e10) {
            throw R(e10, e10.f38965q, 5001);
        }
    }

    @Override // p281s1.t
    protected void u1(long j10) {
        this.f38855c1.q(j10);
    }

    @Override // p281s1.t
    protected void w1() {
        super.w1();
        this.f38855c1.t();
    }

    @Override // p146j1.t
    public long x() {
        if (getState() == 2) {
            n2();
        }
        return this.f38861i1;
    }

    @Override // androidx.media3.exoplayer.AbstractC1453d, androidx.media3.exoplayer.u0
    public p146j1.t O() {
        return this;
    }
}
