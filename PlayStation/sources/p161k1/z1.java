package p161k1;

import T8.AbstractC1093y;
import T8.e0;
import Z0.A;
import Z0.C1265i;
import Z0.C1271o;
import Z0.C1276u;
import Z0.J;
import Z0.L;
import Z0.Y;
import Z0.h0;
import Z0.l0;
import android.annotation.SuppressLint;
import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import androidx.media3.exoplayer.C1457h;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.UUID;
import p037c1.C1774a;
import p037c1.S;
import p085f1.I;
import p085f1.w;
import p085f1.x;
import p085f1.y;
import p176l1.InterfaceC2950y;
import p221o1.C3047h;
import p221o1.InterfaceC3052m;
import p221o1.N;
import p281s1.l;
import p281s1.t;
import p356x1.B;
import p356x1.C3284y;
import p356x1.D;

/* JADX INFO: compiled from: MediaMetricsListener.java */
/* JADX INFO: loaded from: classes.dex */
public final class z1 implements InterfaceC2858b, A1.a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f37992A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f37993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final A1 f37994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PlaybackSession f37995c;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f38001i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private PlaybackMetrics.Builder f38002j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f38003k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private L f38006n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private b f38007o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private b f38008p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private b f38009q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private C1276u f38010r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private C1276u f38011s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private C1276u f38012t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f38013u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f38014v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f38015w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f38016x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f38017y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f38018z;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Y.d f37997e = new Y.d();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Y.b f37998f = new Y.b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final HashMap<String, Long> f38000h = new HashMap<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HashMap<String, Long> f37999g = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f37996d = SystemClock.elapsedRealtime();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f38004l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f38005m = 0;

    /* JADX INFO: compiled from: MediaMetricsListener.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f38019a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f38020b;

        public a(int i10, int i11) {
            this.f38019a = i10;
            this.f38020b = i11;
        }
    }

    /* JADX INFO: compiled from: MediaMetricsListener.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C1276u f38021a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f38022b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f38023c;

        public b(C1276u c1276u, int i10, String str) {
            this.f38021a = c1276u;
            this.f38022b = i10;
            this.f38023c = str;
        }
    }

    private z1(Context context, PlaybackSession playbackSession) {
        this.f37993a = context.getApplicationContext();
        this.f37995c = playbackSession;
        C2903x0 c2903x0 = new C2903x0();
        this.f37994b = c2903x0;
        c2903x0.g(this);
    }

    private boolean A0(b bVar) {
        return bVar != null && bVar.f38023c.equals(this.f37994b.a());
    }

    public static z1 B0(Context context) {
        MediaMetricsManager mediaMetricsManagerA = u1.a(context.getSystemService("media_metrics"));
        if (mediaMetricsManagerA == null) {
            return null;
        }
        return new z1(context, mediaMetricsManagerA.createPlaybackSession());
    }

    private void C0() {
        PlaybackMetrics.Builder builder = this.f38002j;
        if (builder != null && this.f37992A) {
            builder.setAudioUnderrunCount(this.f38018z);
            this.f38002j.setVideoFramesDropped(this.f38016x);
            this.f38002j.setVideoFramesPlayed(this.f38017y);
            Long l10 = this.f37999g.get(this.f38001i);
            this.f38002j.setNetworkTransferDurationMillis(l10 == null ? 0L : l10.longValue());
            Long l11 = this.f38000h.get(this.f38001i);
            this.f38002j.setNetworkBytesRead(l11 == null ? 0L : l11.longValue());
            this.f38002j.setStreamSource((l11 == null || l11.longValue() <= 0) ? 0 : 1);
            this.f37995c.reportPlaybackMetrics(this.f38002j.build());
        }
        this.f38002j = null;
        this.f38001i = null;
        this.f38018z = 0;
        this.f38016x = 0;
        this.f38017y = 0;
        this.f38010r = null;
        this.f38011s = null;
        this.f38012t = null;
        this.f37992A = false;
    }

    @SuppressLint({"SwitchIntDef"})
    private static int D0(int i10) {
        switch (S.g0(i10)) {
            case 6002:
                return 24;
            case 6003:
                return 28;
            case 6004:
                return 25;
            case 6005:
                return 26;
            default:
                return 27;
        }
    }

    private static C1271o E0(AbstractC1093y<h0.a> abstractC1093y) {
        C1271o c1271o;
        e0<h0.a> it = abstractC1093y.iterator();
        while (it.hasNext()) {
            h0.a next = it.next();
            for (int i10 = 0; i10 < next.f12211a; i10++) {
                if (next.i(i10) && (c1271o = next.d(i10).f12341r) != null) {
                    return c1271o;
                }
            }
        }
        return null;
    }

    private static int F0(C1271o c1271o) {
        for (int i10 = 0; i10 < c1271o.f12269w; i10++) {
            UUID uuid = c1271o.i(i10).f12271u;
            if (uuid.equals(C1265i.f12219d)) {
                return 3;
            }
            if (uuid.equals(C1265i.f12220e)) {
                return 2;
            }
            if (uuid.equals(C1265i.f12218c)) {
                return 6;
            }
        }
        return 1;
    }

    private static a G0(L l10, Context context, boolean z10) {
        int i10;
        boolean z11;
        if (l10.f11937q == 1001) {
            return new a(20, 0);
        }
        if (l10 instanceof C1457h) {
            C1457h c1457h = (C1457h) l10;
            z11 = c1457h.f17811C == 1;
            i10 = c1457h.f17815G;
        } else {
            i10 = 0;
            z11 = false;
        }
        Throwable th = (Throwable) C1774a.f(l10.getCause());
        if (!(th instanceof IOException)) {
            if (z11 && (i10 == 0 || i10 == 1)) {
                return new a(35, 0);
            }
            if (z11 && i10 == 3) {
                return new a(15, 0);
            }
            if (z11 && i10 == 2) {
                return new a(23, 0);
            }
            if (th instanceof t.d) {
                return new a(13, S.h0(((t.d) th).f46079w));
            }
            if (th instanceof l) {
                return new a(14, ((l) th).f45995v);
            }
            if (th instanceof OutOfMemoryError) {
                return new a(14, 0);
            }
            if (th instanceof InterfaceC2950y.c) {
                return new a(17, ((InterfaceC2950y.c) th).f38966q);
            }
            if (th instanceof InterfaceC2950y.f) {
                return new a(18, ((InterfaceC2950y.f) th).f38971q);
            }
            if (!(th instanceof MediaCodec.CryptoException)) {
                return new a(22, 0);
            }
            int errorCode = ((MediaCodec.CryptoException) th).getErrorCode();
            return new a(D0(errorCode), errorCode);
        }
        if (th instanceof y) {
            return new a(5, ((y) th).f32477w);
        }
        if ((th instanceof x) || (th instanceof J)) {
            return new a(z10 ? 10 : 11, 0);
        }
        boolean z12 = th instanceof w;
        if (z12 || (th instanceof I.a)) {
            if (p037c1.w.d(context).f() == 1) {
                return new a(3, 0);
            }
            Throwable cause = th.getCause();
            if (cause instanceof UnknownHostException) {
                return new a(6, 0);
            }
            if (cause instanceof SocketTimeoutException) {
                return new a(7, 0);
            }
            return (z12 && ((w) th).f32475v == 1) ? new a(4, 0) : new a(8, 0);
        }
        if (l10.f11937q == 1002) {
            return new a(21, 0);
        }
        if (!(th instanceof InterfaceC3052m.a)) {
            if (!(th instanceof f1.t.c) || !(th.getCause() instanceof FileNotFoundException)) {
                return new a(9, 0);
            }
            Throwable cause2 = ((Throwable) C1774a.f(th.getCause())).getCause();
            return (S.f22447a >= 21 && (cause2 instanceof ErrnoException) && ((ErrnoException) cause2).errno == OsConstants.EACCES) ? new a(32, 0) : new a(31, 0);
        }
        Throwable th2 = (Throwable) C1774a.f(th.getCause());
        int i11 = S.f22447a;
        if (i11 >= 21 && (th2 instanceof MediaDrm.MediaDrmStateException)) {
            int iH0 = S.h0(((MediaDrm.MediaDrmStateException) th2).getDiagnosticInfo());
            return new a(D0(iH0), iH0);
        }
        if (i11 >= 23 && (th2 instanceof MediaDrmResetException)) {
            return new a(27, 0);
        }
        if (th2 instanceof NotProvisionedException) {
            return new a(24, 0);
        }
        if (th2 instanceof DeniedByServerException) {
            return new a(29, 0);
        }
        if (th2 instanceof N) {
            return new a(23, 0);
        }
        return th2 instanceof C3047h.e ? new a(28, 0) : new a(30, 0);
    }

    private static Pair<String, String> H0(String str) {
        String[] strArrC1 = S.C1(str, "-");
        return Pair.create(strArrC1[0], strArrC1.length >= 2 ? strArrC1[1] : null);
    }

    private static int J0(Context context) {
        switch (p037c1.w.d(context).f()) {
            case 0:
                return 0;
            case 1:
                return 9;
            case 2:
                return 2;
            case 3:
                return 4;
            case 4:
                return 5;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                return 6;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            default:
                return 1;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                return 3;
            case 9:
                return 8;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                return 7;
        }
    }

    private static int K0(A a10) {
        A.h hVar = a10.f11673b;
        if (hVar == null) {
            return 0;
        }
        int iJ0 = S.J0(hVar.f11771a, hVar.f11772b);
        if (iJ0 == 0) {
            return 3;
        }
        if (iJ0 != 1) {
            return iJ0 != 2 ? 1 : 4;
        }
        return 5;
    }

    private static int L0(int i10) {
        if (i10 == 1) {
            return 2;
        }
        if (i10 != 2) {
            return i10 != 3 ? 1 : 4;
        }
        return 3;
    }

    private void M0(InterfaceC2858b.C0426b c0426b) {
        for (int i10 = 0; i10 < c0426b.d(); i10++) {
            int iB = c0426b.b(i10);
            InterfaceC2858b.a aVarC = c0426b.c(iB);
            if (iB == 0) {
                this.f37994b.e(aVarC);
            } else if (iB == 11) {
                this.f37994b.d(aVarC, this.f38003k);
            } else {
                this.f37994b.b(aVarC);
            }
        }
    }

    private void N0(long j10) {
        int iJ0 = J0(this.f37993a);
        if (iJ0 != this.f38005m) {
            this.f38005m = iJ0;
            this.f37995c.reportNetworkEvent(J0.a().setNetworkType(iJ0).setTimeSinceCreatedMillis(j10 - this.f37996d).build());
        }
    }

    private void O0(long j10) {
        L l10 = this.f38006n;
        if (l10 == null) {
            return;
        }
        a aVarG0 = G0(l10, this.f37993a, this.f38014v == 4);
        this.f37995c.reportPlaybackErrorEvent(f1.a().setTimeSinceCreatedMillis(j10 - this.f37996d).setErrorCode(aVarG0.f38019a).setSubErrorCode(aVarG0.f38020b).setException(l10).build());
        this.f37992A = true;
        this.f38006n = null;
    }

    private void P0(Z0.N n10, InterfaceC2858b.C0426b c0426b, long j10) {
        if (n10.b() != 2) {
            this.f38013u = false;
        }
        if (n10.k() == null) {
            this.f38015w = false;
        } else if (c0426b.a(10)) {
            this.f38015w = true;
        }
        int iX0 = X0(n10);
        if (this.f38004l != iX0) {
            this.f38004l = iX0;
            this.f37992A = true;
            this.f37995c.reportPlaybackStateEvent(q1.a().setState(this.f38004l).setTimeSinceCreatedMillis(j10 - this.f37996d).build());
        }
    }

    private void Q0(Z0.N n10, InterfaceC2858b.C0426b c0426b, long j10) {
        if (c0426b.a(2)) {
            h0 h0VarH0 = n10.h0();
            boolean zC = h0VarH0.c(2);
            boolean zC2 = h0VarH0.c(1);
            boolean zC3 = h0VarH0.c(3);
            if (zC || zC2 || zC3) {
                if (!zC) {
                    V0(j10, null, 0);
                }
                if (!zC2) {
                    R0(j10, null, 0);
                }
                if (!zC3) {
                    T0(j10, null, 0);
                }
            }
        }
        if (A0(this.f38007o)) {
            b bVar = this.f38007o;
            C1276u c1276u = bVar.f38021a;
            if (c1276u.f12344u != -1) {
                V0(j10, c1276u, bVar.f38022b);
                this.f38007o = null;
            }
        }
        if (A0(this.f38008p)) {
            b bVar2 = this.f38008p;
            R0(j10, bVar2.f38021a, bVar2.f38022b);
            this.f38008p = null;
        }
        if (A0(this.f38009q)) {
            b bVar3 = this.f38009q;
            T0(j10, bVar3.f38021a, bVar3.f38022b);
            this.f38009q = null;
        }
    }

    private void R0(long j10, C1276u c1276u, int i10) {
        if (S.f(this.f38011s, c1276u)) {
            return;
        }
        if (this.f38011s == null && i10 == 0) {
            i10 = 1;
        }
        this.f38011s = c1276u;
        W0(0, j10, c1276u, i10);
    }

    private void S0(Z0.N n10, InterfaceC2858b.C0426b c0426b) {
        C1271o c1271oE0;
        if (c0426b.a(0)) {
            InterfaceC2858b.a aVarC = c0426b.c(0);
            if (this.f38002j != null) {
                U0(aVarC.f37848b, aVarC.f37850d);
            }
        }
        if (c0426b.a(2) && this.f38002j != null && (c1271oE0 = E0(n10.h0().b())) != null) {
            R0.a(S.l(this.f38002j)).setDrmType(F0(c1271oE0));
        }
        if (c0426b.a(1011)) {
            this.f38018z++;
        }
    }

    private void T0(long j10, C1276u c1276u, int i10) {
        if (S.f(this.f38012t, c1276u)) {
            return;
        }
        if (this.f38012t == null && i10 == 0) {
            i10 = 1;
        }
        this.f38012t = c1276u;
        W0(2, j10, c1276u, i10);
    }

    private void U0(Y y10, D.b bVar) {
        int iF;
        PlaybackMetrics.Builder builder = this.f38002j;
        if (bVar == null || (iF = y10.f(bVar.f48796a)) == -1) {
            return;
        }
        y10.j(iF, this.f37998f);
        y10.r(this.f37998f.f12002c, this.f37997e);
        builder.setStreamType(K0(this.f37997e.f12029c));
        Y.d dVar = this.f37997e;
        if (dVar.f12039m != -9223372036854775807L && !dVar.f12037k && !dVar.f12035i && !dVar.g()) {
            builder.setMediaDurationMillis(this.f37997e.e());
        }
        builder.setPlaybackType(this.f37997e.g() ? 2 : 1);
        this.f37992A = true;
    }

    private void V0(long j10, C1276u c1276u, int i10) {
        if (S.f(this.f38010r, c1276u)) {
            return;
        }
        if (this.f38010r == null && i10 == 0) {
            i10 = 1;
        }
        this.f38010r = c1276u;
        W0(1, j10, c1276u, i10);
    }

    private void W0(int i10, long j10, C1276u c1276u, int i11) {
        TrackChangeEvent.Builder timeSinceCreatedMillis = C2905y0.a(i10).setTimeSinceCreatedMillis(j10 - this.f37996d);
        if (c1276u != null) {
            timeSinceCreatedMillis.setTrackState(1);
            timeSinceCreatedMillis.setTrackChangeReason(L0(i11));
            String str = c1276u.f12336m;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = c1276u.f12337n;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = c1276u.f12333j;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i12 = c1276u.f12332i;
            if (i12 != -1) {
                timeSinceCreatedMillis.setBitrate(i12);
            }
            int i13 = c1276u.f12343t;
            if (i13 != -1) {
                timeSinceCreatedMillis.setWidth(i13);
            }
            int i14 = c1276u.f12344u;
            if (i14 != -1) {
                timeSinceCreatedMillis.setHeight(i14);
            }
            int i15 = c1276u.f12313B;
            if (i15 != -1) {
                timeSinceCreatedMillis.setChannelCount(i15);
            }
            int i16 = c1276u.f12314C;
            if (i16 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i16);
            }
            String str4 = c1276u.f12327d;
            if (str4 != null) {
                Pair<String, String> pairH0 = H0(str4);
                timeSinceCreatedMillis.setLanguage((String) pairH0.first);
                Object obj = pairH0.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f10 = c1276u.f12345v;
            if (f10 != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f10);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.f37992A = true;
        this.f37995c.reportTrackChangeEvent(timeSinceCreatedMillis.build());
    }

    private int X0(Z0.N n10) {
        int iB = n10.b();
        if (this.f38013u) {
            return 5;
        }
        if (this.f38015w) {
            return 13;
        }
        if (iB == 4) {
            return 11;
        }
        if (iB == 2) {
            int i10 = this.f38004l;
            if (i10 == 0 || i10 == 2 || i10 == 12) {
                return 2;
            }
            if (n10.w()) {
                return n10.t0() != 0 ? 10 : 6;
            }
            return 7;
        }
        if (iB == 3) {
            if (n10.w()) {
                return n10.t0() != 0 ? 9 : 3;
            }
            return 4;
        }
        if (iB != 1 || this.f38004l == 0) {
            return this.f38004l;
        }
        return 12;
    }

    @Override // p161k1.InterfaceC2858b
    public void I(InterfaceC2858b.a aVar, B b10) {
        if (aVar.f37850d == null) {
            return;
        }
        b bVar = new b((C1276u) C1774a.f(b10.f48790c), b10.f48791d, this.f37994b.f(aVar.f37848b, (D.b) C1774a.f(aVar.f37850d)));
        int i10 = b10.f48789b;
        if (i10 != 0) {
            if (i10 == 1) {
                this.f38008p = bVar;
                return;
            } else if (i10 != 2) {
                if (i10 != 3) {
                    return;
                }
                this.f38009q = bVar;
                return;
            }
        }
        this.f38007o = bVar;
    }

    public LogSessionId I0() {
        return this.f37995c.getSessionId();
    }

    @Override // p161k1.InterfaceC2858b
    public void N(InterfaceC2858b.a aVar, p146j1.b bVar) {
        this.f38016x += bVar.f37483g;
        this.f38017y += bVar.f37481e;
    }

    @Override // p161k1.InterfaceC2858b
    public void O(InterfaceC2858b.a aVar, Z0.N.e eVar, Z0.N.e eVar2, int i10) {
        if (i10 == 1) {
            this.f38013u = true;
        }
        this.f38003k = i10;
    }

    @Override // p161k1.InterfaceC2858b
    public void a(InterfaceC2858b.a aVar, int i10, long j10, long j11) {
        D.b bVar = aVar.f37850d;
        if (bVar != null) {
            String strF = this.f37994b.f(aVar.f37848b, (D.b) C1774a.f(bVar));
            Long l10 = this.f38000h.get(strF);
            Long l11 = this.f37999g.get(strF);
            this.f38000h.put(strF, Long.valueOf((l10 == null ? 0L : l10.longValue()) + j10));
            this.f37999g.put(strF, Long.valueOf((l11 != null ? l11.longValue() : 0L) + ((long) i10)));
        }
    }

    @Override // p161k1.InterfaceC2858b
    public void d0(InterfaceC2858b.a aVar, L l10) {
        this.f38006n = l10;
    }

    @Override // k1.A1.a
    public void f0(InterfaceC2858b.a aVar, String str, boolean z10) {
        D.b bVar = aVar.f37850d;
        if ((bVar == null || !bVar.b()) && str.equals(this.f38001i)) {
            C0();
        }
        this.f37999g.remove(str);
        this.f38000h.remove(str);
    }

    @Override // p161k1.InterfaceC2858b
    public void i0(Z0.N n10, InterfaceC2858b.C0426b c0426b) {
        if (c0426b.d() == 0) {
            return;
        }
        M0(c0426b);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        S0(n10, c0426b);
        O0(jElapsedRealtime);
        Q0(n10, c0426b, jElapsedRealtime);
        N0(jElapsedRealtime);
        P0(n10, c0426b, jElapsedRealtime);
        if (c0426b.a(1028)) {
            this.f37994b.c(c0426b.c(1028));
        }
    }

    @Override // p161k1.InterfaceC2858b
    public void o(InterfaceC2858b.a aVar, C3284y c3284y, B b10, IOException iOException, boolean z10) {
        this.f38014v = b10.f48788a;
    }

    @Override // p161k1.InterfaceC2858b
    public void r0(InterfaceC2858b.a aVar, l0 l0Var) {
        b bVar = this.f38007o;
        if (bVar != null) {
            C1276u c1276u = bVar.f38021a;
            if (c1276u.f12344u == -1) {
                this.f38007o = new b(c1276u.a().v0(l0Var.f12248a).Y(l0Var.f12249b).K(), bVar.f38022b, bVar.f38023c);
            }
        }
    }

    @Override // k1.A1.a
    public void y0(InterfaceC2858b.a aVar, String str) {
        D.b bVar = aVar.f37850d;
        if (bVar == null || !bVar.b()) {
            C0();
            this.f38001i = str;
            this.f38002j = U0.a().setPlayerName("AndroidXMedia3").setPlayerVersion("1.4.1");
            U0(aVar.f37848b, aVar.f37850d);
        }
    }

    @Override // k1.A1.a
    public void g0(InterfaceC2858b.a aVar, String str) {
    }

    @Override // k1.A1.a
    public void J(InterfaceC2858b.a aVar, String str, String str2) {
    }
}
