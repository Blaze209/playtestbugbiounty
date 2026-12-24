package com.brentvatne.exoplayer;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.session.C1483b;
import androidx.media3.session.C1575m3;
import androidx.media3.session.J6;
import androidx.media3.session.MediaSessionService;
import androidx.media3.session.P6;
import androidx.media3.session.W6;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: VideoPlaybackService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 A2\u00020\u0001:\u0001BB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J#\u0010\u0015\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u000fJ\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010#\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u0019\u0010&\u001a\u00020\u00062\b\u0010%\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0006H\u0016¢\u0006\u0004\b(\u0010\u0003J)\u0010,\u001a\u00020)2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)H\u0016¢\u0006\u0004\b,\u0010-R\"\u00100\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00040.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010/R\u0016\u00103\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u00102R\u001e\u00105\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u00104R\u0014\u00108\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u00107R\u0014\u0010:\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00107R\u0014\u0010>\u001a\u00020;8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010@\u001a\u00020;8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b?\u0010=¨\u0006C"}, d2 = {"Lcom/brentvatne/exoplayer/W;", "Landroidx/media3/session/MediaSessionService;", "<init>", "()V", "Landroidx/media3/session/m3;", "session", "Lqc/E;", "A", "(Landroidx/media3/session/m3;)V", "Landroid/app/Notification;", "y", "(Landroidx/media3/session/m3;)Landroid/app/Notification;", "Landroidx/media3/exoplayer/ExoPlayer;", "player", "C", "(Landroidx/media3/exoplayer/ExoPlayer;)V", "B", "z", "Ljava/lang/Class;", "Landroid/app/Activity;", "from", "D", "(Landroidx/media3/exoplayer/ExoPlayer;Ljava/lang/Class;)V", "E", "Landroidx/media3/session/m3$g;", "controllerInfo", "t", "(Landroidx/media3/session/m3$g;)Landroidx/media3/session/m3;", "Landroid/content/Intent;", "intent", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "", "startInForegroundRequired", "v", "(Landroidx/media3/session/m3;Z)V", "rootIntent", "onTaskRemoved", "(Landroid/content/Intent;)V", "onDestroy", "", "flags", "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "", "Ljava/util/Map;", "mediaSessionsList", "Lcom/brentvatne/exoplayer/PlaybackServiceBinder;", "Lcom/brentvatne/exoplayer/PlaybackServiceBinder;", "binder", "Ljava/lang/Class;", "sourceActivity", "Landroidx/media3/session/W6;", "Landroidx/media3/session/W6;", "commandSeekForward", "F", "commandSeekBackward", "Landroidx/media3/session/b;", "G", "Landroidx/media3/session/b;", "seekForwardBtn", "H", "seekBackwardBtn", "I", "a", "react-native-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class W extends MediaSessionService {

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private Map<ExoPlayer, C1575m3> mediaSessionsList = new LinkedHashMap();

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private PlaybackServiceBinder binder = new PlaybackServiceBinder(this);

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private Class<Activity> sourceActivity;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private final W6 commandSeekForward;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private final W6 commandSeekBackward;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    @SuppressLint({"PrivateResource"})
    private final C1483b seekForwardBtn;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    @SuppressLint({"PrivateResource"})
    private final C1483b seekBackwardBtn;

    /* JADX INFO: renamed from: com.brentvatne.exoplayer.W$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: VideoPlaybackService.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/brentvatne/exoplayer/W$a;", "", "<init>", "()V", "", "value", "Lcom/brentvatne/exoplayer/W$a$a;", "a", "(Ljava/lang/String;)Lcom/brentvatne/exoplayer/W$a$a;", "command", "Landroidx/media3/session/m3;", "session", "Lqc/E;", "b", "(Lcom/brentvatne/exoplayer/W$a$a;Landroidx/media3/session/m3;)V", "", "SEEK_INTERVAL_MS", "J", "TAG", "Ljava/lang/String;", "NOTIFICATION_CHANEL_ID", "react-native-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: com.brentvatne.exoplayer.W$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: VideoPlaybackService.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/brentvatne/exoplayer/W$a$a;", "", "", "stringValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "q", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "u", "v", "w", "x", "y", "z", "react-native-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public enum EnumC0287a {
            NONE("NONE"),
            SEEK_FORWARD("COMMAND_SEEK_FORWARD"),
            SEEK_BACKWARD("COMMAND_SEEK_BACKWARD"),
            TOGGLE_PLAY("COMMAND_TOGGLE_PLAY"),
            PLAY("COMMAND_PLAY"),
            PAUSE("COMMAND_PAUSE");


            /* JADX INFO: renamed from: B, reason: collision with root package name */
            private static final /* synthetic */ EnumEntries f23136B = p382yc.a.a(b());

            /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
            private final String stringValue;

            EnumC0287a(String str) {
                this.stringValue = str;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final String getStringValue() {
                return this.stringValue;
            }
        }

        /* JADX INFO: renamed from: com.brentvatne.exoplayer.W$a$b */
        /* JADX INFO: compiled from: VideoPlaybackService.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public /* synthetic */ class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f23144a;

            static {
                int[] iArr = new int[EnumC0287a.values().length];
                try {
                    iArr[EnumC0287a.SEEK_BACKWARD.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC0287a.SEEK_FORWARD.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC0287a.TOGGLE_PLAY.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC0287a.PLAY.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[EnumC0287a.PAUSE.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f23144a = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final EnumC0287a a(String value) {
            kotlin.jvm.internal.l.g(value, "value");
            EnumC0287a enumC0287a = EnumC0287a.SEEK_FORWARD;
            if (kotlin.jvm.internal.l.c(value, enumC0287a.getStringValue())) {
                return enumC0287a;
            }
            EnumC0287a enumC0287a2 = EnumC0287a.SEEK_BACKWARD;
            if (kotlin.jvm.internal.l.c(value, enumC0287a2.getStringValue())) {
                return enumC0287a2;
            }
            EnumC0287a enumC0287a3 = EnumC0287a.TOGGLE_PLAY;
            if (kotlin.jvm.internal.l.c(value, enumC0287a3.getStringValue())) {
                return enumC0287a3;
            }
            EnumC0287a enumC0287a4 = EnumC0287a.PLAY;
            if (kotlin.jvm.internal.l.c(value, enumC0287a4.getStringValue())) {
                return enumC0287a4;
            }
            EnumC0287a enumC0287a5 = EnumC0287a.PAUSE;
            return kotlin.jvm.internal.l.c(value, enumC0287a5.getStringValue()) ? enumC0287a5 : EnumC0287a.NONE;
        }

        public final void b(EnumC0287a command, C1575m3 session) {
            kotlin.jvm.internal.l.g(command, "command");
            kotlin.jvm.internal.l.g(session, "session");
            int i10 = b.f23144a[command.ordinal()];
            if (i10 == 1) {
                session.i().j(session.i().c0() - 10000);
                return;
            }
            if (i10 == 2) {
                session.i().j(session.i().c0() + 10000);
                return;
            }
            if (i10 == 3) {
                b(session.i().k0() ? EnumC0287a.PAUSE : EnumC0287a.PLAY, session);
                return;
            }
            if (i10 == 4) {
                session.i().e();
            } else if (i10 != 5) {
                Q3.a.g("VideoPlaybackService", "Received COMMAND.NONE - was there an error?");
            } else {
                session.i().a();
            }
        }

        private Companion() {
        }
    }

    public W() {
        String stringValue = Companion.EnumC0287a.SEEK_FORWARD.getStringValue();
        Bundle bundle = Bundle.EMPTY;
        W6 w10 = new W6(stringValue, bundle);
        this.commandSeekForward = w10;
        W6 w11 = new W6(Companion.EnumC0287a.SEEK_BACKWARD.getStringValue(), bundle);
        this.commandSeekBackward = w11;
        C1483b c1483bA = new C1483b.C0236b().c("forward").i(w10).f(p237p2.h.f42302j).a();
        kotlin.jvm.internal.l.f(c1483bA, "build(...)");
        this.seekForwardBtn = c1483bA;
        C1483b c1483bA2 = new C1483b.C0236b().c("backward").i(w11).f(p237p2.h.f42303k).a();
        kotlin.jvm.internal.l.f(c1483bA2, "build(...)");
        this.seekBackwardBtn = c1483bA2;
    }

    private final void A(C1575m3 session) {
        Object systemService = getSystemService("notification");
        kotlin.jvm.internal.l.e(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        notificationManager.createNotificationChannel(new NotificationChannel("RNVIDEO_SESSION_NOTIFICATION", "RNVIDEO_SESSION_NOTIFICATION", 2));
        if (session.i().K0() == null) {
            notificationManager.cancel(session.i().hashCode());
        } else {
            notificationManager.notify(session.i().hashCode(), y(session));
        }
    }

    private final void B() {
        Object systemService = getSystemService("notification");
        kotlin.jvm.internal.l.e(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).cancelAll();
    }

    private final void C(ExoPlayer player) {
        Object systemService = getSystemService("notification");
        kotlin.jvm.internal.l.e(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).cancel(player.hashCode());
    }

    private final Notification y(C1575m3 session) {
        Class<Activity> cls = this.sourceActivity;
        if (cls == null) {
            cls = W.class;
        }
        Intent intent = new Intent(this, cls);
        intent.setFlags(603979776);
        if (Build.VERSION.SDK_INT >= 33) {
            Notification notificationD = new androidx.core.app.m.e(this, "RNVIDEO_SESSION_NOTIFICATION").N(P6.f18688h).R(new J6(session)).q(PendingIntent.getActivity(this, 0, intent, 201326592)).d();
            kotlin.jvm.internal.l.d(notificationD);
            return notificationD;
        }
        int iHashCode = session.i().hashCode();
        Intent intent2 = new Intent(this, (Class<?>) W.class);
        intent2.putExtra("PLAYER_ID", iHashCode);
        intent2.putExtra("ACTION", Companion.EnumC0287a.SEEK_BACKWARD.getStringValue());
        int i10 = iHashCode * 10;
        PendingIntent service = PendingIntent.getService(this, i10, intent2, 167772160);
        Intent intent3 = new Intent(this, (Class<?>) W.class);
        intent3.putExtra("PLAYER_ID", iHashCode);
        intent3.putExtra("ACTION", Companion.EnumC0287a.TOGGLE_PLAY.getStringValue());
        PendingIntent service2 = PendingIntent.getService(this, i10 + 1, intent3, 167772160);
        Intent intent4 = new Intent(this, (Class<?>) W.class);
        intent4.putExtra("PLAYER_ID", iHashCode);
        intent4.putExtra("ACTION", Companion.EnumC0287a.SEEK_FORWARD.getStringValue());
        androidx.core.app.m.e eVarQ = new androidx.core.app.m.e(this, "RNVIDEO_SESSION_NOTIFICATION").X(1).N(P6.f18688h).a(P6.f18666S, "Seek Backward", service).a(session.i().k0() ? P6.f18714u : P6.f18716v, "Toggle Play", service2).a(P6.f18694k, "Seek Forward", PendingIntent.getService(this, i10 + 2, intent4, 167772160)).R(new J6(session).s(0, 1, 2)).s(session.i().G0().f11858a).r(session.i().G0().f11864g).q(PendingIntent.getActivity(this, 0, intent, 201326592));
        Uri uri = session.i().G0().f11870m;
        Notification notificationD2 = eVarQ.C(uri != null ? session.c().a(uri).get() : null).G(true).d();
        kotlin.jvm.internal.l.d(notificationD2);
        return notificationD2;
    }

    private final void z() {
        B();
        Iterator<Map.Entry<ExoPlayer, C1575m3>> it = this.mediaSessionsList.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().r();
        }
        this.mediaSessionsList.clear();
    }

    public final void D(ExoPlayer player, Class<Activity> from) {
        kotlin.jvm.internal.l.g(player, "player");
        kotlin.jvm.internal.l.g(from, "from");
        if (this.mediaSessionsList.containsKey(player)) {
            return;
        }
        this.sourceActivity = from;
        C1575m3 c1575m3D = new C1575m3.b(this, player).g("RNVideoPlaybackService_" + player.hashCode()).e(new V()).f(le.e.w(this.seekForwardBtn, this.seekBackwardBtn)).d();
        kotlin.jvm.internal.l.f(c1575m3D, "build(...)");
        this.mediaSessionsList.put(player, c1575m3D);
        f(c1575m3D);
        startForeground(c1575m3D.i().hashCode(), y(c1575m3D));
    }

    public final void E(ExoPlayer player) {
        kotlin.jvm.internal.l.g(player, "player");
        C(player);
        C1575m3 c1575m3Remove = this.mediaSessionsList.remove(player);
        if (c1575m3Remove != null) {
            c1575m3Remove.r();
        }
        if (this.mediaSessionsList.isEmpty()) {
            z();
            stopSelf();
        }
    }

    @Override // androidx.media3.session.MediaSessionService, android.app.Service
    public IBinder onBind(Intent intent) {
        super.onBind(intent);
        return this.binder;
    }

    @Override // androidx.media3.session.MediaSessionService, android.app.Service
    public void onDestroy() {
        z();
        Object systemService = getSystemService("notification");
        kotlin.jvm.internal.l.e(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).deleteNotificationChannel("RNVIDEO_SESSION_NOTIFICATION");
        super.onDestroy();
    }

    @Override // androidx.media3.session.MediaSessionService, android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        Object next;
        if (intent != null) {
            int intExtra = intent.getIntExtra("PLAYER_ID", -1);
            String stringExtra = intent.getStringExtra("ACTION");
            if (intExtra < 0) {
                Q3.a.g("VideoPlaybackService", "Received Command without playerId");
                return super.onStartCommand(intent, flags, startId);
            }
            if (stringExtra == null) {
                Q3.a.g("VideoPlaybackService", "Received Command without action command");
                return super.onStartCommand(intent, flags, startId);
            }
            Iterator<T> it = this.mediaSessionsList.values().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((C1575m3) next).i().hashCode() != intExtra);
            C1575m3 c1575m3 = (C1575m3) next;
            if (c1575m3 == null) {
                return super.onStartCommand(intent, flags, startId);
            }
            Companion companion = INSTANCE;
            companion.b(companion.a(stringExtra), c1575m3);
        }
        return super.onStartCommand(intent, flags, startId);
    }

    @Override // androidx.media3.session.MediaSessionService, android.app.Service
    public void onTaskRemoved(Intent rootIntent) {
        z();
        stopSelf();
    }

    @Override // androidx.media3.session.MediaSessionService
    public C1575m3 t(C1575m3.g controllerInfo) {
        kotlin.jvm.internal.l.g(controllerInfo, "controllerInfo");
        return null;
    }

    @Override // androidx.media3.session.MediaSessionService
    public void v(C1575m3 session, boolean startInForegroundRequired) {
        kotlin.jvm.internal.l.g(session, "session");
        A(session);
    }
}
