package P2;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import app.notifee.core.Logger;
import app.notifee.core.NotificationAlarmReceiver;
import app.notifee.core.model.NotificationModel;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ExecutorService f6973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.common.util.concurrent.s f6974b;

    static {
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
        f6973a = executorServiceNewCachedThreadPool;
        f6974b = com.google.common.util.concurrent.t.b(executorServiceNewCachedThreadPool);
    }

    public static PendingIntent a(String str) {
        try {
            Context context = je.f.f37745a;
            Intent intent = new Intent(context, (Class<?>) NotificationAlarmReceiver.class);
            intent.putExtra("notificationId", str);
            return PendingIntent.getBroadcast(context, str.hashCode(), intent, 167772160);
        } catch (Exception e10) {
            Logger.e("NotifeeAlarmManager", "Unable to create AlarmManager intent", e10);
            return null;
        }
    }

    public static com.google.common.util.concurrent.q<Void> b() {
        return new je.h(Q2.i.i(je.f.f37745a).j(Boolean.TRUE)).a(new com.google.common.util.concurrent.e() { // from class: P2.y
            @Override // com.google.common.util.concurrent.e
            public final com.google.common.util.concurrent.q apply(Object obj) {
                return z.e((List) obj);
            }
        }, f6974b);
    }

    public static com.google.common.util.concurrent.q c(Bundle bundle, NotificationModel notificationModel, String str, je.v vVar, Void r10) {
        if (!bundle.containsKey("repeatFrequency") || je.q.a(bundle.get("repeatFrequency")) == -1) {
            Q2.i.i(je.f.f37745a).l(str);
        } else {
            R2.d dVar = new R2.d(bundle);
            dVar.a();
            g(notificationModel, dVar);
            Q2.i.i(je.f.f37745a).y(new je.v(str, vVar.f37768b, je.q.c(bundle), Boolean.TRUE));
        }
        return com.google.common.util.concurrent.k.d(null);
    }

    public static com.google.common.util.concurrent.q d(final String str, final je.v vVar) {
        byte[] bArr;
        if (vVar == null || vVar.f37768b == null || (bArr = vVar.f37769c) == null) {
            Logger.w("NotifeeAlarmManager", "Attempted to handle doScheduledWork but no notification data was found.");
            return com.google.common.util.concurrent.k.d(null);
        }
        final Bundle bundleB = je.q.b(bArr);
        final NotificationModel notificationModel = new NotificationModel(je.q.b(vVar.f37768b));
        return new je.h(W.y(notificationModel, bundleB)).a(new com.google.common.util.concurrent.e() { // from class: P2.x
            @Override // com.google.common.util.concurrent.e
            public final com.google.common.util.concurrent.q apply(Object obj) {
                return z.c(bundleB, notificationModel, str, vVar, (Void) obj);
            }
        }, f6973a);
    }

    public static com.google.common.util.concurrent.q e(List list) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                PendingIntent pendingIntentA = a(((je.v) it.next()).f37767a);
                AlarmManager alarmManagerA = je.a.a();
                if (pendingIntentA != null) {
                    alarmManagerA.cancel(pendingIntentA);
                }
            }
        }
        return com.google.common.util.concurrent.k.d(null);
    }

    public static void f(Bundle bundle) {
        final String string;
        if (bundle == null || (string = bundle.getString("notificationId")) == null) {
            return;
        }
        je.h hVar = new je.h(new Q2.i(je.f.f37745a).p(string));
        com.google.common.util.concurrent.e eVar = new com.google.common.util.concurrent.e() { // from class: P2.v
            @Override // com.google.common.util.concurrent.e
            public final com.google.common.util.concurrent.q apply(Object obj) {
                return z.d(string, (je.v) obj);
            }
        };
        ExecutorService executorService = f6973a;
        hVar.a(eVar, executorService).b(new je.b() { // from class: P2.w
            @Override // je.b
            public final void a(Exception exc, Object obj) {
                z.h(exc, obj);
            }
        }, executorService);
    }

    public static void g(NotificationModel notificationModel, R2.d dVar) {
        PendingIntent pendingIntentA = a(notificationModel.c());
        AlarmManager alarmManagerA = je.a.a();
        R2.d.a aVar = dVar.f7670e;
        if (Build.VERSION.SDK_INT >= 31 && Arrays.asList(R2.d.a.SET_EXACT, R2.d.a.SET_EXACT_AND_ALLOW_WHILE_IDLE, R2.d.a.SET_ALARM_CLOCK).contains(aVar) && !alarmManagerA.canScheduleExactAlarms()) {
            System.err.println("Missing SCHEDULE_EXACT_ALARM permission. Trigger not scheduled. See: https://notifee.app/react-native/docs/triggers#android-12-limitations");
            return;
        }
        dVar.a();
        int iOrdinal = aVar.ordinal();
        if (iOrdinal == 0) {
            alarmManagerA.set(1, dVar.f7672g.longValue(), pendingIntentA);
            return;
        }
        if (iOrdinal == 1) {
            androidx.core.app.e.b(alarmManagerA, 0, dVar.f7672g.longValue(), pendingIntentA);
            return;
        }
        if (iOrdinal == 2) {
            androidx.core.app.e.c(alarmManagerA, 0, dVar.f7672g.longValue(), pendingIntentA);
            return;
        }
        if (iOrdinal == 3) {
            androidx.core.app.e.d(alarmManagerA, 0, dVar.f7672g.longValue(), pendingIntentA);
        } else {
            if (iOrdinal != 4) {
                return;
            }
            Context context = je.f.f37745a;
            androidx.core.app.e.a(alarmManagerA, dVar.f7672g.longValue(), PendingIntent.getActivity(context, notificationModel.c().hashCode(), context.getPackageManager().getLaunchIntentForPackage(context.getPackageName()), 201326592), pendingIntentA);
        }
    }

    public static /* synthetic */ void h(Exception exc, Object obj) {
        if (exc != null) {
            Logger.e("NotifeeAlarmManager", "Failed to display notification", exc);
        }
    }

    public void i() {
        Logger.d("NotifeeAlarmManager", "Reschedule Notifications on reboot");
        com.google.common.util.concurrent.k.a(new Q2.i(je.f.f37745a).j(Boolean.TRUE), new a(), f6974b);
    }

    public class a implements com.google.common.util.concurrent.j<List<je.v>> {
        public a() {
        }

        @Override // com.google.common.util.concurrent.j
        public void onSuccess(List<je.v> list) {
            byte[] bArr;
            for (je.v vVar : list) {
                z.this.getClass();
                byte[] bArr2 = vVar.f37768b;
                if (bArr2 != null && (bArr = vVar.f37769c) != null) {
                    Bundle bundleB = je.q.b(bArr);
                    NotificationModel notificationModel = new NotificationModel(je.q.b(bArr2));
                    if (je.q.a(bundleB.get("type")) == 0) {
                        R2.d dVar = new R2.d(bundleB);
                        if (dVar.f7669d.booleanValue()) {
                            z.g(notificationModel, dVar);
                        }
                    }
                }
            }
        }

        @Override // com.google.common.util.concurrent.j
        public void a(Throwable th) {
        }
    }
}
