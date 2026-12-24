package E1;

import T8.AbstractC1093y;
import Z0.C1276u;
import Z0.I;
import Z0.InterfaceC1272p;
import Z0.l0;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Pair;
import android.view.Display;
import android.view.Surface;
import androidx.media3.exoplayer.C1457h;
import androidx.media3.exoplayer.v0;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.bugsnag.android.SessionFilenameInfo;
import com.bugsnag.android.internal.ImmutableConfigKt;
import com.bugsnag.android.repackaged.dslplatform.json.JsonWriter;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import com.swmansion.reanimated.BuildConfig;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.nio.ByteBuffer;
import java.util.List;
import p037c1.C1774a;
import p037c1.C1793u;
import p037c1.E;
import p037c1.J;
import p037c1.S;
import p281s1.F;

/* JADX INFO: compiled from: MediaCodecVideoRenderer.java */
/* JADX INFO: loaded from: classes.dex */
public class k extends p281s1.t implements n.b {

    /* JADX INFO: renamed from: H1, reason: collision with root package name */
    private static final int[] f1880H1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    private static boolean f1881I1;

    /* JADX INFO: renamed from: J1, reason: collision with root package name */
    private static boolean f1882J1;

    /* JADX INFO: renamed from: A1, reason: collision with root package name */
    private l0 f1883A1;

    /* JADX INFO: renamed from: B1, reason: collision with root package name */
    private l0 f1884B1;

    /* JADX INFO: renamed from: C1, reason: collision with root package name */
    private int f1885C1;

    /* JADX INFO: renamed from: D1, reason: collision with root package name */
    private boolean f1886D1;

    /* JADX INFO: renamed from: E1, reason: collision with root package name */
    private int f1887E1;

    /* JADX INFO: renamed from: F1, reason: collision with root package name */
    d f1888F1;

    /* JADX INFO: renamed from: G1, reason: collision with root package name */
    private m f1889G1;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private final Context f1890a1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private final D f1891b1;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private final boolean f1892c1;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private final B.a f1893d1;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    private final int f1894e1;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    private final boolean f1895f1;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    private final n f1896g1;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    private final n.a f1897h1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private c f1898i1;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    private boolean f1899j1;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    private boolean f1900k1;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    private C f1901l1;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    private boolean f1902m1;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    private List<InterfaceC1272p> f1903n1;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    private Surface f1904o1;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private l f1905p1;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    private E f1906q1;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    private boolean f1907r1;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private int f1908s1;

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    private long f1909t1;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    private int f1910u1;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private int f1911v1;

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    private int f1912w1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private long f1913x1;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private int f1914y1;

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    private long f1915z1;

