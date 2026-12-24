package D1;

import T8.AbstractC1093y;
import Z0.A;
import Z0.C1259c;
import Z0.C1276u;
import Z0.H;
import Z0.L;
import Z0.M;
import Z0.N;
import Z0.Y;
import Z0.h0;
import Z0.l0;
import android.os.SystemClock;
import android.text.TextUtils;
import app.notifee.core.event.BlockStateEvent;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.Locale;
import p037c1.S;
import p037c1.r;
import p146j1.c;
import p161k1.InterfaceC2858b;
import p176l1.InterfaceC2950y;
import p356x1.B;
import p356x1.C3284y;

/* JADX INFO: compiled from: EventLogger.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements InterfaceC2858b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final NumberFormat f1545e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f1546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Y.d f1547b = new Y.d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Y.b f1548c = new Y.b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f1549d = SystemClock.elapsedRealtime();

    static {
        NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
        f1545e = numberFormat;
        numberFormat.setMinimumFractionDigits(2);
        numberFormat.setMaximumFractionDigits(2);
        numberFormat.setGroupingUsed(false);
    }

    public a(String str) {
        this.f1546a = str;
    }

    private static String A0(int i10) {
        if (i10 == 0) {
            return "REPEAT";
        }
        if (i10 == 1) {
            return "AUTO";
        }
        if (i10 != 2) {
            return i10 != 3 ? "?" : "PLAYLIST_CHANGED";
        }
        return "SEEK";
    }

    private static String B0(int i10) {
        if (i10 == 1) {
            return "USER_REQUEST";
        }
        if (i10 == 2) {
            return "AUDIO_FOCUS_LOSS";
        }
        if (i10 == 3) {
            return "AUDIO_BECOMING_NOISY";
        }
        if (i10 != 4) {
            return i10 != 5 ? "?" : "END_OF_MEDIA_ITEM";
        }
        return "REMOTE";
    }

    private static String C0(int i10) {
        if (i10 != 0) {
            return i10 != 1 ? "?" : "TRANSIENT_AUDIO_FOCUS_LOSS";
        }
        return "NONE";
    }

    private static String D0(int i10) {
        if (i10 == 0) {
            return "OFF";
        }
        if (i10 != 1) {
            return i10 != 2 ? "?" : "ALL";
        }
        return "ONE";
    }

    private static String E0(int i10) {
        if (i10 == 1) {
            return "IDLE";
        }
        if (i10 == 2) {
            return "BUFFERING";
        }
        if (i10 != 3) {
            return i10 != 4 ? "?" : "ENDED";
        }
        return "READY";
    }

    private static String F0(long j10) {
        return j10 == -9223372036854775807L ? "?" : f1545e.format(j10 / 1000.0f);
    }

    private static String G0(int i10) {
        if (i10 != 0) {
            return i10 != 1 ? "?" : "SOURCE_UPDATE";
        }
        return "PLAYLIST_CHANGED";
    }

    private static String H0(boolean z10) {
        return z10 ? "[X]" : "[ ]";
    }

    private static String J(InterfaceC2950y.a aVar) {
        return aVar.f38959a + "," + aVar.f38961c + "," + aVar.f38960b + "," + aVar.f38962d + "," + aVar.f38963e + "," + aVar.f38964f;
    }

    private void J0(InterfaceC2858b.a aVar, String str) {
        I0(g0(aVar, str, null, null));
    }

    private void K0(InterfaceC2858b.a aVar, String str, String str2) {
        I0(g0(aVar, str, str2, null));
    }

    private void M0(InterfaceC2858b.a aVar, String str, String str2, Throwable th) {
        L0(g0(aVar, str, str2, th));
    }

    private void N0(InterfaceC2858b.a aVar, String str, Throwable th) {
        L0(g0(aVar, str, null, th));
    }

    private void O0(InterfaceC2858b.a aVar, String str, Exception exc) {
        M0(aVar, "internalError", str, exc);
    }

    private void P0(H h10, String str) {
        for (int i10 = 0; i10 < h10.i(); i10++) {
            I0(str + h10.g(i10));
        }
    }

    private static String f0(int i10) {
        switch (i10) {
            case 0:
                return "AUTO_TRANSITION";
            case 1:
                return "SEEK";
            case 2:
                return "SEEK_ADJUSTMENT";
            case 3:
                return "SKIP";
            case 4:
                return "REMOVE";
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                return "INTERNAL";
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return "SILENCE_SKIP";
            default:
                return "?";
        }
    }

    private String g0(InterfaceC2858b.a aVar, String str, String str2, Throwable th) {
        String str3 = str + " [" + y0(aVar);
        if (th instanceof L) {
            str3 = str3 + ", errorCode=" + ((L) th).f();
        }
        if (str2 != null) {
            str3 = str3 + ", " + str2;
        }
        String strF = r.f(th);
        if (!TextUtils.isEmpty(strF)) {
            str3 = str3 + "\n  " + strF.replace("\n", "\n  ") + '\n';
        }
        return str3 + "]";
    }

    private String y0(InterfaceC2858b.a aVar) {
        String str = "window=" + aVar.f37849c;
        if (aVar.f37850d != null) {
            str = str + ", period=" + aVar.f37848b.f(aVar.f37850d.f48796a);
            if (aVar.f37850d.b()) {
                str = (str + ", adGroup=" + aVar.f37850d.f48797b) + ", ad=" + aVar.f37850d.f48798c;
            }
        }
        return "eventTime=" + F0(aVar.f37847a - this.f1549d) + ", mediaPos=" + F0(aVar.f37851e) + ", " + str;
    }

    @Override // p161k1.InterfaceC2858b
    public void A(InterfaceC2858b.a aVar, String str, long j10, long j11) {
        K0(aVar, "audioDecoderInitialized", str);
    }

    @Override // p161k1.InterfaceC2858b
    public void B(InterfaceC2858b.a aVar, InterfaceC2950y.a aVar2) {
        K0(aVar, "audioTrackReleased", J(aVar2));
    }

    @Override // p161k1.InterfaceC2858b
    public void C(InterfaceC2858b.a aVar, Object obj, long j10) {
        K0(aVar, "renderedFirstFrame", String.valueOf(obj));
    }

    @Override // p161k1.InterfaceC2858b
    public void G(InterfaceC2858b.a aVar, String str, long j10, long j11) {
        K0(aVar, "videoDecoderInitialized", str);
    }

    @Override // p161k1.InterfaceC2858b
    public void I(InterfaceC2858b.a aVar, B b10) {
        K0(aVar, "downstreamFormat", C1276u.k(b10.f48790c));
    }

    protected void I0(String str) {
        r.b(this.f1546a, str);
    }

    @Override // p161k1.InterfaceC2858b
    public void K(InterfaceC2858b.a aVar, B b10) {
        K0(aVar, "upstreamDiscarded", C1276u.k(b10.f48790c));
    }

    protected void L0(String str) {
        r.d(this.f1546a, str);
    }

    @Override // p161k1.InterfaceC2858b
    public void N(InterfaceC2858b.a aVar, p146j1.b bVar) {
        J0(aVar, "videoDisabled");
    }

    @Override // p161k1.InterfaceC2858b
    public void O(InterfaceC2858b.a aVar, N.e eVar, N.e eVar2, int i10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("reason=");
        sb2.append(f0(i10));
        sb2.append(", PositionInfo:old [");
        sb2.append("mediaItem=");
        sb2.append(eVar.f11961c);
        sb2.append(", period=");
        sb2.append(eVar.f11964f);
        sb2.append(", pos=");
        sb2.append(eVar.f11965g);
        if (eVar.f11967i != -1) {
            sb2.append(", contentPos=");
            sb2.append(eVar.f11966h);
            sb2.append(", adGroup=");
            sb2.append(eVar.f11967i);
            sb2.append(", ad=");
            sb2.append(eVar.f11968j);
        }
        sb2.append("], PositionInfo:new [");
        sb2.append("mediaItem=");
        sb2.append(eVar2.f11961c);
        sb2.append(", period=");
        sb2.append(eVar2.f11964f);
        sb2.append(", pos=");
        sb2.append(eVar2.f11965g);
        if (eVar2.f11967i != -1) {
            sb2.append(", contentPos=");
            sb2.append(eVar2.f11966h);
            sb2.append(", adGroup=");
            sb2.append(eVar2.f11967i);
            sb2.append(", ad=");
            sb2.append(eVar2.f11968j);
        }
        sb2.append("]");
        K0(aVar, "positionDiscontinuity", sb2.toString());
    }

    @Override // p161k1.InterfaceC2858b
    public void Q(InterfaceC2858b.a aVar) {
        J0(aVar, "drmSessionReleased");
    }

    @Override // p161k1.InterfaceC2858b
    public void R(InterfaceC2858b.a aVar, p146j1.b bVar) {
        J0(aVar, "audioDisabled");
    }

    @Override // p161k1.InterfaceC2858b
    public void S(InterfaceC2858b.a aVar, String str) {
        K0(aVar, "audioDecoderReleased", str);
    }

    @Override // p161k1.InterfaceC2858b
    public void U(InterfaceC2858b.a aVar, int i10, int i11) {
        K0(aVar, "surfaceSize", i10 + ", " + i11);
    }

    @Override // p161k1.InterfaceC2858b
    public void V(InterfaceC2858b.a aVar, p146j1.b bVar) {
        J0(aVar, "audioEnabled");
    }

    @Override // p161k1.InterfaceC2858b
    public void W(InterfaceC2858b.a aVar, InterfaceC2950y.a aVar2) {
        K0(aVar, "audioTrackInit", J(aVar2));
    }

    @Override // p161k1.InterfaceC2858b
    public void Y(InterfaceC2858b.a aVar, boolean z10) {
        K0(aVar, "isPlaying", Boolean.toString(z10));
    }

    @Override // p161k1.InterfaceC2858b
    public void Z(InterfaceC2858b.a aVar, int i10) {
        K0(aVar, "playbackSuppressionReason", C0(i10));
    }

    @Override // p161k1.InterfaceC2858b
    public void a0(InterfaceC2858b.a aVar, H h10) {
        I0("metadata [" + y0(aVar));
        P0(h10, "  ");
        I0("]");
    }

    @Override // p161k1.InterfaceC2858b
    public void c0(InterfaceC2858b.a aVar, A a10, int i10) {
        I0("mediaItem [" + y0(aVar) + ", reason=" + A0(i10) + "]");
    }

    @Override // p161k1.InterfaceC2858b
    public void d(InterfaceC2858b.a aVar, C1276u c1276u, c cVar) {
        K0(aVar, "videoInputFormat", C1276u.k(c1276u));
    }

    @Override // p161k1.InterfaceC2858b
    public void d0(InterfaceC2858b.a aVar, L l10) {
        N0(aVar, "playerFailed", l10);
    }

    @Override // p161k1.InterfaceC2858b
    public void e0(InterfaceC2858b.a aVar, String str) {
        K0(aVar, "videoDecoderReleased", str);
    }

    @Override // p161k1.InterfaceC2858b
    public void f(InterfaceC2858b.a aVar, M m10) {
        K0(aVar, "playbackParameters", m10.toString());
    }

    @Override // p161k1.InterfaceC2858b
    public void g(InterfaceC2858b.a aVar, int i10) {
        K0(aVar, "drmSessionAcquired", "state=" + i10);
    }

    @Override // p161k1.InterfaceC2858b
    public void h(InterfaceC2858b.a aVar) {
        J0(aVar, "drmKeysLoaded");
    }

    @Override // p161k1.InterfaceC2858b
    public void j(InterfaceC2858b.a aVar, Exception exc) {
        O0(aVar, "drmSessionManagerError", exc);
    }

    @Override // p161k1.InterfaceC2858b
    public void j0(InterfaceC2858b.a aVar, int i10, long j10, long j11) {
        M0(aVar, "audioTrackUnderrun", i10 + ", " + j10 + ", " + j11, null);
    }

    @Override // p161k1.InterfaceC2858b
    public void l(InterfaceC2858b.a aVar, int i10) {
        int iM = aVar.f37848b.m();
        int iT = aVar.f37848b.t();
        I0("timeline [" + y0(aVar) + ", periodCount=" + iM + ", windowCount=" + iT + ", reason=" + G0(i10));
        for (int i11 = 0; i11 < Math.min(iM, 3); i11++) {
            aVar.f37848b.j(i11, this.f1548c);
            I0("  period [" + F0(this.f1548c.l()) + "]");
        }
        if (iM > 3) {
            I0("  ...");
        }
        for (int i12 = 0; i12 < Math.min(iT, 3); i12++) {
            aVar.f37848b.r(i12, this.f1547b);
            I0("  window [" + F0(this.f1547b.e()) + ", seekable=" + this.f1547b.f12034h + ", dynamic=" + this.f1547b.f12035i + "]");
        }
        if (iT > 3) {
            I0("  ...");
        }
        I0("]");
    }

    @Override // p161k1.InterfaceC2858b
    public void l0(InterfaceC2858b.a aVar, float f10) {
        K0(aVar, "volume", Float.toString(f10));
    }

    @Override // p161k1.InterfaceC2858b
    public void n(InterfaceC2858b.a aVar) {
        J0(aVar, "drmKeysRemoved");
    }

    @Override // p161k1.InterfaceC2858b
    public void n0(InterfaceC2858b.a aVar, int i10) {
        K0(aVar, "repeatMode", D0(i10));
    }

    @Override // p161k1.InterfaceC2858b
    public void o(InterfaceC2858b.a aVar, C3284y c3284y, B b10, IOException iOException, boolean z10) {
        O0(aVar, "loadError", iOException);
    }

    @Override // p161k1.InterfaceC2858b
    public void q0(InterfaceC2858b.a aVar, C1259c c1259c) {
        K0(aVar, "audioAttributes", c1259c.f12090a + "," + c1259c.f12091b + "," + c1259c.f12092c + "," + c1259c.f12093d);
    }

    @Override // p161k1.InterfaceC2858b
    public void r0(InterfaceC2858b.a aVar, l0 l0Var) {
        K0(aVar, "videoSize", l0Var.f12248a + ", " + l0Var.f12249b);
    }

    @Override // p161k1.InterfaceC2858b
    public void t(InterfaceC2858b.a aVar, boolean z10) {
        K0(aVar, "skipSilenceEnabled", Boolean.toString(z10));
    }

    @Override // p161k1.InterfaceC2858b
    public void t0(InterfaceC2858b.a aVar, p146j1.b bVar) {
        J0(aVar, "videoEnabled");
    }

    @Override // p161k1.InterfaceC2858b
    public void u(InterfaceC2858b.a aVar, C1276u c1276u, c cVar) {
        K0(aVar, "audioInputFormat", C1276u.k(c1276u));
    }

    @Override // p161k1.InterfaceC2858b
    public void u0(InterfaceC2858b.a aVar) {
        J0(aVar, "drmKeysRestored");
    }

    @Override // p161k1.InterfaceC2858b
    public void v0(InterfaceC2858b.a aVar, boolean z10, int i10) {
        K0(aVar, "playWhenReady", z10 + ", " + B0(i10));
    }

    @Override // p161k1.InterfaceC2858b
    public void w0(InterfaceC2858b.a aVar, int i10) {
        K0(aVar, "state", E0(i10));
    }

    @Override // p161k1.InterfaceC2858b
    public void x0(InterfaceC2858b.a aVar, boolean z10) {
        K0(aVar, "shuffleModeEnabled", Boolean.toString(z10));
    }

    @Override // p161k1.InterfaceC2858b
    public void y(InterfaceC2858b.a aVar, boolean z10) {
        K0(aVar, "loading", Boolean.toString(z10));
    }

    @Override // p161k1.InterfaceC2858b
    public void z(InterfaceC2858b.a aVar, h0 h0Var) {
        H h10;
        I0("tracks [" + y0(aVar));
        AbstractC1093y<h0.a> abstractC1093yB = h0Var.b();
        for (int i10 = 0; i10 < abstractC1093yB.size(); i10++) {
            h0.a aVar2 = abstractC1093yB.get(i10);
            I0("  group [");
            for (int i11 = 0; i11 < aVar2.f12211a; i11++) {
                I0("    " + H0(aVar2.i(i11)) + " Track:" + i11 + ", " + C1276u.k(aVar2.d(i11)) + ", supported=" + S.i0(aVar2.e(i11)));
            }
            I0("  ]");
        }
        boolean z10 = false;
        for (int i12 = 0; !z10 && i12 < abstractC1093yB.size(); i12++) {
            h0.a aVar3 = abstractC1093yB.get(i12);
            for (int i13 = 0; !z10 && i13 < aVar3.f12211a; i13++) {
                if (aVar3.i(i13) && (h10 = aVar3.d(i13).f12334k) != null && h10.i() > 0) {
                    I0("  Metadata [");
                    P0(h10, "    ");
                    I0("  ]");
                    z10 = true;
                }
            }
        }
        I0("]");
    }

    @Override // p161k1.InterfaceC2858b
    public void z0(InterfaceC2858b.a aVar, int i10, long j10) {
        K0(aVar, "droppedFrames", Integer.toString(i10));
    }

    @Override // p161k1.InterfaceC2858b
    public void H(InterfaceC2858b.a aVar, C3284y c3284y, B b10) {
    }

    @Override // p161k1.InterfaceC2858b
    public void T(InterfaceC2858b.a aVar, C3284y c3284y, B b10) {
    }

    @Override // p161k1.InterfaceC2858b
    public void x(InterfaceC2858b.a aVar, C3284y c3284y, B b10) {
    }

    @Override // p161k1.InterfaceC2858b
    public void a(InterfaceC2858b.a aVar, int i10, long j10, long j11) {
    }
}
