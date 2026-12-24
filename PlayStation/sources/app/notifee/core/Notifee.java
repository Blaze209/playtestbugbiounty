package app.notifee.core;

import P2.C0984u;
import P2.W;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import androidx.core.app.q;
import app.notifee.core.Notifee;
import app.notifee.core.interfaces.EventListener;
import app.notifee.core.interfaces.MethodCallResult;
import app.notifee.core.model.NotificationModel;
import com.google.common.util.concurrent.s;
import com.google.common.util.concurrent.t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import je.r;

/* JADX INFO: loaded from: classes.dex */
@KeepForSdk
public class Notifee {

    @KeepForSdk
    public static final int REQUEST_CODE_NOTIFICATION_PERMISSION = 11111;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Notifee f21470b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f21471c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final s f21472d = t.b(Executors.newCachedThreadPool());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MethodCallResult<Bundle> f21473a;

    public class a implements com.google.common.util.concurrent.j<List<Bundle>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodCallResult f21474a;

        public a(Notifee notifee, MethodCallResult methodCallResult) {
            this.f21474a = methodCallResult;
        }

        @Override // com.google.common.util.concurrent.j
        public void a(Throwable th) {
            this.f21474a.onComplete(new Exception(th), null);
        }

        @Override // com.google.common.util.concurrent.j
        public void onSuccess(List<Bundle> list) {
            this.f21474a.onComplete(null, list);
        }
    }

    public class b implements com.google.common.util.concurrent.j<Bundle> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodCallResult f21475a;

        public b(Notifee notifee, MethodCallResult methodCallResult) {
            this.f21475a = methodCallResult;
        }

        @Override // com.google.common.util.concurrent.j
        public void a(Throwable th) {
            this.f21475a.onComplete(new Exception(th), null);
        }

        @Override // com.google.common.util.concurrent.j
        public void onSuccess(Bundle bundle) {
            this.f21475a.onComplete(null, bundle);
        }
    }

    public class c implements com.google.common.util.concurrent.j<List<Bundle>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodCallResult f21476a;

        public c(Notifee notifee, MethodCallResult methodCallResult) {
            this.f21476a = methodCallResult;
        }

        @Override // com.google.common.util.concurrent.j
        public void a(Throwable th) {
            this.f21476a.onComplete(new Exception(th), null);
        }

        @Override // com.google.common.util.concurrent.j
        public void onSuccess(List<Bundle> list) {
            this.f21476a.onComplete(null, list);
        }
    }

    public class d implements com.google.common.util.concurrent.j<Bundle> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodCallResult f21477a;

        public d(Notifee notifee, MethodCallResult methodCallResult) {
            this.f21477a = methodCallResult;
        }

        @Override // com.google.common.util.concurrent.j
        public void a(Throwable th) {
            this.f21477a.onComplete(new Exception(th), null);
        }

        @Override // com.google.common.util.concurrent.j
        public void onSuccess(Bundle bundle) {
            this.f21477a.onComplete(null, bundle);
        }
    }

    public class e implements com.google.common.util.concurrent.j<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodCallResult f21478a;

        public e(Notifee notifee, MethodCallResult methodCallResult) {
            this.f21478a = methodCallResult;
        }

        @Override // com.google.common.util.concurrent.j
        public void a(Throwable th) {
            this.f21478a.onComplete(new Exception(th), null);
        }

        @Override // com.google.common.util.concurrent.j
        public void onSuccess(Boolean bool) {
            this.f21478a.onComplete(null, bool);
        }
    }

    public class f implements com.google.common.util.concurrent.j<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodCallResult f21479a;

        public f(Notifee notifee, MethodCallResult methodCallResult) {
            this.f21479a = methodCallResult;
        }

        @Override // com.google.common.util.concurrent.j
        public void a(Throwable th) {
            this.f21479a.onComplete(new Exception(th), null);
        }

        @Override // com.google.common.util.concurrent.j
        public void onSuccess(Boolean bool) {
            this.f21479a.onComplete(null, bool);
        }
    }

    public class g implements com.google.common.util.concurrent.j<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodCallResult f21480a;

        public g(Notifee notifee, MethodCallResult methodCallResult) {
            this.f21480a = methodCallResult;
        }

        @Override // com.google.common.util.concurrent.j
        public void a(Throwable th) {
            this.f21480a.onComplete(new Exception(th), null);
        }

        @Override // com.google.common.util.concurrent.j
        public void onSuccess(Void r10) {
            this.f21480a.onComplete(null, r10);
        }
    }

    public class h implements com.google.common.util.concurrent.j<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodCallResult f21481a;

        public h(Notifee notifee, MethodCallResult methodCallResult) {
            this.f21481a = methodCallResult;
        }

        @Override // com.google.common.util.concurrent.j
        public void a(Throwable th) {
            this.f21481a.onComplete(new Exception(th), null);
        }

        @Override // com.google.common.util.concurrent.j
        public void onSuccess(Void r10) {
            this.f21481a.onComplete(null, r10);
        }
    }

    public class i implements com.google.common.util.concurrent.j<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodCallResult f21482a;

        public i(Notifee notifee, MethodCallResult methodCallResult) {
            this.f21482a = methodCallResult;
        }

        @Override // com.google.common.util.concurrent.j
        public void a(Throwable th) {
            this.f21482a.onComplete(new Exception(th), null);
        }

        @Override // com.google.common.util.concurrent.j
        public void onSuccess(Void r10) {
            this.f21482a.onComplete(null, r10);
        }
    }

    public class j implements com.google.common.util.concurrent.j<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodCallResult f21483a;

        public j(Notifee notifee, MethodCallResult methodCallResult) {
            this.f21483a = methodCallResult;
        }

        @Override // com.google.common.util.concurrent.j
        public void a(Throwable th) {
            this.f21483a.onComplete(new Exception(th), null);
        }

        @Override // com.google.common.util.concurrent.j
        public void onSuccess(Void r10) {
            this.f21483a.onComplete(null, r10);
        }
    }

    public class k implements com.google.common.util.concurrent.j<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodCallResult f21484a;

        public k(Notifee notifee, MethodCallResult methodCallResult) {
            this.f21484a = methodCallResult;
        }

        @Override // com.google.common.util.concurrent.j
        public void a(Throwable th) {
            this.f21484a.onComplete(new Exception(th), null);
        }

        @Override // com.google.common.util.concurrent.j
        public void onSuccess(Void r10) {
            this.f21484a.onComplete(null, r10);
        }
    }

    public class l implements com.google.common.util.concurrent.j<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodCallResult f21485a;

        public l(Notifee notifee, MethodCallResult methodCallResult) {
            this.f21485a = methodCallResult;
        }

        @Override // com.google.common.util.concurrent.j
        public void a(Throwable th) {
            this.f21485a.onComplete(new Exception(th), null);
        }

        @Override // com.google.common.util.concurrent.j
        public void onSuccess(Void r10) {
            this.f21485a.onComplete(null, r10);
        }
    }

    public class m implements com.google.common.util.concurrent.j<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodCallResult f21486a;

        public m(Notifee notifee, MethodCallResult methodCallResult) {
            this.f21486a = methodCallResult;
        }

        @Override // com.google.common.util.concurrent.j
        public void a(Throwable th) {
            Exception exc = new Exception(th);
            Logger.e("API", "displayNotification", exc);
            this.f21486a.onComplete(exc, null);
        }

        @Override // com.google.common.util.concurrent.j
        public void onSuccess(Void r10) {
            this.f21486a.onComplete(null, r10);
        }
    }

    public class n implements com.google.common.util.concurrent.j<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodCallResult f21487a;

        public n(Notifee notifee, MethodCallResult methodCallResult) {
            this.f21487a = methodCallResult;
        }

        @Override // com.google.common.util.concurrent.j
        public void a(Throwable th) {
            Exception exc = new Exception(th);
            Logger.e("API", "createTriggerNotification", exc);
            this.f21487a.onComplete(exc, null);
        }

        @Override // com.google.common.util.concurrent.j
        public void onSuccess(Void r10) {
            this.f21487a.onComplete(null, r10);
        }
    }

    public class o implements com.google.common.util.concurrent.j<List<Bundle>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodCallResult f21488a;

        public o(Notifee notifee, MethodCallResult methodCallResult) {
            this.f21488a = methodCallResult;
        }

        @Override // com.google.common.util.concurrent.j
        public void a(Throwable th) {
            this.f21488a.onComplete(new Exception(th), null);
        }

        @Override // com.google.common.util.concurrent.j
        public void onSuccess(List<Bundle> list) {
            this.f21488a.onComplete(null, list);
        }
    }

    @KeepForSdk
    public static Context getContext() {
        return je.f.f37745a;
    }

    @KeepForSdk
    public static Notifee getInstance() {
        if (!f21471c) {
            Logger.w("API", "getInstance() accessed before event listener is initialized");
            f21470b = new Notifee();
        }
        return f21470b;
    }

    @KeepForSdk
    public static s getListeningExecutorService() {
        return f21472d;
    }

    @KeepForSdk
    public static void initialize(EventListener eventListener) {
        synchronized (Notifee.class) {
            try {
                if (f21471c) {
                    return;
                }
                if (f21470b == null) {
                    f21470b = new Notifee();
                }
                if (eventListener != null) {
                    EventSubscriber.register(eventListener);
                }
                f21471c = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @KeepForSdk
    public void cancelAllNotifications(int i10, MethodCallResult<Void> methodCallResult) {
        com.google.common.util.concurrent.k.a(W.e(i10), new g(this, methodCallResult), getListeningExecutorService());
    }

    @KeepForSdk
    public void cancelAllNotificationsWithIds(int i10, List<String> list, String str, MethodCallResult<Void> methodCallResult) {
        com.google.common.util.concurrent.k.a(W.h(i10, list, str), new h(this, methodCallResult), getListeningExecutorService());
    }

    @KeepForSdk
    public void createChannel(Bundle bundle, MethodCallResult<Void> methodCallResult) {
        com.google.common.util.concurrent.k.a(C0984u.g(new je.d(bundle)), new i(this, methodCallResult), getListeningExecutorService());
    }

    @KeepForSdk
    public void createChannelGroup(Bundle bundle, MethodCallResult<Void> methodCallResult) {
        com.google.common.util.concurrent.k.a(C0984u.f(new je.c(bundle)), new k(this, methodCallResult), getListeningExecutorService());
    }

    @KeepForSdk
    public void createChannelGroups(List<Bundle> list, MethodCallResult<Void> methodCallResult) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<Bundle> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new je.c(it.next()));
        }
        com.google.common.util.concurrent.k.a(C0984u.e(arrayList), new l(this, methodCallResult), getListeningExecutorService());
    }

    @KeepForSdk
    public void createChannels(List<Bundle> list, MethodCallResult<Void> methodCallResult) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<Bundle> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new je.d(it.next()));
        }
        com.google.common.util.concurrent.k.a(C0984u.j(arrayList), new j(this, methodCallResult), getListeningExecutorService());
    }

    @KeepForSdk
    public void createTriggerNotification(Bundle bundle, Bundle bundle2, MethodCallResult<Void> methodCallResult) {
        com.google.common.util.concurrent.k.a(W.m(new NotificationModel(bundle), bundle2), new n(this, methodCallResult), getListeningExecutorService());
    }

    @KeepForSdk
    public void deleteChannel(String str, MethodCallResult<Void> methodCallResult) {
        q.i(je.f.f37745a).g(str);
        methodCallResult.onComplete(null, null);
    }

    @KeepForSdk
    public void deleteChannelGroup(String str, MethodCallResult<Void> methodCallResult) {
        q.i(je.f.f37745a).h(str);
        methodCallResult.onComplete(null, null);
    }

    @KeepForSdk
    public void displayNotification(Bundle bundle, MethodCallResult<Void> methodCallResult) {
        com.google.common.util.concurrent.k.a(W.y(new NotificationModel(bundle), null), new m(this, methodCallResult), getListeningExecutorService());
    }

    @KeepForSdk
    public void getChannel(String str, MethodCallResult<Bundle> methodCallResult) {
        com.google.common.util.concurrent.k.a(C0984u.d(str), new b(this, methodCallResult), getListeningExecutorService());
    }

    @KeepForSdk
    public void getChannelGroup(String str, MethodCallResult<Bundle> methodCallResult) {
        com.google.common.util.concurrent.k.a(C0984u.i(str), new d(this, methodCallResult), getListeningExecutorService());
    }

    @KeepForSdk
    public void getChannelGroups(MethodCallResult<List<Bundle>> methodCallResult) {
        com.google.common.util.concurrent.k.a(C0984u.c(), new c(this, methodCallResult), getListeningExecutorService());
    }

    @KeepForSdk
    public void getChannels(MethodCallResult<List<Bundle>> methodCallResult) {
        com.google.common.util.concurrent.k.a(C0984u.h(), new a(this, methodCallResult), getListeningExecutorService());
    }

    @KeepForSdk
    public void getDisplayedNotifications(MethodCallResult<List<Bundle>> methodCallResult) {
        com.google.common.util.concurrent.k.a(W.d(), new o(this, methodCallResult), getListeningExecutorService());
    }

    @KeepForSdk
    public void getInitialNotification(Activity activity, MethodCallResult<Bundle> methodCallResult) {
        je.i iVar = (je.i) je.g.f37746b.f37747a.q(je.i.class);
        Bundle bundle = new Bundle();
        if (iVar != null) {
            bundle.putAll(iVar.f37751b);
            bundle.putBundle("notification", iVar.f37750a.toBundle());
            methodCallResult.onComplete(null, bundle);
            return;
        }
        if (activity != null) {
            try {
                Intent intent = activity.getIntent();
                if (intent != null && intent.getExtras() != null && intent.hasExtra("notification")) {
                    bundle.putBundle("notification", intent.getBundleExtra("notification"));
                    methodCallResult.onComplete(null, bundle);
                    return;
                }
            } catch (Exception e10) {
                Logger.e("API", "getInitialNotification", e10);
            }
        }
        methodCallResult.onComplete(null, null);
    }

    @KeepForSdk
    public String getMainComponent(String str) {
        je.l lVar = (je.l) je.g.f37746b.f37747a.q(je.l.class);
        return lVar == null ? str : lVar.f37754a;
    }

    @KeepForSdk
    public void getNotificationSettings(MethodCallResult<Bundle> methodCallResult) {
        boolean zA = q.i(je.f.f37745a).a();
        Bundle bundle = new Bundle();
        if (zA) {
            bundle.putInt("authorizationStatus", 1);
        } else {
            bundle.putInt("authorizationStatus", 0);
        }
        boolean zCanScheduleExactAlarms = Build.VERSION.SDK_INT >= 31 ? je.a.a().canScheduleExactAlarms() : true;
        Bundle bundle2 = new Bundle();
        if (zCanScheduleExactAlarms) {
            bundle2.putInt("alarm", 1);
        } else {
            bundle2.putInt("alarm", 0);
        }
        bundle.putBundle("android", bundle2);
        methodCallResult.onComplete(null, bundle);
    }

    @KeepForSdk
    public void getPowerManagerInfo(MethodCallResult<Bundle> methodCallResult) {
        String strB = je.k.b(r.a(je.f.f37745a));
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        String str3 = Build.VERSION.RELEASE;
        Bundle bundle = new Bundle();
        bundle.putString("manufacturer", str);
        bundle.putString("model", str2);
        bundle.putString("version", str3);
        bundle.putString("activity", strB);
        methodCallResult.onComplete(null, bundle);
    }

    @KeepForSdk
    public void getTriggerNotificationIds(MethodCallResult<List<String>> methodCallResult) {
        ExecutorService executorService = W.f6949a;
        com.google.common.util.concurrent.k.a(new Q2.i(je.f.f37745a).o(), new je.n(methodCallResult), W.f6950b);
    }

    @KeepForSdk
    public void getTriggerNotifications(MethodCallResult<List<Bundle>> methodCallResult) {
        ExecutorService executorService = W.f6949a;
        com.google.common.util.concurrent.k.a(new Q2.i(je.f.f37745a).o(), new je.m(new ArrayList(), methodCallResult), W.f6950b);
    }

    @KeepForSdk
    public void isBatteryOptimizationEnabled(MethodCallResult<Boolean> methodCallResult) {
        Context context = je.f.f37745a;
        methodCallResult.onComplete(null, Boolean.valueOf(!((PowerManager) context.getSystemService("power")).isIgnoringBatteryOptimizations(context.getPackageName())));
    }

    @KeepForSdk
    public void isChannelBlocked(String str, MethodCallResult<Boolean> methodCallResult) {
        com.google.common.util.concurrent.k.a(C0984u.m(str), new f(this, methodCallResult), getListeningExecutorService());
    }

    @KeepForSdk
    public void isChannelCreated(String str, MethodCallResult<Boolean> methodCallResult) {
        com.google.common.util.concurrent.k.a(C0984u.p(str), new e(this, methodCallResult), getListeningExecutorService());
    }

    @KeepForSdk
    public boolean onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        MethodCallResult<Bundle> methodCallResult;
        if (i10 != 11111 || (methodCallResult = this.f21473a) == null) {
            return false;
        }
        getNotificationSettings(methodCallResult);
        return true;
    }

    @KeepForSdk
    public void openAlarmPermissionSettings(Activity activity, MethodCallResult<Void> methodCallResult) {
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                Intent intent = new Intent();
                intent.setFlags(268435456);
                intent.setAction("android.settings.REQUEST_SCHEDULE_EXACT_ALARM");
                intent.setData(Uri.parse("package:" + je.f.f37745a.getPackageName()));
                je.k.c(activity, intent);
            } catch (Exception e10) {
                Logger.e("AlarmUtils", "An error occurred whilst trying to open alarm permission settings", e10);
            }
        }
        methodCallResult.onComplete(null, null);
    }

    @KeepForSdk
    public void openBatteryOptimizationSettings(Activity activity, MethodCallResult<Void> methodCallResult) {
        try {
            Intent intent = new Intent();
            intent.setAction("android.settings.IGNORE_BATTERY_OPTIMIZATION_SETTINGS");
            intent.setFlags(268435456);
            if (activity != null) {
                if (je.k.d(je.f.f37745a, intent)) {
                    je.k.c(activity, intent);
                } else {
                    Logger.d("PowerManagerUtils", "battery optimization settings is not available on device");
                }
            }
        } catch (Exception e10) {
            Logger.e("PowerManagerUtils", "An error occurred whilst trying to open battery optimization settings", e10);
        }
        methodCallResult.onComplete(null, null);
    }

    @KeepForSdk
    public void openNotificationSettings(String str, Activity activity, MethodCallResult<Void> methodCallResult) {
        final Intent intent;
        if (getContext() == null || activity == null) {
            Logger.d("openNotificationSettings", "attempted to start activity but no current activity or context was available.");
            methodCallResult.onComplete(null, null);
            return;
        }
        if (str != null) {
            intent = new Intent("android.settings.CHANNEL_NOTIFICATION_SETTINGS");
            intent.putExtra("android.provider.extra.CHANNEL_ID", str);
        } else {
            intent = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
        }
        intent.putExtra("android.provider.extra.APP_PACKAGE", getContext().getPackageName());
        intent.setFlags(268435456);
        activity.runOnUiThread(new Runnable() { // from class: P2.f
            @Override // java.lang.Runnable
            public final void run() {
                Notifee.getContext().startActivity(intent);
            }
        });
        methodCallResult.onComplete(null, null);
    }

    @KeepForSdk
    public void openPowerManagerSettings(Activity activity, MethodCallResult<Void> methodCallResult) {
        Intent intentA;
        synchronized (r.class) {
            intentA = r.f37758a;
        }
        if (intentA == null) {
            intentA = r.a(je.f.f37745a);
        }
        if (intentA != null) {
            try {
                intentA.setFlags(268435456);
                je.k.c(activity, intentA);
            } catch (Exception e10) {
                Logger.e("PowerManagerUtils", "Unable to start activity: " + je.k.b(intentA), e10);
            }
        } else {
            Logger.w("PowerManagerUtils", "Unable to find an activity to open the device's power manager");
        }
        methodCallResult.onComplete(null, null);
    }

    @KeepForSdk
    public void setRequestPermissionCallback(MethodCallResult<Bundle> methodCallResult) {
        this.f21473a = methodCallResult;
    }

    @KeepForSdk
    public void stopForegroundService(MethodCallResult<Void> methodCallResult) {
        String str = ForegroundService.f21468q;
        Intent intent = new Intent(je.f.f37745a, (Class<?>) ForegroundService.class);
        intent.setAction("app.notifee.core.ForegroundService.STOP");
        try {
            je.f.f37745a.startService(intent);
        } catch (IllegalStateException unused) {
            je.f.f37745a.stopService(intent);
        } catch (Exception e10) {
            Logger.e("ForegroundService", "Unable to stop foreground service", e10);
        }
        methodCallResult.onComplete(null, null);
    }
}
