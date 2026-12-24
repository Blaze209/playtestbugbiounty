package P2;

import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.service.notification.StatusBarNotification;
import androidx.core.graphics.drawable.IconCompat;
import app.notifee.core.ForegroundService;
import app.notifee.core.Logger;
import app.notifee.core.ReceiverService;
import app.notifee.core.Worker;
import app.notifee.core.event.NotificationEvent;
import app.notifee.core.model.NotificationAndroidActionModel;
import app.notifee.core.model.NotificationAndroidModel;
import app.notifee.core.model.NotificationAndroidPressActionModel;
import app.notifee.core.model.NotificationAndroidStyleModel;
import app.notifee.core.model.NotificationModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public class W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ExecutorService f6949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.common.util.concurrent.s f6950b;

    static {
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
        f6949a = executorServiceNewCachedThreadPool;
        f6950b = com.google.common.util.concurrent.t.b(executorServiceNewCachedThreadPool);
    }

    public static List A() {
        ArrayList arrayList = new ArrayList();
        for (StatusBarNotification statusBarNotification : ((NotificationManager) je.f.f37745a.getSystemService("notification")).getActiveNotifications()) {
            Notification notification = statusBarNotification.getNotification();
            Bundle bundle = notification.extras;
            Bundle bundle2 = new Bundle();
            Bundle bundle3 = bundle.getBundle("notifee.notification");
            Bundle bundle4 = bundle.getBundle("notifee.trigger");
            if (bundle3 == null) {
                bundle3 = new Bundle();
                bundle3.putString("id", "" + statusBarNotification.getId());
                Object obj = bundle.get("android.title");
                if (obj != null) {
                    bundle3.putString("title", obj.toString());
                }
                Object obj2 = bundle.get("android.text");
                if (obj2 != null) {
                    bundle3.putString("body", obj2.toString());
                }
                Object obj3 = bundle.get("android.subText");
                if (obj3 != null) {
                    bundle3.putString("subtitle", obj3.toString());
                }
                Bundle bundle5 = new Bundle();
                bundle5.putString("channelId", notification.getChannelId());
                bundle5.putString("tag", statusBarNotification.getTag());
                bundle5.putString("group", notification.getGroup());
                bundle3.putBundle("android", bundle5);
                bundle2.putString("id", "" + statusBarNotification.getId());
            } else {
                bundle2.putString("id", "" + bundle3.get("id"));
            }
            if (bundle4 != null) {
                bundle2.putBundle("trigger", bundle4);
            }
            bundle2.putBundle("notification", bundle3);
            bundle2.putString("date", "" + statusBarNotification.getPostTime());
            arrayList.add(bundle2);
        }
        return arrayList;
    }

    public static androidx.core.app.m.e a(androidx.core.app.m.e eVar, NotificationAndroidModel notificationAndroidModel) {
        Bitmap bitmap;
        Bitmap bitmapCreateBitmap;
        Rect rect;
        float f10;
        Rect rect2;
        if (notificationAndroidModel.hasLargeIcon().booleanValue()) {
            String largeIcon = notificationAndroidModel.getLargeIcon();
            try {
                bitmap = je.s.b(largeIcon).get(10L, TimeUnit.SECONDS);
            } catch (TimeoutException e10) {
                Logger.e("NotificationManager", "Timeout occurred whilst trying to retrieve a largeIcon image: " + largeIcon, (Exception) e10);
                bitmap = null;
            } catch (Exception e11) {
                Logger.e("NotificationManager", "An error occurred whilst trying to retrieve a largeIcon image: " + largeIcon, e11);
                bitmap = null;
            }
            if (bitmap != null) {
                if (notificationAndroidModel.getCircularLargeIcon().booleanValue()) {
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    if (width > height) {
                        bitmapCreateBitmap = Bitmap.createBitmap(height, height, Bitmap.Config.ARGB_8888);
                        int i10 = (width - height) / 2;
                        rect = new Rect(i10, 0, i10 + height, height);
                        rect2 = new Rect(0, 0, height, height);
                        f10 = height / 2;
                    } else {
                        bitmapCreateBitmap = Bitmap.createBitmap(width, width, Bitmap.Config.ARGB_8888);
                        int i11 = (height - width) / 2;
                        rect = new Rect(0, i11, width, i11 + width);
                        f10 = width / 2;
                        rect2 = new Rect(0, 0, width, width);
                    }
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    Paint paint = new Paint();
                    paint.setAntiAlias(true);
                    canvas.drawARGB(0, 0, 0, 0);
                    paint.setColor(-65536);
                    canvas.drawCircle(f10, f10, f10, paint);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                    canvas.drawBitmap(bitmap, rect, rect2, paint);
                    bitmap = bitmapCreateBitmap;
                }
                eVar.C(bitmap);
            }
        }
        return eVar;
    }

    public static androidx.core.app.m.e b(androidx.core.app.m.e eVar, NotificationAndroidModel notificationAndroidModel, NotificationModel notificationModel) {
        if (notificationAndroidModel.hasFullScreenAction().booleanValue()) {
            NotificationAndroidPressActionModel fullScreenAction = notificationAndroidModel.getFullScreenAction();
            String launchActivity = fullScreenAction.getLaunchActivity();
            Class<?> clsA = je.k.a(launchActivity);
            if (clsA == null) {
                Logger.e("NotificationManager", String.format("Launch Activity for full-screen action does not exist ('%s').", launchActivity));
                return eVar;
            }
            Intent intent = new Intent(je.f.f37745a, clsA);
            if (fullScreenAction.getLaunchActivityFlags() != -1) {
                intent.addFlags(fullScreenAction.getLaunchActivityFlags());
            }
            if (fullScreenAction.getMainComponent() != null) {
                intent.putExtra("mainComponent", fullScreenAction.getMainComponent());
                intent.putExtra("notification", notificationModel.toBundle());
                je.g.b(new je.l(fullScreenAction.getMainComponent()));
            }
            eVar.y(PendingIntent.getActivity(je.f.f37745a, notificationModel.b().intValue(), intent, 167772160), true);
        }
        return eVar;
    }

    public static androidx.core.app.m.e c(NotificationAndroidModel notificationAndroidModel, NotificationModel notificationModel) {
        Boolean bool = Boolean.FALSE;
        androidx.core.app.m.e eVar = new androidx.core.app.m.e(je.f.f37745a, notificationAndroidModel.getChannelId());
        Bundle bundle = notificationModel.f21514a.getBundle("data");
        eVar.v(bundle != null ? (Bundle) bundle.clone() : new Bundle());
        eVar.u(ReceiverService.a("app.notifee.core.ReceiverService.DELETE_INTENT", new String[]{"notification"}, notificationModel.toBundle()));
        if (je.f.f37745a.getApplicationInfo().targetSdkVersion < 31 || Build.VERSION.SDK_INT < 31) {
            eVar.q(ReceiverService.a("app.notifee.core.ReceiverService.PRESS_INTENT", new String[]{"notification", "pressAction"}, notificationModel.toBundle(), notificationAndroidModel.getPressAction()));
        } else {
            eVar.q(je.o.a(notificationModel.b().intValue(), notificationAndroidModel.getPressAction(), 1, new String[]{"notification", "pressAction"}, notificationModel.toBundle(), notificationAndroidModel.getPressAction()));
        }
        if (notificationModel.f21514a.getString("title") != null) {
            eVar.s(androidx.core.text.b.a(notificationModel.f21514a.getString("title"), 0));
        }
        if (notificationModel.f21514a.getString("subtitle") != null) {
            eVar.S(androidx.core.text.b.a(notificationModel.f21514a.getString("subtitle"), 0));
        }
        if (notificationModel.f21514a.getString("body") != null) {
            eVar.r(androidx.core.text.b.a(notificationModel.f21514a.getString("body"), 0));
        }
        if (notificationAndroidModel.getBadgeIconType() != null) {
            eVar.k(notificationAndroidModel.getBadgeIconType().intValue());
        }
        if (notificationAndroidModel.getCategory() != null) {
            eVar.l(notificationAndroidModel.getCategory());
        }
        if (notificationAndroidModel.getColor() != null) {
            eVar.o(notificationAndroidModel.getColor().intValue());
        }
        eVar.p(notificationAndroidModel.getColorized().booleanValue());
        eVar.n(notificationAndroidModel.getChronometerCountDown().booleanValue());
        if (notificationAndroidModel.getGroup() != null) {
            eVar.z(notificationAndroidModel.getGroup());
        }
        eVar.A(notificationAndroidModel.getGroupAlertBehaviour());
        eVar.B(notificationAndroidModel.getGroupSummary().booleanValue());
        if (notificationAndroidModel.getInputHistory() != null) {
            eVar.K(notificationAndroidModel.getInputHistory());
        }
        if (notificationAndroidModel.getLights() != null) {
            ArrayList<Integer> lights = notificationAndroidModel.getLights();
            eVar.D(lights.get(0).intValue(), lights.get(1).intValue(), lights.get(2).intValue());
        }
        eVar.E(notificationAndroidModel.getLocalOnly().booleanValue());
        if (notificationAndroidModel.getNumber() != null) {
            eVar.F(notificationAndroidModel.getNumber().intValue());
        }
        if (notificationAndroidModel.getSound() != null) {
            Uri uriE = je.s.e(notificationAndroidModel.getSound());
            if (uriE != null) {
                bool = Boolean.TRUE;
                eVar.Q(uriE);
            } else {
                Logger.w("NotificationManager", "Unable to retrieve sound for notification, sound was specified as: " + notificationAndroidModel.getSound());
            }
        }
        eVar.t(notificationAndroidModel.getDefaults(bool).intValue());
        eVar.G(notificationAndroidModel.getOngoing().booleanValue());
        eVar.H(notificationAndroidModel.getOnlyAlertOnce().booleanValue());
        eVar.I(notificationAndroidModel.getPriority());
        NotificationAndroidModel.a progress = notificationAndroidModel.getProgress();
        if (progress != null) {
            eVar.J(progress.f21511a, progress.f21512b, progress.f21513c);
        }
        if (notificationAndroidModel.getShortcutId() != null) {
            eVar.L(notificationAndroidModel.getShortcutId());
        }
        eVar.M(notificationAndroidModel.getShowTimestamp().booleanValue());
        Integer smallIcon = notificationAndroidModel.getSmallIcon();
        if (smallIcon != null) {
            Integer smallIconLevel = notificationAndroidModel.getSmallIconLevel();
            if (smallIconLevel != null) {
                eVar.O(smallIcon.intValue(), smallIconLevel.intValue());
            } else {
                eVar.N(smallIcon.intValue());
            }
        }
        if (notificationAndroidModel.getSortKey() != null) {
            eVar.P(notificationAndroidModel.getSortKey());
        }
        if (notificationAndroidModel.getTicker() != null) {
            eVar.T(notificationAndroidModel.getTicker());
        }
        if (notificationAndroidModel.getTimeoutAfter() != null) {
            eVar.U(notificationAndroidModel.getTimeoutAfter().longValue());
        }
        eVar.V(notificationAndroidModel.getShowChronometer().booleanValue());
        long[] vibrationPattern = notificationAndroidModel.getVibrationPattern();
        if (vibrationPattern.length > 0) {
            eVar.W(vibrationPattern);
        }
        eVar.X(notificationAndroidModel.getVisibility());
        long timestamp = notificationAndroidModel.getTimestamp();
        if (timestamp > -1) {
            eVar.Y(timestamp);
        }
        eVar.j(notificationAndroidModel.getAutoCancel().booleanValue());
        return eVar;
    }

    public static com.google.common.util.concurrent.q<List<Bundle>> d() {
        return f6950b.submit(new Callable() { // from class: P2.O
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return W.A();
            }
        });
    }

    public static com.google.common.util.concurrent.q<Void> e(final int i10) {
        com.google.common.util.concurrent.s sVar = f6950b;
        return new je.h(sVar.submit(new Callable() { // from class: P2.L
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return W.z(i10);
            }
        })).a(new com.google.common.util.concurrent.e() { // from class: P2.N
            @Override // com.google.common.util.concurrent.e
            public final com.google.common.util.concurrent.q apply(Object obj) {
                return W.f(i10, obj);
            }
        }, sVar);
    }

    public static /* synthetic */ com.google.common.util.concurrent.q f(int i10, Object obj) {
        return (i10 == 2 || i10 == 0) ? new je.h(z.b()).b(new je.b() { // from class: P2.D
            @Override // je.b
            public final void a(Exception exc, Object obj2) {
                W.u(exc, (Void) obj2);
            }
        }, f6950b) : com.google.common.util.concurrent.k.d(null);
    }

    public static com.google.common.util.concurrent.q g(int i10, List list, Object obj) {
        if (i10 != 1) {
            Q2.i.i(je.f.f37745a).m(list);
        }
        return com.google.common.util.concurrent.k.d(null);
    }

    public static com.google.common.util.concurrent.q<Void> h(final int i10, final List<String> list, final String str) {
        com.google.common.util.concurrent.s sVar = f6950b;
        return new je.h(sVar.submit(new Callable() { // from class: P2.P
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return W.p(list, i10, str);
            }
        })).a(new com.google.common.util.concurrent.e() { // from class: P2.Q
            @Override // com.google.common.util.concurrent.e
            public final com.google.common.util.concurrent.q apply(Object obj) {
                return W.g(i10, list, obj);
            }
        }, sVar);
    }

    public static com.google.common.util.concurrent.q<androidx.core.app.m.e> l(final NotificationModel notificationModel) {
        final NotificationAndroidModel notificationAndroidModelA = notificationModel.a();
        Callable callable = new Callable() { // from class: P2.T
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return W.c(notificationAndroidModelA, notificationModel);
            }
        };
        com.google.common.util.concurrent.e eVar = new com.google.common.util.concurrent.e() { // from class: P2.U
            @Override // com.google.common.util.concurrent.e
            public final com.google.common.util.concurrent.q apply(Object obj) {
                return W.f6950b.submit(new Callable() { // from class: P2.F
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return W.a(eVar, notificationAndroidModel);
                    }
                });
            }
        };
        com.google.common.util.concurrent.e eVar2 = new com.google.common.util.concurrent.e() { // from class: P2.V
            @Override // com.google.common.util.concurrent.e
            public final com.google.common.util.concurrent.q apply(Object obj) {
                return W.f6950b.submit(new Callable() { // from class: P2.G
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return W.b(eVar, notificationAndroidModel, notificationModel);
                    }
                });
            }
        };
        com.google.common.util.concurrent.e eVar3 = new com.google.common.util.concurrent.e() { // from class: P2.B
            @Override // com.google.common.util.concurrent.e
            public final com.google.common.util.concurrent.q apply(Object obj) {
                return W.f6950b.submit(new Callable() { // from class: P2.E
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return W.v(eVar, notificationAndroidModel, notificationModel);
                    }
                });
            }
        };
        com.google.common.util.concurrent.e eVar4 = new com.google.common.util.concurrent.e() { // from class: P2.C
            @Override // com.google.common.util.concurrent.e
            public final com.google.common.util.concurrent.q apply(Object obj) {
                return W.f6950b.submit(new Callable() { // from class: P2.J
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return W.w(notificationAndroidModel, eVar);
                    }
                });
            }
        };
        com.google.common.util.concurrent.s sVar = f6950b;
        return new je.h(sVar.submit(callable)).a(eVar, sVar).a(eVar3, sVar).a(eVar4, sVar).a(eVar2, sVar);
    }

    public static com.google.common.util.concurrent.q<Void> m(final NotificationModel notificationModel, final Bundle bundle) {
        return f6950b.submit(new Callable() { // from class: P2.A
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return W.q(bundle, notificationModel);
            }
        });
    }

    public static com.google.common.util.concurrent.q n(NotificationModel notificationModel, Bundle bundle, androidx.core.app.m.e eVar) {
        Bundle bundle2 = new Bundle();
        bundle2.putBundle("notifee.notification", notificationModel.toBundle());
        if (bundle != null) {
            bundle2.putBundle("notifee.trigger", bundle);
        }
        eVar.c(bundle2);
        Notification notificationD = eVar.d();
        int iIntValue = notificationModel.b().intValue();
        NotificationAndroidModel notificationAndroidModelA = notificationModel.a();
        if (notificationAndroidModelA.getLoopSound().booleanValue()) {
            notificationD.flags |= 4;
        }
        if (notificationAndroidModelA.getFlags() != null && notificationAndroidModelA.getFlags().length > 0) {
            for (int i10 : notificationAndroidModelA.getFlags()) {
                notificationD.flags = i10 | notificationD.flags;
            }
        }
        if (notificationAndroidModelA.getLightUpScreen().booleanValue()) {
            PowerManager powerManager = (PowerManager) je.f.f37745a.getSystemService("power");
            if (!powerManager.isInteractive()) {
                powerManager.newWakeLock(805306394, "Notifee:lock").acquire();
                powerManager.newWakeLock(1, "Notifee:cpuLock").acquire();
            }
        }
        if (notificationAndroidModelA.getAsForegroundService().booleanValue()) {
            Bundle bundle3 = notificationModel.toBundle();
            String str = ForegroundService.f21468q;
            Intent intent = new Intent(je.f.f37745a, (Class<?>) ForegroundService.class);
            intent.setAction("app.notifee.core.ForegroundService.START");
            intent.putExtra("hashCode", iIntValue);
            intent.putExtra("notification", notificationD);
            intent.putExtra("notificationBundle", bundle3);
            je.f.f37745a.startForegroundService(intent);
        } else {
            androidx.core.app.q.i(je.f.f37745a).p(notificationAndroidModelA.getTag(), iIntValue, notificationD);
        }
        je.g.a(new NotificationEvent(3, notificationModel));
        return com.google.common.util.concurrent.k.d(null);
    }

    public static com.google.common.util.concurrent.q o(je.v vVar, androidx.work.b bVar, androidx.concurrent.futures.c.a aVar) {
        byte[] bArrJ;
        if (vVar == null || (bArrJ = vVar.f37768b) == null) {
            bArrJ = bVar.j("notification");
            if (bArrJ == null) {
                Logger.w("NotificationManager", "Attempted to handle doScheduledWork but no notification data was found.");
                aVar.c(androidx.work.c.a.c());
                return com.google.common.util.concurrent.k.d(null);
            }
            Logger.w("NotificationManager", "The trigger notification was created using an older version, please consider recreating the notification.");
        }
        NotificationModel notificationModel = new NotificationModel(je.q.b(bArrJ));
        byte[] bArr = vVar.f37769c;
        return y(notificationModel, bArr != null ? je.q.b(bArr) : null);
    }

    public static Object p(List list, int i10, String str) {
        G2.t tVarH = G2.t.h(je.f.f37745a);
        androidx.core.app.q qVarI = androidx.core.app.q.i(je.f.f37745a);
        Iterator it = list.iterator();
        while (true) {
            Integer numValueOf = null;
            if (!it.hasNext()) {
                return null;
            }
            String str2 = (String) it.next();
            Logger.i("NotificationManager", "Removing notification with id " + str2);
            if (i10 != 2) {
                if (str != null && str2.equals("0")) {
                    try {
                        numValueOf = Integer.valueOf(Integer.parseInt(str2));
                    } catch (Exception unused) {
                        Logger.e("NotificationManager", "cancelAllNotificationsWithIds -> Failed to parse id as integer  " + str2);
                    }
                    if (numValueOf != null) {
                        qVarI.c(str, numValueOf.intValue());
                    }
                }
                qVarI.c(str, str2.hashCode());
            }
            if (i10 != 1) {
                Logger.i("NotificationManager", "Removing notification with id " + str2);
                tVarH.b("trigger:" + str2);
                tVarH.j();
                PendingIntent pendingIntentA = z.a(str2);
                AlarmManager alarmManagerA = je.a.a();
                if (pendingIntentA != null) {
                    alarmManagerA.cancel(pendingIntentA);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00c4  */
    public static Void q(Bundle bundle, NotificationModel notificationModel) {
        TimeUnit timeUnitValueOf;
        TimeUnit timeUnitValueOf2;
        String string;
        int iA = je.q.a(bundle.get("type"));
        if (iA == 0) {
            R2.d dVar = new R2.d(bundle);
            String str = "trigger:" + notificationModel.c();
            long jRound = 0;
            if (dVar.f7666a.containsKey("timestamp")) {
                long jD = je.q.d(dVar.f7666a.get("timestamp"));
                if (jD > 0) {
                    jRound = Math.round((jD - System.currentTimeMillis()) / 1000);
                }
            }
            int i10 = dVar.f7667b;
            androidx.work.b.a aVarF = new androidx.work.b.a().f("workType", "app.notifee.core.NotificationManager.TRIGGER").f("id", notificationModel.c());
            Boolean bool = dVar.f7669d;
            Q2.i.i(je.f.f37745a);
            Q2.i.f7503b.n(new je.v(notificationModel.c(), je.q.c(notificationModel.toBundle()), je.q.c(bundle), bool));
            if (bool.booleanValue()) {
                z.g(notificationModel, dVar);
            } else {
                G2.t tVarH = G2.t.h(je.f.f37745a);
                if (i10 == -1) {
                    G2.k.a aVar = new G2.k.a(Worker.class);
                    aVar.a("app.notifee.core.NotificationManager.TRIGGER");
                    aVar.a(str);
                    aVarF.f("workRequestType", "OneTime");
                    aVar.k(aVarF.a());
                    aVar.j(jRound, TimeUnit.SECONDS);
                    tVarH.f(str, G2.d.REPLACE, aVar.b());
                } else {
                    G2.n.a aVar2 = new G2.n.a(Worker.class, dVar.f7667b, dVar.f7668c);
                    aVar2.a("app.notifee.core.NotificationManager.TRIGGER");
                    aVar2.a(str);
                    aVar2.j(jRound, TimeUnit.SECONDS);
                    aVarF.f("workRequestType", "Periodic");
                    aVar2.k(aVarF.a());
                    tVarH.e(str, G2.c.UPDATE, aVar2.b());
                }
            }
        } else if (iA == 1) {
            String str2 = "trigger:" + notificationModel.c();
            G2.t tVarH2 = G2.t.h(je.f.f37745a);
            androidx.work.b.a aVarF2 = new androidx.work.b.a().f("workType", "app.notifee.core.NotificationManager.TRIGGER").f("workRequestType", "Periodic").f("id", notificationModel.c());
            Q2.i.i(je.f.f37745a);
            Q2.i.f7503b.n(new je.v(notificationModel.c(), je.q.c(notificationModel.toBundle()), je.q.c(bundle), Boolean.FALSE));
            long jA = bundle.containsKey("interval") ? je.q.a(bundle.get("interval")) : -1;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            if (bundle.containsKey("timeUnit")) {
                String string2 = bundle.getString("timeUnit");
                try {
                    timeUnitValueOf = TimeUnit.valueOf(string2);
                } catch (IllegalArgumentException e10) {
                    Logger.e("IntervalTriggerModel", "An error occurred whilst trying to convert interval time unit: " + string2, (Exception) e10);
                    timeUnitValueOf = timeUnit;
                }
                G2.n.a aVar3 = new G2.n.a(Worker.class, jA, timeUnitValueOf);
                timeUnitValueOf2 = TimeUnit.SECONDS;
                if (bundle.containsKey("timeUnit")) {
                    string = bundle.getString("timeUnit");
                    try {
                        timeUnitValueOf2 = TimeUnit.valueOf(string);
                    } catch (IllegalArgumentException e11) {
                        Logger.e("IntervalTriggerModel", "An error occurred whilst trying to convert interval time unit: " + string, (Exception) e11);
                    }
                }
                G2.n.a aVarJ = aVar3.j(jA, timeUnitValueOf2);
                aVarJ.a("app.notifee.core.NotificationManager.TRIGGER");
                aVarJ.a(str2);
                aVarJ.k(aVarF2.a());
                tVarH2.e(str2, G2.c.UPDATE, aVarJ.b());
            }
            timeUnitValueOf = timeUnit;
            G2.n.a aVar4 = new G2.n.a(Worker.class, jA, timeUnitValueOf);
            timeUnitValueOf2 = TimeUnit.SECONDS;
            if (bundle.containsKey("timeUnit")) {
                string = bundle.getString("timeUnit");
                timeUnitValueOf2 = TimeUnit.valueOf(string);
            }
            G2.n.a aVarJ2 = aVar4.j(jA, timeUnitValueOf2);
            aVarJ2.a("app.notifee.core.NotificationManager.TRIGGER");
            aVarJ2.a(str2);
            aVarJ2.k(aVarF2.a());
            tVarH2.e(str2, G2.c.UPDATE, aVarJ2.b());
        }
        je.g.a(new NotificationEvent(7, notificationModel));
        return null;
    }

    public static /* synthetic */ void r(final androidx.concurrent.futures.c.a aVar, final androidx.work.b bVar, final String str, Exception exc, com.google.common.util.concurrent.q qVar) {
        if (exc == null) {
            new je.h(qVar).b(new je.b() { // from class: P2.K
                @Override // je.b
                public final void a(Exception exc2, Object obj) {
                    W.s(aVar, bVar, str, exc2, (Void) obj);
                }
            }, f6950b);
        } else {
            aVar.c(androidx.work.c.a.c());
            Logger.e("NotificationManager", "Failed to display notification", exc);
        }
    }

    public static void s(androidx.concurrent.futures.c.a aVar, androidx.work.b bVar, String str, Exception exc, Void r10) {
        aVar.c(androidx.work.c.a.c());
        if (exc != null) {
            Logger.e("NotificationManager", "Failed to display notification", exc);
            return;
        }
        String strM = bVar.m("workRequestType");
        if (strM == null || !strM.equals("OneTime")) {
            return;
        }
        Q2.i.i(je.f.f37745a).l(str);
    }

    public static void t(final androidx.work.b bVar, final androidx.concurrent.futures.c.a<androidx.work.c.a> aVar) {
        final String strM = bVar.m("id");
        Q2.i iVar = new Q2.i(je.f.f37745a);
        com.google.common.util.concurrent.e eVar = new com.google.common.util.concurrent.e() { // from class: P2.H
            @Override // com.google.common.util.concurrent.e
            public final com.google.common.util.concurrent.q apply(Object obj) {
                return W.f6950b.submit(new Callable() { // from class: P2.M
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return W.o(vVar, bVar, aVar);
                    }
                });
            }
        };
        je.h hVar = new je.h(iVar.p(strM));
        com.google.common.util.concurrent.s sVar = f6950b;
        hVar.a(eVar, sVar).b(new je.b() { // from class: P2.I
            @Override // je.b
            public final void a(Exception exc, Object obj) {
                W.r(aVar, bVar, strM, exc, (com.google.common.util.concurrent.q) obj);
            }
        }, sVar);
    }

    public static void u(Exception exc, Void r10) {
        if (exc == null) {
            Q2.i.i(je.f.f37745a).k();
        }
    }

    public static androidx.core.app.m.e v(androidx.core.app.m.e eVar, NotificationAndroidModel notificationAndroidModel, NotificationModel notificationModel) {
        Bitmap bitmap;
        ArrayList<NotificationAndroidActionModel> actions = notificationAndroidModel.getActions();
        if (actions == null) {
            return eVar;
        }
        for (NotificationAndroidActionModel notificationAndroidActionModel : actions) {
            PendingIntent pendingIntentA = (je.f.f37745a.getApplicationInfo().targetSdkVersion < 31 || Build.VERSION.SDK_INT < 31) ? ReceiverService.a("app.notifee.core.ReceiverService.ACTION_PRESS_INTENT", new String[]{"notification", "pressAction"}, notificationModel.toBundle(), notificationAndroidActionModel.getPressAction().toBundle()) : je.o.a(notificationModel.b().intValue(), notificationAndroidActionModel.getPressAction().toBundle(), 2, new String[]{"notification", "pressAction"}, notificationModel.toBundle(), notificationAndroidActionModel.getPressAction().toBundle());
            String icon = notificationAndroidActionModel.getIcon();
            if (icon != null) {
                try {
                    bitmap = je.s.b(notificationAndroidActionModel.getIcon()).get(10L, TimeUnit.SECONDS);
                } catch (TimeoutException e10) {
                    Logger.e("NotificationManager", "Timeout occurred whilst trying to retrieve an action icon: " + icon, (Exception) e10);
                    bitmap = null;
                } catch (Exception e11) {
                    Logger.e("NotificationManager", "An error occurred whilst trying to retrieve an action icon: " + icon, e11);
                    bitmap = null;
                }
            } else {
                bitmap = null;
            }
            androidx.core.app.m.a.C0199a c0199a = new androidx.core.app.m.a.C0199a(bitmap != null ? IconCompat.d(bitmap) : null, androidx.core.text.b.a(notificationAndroidActionModel.getTitle(), 0), pendingIntentA);
            androidx.core.app.v remoteInput = notificationAndroidActionModel.getRemoteInput(c0199a);
            if (remoteInput != null) {
                c0199a.a(remoteInput);
            }
            eVar.b(c0199a.b());
        }
        return eVar;
    }

    public static /* synthetic */ androidx.core.app.m.e w(NotificationAndroidModel notificationAndroidModel, androidx.core.app.m.e eVar) {
        com.google.common.util.concurrent.q<androidx.core.app.m.i> styleTask;
        androidx.core.app.m.i iVar;
        NotificationAndroidStyleModel style = notificationAndroidModel.getStyle();
        if (style != null && (styleTask = style.getStyleTask(f6950b)) != null && (iVar = styleTask.get()) != null) {
            eVar.R(iVar);
        }
        return eVar;
    }

    public static com.google.common.util.concurrent.q<Void> y(final NotificationModel notificationModel, final Bundle bundle) {
        return new je.h(l(notificationModel)).a(new com.google.common.util.concurrent.e() { // from class: P2.S
            @Override // com.google.common.util.concurrent.e
            public final com.google.common.util.concurrent.q apply(Object obj) {
                return W.n(notificationModel, bundle, (androidx.core.app.m.e) obj);
            }
        }, f6949a);
    }

    public static Object z(int i10) {
        androidx.core.app.q qVarI = androidx.core.app.q.i(je.f.f37745a);
        if (i10 == 1 || i10 == 0) {
            qVarI.d();
        }
        if (i10 != 2 && i10 != 0) {
            return null;
        }
        G2.t tVarH = G2.t.h(je.f.f37745a);
        tVarH.a("app.notifee.core.NotificationManager.TRIGGER");
        tVarH.j();
        return null;
    }
}