    /* JADX INFO: compiled from: MediaCodecVideoRenderer.java */
    private static final class b {
        public static boolean a(Context context) {
            DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
            Display display = displayManager != null ? displayManager.getDisplay(0) : null;
            if (display == null || !display.isHdr()) {
                return false;
            }
            for (int i10 : display.getHdrCapabilities().getSupportedHdrTypes()) {
                if (i10 == 1) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: MediaCodecVideoRenderer.java */
    protected static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1917a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f1918b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f1919c;

        public c(int i10, int i11, int i12) {
            this.f1917a = i10;
            this.f1918b = i11;
            this.f1919c = i12;
        }
    }

    /* JADX INFO: compiled from: MediaCodecVideoRenderer.java */
    private final class d implements s1.j.d, Handler.Callback {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Handler f1920q;

        public d(p281s1.j jVar) {
            Handler handlerE = S.E(this);
            this.f1920q = handlerE;
            jVar.f(this, handlerE);
        }

        private void b(long j10) {
            k kVar = k.this;
            if (this != kVar.f1888F1 || kVar.N0() == null) {
                return;
            }
            if (j10 == Long.MAX_VALUE) {
                k.this.E2();
                return;
            }
            try {
                k.this.D2(j10);
            } catch (C1457h e10) {
                k.this.N1(e10);
            }
        }

        @Override // s1.j.d
        public void a(p281s1.j jVar, long j10, long j11) {
            if (S.f22447a >= 30) {
                b(j10);
            } else {
                this.f1920q.sendMessageAtFrontOfQueue(Message.obtain(this.f1920q, 0, (int) (j10 >> 32), (int) j10));
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            b(S.I1(message.arg1, message.arg2));
            return true;
        }
    }

    public k(Context context, s1.j.b bVar, p281s1.w wVar, long j10, boolean z10, Handler handler, B b10, int i10) {
        this(context, bVar, wVar, j10, z10, handler, b10, i10, 30.0f);
    }

    private void A2() {
        int i10;
        p281s1.j jVarN0;
        if (!this.f1886D1 || (i10 = S.f22447a) < 23 || (jVarN0 = N0()) == null) {
            return;
        }
        this.f1888F1 = new d(jVarN0);
        if (i10 >= 33) {
            Bundle bundle = new Bundle();
            bundle.putInt("tunnel-peek", 1);
            jVarN0.a(bundle);
        }
    }

    private void B2(long j10, long j11, C1276u c1276u) {
        m mVar = this.f1889G1;
        if (mVar != null) {
            mVar.d(j10, j11, c1276u, S0());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C2() {
        this.f1893d1.A(this.f1904o1);
        this.f1907r1 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E2() {
        M1();
    }

    private void G2() {
        Surface surface = this.f1904o1;
        l lVar = this.f1905p1;
        if (surface == lVar) {
            this.f1904o1 = null;
        }
        if (lVar != null) {
            lVar.release();
            this.f1905p1 = null;
        }
    }

    private void I2(p281s1.j jVar, int i10, long j10, long j11) {
        if (S.f22447a >= 21) {
            J2(jVar, i10, j10, j11);
        } else {
            H2(jVar, i10, j10);
        }
    }

    private static void K2(p281s1.j jVar, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("hdr10-plus-info", bArr);
        jVar.a(bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [E1.n] */
    /* JADX WARN: Type inference failed for: r5v0, types: [E1.k, androidx.media3.exoplayer.d, s1.t] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [android.view.Surface] */
    /* JADX WARN: Type inference failed for: r6v8, types: [E1.l] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void L2(Object obj) throws C1457h {
        ?? C10;
        Surface surface;
        if (obj instanceof Surface) {
            surface = (Surface) obj;
        } else {
            C10 = 0;
        }
        if (C10 == 0) {
            l lVar = this.f1905p1;
            if (lVar != null) {
                C10 = surface;
                C10 = lVar;
            } else {
                p281s1.m mVarP0 = P0();
                if (mVarP0 != null && S2(mVarP0)) {
                    C10 = surface;
                    C10 = l.c(this.f1890a1, mVarP0.f46002g);
                    this.f1905p1 = C10;
                }
            }
        }
        C10 = surface;
        C10 = surface;
        C10 = surface;
        if (this.f1904o1 == C10) {
            if (C10 == 0 || C10 == this.f1905p1) {
                return;
            }
            y2();
            x2();
            return;
        }
        this.f1904o1 = C10;
        if (this.f1901l1 == null) {
            this.f1896g1.q(C10);
        }
        this.f1907r1 = false;
        int state = getState();
        p281s1.j jVarN0 = N0();
        if (jVarN0 != null && this.f1901l1 == null) {
            if (S.f22447a < 23 || C10 == 0 || this.f1899j1) {
                E1();
                n1();
            } else {
                M2(jVarN0, C10);
            }
        }
        if (C10 == 0 || C10 == this.f1905p1) {
            this.f1884B1 = null;
            C c10 = this.f1901l1;
            if (c10 != null) {
                c10.q();
            }
        } else {
            y2();
            if (state == 2) {
                this.f1896g1.e(true);
            }
        }
        A2();
    }

    private boolean S2(p281s1.m mVar) {
        return S.f22447a >= 23 && !this.f1886D1 && !e2(mVar.f45996a) && (!mVar.f46002g || l.b(this.f1890a1));
    }

    private void U2() {
        p281s1.j jVarN0 = N0();
        if (jVarN0 != null && S.f22447a >= 35) {
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.f1885C1));
            jVarN0.a(bundle);
        }
    }

    private static boolean d2() {
        return S.f22447a >= 21;
    }

    private static void f2(MediaFormat mediaFormat, int i10) {
        mediaFormat.setFeatureEnabled("tunneled-playback", true);
        mediaFormat.setInteger("audio-session-id", i10);
    }

    private static boolean g2() {
        return "NVIDIA".equals(S.f22449c);
    }

    private static boolean i2() {
        byte b10 = 26;
        int i10 = S.f22447a;
        if (i10 <= 28) {
            String str = S.f22448b;
            str.hashCode();
            switch (str) {
                case "dangal":
                case "dangalFHD":
                case "dangalUHD":
                case "oneday":
                case "aquaman":
                case "magnolia":
                case "once":
                case "machuca":
                    return true;
            }
        }
        if (i10 <= 27 && "HWEML".equals(S.f22448b)) {
            return true;
        }
        String str2 = S.f22450d;
        str2.hashCode();
        switch (str2) {
            case "AFTJMST12":
            case "AFTKMST12":
            case "AFTA":
            case "AFTN":
            case "AFTR":
            case "AFTEU011":
            case "AFTEU014":
            case "AFTSO001":
            case "AFTEUFF014":
                return true;
            default:
                if (i10 <= 26) {
                    String str3 = S.f22448b;
                    str3.hashCode();
                    switch (str3.hashCode()) {
                        case -2144781245:
                            b10 = !str3.equals("GIONEE_SWW1609") ? (byte) -1 : (byte) 0;
                            break;
                        case -2144781185:
                            b10 = !str3.equals("GIONEE_SWW1627") ? (byte) -1 : (byte) 1;
                            break;
                        case -2144781160:
                            b10 = !str3.equals("GIONEE_SWW1631") ? (byte) -1 : (byte) 2;
                            break;
                        case -2097309513:
                            b10 = !str3.equals("K50a40") ? (byte) -1 : (byte) 3;
                            break;
                        case -2022874474:
                            b10 = !str3.equals("CP8676_I02") ? (byte) -1 : (byte) 4;
                            break;
                        case -1978993182:
                            b10 = !str3.equals("NX541J") ? (byte) -1 : (byte) 5;
                            break;
                        case -1978990237:
                            b10 = !str3.equals("NX573J") ? (byte) -1 : (byte) 6;
                            break;
                        case -1936688988:
                            b10 = !str3.equals("PGN528") ? (byte) -1 : (byte) 7;
                            break;
                        case -1936688066:
                            b10 = !str3.equals("PGN610") ? (byte) -1 : (byte) 8;
                            break;
                        case -1936688065:
                            b10 = !str3.equals("PGN611") ? (byte) -1 : (byte) 9;
                            break;
                        case -1931988508:
                            b10 = !str3.equals("AquaPowerM") ? (byte) -1 : (byte) 10;
                            break;
                        case -1885099851:
                            b10 = !str3.equals("RAIJIN") ? (byte) -1 : (byte) 11;
                            break;
                        case -1696512866:
                            b10 = !str3.equals("XT1663") ? (byte) -1 : (byte) 12;
                            break;
                        case -1680025915:
                            b10 = !str3.equals("ComioS1") ? (byte) -1 : (byte) 13;
                            break;
                        case -1615810839:
                            b10 = !str3.equals("Phantom6") ? (byte) -1 : (byte) 14;
                            break;
                        case -1600724499:
                            b10 = !str3.equals("pacificrim") ? (byte) -1 : (byte) 15;
                            break;
                        case -1554255044:
                            b10 = !str3.equals("vernee_M5") ? (byte) -1 : (byte) 16;
                            break;
                        case -1481772737:
                            b10 = !str3.equals("panell_dl") ? (byte) -1 : (byte) 17;
                            break;
                        case -1481772730:
                            b10 = !str3.equals("panell_ds") ? (byte) -1 : (byte) 18;
                            break;
                        case -1481772729:
                            b10 = !str3.equals("panell_dt") ? (byte) -1 : (byte) 19;
                            break;
                        case -1320080169:
                            b10 = !str3.equals("GiONEE_GBL7319") ? (byte) -1 : (byte) 20;
                            break;
                        case -1217592143:
                            b10 = !str3.equals("BRAVIA_ATV2") ? (byte) -1 : (byte) 21;
                            break;
                        case -1180384755:
                            b10 = !str3.equals("iris60") ? (byte) -1 : (byte) 22;
                            break;
                        case -1139198265:
                            b10 = !str3.equals("Slate_Pro") ? (byte) -1 : (byte) 23;
                            break;
                        case -1052835013:
                            b10 = !str3.equals("namath") ? (byte) -1 : (byte) 24;
                            break;
                        case -993250464:
                            b10 = !str3.equals("A10-70F") ? (byte) -1 : (byte) 25;
                            break;
                        case -993250458:
                            if (!str3.equals("A10-70L")) {
                                b10 = -1;
                            }
                            break;
                        case -965403638:
                            b10 = !str3.equals("s905x018") ? (byte) -1 : (byte) 27;
                            break;
                        case -958336948:
                            b10 = !str3.equals("ELUGA_Ray_X") ? (byte) -1 : (byte) 28;
                            break;
                        case -879245230:
                            b10 = !str3.equals("tcl_eu") ? (byte) -1 : (byte) 29;
                            break;
                        case -842500323:
                            b10 = !str3.equals("nicklaus_f") ? (byte) -1 : (byte) 30;
                            break;
                        case -821392978:
                            b10 = !str3.equals("A7000-a") ? (byte) -1 : (byte) 31;
                            break;
                        case -797483286:
                            b10 = !str3.equals("SVP-DTV15") ? (byte) -1 : (byte) 32;
                            break;
                        case -794946968:
                            b10 = !str3.equals("watson") ? (byte) -1 : (byte) 33;
                            break;
                        case -788334647:
                            b10 = !str3.equals("whyred") ? (byte) -1 : JsonWriter.QUOTE;
                            break;
                        case -782144577:
                            b10 = !str3.equals("OnePlus5T") ? (byte) -1 : (byte) 35;
                            break;
                        case -575125681:
                            b10 = !str3.equals("GiONEE_CBL7513") ? (byte) -1 : (byte) 36;
                            break;
                        case -521118391:
                            b10 = !str3.equals("GIONEE_GBL7360") ? (byte) -1 : (byte) 37;
                            break;
                        case -430914369:
                            b10 = !str3.equals("Pixi4-7_3G") ? (byte) -1 : (byte) 38;
                            break;
                        case -290434366:
                            b10 = !str3.equals("taido_row") ? (byte) -1 : (byte) 39;
                            break;
                        case -282781963:
                            b10 = !str3.equals("BLACK-1X") ? (byte) -1 : (byte) 40;
                            break;
                        case -277133239:
                            b10 = !str3.equals("Z12_PRO") ? (byte) -1 : (byte) 41;
                            break;
                        case -173639913:
                            b10 = !str3.equals("ELUGA_A3_Pro") ? (byte) -1 : (byte) 42;
                            break;
                        case -56598463:
                            b10 = !str3.equals("woods_fn") ? (byte) -1 : (byte) 43;
                            break;
                        case 2126:
                            b10 = !str3.equals("C1") ? (byte) -1 : JsonWriter.COMMA;
                            break;
                        case 2564:
                            b10 = !str3.equals("Q5") ? (byte) -1 : (byte) 45;
                            break;
                        case 2715:
                            b10 = !str3.equals("V1") ? (byte) -1 : (byte) 46;
                            break;
                        case 2719:
                            b10 = !str3.equals("V5") ? (byte) -1 : (byte) 47;
                            break;
                        case 3091:
                            b10 = !str3.equals("b5") ? (byte) -1 : (byte) 48;
                            break;
                        case 3483:
                            b10 = !str3.equals("mh") ? (byte) -1 : (byte) 49;
                            break;
                        case 73405:
                            b10 = !str3.equals("JGZ") ? (byte) -1 : (byte) 50;
                            break;
                        case 75537:
                            b10 = !str3.equals("M04") ? (byte) -1 : (byte) 51;
                            break;
                        case 75739:
                            b10 = !str3.equals("M5c") ? (byte) -1 : (byte) 52;
                            break;
                        case 76779:
                            b10 = !str3.equals("MX6") ? (byte) -1 : (byte) 53;
                            break;
                        case 78669:
                            b10 = !str3.equals("P85") ? (byte) -1 : (byte) 54;
                            break;
                        case 79305:
                            b10 = !str3.equals("PLE") ? (byte) -1 : (byte) 55;
                            break;
                        case 80618:
                            b10 = !str3.equals("QX1") ? (byte) -1 : (byte) 56;
                            break;
                        case 88274:
                            b10 = !str3.equals("Z80") ? (byte) -1 : (byte) 57;
                            break;
                        case 98846:
                            b10 = !str3.equals("cv1") ? (byte) -1 : JsonWriter.SEMI;
                            break;
                        case 98848:
                            b10 = !str3.equals("cv3") ? (byte) -1 : (byte) 59;
                            break;
                        case 99329:
                            b10 = !str3.equals("deb") ? (byte) -1 : (byte) 60;
                            break;
                        case 101481:
                            b10 = !str3.equals("flo") ? (byte) -1 : (byte) 61;
                            break;
                        case 1513190:
                            b10 = !str3.equals("1601") ? (byte) -1 : (byte) 62;
                            break;
                        case 1514184:
                            b10 = !str3.equals("1713") ? (byte) -1 : (byte) 63;
                            break;
                        case 1514185:
                            b10 = !str3.equals("1714") ? (byte) -1 : (byte) 64;
                            break;
                        case 2133089:
                            b10 = !str3.equals("F01H") ? (byte) -1 : (byte) 65;
                            break;
                        case 2133091:
                            b10 = !str3.equals("F01J") ? (byte) -1 : (byte) 66;
                            break;
                        case 2133120:
                            b10 = !str3.equals("F02H") ? (byte) -1 : (byte) 67;
                            break;
                        case 2133151:
                            b10 = !str3.equals("F03H") ? (byte) -1 : (byte) 68;
                            break;
                        case 2133182:
                            b10 = !str3.equals("F04H") ? (byte) -1 : (byte) 69;
                            break;
                        case 2133184:
                            b10 = !str3.equals("F04J") ? (byte) -1 : (byte) 70;
                            break;
                        case 2436959:
                            b10 = !str3.equals("P681") ? (byte) -1 : (byte) 71;
                            break;
                        case 2463773:
                            b10 = !str3.equals("Q350") ? (byte) -1 : (byte) 72;
                            break;
                        case 2464648:
                            b10 = !str3.equals("Q427") ? (byte) -1 : (byte) 73;
                            break;
                        case 2689555:
                            b10 = !str3.equals("XE2X") ? (byte) -1 : (byte) 74;
                            break;
                        case 3154429:
                            b10 = !str3.equals("fugu") ? (byte) -1 : (byte) 75;
                            break;
                        case 3284551:
                            b10 = !str3.equals("kate") ? (byte) -1 : (byte) 76;
                            break;
                        case 3351335:
                            b10 = !str3.equals("mido") ? (byte) -1 : (byte) 77;
                            break;
                        case 3386211:
                            b10 = !str3.equals("p212") ? (byte) -1 : (byte) 78;
                            break;
                        case 41325051:
                            b10 = !str3.equals("MEIZU_M5") ? (byte) -1 : (byte) 79;
                            break;
                        case 51349633:
                            b10 = !str3.equals("601LV") ? (byte) -1 : (byte) 80;
                            break;
                        case 51350594:
                            b10 = !str3.equals("602LV") ? (byte) -1 : (byte) 81;
                            break;
                        case 55178625:
                            b10 = !str3.equals("Aura_Note_2") ? (byte) -1 : (byte) 82;
                            break;
                        case 61542055:
                            b10 = !str3.equals("A1601") ? (byte) -1 : (byte) 83;
                            break;
                        case 65355429:
                            b10 = !str3.equals("E5643") ? (byte) -1 : (byte) 84;
                            break;
                        case 66214468:
                            b10 = !str3.equals("F3111") ? (byte) -1 : (byte) 85;
                            break;
                        case 66214470:
                            b10 = !str3.equals("F3113") ? (byte) -1 : (byte) 86;
                            break;
                        case 66214473:
                            b10 = !str3.equals("F3116") ? (byte) -1 : (byte) 87;
                            break;
                        case 66215429:
                            b10 = !str3.equals("F3211") ? (byte) -1 : (byte) 88;
                            break;
                        case 66215431:
                            b10 = !str3.equals("F3213") ? (byte) -1 : (byte) 89;
                            break;
                        case 66215433:
                            b10 = !str3.equals("F3215") ? (byte) -1 : (byte) 90;
                            break;
                        case 66216390:
                            b10 = !str3.equals("F3311") ? (byte) -1 : JsonWriter.ARRAY_START;
                            break;
                        case 76402249:
                            b10 = !str3.equals("PRO7S") ? (byte) -1 : JsonWriter.ESCAPE;
                            break;
                        case 76404105:
                            b10 = !str3.equals("Q4260") ? (byte) -1 : JsonWriter.ARRAY_END;
                            break;
                        case 76404911:
                            b10 = !str3.equals("Q4310") ? (byte) -1 : (byte) 94;
                            break;
                        case 80963634:
                            b10 = !str3.equals("V23GB") ? (byte) -1 : (byte) 95;
                            break;
                        case 82882791:
                            b10 = !str3.equals("X3_HK") ? (byte) -1 : (byte) 96;
                            break;
                        case 98715550:
                            b10 = !str3.equals("i9031") ? (byte) -1 : (byte) 97;
                            break;
                        case 101370885:
                            b10 = !str3.equals("l5460") ? (byte) -1 : (byte) 98;
                            break;
                        case 102844228:
                            b10 = !str3.equals("le_x6") ? (byte) -1 : (byte) 99;
                            break;
                        case 165221241:
                            b10 = !str3.equals("A2016a40") ? (byte) -1 : (byte) 100;
                            break;
                        case 182191441:
                            b10 = !str3.equals("CPY83_I00") ? (byte) -1 : (byte) 101;
                            break;
                        case 245388979:
                            b10 = !str3.equals("marino_f") ? (byte) -1 : (byte) 102;
                            break;
                        case 287431619:
                            b10 = !str3.equals("griffin") ? (byte) -1 : (byte) 103;
                            break;
                        case 307593612:
                            b10 = !str3.equals("A7010a48") ? (byte) -1 : (byte) 104;
                            break;
                        case 308517133:
                            b10 = !str3.equals("A7020a48") ? (byte) -1 : (byte) 105;
                            break;
                        case 316215098:
                            b10 = !str3.equals("TB3-730F") ? (byte) -1 : (byte) 106;
                            break;
                        case 316215116:
                            b10 = !str3.equals("TB3-730X") ? (byte) -1 : (byte) 107;
                            break;
                        case 316246811:
                            b10 = !str3.equals("TB3-850F") ? (byte) -1 : (byte) 108;
                            break;
                        case 316246818:
                            b10 = !str3.equals("TB3-850M") ? (byte) -1 : (byte) 109;
                            break;
                        case 407160593:
                            b10 = !str3.equals("Pixi5-10_4G") ? (byte) -1 : (byte) 110;
                            break;
                        case 507412548:
                            b10 = !str3.equals("QM16XE_U") ? (byte) -1 : (byte) 111;
                            break;
                        case 793982701:
                            b10 = !str3.equals("GIONEE_WBL5708") ? (byte) -1 : (byte) 112;
                            break;
                        case 794038622:
                            b10 = !str3.equals("GIONEE_WBL7365") ? (byte) -1 : (byte) 113;
                            break;
                        case 794040393:
                            b10 = !str3.equals("GIONEE_WBL7519") ? (byte) -1 : (byte) 114;
                            break;
                        case 835649806:
                            b10 = !str3.equals("manning") ? (byte) -1 : (byte) 115;
                            break;
                        case 917340916:
                            b10 = !str3.equals("A7000plus") ? (byte) -1 : (byte) 116;
                            break;
                        case 958008161:
                            b10 = !str3.equals("j2xlteins") ? (byte) -1 : (byte) 117;
                            break;
                        case 1060579533:
                            b10 = !str3.equals("panell_d") ? (byte) -1 : (byte) 118;
                            break;
                        case 1150207623:
                            b10 = !str3.equals("LS-5017") ? (byte) -1 : (byte) 119;
                            break;
                        case 1176899427:
                            b10 = !str3.equals("itel_S41") ? (byte) -1 : (byte) 120;
                            break;
                        case 1280332038:
                            b10 = !str3.equals("hwALE-H") ? (byte) -1 : (byte) 121;
                            break;
                        case 1306947716:
                            b10 = !str3.equals("EverStar_S") ? (byte) -1 : (byte) 122;
                            break;
                        case 1349174697:
                            b10 = !str3.equals("htc_e56ml_dtul") ? (byte) -1 : JsonWriter.OBJECT_START;
                            break;
                        case 1522194893:
                            b10 = !str3.equals("woods_f") ? (byte) -1 : (byte) 124;
                            break;
                        case 1691543273:
                            b10 = !str3.equals("CPH1609") ? (byte) -1 : JsonWriter.OBJECT_END;
                            break;
                        case 1691544261:
                            b10 = !str3.equals("CPH1715") ? (byte) -1 : (byte) 126;
                            break;
                        case 1709443163:
                            b10 = !str3.equals("iball8735_9806") ? (byte) -1 : (byte) 127;
                            break;
                        case 1865889110:
                            b10 = !str3.equals("santoni") ? (byte) -1 : (byte) 128;
                            break;
                        case 1906253259:
                            b10 = !str3.equals("PB2-670M") ? (byte) -1 : (byte) 129;
                            break;
                        case 1977196784:
                            b10 = !str3.equals("Infinix-X572") ? (byte) -1 : (byte) 130;
                            break;
                        case 2006372676:
                            b10 = !str3.equals("BRAVIA_ATV3_4K") ? (byte) -1 : (byte) 131;
                            break;
                        case 2019281702:
                            b10 = !str3.equals("DM-01K") ? (byte) -1 : (byte) 132;
                            break;
                        case 2029784656:
                            b10 = !str3.equals("HWBLN-H") ? (byte) -1 : (byte) 133;
                            break;
                        case 2030379515:
                            b10 = !str3.equals("HWCAM-H") ? (byte) -1 : (byte) 134;
                            break;
                        case 2033393791:
                            b10 = !str3.equals("ASUS_X00AD_2") ? (byte) -1 : (byte) 135;
                            break;
                        case 2047190025:
                            b10 = !str3.equals("ELUGA_Note") ? (byte) -1 : (byte) 136;
                            break;
                        case 2047252157:
                            b10 = !str3.equals("ELUGA_Prim") ? (byte) -1 : (byte) 137;
                            break;
                        case 2048319463:
                            b10 = !str3.equals("HWVNS-H") ? (byte) -1 : (byte) 138;
                            break;
                        case 2048855701:
                            b10 = !str3.equals("HWWAS-H") ? (byte) -1 : (byte) 139;
                            break;
                        default:
                            b10 = -1;
                            break;
                    }
                    switch (b10) {
                        default:
                            str2.hashCode();
                            if (!str2.equals("JSN-L21")) {
                            }
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                        case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                        case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                        case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                        case 9:
                        case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                        case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                        case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
                        case 33:
                        case 34:
                        case 35:
                        case SessionFilenameInfo.uuidLength /* 36 */:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                        case 49:
                        case 50:
                        case 51:
                        case 52:
                        case 53:
                        case 54:
                        case 55:
                        case 56:
                        case 57:
                        case 58:
                        case 59:
                        case 60:
                        case 61:
                        case 62:
                        case 63:
                        case 64:
                        case 65:
                        case 66:
                        case 67:
                        case 68:
                        case 69:
                        case 70:
                        case 71:
                        case 72:
                        case 73:
                        case 74:
                        case 75:
                        case 76:
                        case BuildConfig.REACT_NATIVE_MINOR_VERSION /* 77 */:
                        case 78:
                        case 79:
                        case 80:
                        case 81:
                        case 82:
                        case 83:
                        case 84:
                        case 85:
                        case 86:
                        case 87:
                        case 88:
                        case 89:
                        case 90:
                        case 91:
                        case 92:
                        case 93:
                        case 94:
                        case 95:
                        case 96:
                        case 97:
                        case 98:
                        case 99:
                        case 100:
                        case 101:
                        case 102:
                        case 103:
                        case 104:
                        case 105:
                        case 106:
                        case 107:
                        case 108:
                        case 109:
                        case 110:
                        case 111:
                        case 112:
                        case 113:
                        case 114:
                        case 115:
                        case 116:
                        case 117:
                        case 118:
                        case 119:
                        case 120:
                        case 121:
                        case 122:
                        case 123:
                        case 124:
                        case 125:
                        case 126:
                        case 127:
                        case 128:
                        case 129:
                        case 130:
                        case 131:
                        case 132:
                        case 133:
                        case 134:
                        case 135:
                        case 136:
                        case 137:
                        case 138:
                        case 139:
                            return true;
                    }
                }
                return false;
        }
    }

    public static int k2(p281s1.m mVar, C1276u c1276u) {
        int iIntValue;
        byte b10 = 1;
        int i10 = c1276u.f12343t;
        int i11 = c1276u.f12344u;
        if (i10 == -1 || i11 == -1) {
            return -1;
        }
        String str = (String) C1774a.f(c1276u.f12337n);
        if ("video/dolby-vision".equals(str)) {
            Pair<Integer, Integer> pairR = F.r(c1276u);
            str = (pairR == null || !((iIntValue = ((Integer) pairR.first).intValue()) == 512 || iIntValue == 1 || iIntValue == 2)) ? "video/hevc" : "video/avc";
        }
        str.hashCode();
        switch (str.hashCode()) {
            case -1664118616:
                b10 = !str.equals("video/3gpp") ? (byte) -1 : (byte) 0;
                break;
            case -1662735862:
                if (!str.equals("video/av01")) {
                    b10 = -1;
                }
                break;
            case -1662541442:
                b10 = !str.equals("video/hevc") ? (byte) -1 : (byte) 2;
                break;
            case 1187890754:
                b10 = !str.equals("video/mp4v-es") ? (byte) -1 : (byte) 3;
                break;
            case 1331836730:
                b10 = !str.equals("video/avc") ? (byte) -1 : (byte) 4;
                break;
            case 1599127256:
                b10 = !str.equals("video/x-vnd.on2.vp8") ? (byte) -1 : (byte) 5;
                break;
            case 1599127257:
                b10 = !str.equals("video/x-vnd.on2.vp9") ? (byte) -1 : (byte) 6;
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
            case 1:
            case 3:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                return p2(i10 * i11, 2);
            case 2:
                return Math.max(2097152, p2(i10 * i11, 2));
            case 4:
                String str2 = S.f22450d;
                if ("BRAVIA 4K 2015".equals(str2) || ("Amazon".equals(S.f22449c) && ("KFSOWI".equals(str2) || ("AFTS".equals(str2) && mVar.f46002g)))) {
                    return -1;
                }
                return p2(S.n(i10, 16) * S.n(i11, 16) * 256, 2);
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return p2(i10 * i11, 4);
            default:
                return -1;
        }
    }

    private static Point l2(p281s1.m mVar, C1276u c1276u) {
        int i10 = c1276u.f12344u;
        int i11 = c1276u.f12343t;
        boolean z10 = i10 > i11;
        int i12 = z10 ? i10 : i11;
        if (z10) {
            i10 = i11;
        }
        float f10 = i10 / i12;
        for (int i13 : f1880H1) {
            int i14 = (int) (i13 * f10);
            if (i13 <= i12 || i14 <= i10) {
                break;
            }
            if (S.f22447a >= 21) {
                int i15 = z10 ? i14 : i13;
                if (!z10) {
                    i13 = i14;
                }
                Point pointB = mVar.b(i15, i13);
                float f11 = c1276u.f12345v;
                if (pointB != null && mVar.u(pointB.x, pointB.y, f11)) {
                    return pointB;
                }
            } else {
                try {
                    int iN = S.n(i13, 16) * 16;
                    int iN2 = S.n(i14, 16) * 16;
                    if (iN * iN2 <= F.P()) {
                        int i16 = z10 ? iN2 : iN;
                        if (!z10) {
                            iN = iN2;
                        }
                        return new Point(i16, iN);
                    }
                } catch (F.c unused) {
                }
            }
        }
        return null;
    }

    private static List<p281s1.m> n2(Context context, p281s1.w wVar, C1276u c1276u, boolean z10, boolean z11) {
        String str = c1276u.f12337n;
        if (str == null) {
            return AbstractC1093y.z();
        }
        if (S.f22447a >= 26 && "video/dolby-vision".equals(str) && !b.a(context)) {
            List<p281s1.m> listN = F.n(wVar, c1276u, z10, z11);
            if (!listN.isEmpty()) {
                return listN;
            }
        }
        return F.v(wVar, c1276u, z10, z11);
    }

    protected static int o2(p281s1.m mVar, C1276u c1276u) {
        if (c1276u.f12338o == -1) {
            return k2(mVar, c1276u);
        }
        int size = c1276u.f12340q.size();
        int length = 0;
        for (int i10 = 0; i10 < size; i10++) {
            length += c1276u.f12340q.get(i10).length;
        }
        return c1276u.f12338o + length;
    }

    private static int p2(int i10, int i11) {
        return (i10 * 3) / (i11 * 2);
    }

    private void s2() {
        if (this.f1910u1 > 0) {
            long jB = T().b();
            this.f1893d1.n(this.f1910u1, jB - this.f1909t1);
            this.f1910u1 = 0;
            this.f1909t1 = jB;
        }
    }

    private void t2() {
        if (!this.f1896g1.i() || this.f1904o1 == null) {
            return;
        }
        C2();
    }

    private void u2() {
        int i10 = this.f1914y1;
        if (i10 != 0) {
            this.f1893d1.B(this.f1913x1, i10);
            this.f1913x1 = 0L;
            this.f1914y1 = 0;
        }
    }

    private void v2(l0 l0Var) {
        if (l0Var.equals(l0.f12243e) || l0Var.equals(this.f1884B1)) {
            return;
        }
        this.f1884B1 = l0Var;
        this.f1893d1.D(l0Var);
    }

    private boolean w2(p281s1.j jVar, int i10, long j10, C1276u c1276u) {
        long jG = this.f1897h1.g();
        long jF = this.f1897h1.f();
        if (S.f22447a >= 21) {
            if (R2() && jG == this.f1915z1) {
                T2(jVar, i10, j10);
            } else {
                B2(j10, jG, c1276u);
                J2(jVar, i10, j10, jG);
            }
            W2(jF);
            this.f1915z1 = jG;
            return true;
        }
        if (jF >= 30000) {
            return false;
        }
        if (jF > 11000) {
            try {
                Thread.sleep((jF - 10000) / 1000);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return false;
            }
        }
        B2(j10, jG, c1276u);
        H2(jVar, i10, j10);
        W2(jF);
        return true;
    }

    private void x2() {
        Surface surface = this.f1904o1;
        if (surface == null || !this.f1907r1) {
            return;
        }
        this.f1893d1.A(surface);
    }

    private void y2() {
        l0 l0Var = this.f1884B1;
        if (l0Var != null) {
            this.f1893d1.D(l0Var);
        }
    }

    private void z2(MediaFormat mediaFormat) {
        C c10 = this.f1901l1;
        if (c10 == null || c10.x()) {
            return;
        }
        mediaFormat.setInteger("allow-frame-drop", 0);
    }

    @Override // p281s1.t
    protected boolean A1(long j10, long j11, p281s1.j jVar, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, C1276u c1276u) throws C1457h {
        C1774a.f(jVar);
        long jX0 = j12 - X0();
        int iC = this.f1896g1.c(j12, j10, j11, Y0(), z11, this.f1897h1);
        if (iC == 4) {
            return false;
        }
        if (z10 && !z11) {
            T2(jVar, i10, jX0);
            return true;
        }
        if (this.f1904o1 == this.f1905p1 && this.f1901l1 == null) {
            if (this.f1897h1.f() >= 30000) {
                return false;
            }
            T2(jVar, i10, jX0);
            W2(this.f1897h1.f());
            return true;
        }
        C c10 = this.f1901l1;
        if (c10 != null) {
            try {
                c10.k(j10, j11);
                long jS = this.f1901l1.s(j12 + j2(), z11);
                if (jS == -9223372036854775807L) {
                    return false;
                }
                I2(jVar, i10, jX0, jS);
                return true;
            } catch (C.b e10) {
                throw R(e10, e10.f1809q, 7001);
            }
        }
        if (iC == 0) {
            long jC = T().c();
            B2(jX0, jC, c1276u);
            I2(jVar, i10, jX0, jC);
            W2(this.f1897h1.f());
            return true;
        }
        if (iC == 1) {
            return w2((p281s1.j) C1774a.j(jVar), i10, jX0, c1276u);
        }
        if (iC == 2) {
            h2(jVar, i10, jX0);
            W2(this.f1897h1.f());
            return true;
        }
        if (iC != 3) {
            if (iC == 5) {
                return false;
            }
            throw new IllegalStateException(String.valueOf(iC));
        }
        T2(jVar, i10, jX0);
        W2(this.f1897h1.f());
        return true;
    }

    @Override // p281s1.t
    protected p281s1.l B0(Throwable th, p281s1.m mVar) {
        return new j(th, mVar, this.f1904o1);
    }

    protected void D2(long j10) {
        X1(j10);
        v2(this.f1883A1);
        this.f46042V0.f37481e++;
        t2();
        v1(j10);
    }

    @Override // p281s1.t, androidx.media3.exoplayer.AbstractC1453d, androidx.media3.exoplayer.s0.b
    public void G(int i10, Object obj) throws C1457h {
        if (i10 == 1) {
            L2(obj);
            return;
        }
        if (i10 == 7) {
            m mVar = (m) C1774a.f(obj);
            this.f1889G1 = mVar;
            C c10 = this.f1901l1;
            if (c10 != null) {
                c10.r(mVar);
                return;
            }
            return;
        }
        if (i10 == 10) {
            int iIntValue = ((Integer) C1774a.f(obj)).intValue();
            if (this.f1887E1 != iIntValue) {
                this.f1887E1 = iIntValue;
                if (this.f1886D1) {
                    E1();
                    return;
                }
                return;
            }
            return;
        }
        if (i10 == 16) {
            this.f1885C1 = ((Integer) C1774a.f(obj)).intValue();
            U2();
            return;
        }
        if (i10 == 4) {
            this.f1908s1 = ((Integer) C1774a.f(obj)).intValue();
            p281s1.j jVarN0 = N0();
            if (jVarN0 != null) {
                jVarN0.k(this.f1908s1);
                return;
            }
            return;
        }
        if (i10 == 5) {
            this.f1896g1.n(((Integer) C1774a.f(obj)).intValue());
            return;
        }
        if (i10 == 13) {
            N2((List) C1774a.f(obj));
            return;
        }
        if (i10 != 14) {
            super.G(i10, obj);
            return;
        }
        E e10 = (E) C1774a.f(obj);
        if (e10.b() == 0 || e10.a() == 0) {
            return;
        }
        this.f1906q1 = e10;
        C c11 = this.f1901l1;
        if (c11 != null) {
            c11.m((Surface) C1774a.j(this.f1904o1), e10);
        }
    }

    @Override // p281s1.t
    protected void G1() {
        super.G1();
        this.f1912w1 = 0;
    }

    protected void H2(p281s1.j jVar, int i10, long j10) {
        J.a("releaseOutputBuffer");
        jVar.j(i10, true);
        J.b();
        this.f46042V0.f37481e++;
        this.f1911v1 = 0;
        if (this.f1901l1 == null) {
            v2(this.f1883A1);
            t2();
        }
    }

    protected void J2(p281s1.j jVar, int i10, long j10, long j11) {
        J.a("releaseOutputBuffer");
        jVar.g(i10, j11);
        J.b();
        this.f46042V0.f37481e++;
        this.f1911v1 = 0;
        if (this.f1901l1 == null) {
            v2(this.f1883A1);
            t2();
        }
    }

    @Override // E1.n.b
    public boolean L(long j10, long j11) {
        return Q2(j10, j11);
    }

    protected void M2(p281s1.j jVar, Surface surface) {
        jVar.m(surface);
    }

    public void N2(List<InterfaceC1272p> list) {
        this.f1903n1 = list;
        C c10 = this.f1901l1;
        if (c10 != null) {
            c10.v(list);
        }
    }

    @Override // p281s1.t
    protected int O0(p131i1.f fVar) {
        return (S.f22447a < 34 || !this.f1886D1 || fVar.f36817y >= X()) ? 0 : 32;
    }

    protected boolean O2(long j10, long j11, boolean z10) {
        return j10 < -500000 && !z10;
    }

    protected boolean P2(long j10, long j11, boolean z10) {
        return j10 < -30000 && !z10;
    }

    @Override // p281s1.t
    protected boolean Q0() {
        return this.f1886D1 && S.f22447a < 23;
    }

    @Override // p281s1.t
    protected boolean Q1(p281s1.m mVar) {
        return this.f1904o1 != null || S2(mVar);
    }

    protected boolean Q2(long j10, long j11) {
        return j10 < -30000 && j11 > 100000;
    }

    @Override // p281s1.t
    protected float R0(float f10, C1276u c1276u, C1276u[] c1276uArr) {
        float fMax = -1.0f;
        for (C1276u c1276u2 : c1276uArr) {
            float f11 = c1276u2.f12345v;
            if (f11 != -1.0f) {
                fMax = Math.max(fMax, f11);
            }
        }
        if (fMax == -1.0f) {
            return -1.0f;
        }
        return fMax * f10;
    }

    protected boolean R2() {
        return true;
    }

    @Override // p281s1.t
    protected List<p281s1.m> T0(p281s1.w wVar, C1276u c1276u, boolean z10) {
        return F.w(n2(this.f1890a1, wVar, c1276u, z10, this.f1886D1), c1276u);
    }

    @Override // p281s1.t
    protected int T1(p281s1.w wVar, C1276u c1276u) {
        boolean z10;
        int i10 = 0;
        if (!I.s(c1276u.f12337n)) {
            return v0.B(0);
        }
        boolean z11 = c1276u.f12341r != null;
        List<p281s1.m> listN2 = n2(this.f1890a1, wVar, c1276u, z11, false);
        if (z11 && listN2.isEmpty()) {
            listN2 = n2(this.f1890a1, wVar, c1276u, false, false);
        }
        if (listN2.isEmpty()) {
            return v0.B(1);
        }
        if (!p281s1.t.U1(c1276u)) {
            return v0.B(2);
        }
        p281s1.m mVar = listN2.get(0);
        boolean zM = mVar.m(c1276u);
        if (!zM) {
            int i11 = 1;
            while (true) {
                if (i11 >= listN2.size()) {
                    z10 = true;
                    break;
                }
                p281s1.m mVar2 = listN2.get(i11);
                if (mVar2.m(c1276u)) {
                    z10 = false;
                    zM = true;
                    mVar = mVar2;
                    break;
                }
                i11++;
            }
        } else {
            z10 = true;
            break;
        }
        int i12 = zM ? 4 : 3;
        int i13 = mVar.p(c1276u) ? 16 : 8;
        int i14 = mVar.f46003h ? 64 : 0;
        int i15 = z10 ? 128 : 0;
        if (S.f22447a >= 26 && "video/dolby-vision".equals(c1276u.f12337n) && !b.a(this.f1890a1)) {
            i15 = 256;
        }
        if (zM) {
            List<p281s1.m> listN3 = n2(this.f1890a1, wVar, c1276u, z11, true);
            if (!listN3.isEmpty()) {
                p281s1.m mVar3 = F.w(listN3, c1276u).get(0);
                if (mVar3.m(c1276u) && mVar3.p(c1276u)) {
                    i10 = 32;
                }
            }
        }
        return v0.q(i12, i13, i10, i14, i15);
    }

    protected void T2(p281s1.j jVar, int i10, long j10) {
        J.a("skipVideoBuffer");
        jVar.j(i10, false);
        J.b();
        this.f46042V0.f37482f++;
    }

    protected void V2(int i10, int i11) {
        p146j1.b bVar = this.f46042V0;
        bVar.f37484h += i10;
        int i12 = i10 + i11;
        bVar.f37483g += i12;
        this.f1910u1 += i12;
        int i13 = this.f1911v1 + i12;
        this.f1911v1 = i13;
        bVar.f37485i = Math.max(i13, bVar.f37485i);
        int i14 = this.f1894e1;
        if (i14 <= 0 || this.f1910u1 < i14) {
            return;
        }
        s2();
    }

    @Override // p281s1.t
    protected s1.j.a W0(p281s1.m mVar, C1276u c1276u, MediaCrypto mediaCrypto, float f10) {
        l lVar = this.f1905p1;
        if (lVar != null && lVar.f1924q != mVar.f46002g) {
            G2();
        }
        String str = mVar.f45998c;
        c cVarM2 = m2(mVar, c1276u, Z());
        this.f1898i1 = cVarM2;
        MediaFormat mediaFormatQ2 = q2(c1276u, str, cVarM2, f10, this.f1895f1, this.f1886D1 ? this.f1887E1 : 0);
        if (this.f1904o1 == null) {
            if (!S2(mVar)) {
                throw new IllegalStateException();
            }
            if (this.f1905p1 == null) {
                this.f1905p1 = l.c(this.f1890a1, mVar.f46002g);
            }
            this.f1904o1 = this.f1905p1;
        }
        z2(mediaFormatQ2);
        C c10 = this.f1901l1;
        return s1.j.a.b(mVar, mediaFormatQ2, c1276u, c10 != null ? c10.i() : this.f1904o1, mediaCrypto);
    }

    protected void W2(long j10) {
        this.f46042V0.a(j10);
        this.f1913x1 += j10;
        this.f1914y1++;
    }

    @Override // p281s1.t, androidx.media3.exoplayer.AbstractC1453d
    protected void b0() {
        this.f1884B1 = null;
        C c10 = this.f1901l1;
        if (c10 != null) {
            c10.p();
        } else {
            this.f1896g1.g();
        }
        A2();
        this.f1907r1 = false;
        this.f1888F1 = null;
        try {
            super.b0();
        } finally {
            this.f1893d1.m(this.f46042V0);
            this.f1893d1.D(l0.f12243e);
        }
    }

    @Override // p281s1.t
    @TargetApi(29)
    protected void b1(p131i1.f fVar) {
        if (this.f1900k1) {
            ByteBuffer byteBuffer = (ByteBuffer) C1774a.f(fVar.f36818z);
            if (byteBuffer.remaining() >= 7) {
                byte b10 = byteBuffer.get();
                short s10 = byteBuffer.getShort();
                short s11 = byteBuffer.getShort();
                byte b11 = byteBuffer.get();
                byte b12 = byteBuffer.get();
                byteBuffer.position(0);
                if (b10 == -75 && s10 == 60 && s11 == 1 && b11 == 4) {
                    if (b12 == 0 || b12 == 1) {
                        byte[] bArr = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr);
                        byteBuffer.position(0);
                        K2((p281s1.j) C1774a.f(N0()), bArr);
                    }
                }
            }
        }
    }

    @Override // E1.n.b
    public boolean c(long j10, long j11, long j12, boolean z10, boolean z11) {
        return O2(j10, j12, z10) && r2(j11, z11);
    }

    @Override // p281s1.t, androidx.media3.exoplayer.AbstractC1453d
    protected void c0(boolean z10, boolean z11) {
        super.c0(z10, z11);
        boolean z12 = U().f37515b;
        C1774a.h((z12 && this.f1887E1 == 0) ? false : true);
        if (this.f1886D1 != z12) {
            this.f1886D1 = z12;
            E1();
        }
        this.f1893d1.o(this.f46042V0);
        if (!this.f1902m1) {
            if ((this.f1903n1 != null || !this.f1892c1) && this.f1901l1 == null) {
                D dE = this.f1891b1;
                if (dE == null) {
                    dE = new C0699d.b(this.f1890a1, this.f1896g1).f(T()).e();
                }
                this.f1901l1 = dE.b();
            }
            this.f1902m1 = true;
        }
        C c10 = this.f1901l1;
        if (c10 == null) {
            this.f1896g1.o(T());
            this.f1896g1.h(z11);
            return;
        }
        c10.y(new a(), com.google.common.util.concurrent.t.a());
        m mVar = this.f1889G1;
        if (mVar != null) {
            this.f1901l1.r(mVar);
        }
        if (this.f1904o1 != null && !this.f1906q1.equals(E.f22422c)) {
            this.f1901l1.m(this.f1904o1, this.f1906q1);
        }
        this.f1901l1.d(Z0());
        List<InterfaceC1272p> list = this.f1903n1;
        if (list != null) {
            this.f1901l1.v(list);
        }
        this.f1901l1.z(z11);
    }

    @Override // androidx.media3.exoplayer.AbstractC1453d
    protected void d0() {
        super.d0();
    }

    @Override // p281s1.t, androidx.media3.exoplayer.AbstractC1453d
    protected void e0(long j10, boolean z10) throws C1457h {
        C c10 = this.f1901l1;
        if (c10 != null) {
            c10.t(true);
            this.f1901l1.w(X0(), j2());
        }
        super.e0(j10, z10);
        if (this.f1901l1 == null) {
            this.f1896g1.m();
        }
        if (z10) {
            this.f1896g1.e(false);
        }
        A2();
        this.f1911v1 = 0;
    }

    protected boolean e2(String str) {
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (k.class) {
            try {
                if (!f1881I1) {
                    f1882J1 = i2();
                    f1881I1 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f1882J1;
    }

    @Override // p281s1.t, androidx.media3.exoplayer.u0
    public boolean f() {
        C c10;
        return super.f() && ((c10 = this.f1901l1) == null || c10.f());
    }

    @Override // androidx.media3.exoplayer.AbstractC1453d
    protected void f0() {
        super.f0();
        C c10 = this.f1901l1;
        if (c10 == null || !this.f1892c1) {
            return;
        }
        c10.release();
    }

    @Override // p281s1.t, androidx.media3.exoplayer.u0
    public boolean g() {
        l lVar;
        C c10;
        boolean z10 = super.g() && ((c10 = this.f1901l1) == null || c10.g());
        if (z10 && (((lVar = this.f1905p1) != null && this.f1904o1 == lVar) || N0() == null || this.f1886D1)) {
            return true;
        }
        return this.f1896g1.d(z10);
    }

    @Override // androidx.media3.exoplayer.u0, androidx.media3.exoplayer.v0
    public String getName() {
        return "MediaCodecVideoRenderer";
    }

    @Override // p281s1.t, androidx.media3.exoplayer.AbstractC1453d
    protected void h0() {
        try {
            super.h0();
        } finally {
            this.f1902m1 = false;
            if (this.f1905p1 != null) {
                G2();
            }
        }
    }

    protected void h2(p281s1.j jVar, int i10, long j10) {
        J.a("dropVideoBuffer");
        jVar.j(i10, false);
        J.b();
        V2(0, 1);
    }

    @Override // p281s1.t, androidx.media3.exoplayer.AbstractC1453d
    protected void i0() {
        super.i0();
        this.f1910u1 = 0;
        this.f1909t1 = T().b();
        this.f1913x1 = 0L;
        this.f1914y1 = 0;
        C c10 = this.f1901l1;
        if (c10 != null) {
            c10.l();
        } else {
            this.f1896g1.k();
        }
    }

    @Override // androidx.media3.exoplayer.u0
    public void j() {
        C c10 = this.f1901l1;
        if (c10 != null) {
            c10.j();
        } else {
            this.f1896g1.a();
        }
    }

    @Override // p281s1.t, androidx.media3.exoplayer.AbstractC1453d
    protected void j0() {
        s2();
        u2();
        C c10 = this.f1901l1;
        if (c10 != null) {
            c10.u();
        } else {
            this.f1896g1.l();
        }
        super.j0();
    }

    protected long j2() {
        return 0L;
    }

    @Override // p281s1.t, androidx.media3.exoplayer.u0
    public void k(long j10, long j11) throws C1457h {
        super.k(j10, j11);
        C c10 = this.f1901l1;
        if (c10 != null) {
            try {
                c10.k(j10, j11);
            } catch (C.b e10) {
                throw R(e10, e10.f1809q, 7001);
            }
        }
    }

    protected c m2(p281s1.m mVar, C1276u c1276u, C1276u[] c1276uArr) {
        int iK2;
        int iMax = c1276u.f12343t;
        int iMax2 = c1276u.f12344u;
        int iO2 = o2(mVar, c1276u);
        if (c1276uArr.length == 1) {
            if (iO2 != -1 && (iK2 = k2(mVar, c1276u)) != -1) {
                iO2 = Math.min((int) (iO2 * 1.5f), iK2);
            }
            return new c(iMax, iMax2, iO2);
        }
        int length = c1276uArr.length;
        boolean z10 = false;
        for (int i10 = 0; i10 < length; i10++) {
            C1276u c1276uK = c1276uArr[i10];
            if (c1276u.f12312A != null && c1276uK.f12312A == null) {
                c1276uK = c1276uK.a().P(c1276u.f12312A).K();
            }
            if (mVar.e(c1276u, c1276uK).f37492d != 0) {
                int i11 = c1276uK.f12343t;
                z10 |= i11 == -1 || c1276uK.f12344u == -1;
                iMax = Math.max(iMax, i11);
                iMax2 = Math.max(iMax2, c1276uK.f12344u);
                iO2 = Math.max(iO2, o2(mVar, c1276uK));
            }
        }
        if (z10) {
            p037c1.r.i("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + iMax + "x" + iMax2);
            Point pointL2 = l2(mVar, c1276u);
            if (pointL2 != null) {
                iMax = Math.max(iMax, pointL2.x);
                iMax2 = Math.max(iMax2, pointL2.y);
                iO2 = Math.max(iO2, k2(mVar, c1276u.a().v0(iMax).Y(iMax2).K()));
                p037c1.r.i("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + iMax + "x" + iMax2);
            }
        }
        return new c(iMax, iMax2, iO2);
    }

    @Override // p281s1.t
    protected void p1(Exception exc) {
        p037c1.r.e("MediaCodecVideoRenderer", "Video codec error", exc);
        this.f1893d1.C(exc);
    }

    @Override // p281s1.t
    protected void q1(String str, s1.j.a aVar, long j10, long j11) {
        this.f1893d1.k(str, j10, j11);
        this.f1899j1 = e2(str);
        this.f1900k1 = ((p281s1.m) C1774a.f(P0())).n();
        A2();
    }

    @SuppressLint({"InlinedApi"})
    @TargetApi(21)
    protected MediaFormat q2(C1276u c1276u, String str, c cVar, float f10, boolean z10, int i10) {
        Pair<Integer, Integer> pairR;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger(Snapshot.WIDTH, c1276u.f12343t);
        mediaFormat.setInteger(Snapshot.HEIGHT, c1276u.f12344u);
        C1793u.e(mediaFormat, c1276u.f12340q);
        C1793u.c(mediaFormat, "frame-rate", c1276u.f12345v);
        C1793u.d(mediaFormat, "rotation-degrees", c1276u.f12346w);
        C1793u.b(mediaFormat, c1276u.f12312A);
        if ("video/dolby-vision".equals(c1276u.f12337n) && (pairR = F.r(c1276u)) != null) {
            C1793u.d(mediaFormat, "profile", ((Integer) pairR.first).intValue());
        }
        mediaFormat.setInteger("max-width", cVar.f1917a);
        mediaFormat.setInteger("max-height", cVar.f1918b);
        C1793u.d(mediaFormat, "max-input-size", cVar.f1919c);
        int i11 = S.f22447a;
        if (i11 >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f10 != -1.0f) {
                mediaFormat.setFloat("operating-rate", f10);
            }
        }
        if (z10) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i10 != 0) {
            f2(mediaFormat, i10);
        }
        if (i11 >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.f1885C1));
        }
        return mediaFormat;
    }

    @Override // p281s1.t
    protected void r1(String str) {
        this.f1893d1.l(str);
    }

    protected boolean r2(long j10, boolean z10) throws C1457h {
        int iO0 = o0(j10);
        if (iO0 == 0) {
            return false;
        }
        if (z10) {
            p146j1.b bVar = this.f46042V0;
            bVar.f37480d += iO0;
            bVar.f37482f += this.f1912w1;
        } else {
            this.f46042V0.f37486j++;
            V2(iO0, this.f1912w1);
        }
        K0();
        C c10 = this.f1901l1;
        if (c10 != null) {
            c10.t(false);
        }
        return true;
    }

    @Override // p281s1.t
    protected p146j1.c s0(p281s1.m mVar, C1276u c1276u, C1276u c1276u2) {
        p146j1.c cVarE = mVar.e(c1276u, c1276u2);
        int i10 = cVarE.f37493e;
        c cVar = (c) C1774a.f(this.f1898i1);
        if (c1276u2.f12343t > cVar.f1917a || c1276u2.f12344u > cVar.f1918b) {
            i10 |= 256;
        }
        if (o2(mVar, c1276u2) > cVar.f1919c) {
            i10 |= 64;
        }
        int i11 = i10;
        return new p146j1.c(mVar.f45996a, c1276u, c1276u2, i11 != 0 ? 0 : cVarE.f37492d, i11);
    }

    @Override // p281s1.t
    protected p146j1.c s1(p146j1.r rVar) throws C1457h {
        p146j1.c cVarS1 = super.s1(rVar);
        this.f1893d1.p((C1276u) C1774a.f(rVar.f37512b), cVarS1);
        return cVarS1;
    }

    @Override // p281s1.t
    protected void t1(C1276u c1276u, MediaFormat mediaFormat) {
        int integer;
        int i10;
        p281s1.j jVarN0 = N0();
        if (jVarN0 != null) {
            jVarN0.k(this.f1908s1);
        }
        int i11 = 0;
        if (this.f1886D1) {
            i10 = c1276u.f12343t;
            integer = c1276u.f12344u;
        } else {
            C1774a.f(mediaFormat);
            boolean z10 = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            int integer2 = z10 ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger(Snapshot.WIDTH);
            integer = z10 ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger(Snapshot.HEIGHT);
            i10 = integer2;
        }
        float f10 = c1276u.f12347x;
        if (d2()) {
            int i12 = c1276u.f12346w;
            if (i12 == 90 || i12 == 270) {
                f10 = 1.0f / f10;
                int i13 = integer;
                integer = i10;
                i10 = i13;
            }
        } else if (this.f1901l1 == null) {
            i11 = c1276u.f12346w;
        }
        this.f1883A1 = new l0(i10, integer, i11, f10);
        if (this.f1901l1 == null) {
            this.f1896g1.p(c1276u.f12345v);
        } else {
            F2();
            this.f1901l1.n(1, c1276u.a().v0(i10).Y(integer).n0(i11).k0(f10).K());
        }
    }

    @Override // p281s1.t
    protected void v1(long j10) {
        super.v1(j10);
        if (this.f1886D1) {
            return;
        }
        this.f1912w1--;
    }

    @Override // p281s1.t
    protected void w1() {
        super.w1();
        C c10 = this.f1901l1;
        if (c10 != null) {
            c10.w(X0(), j2());
        } else {
            this.f1896g1.j();
        }
        A2();
    }

    @Override // p281s1.t
    protected void x1(p131i1.f fVar) {
        boolean z10 = this.f1886D1;
        if (!z10) {
            this.f1912w1++;
        }
        if (S.f22447a >= 23 || !z10) {
            return;
        }
        D2(fVar.f36817y);
    }

    @Override // p281s1.t, androidx.media3.exoplayer.u0
    public void y(float f10, float f11) throws C1457h {
        super.y(f10, f11);
        C c10 = this.f1901l1;
        if (c10 != null) {
            c10.d(f10);
        } else {
            this.f1896g1.r(f10);
        }
    }

    @Override // p281s1.t
    protected void y1(C1276u c1276u) throws C1457h {
        C c10 = this.f1901l1;
        if (c10 == null || c10.h()) {
            return;
        }
        try {
            this.f1901l1.o(c1276u);
        } catch (C.b e10) {
            throw R(e10, c1276u, 7000);
        }
    }

    @Override // E1.n.b
    public boolean z(long j10, long j11, boolean z10) {
        return P2(j10, j11, z10);
    }

    public k(Context context, s1.j.b bVar, p281s1.w wVar, long j10, boolean z10, Handler handler, B b10, int i10, float f10) {
        this(context, bVar, wVar, j10, z10, handler, b10, i10, f10, null);
    }

    public k(Context context, s1.j.b bVar, p281s1.w wVar, long j10, boolean z10, Handler handler, B b10, int i10, float f10, D d10) {
        super(2, bVar, wVar, z10, f10);
        Context applicationContext = context.getApplicationContext();
        this.f1890a1 = applicationContext;
        this.f1894e1 = i10;
        this.f1891b1 = d10;
        this.f1893d1 = new B.a(handler, b10);
        this.f1892c1 = d10 == null;
        if (d10 == null) {
            this.f1896g1 = new n(applicationContext, this, j10);
        } else {
            this.f1896g1 = d10.a();
        }
        this.f1897h1 = new n.a();
        this.f1895f1 = g2();
        this.f1906q1 = E.f22422c;
        this.f1908s1 = 1;
        this.f1883A1 = l0.f12243e;
        this.f1887E1 = 0;
        this.f1884B1 = null;
        this.f1885C1 = -1000;
    }

    protected void F2() {
    }

    /* JADX INFO: compiled from: MediaCodecVideoRenderer.java */
    class a implements C.a {
        a() {
        }

        @Override // E1.C.a
        public void a(C c10) {
            k.this.V2(0, 1);
        }

        @Override // E1.C.a
        public void c(C c10) {
            C1774a.j(k.this.f1904o1);
            k.this.C2();
        }

        @Override // E1.C.a
        public void b(C c10, l0 l0Var) {
        }
    }
}
