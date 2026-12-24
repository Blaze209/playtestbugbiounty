package com.playstation.party;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import androidx.core.app.m;
import androidx.core.app.q;
import com.playstation.party.ForegroundService;
import com.playstation.party.core.a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p215na.C;
import p215na.C3028c;

/* JADX INFO: compiled from: ForegroundService.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J'\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/playstation/party/ForegroundService;", "Landroid/app/Service;", "<init>", "()V", "Lqc/E;", "onDestroy", "Landroid/content/Intent;", "intent", "", "flags", "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "q", "a", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ForegroundService extends Service {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static boolean f29349u;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static String f29350v = "";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static String f29351w = "";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static String f29352x = "";

    /* JADX INFO: renamed from: com.playstation.party.ForegroundService$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ForegroundService.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010R\u0016\u0010\b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0010R\u0016\u0010\t\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0010¨\u0006\u0019"}, d2 = {"Lcom/playstation/party/ForegroundService$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "groupName", "message", "replaceMessage", "Lqc/E;", "a", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "b", "(Landroid/content/Context;)V", "CHANNEL_ID", "Ljava/lang/String;", "CHANNEL_NAME", "NOTIFICATION_ID", "", "REPLACE_TIME", "J", "", "isRunning", "Z", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(Context context, String groupName, String message, String replaceMessage) {
            l.g(context, "context");
            l.g(groupName, "groupName");
            l.g(message, "message");
            l.g(replaceMessage, "replaceMessage");
            if (ForegroundService.f29349u) {
                return;
            }
            ForegroundService.f29349u = true;
            ForegroundService.f29350v = groupName;
            ForegroundService.f29351w = message;
            ForegroundService.f29352x = replaceMessage;
            context.startService(new Intent(context, (Class<?>) ForegroundService.class));
        }

        public final void b(Context context) {
            l.g(context, "context");
            ForegroundService.f29349u = false;
            context.stopService(new Intent(context, (Class<?>) ForegroundService.class));
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(m.e eVar, ForegroundService foregroundService, int i10) {
        if (f29349u) {
            eVar.r(f29352x);
            q qVarI = q.i(foregroundService);
            l.f(qVarI, "from(...)");
            qVarI.o(i10, eVar.d());
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        l.g(intent, "intent");
        return null;
    }

    @Override // android.app.Service
    public void onDestroy() {
        f29349u = false;
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        l.g(intent, "intent");
        int identifier = getResources().getIdentifier("sen", "raw", getPackageName());
        if (identifier == 0) {
            C3028c.f40820a.j("soundId for Notification is 0.");
        }
        String str = "android.resource://" + getApplicationContext().getPackageName() + "/" + identifier;
        Uri uri = Uri.parse(str);
        if (uri == null) {
            C3028c.f40820a.j("soundUri for Notification is null. (uriString: " + str + ")");
        }
        Object systemService = getSystemService("notification");
        l.e(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        if (notificationManager.getNotificationChannel("040_Party") == null) {
            NotificationChannel notificationChannel = new NotificationChannel("040_Party", "Voice Chat", 4);
            AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setUsage(5).setContentType(4).build();
            if (identifier != 0 && uri != null && !l.c(uri, Uri.EMPTY)) {
                notificationChannel.setSound(uri, audioAttributesBuild);
            }
            notificationManager.createNotificationChannel(notificationChannel);
        }
        Intent intent2 = new Intent("com.playstation.party.action.TAP_NOTIFICATION");
        intent2.setClassName(getPackageName(), getPackageName() + ".activity.TopActivity");
        intent2.addFlags(67108864);
        PendingIntent activity = PendingIntent.getActivity(this, 0, intent2, 201326592);
        int identifier2 = getResources().getIdentifier("ic_notification", "mipmap", getPackageName());
        final m.e eVarO = new m.e(this, "040_Party").G(true).s(f29350v).r(f29351w).q(activity).H(true).o(getResources().getColor(C.f40815a, getTheme()));
        l.f(eVarO, "setColor(...)");
        if (identifier2 != 0) {
            eVarO.N(identifier2);
        }
        if (identifier != 0 && uri != null && !l.c(uri, Uri.EMPTY)) {
            eVarO.Q(uri);
        }
        final int i10 = 1991605310;
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                startForeground(1991605310, eVarO.d(), 128);
            } else {
                startForeground(1991605310, eVarO.d());
            }
        } catch (Exception e10) {
            String str2 = "startForeground() failed. " + e10.getMessage();
            a.f29358a.a(str2, "normal");
            C3028c.f40820a.a(str2 + ", " + e10);
        }
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: na.b
            @Override // java.lang.Runnable
            public final void run() {
                ForegroundService.g(eVarO, this, i10);
            }
        }, 6000L);
        return 2;
    }
}
