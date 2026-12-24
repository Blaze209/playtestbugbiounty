package androidx.core.app;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.support.v4.app.INotificationSideChannel;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: NotificationManagerCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f16056d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static f f16059g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f16060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final NotificationManager f16061b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f16055c = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Set<String> f16057e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f16058f = new Object();

    /* JADX INFO: compiled from: NotificationManagerCompat.java */
    static class a {
        static boolean a(NotificationManager notificationManager) {
            return notificationManager.areNotificationsEnabled();
        }

        static int b(NotificationManager notificationManager) {
            return notificationManager.getImportance();
        }
    }

    /* JADX INFO: compiled from: NotificationManagerCompat.java */
    static class b {
        static void a(NotificationManager notificationManager, NotificationChannel notificationChannel) {
            notificationManager.createNotificationChannel(notificationChannel);
        }

        static void b(NotificationManager notificationManager, NotificationChannelGroup notificationChannelGroup) {
            notificationManager.createNotificationChannelGroup(notificationChannelGroup);
        }

        static void c(NotificationManager notificationManager, List<NotificationChannelGroup> list) {
            notificationManager.createNotificationChannelGroups(list);
        }

        static void d(NotificationManager notificationManager, List<NotificationChannel> list) {
            notificationManager.createNotificationChannels(list);
        }

        static void e(NotificationManager notificationManager, String str) {
            notificationManager.deleteNotificationChannel(str);
        }

        static void f(NotificationManager notificationManager, String str) {
            notificationManager.deleteNotificationChannelGroup(str);
        }

        static String g(NotificationChannel notificationChannel) {
            return notificationChannel.getId();
        }

        static String h(NotificationChannelGroup notificationChannelGroup) {
            return notificationChannelGroup.getId();
        }

        static NotificationChannel i(NotificationManager notificationManager, String str) {
            return notificationManager.getNotificationChannel(str);
        }

        static List<NotificationChannelGroup> j(NotificationManager notificationManager) {
            return notificationManager.getNotificationChannelGroups();
        }

        static List<NotificationChannel> k(NotificationManager notificationManager) {
            return notificationManager.getNotificationChannels();
        }
    }

    /* JADX INFO: compiled from: NotificationManagerCompat.java */
    static class c {
        static NotificationChannelGroup a(NotificationManager notificationManager, String str) {
            return notificationManager.getNotificationChannelGroup(str);
        }
    }

    /* JADX INFO: compiled from: NotificationManagerCompat.java */
    private static class d implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f16062a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f16063b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final String f16064c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Notification f16065d;

        d(String str, int i10, String str2, Notification notification) {
            this.f16062a = str;
            this.f16063b = i10;
            this.f16064c = str2;
            this.f16065d = notification;
        }

        @Override // androidx.core.app.q.g
        public void a(INotificationSideChannel iNotificationSideChannel) {
            iNotificationSideChannel.e4(this.f16062a, this.f16063b, this.f16064c, this.f16065d);
        }

        public String toString() {
            return "NotifyTask[packageName:" + this.f16062a + ", id:" + this.f16063b + ", tag:" + this.f16064c + "]";
        }
    }

    /* JADX INFO: compiled from: NotificationManagerCompat.java */
    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ComponentName f16066a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final IBinder f16067b;

        e(ComponentName componentName, IBinder iBinder) {
            this.f16066a = componentName;
            this.f16067b = iBinder;
        }
    }

    /* JADX INFO: compiled from: NotificationManagerCompat.java */
    private static class f implements Handler.Callback, ServiceConnection {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Context f16068q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final HandlerThread f16069u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final Handler f16070v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final Map<ComponentName, a> f16071w = new HashMap();

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private Set<String> f16072x = new HashSet();

        /* JADX INFO: compiled from: NotificationManagerCompat.java */
        private static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final ComponentName f16073a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            INotificationSideChannel f16075c;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            boolean f16074b = false;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            ArrayDeque<g> f16076d = new ArrayDeque<>();

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            int f16077e = 0;

            a(ComponentName componentName) {
                this.f16073a = componentName;
            }
        }

        f(Context context) {
            this.f16068q = context;
            HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
            this.f16069u = handlerThread;
            handlerThread.start();
            this.f16070v = new Handler(handlerThread.getLooper(), this);
        }

        private boolean a(a aVar) {
            if (aVar.f16074b) {
                return true;
            }
            boolean zBindService = this.f16068q.bindService(new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(aVar.f16073a), this, 33);
            aVar.f16074b = zBindService;
            if (zBindService) {
                aVar.f16077e = 0;
            } else {
                Log.w("NotifManCompat", "Unable to bind to listener " + aVar.f16073a);
                this.f16068q.unbindService(this);
            }
            return aVar.f16074b;
        }

        private void b(a aVar) {
            if (aVar.f16074b) {
                this.f16068q.unbindService(this);
                aVar.f16074b = false;
            }
            aVar.f16075c = null;
        }

        private void c(g gVar) {
            j();
            for (a aVar : this.f16071w.values()) {
                aVar.f16076d.add(gVar);
                g(aVar);
            }
        }

        private void d(ComponentName componentName) {
            a aVar = this.f16071w.get(componentName);
            if (aVar != null) {
                g(aVar);
            }
        }

        private void e(ComponentName componentName, IBinder iBinder) {
            a aVar = this.f16071w.get(componentName);
            if (aVar != null) {
                aVar.f16075c = INotificationSideChannel.Stub.Z(iBinder);
                aVar.f16077e = 0;
                g(aVar);
            }
        }

        private void f(ComponentName componentName) {
            a aVar = this.f16071w.get(componentName);
            if (aVar != null) {
                b(aVar);
            }
        }

        private void g(a aVar) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Processing component " + aVar.f16073a + ", " + aVar.f16076d.size() + " queued tasks");
            }
            if (aVar.f16076d.isEmpty()) {
                return;
            }
            if (!a(aVar) || aVar.f16075c == null) {
                i(aVar);
                return;
            }
            while (true) {
                g gVarPeek = aVar.f16076d.peek();
                if (gVarPeek == null) {
                    break;
                }
                try {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Sending task " + gVarPeek);
                    }
                    gVarPeek.a(aVar.f16075c);
                    aVar.f16076d.remove();
                } catch (DeadObjectException unused) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Remote service has died: " + aVar.f16073a);
                    }
                } catch (RemoteException e10) {
                    Log.w("NotifManCompat", "RemoteException communicating with " + aVar.f16073a, e10);
                }
            }
            if (aVar.f16076d.isEmpty()) {
                return;
            }
            i(aVar);
        }

        private void i(a aVar) {
            if (this.f16070v.hasMessages(3, aVar.f16073a)) {
                return;
            }
            int i10 = aVar.f16077e;
            int i11 = i10 + 1;
            aVar.f16077e = i11;
            if (i11 <= 6) {
                int i12 = (1 << i10) * 1000;
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Scheduling retry for " + i12 + " ms");
                }
                this.f16070v.sendMessageDelayed(this.f16070v.obtainMessage(3, aVar.f16073a), i12);
                return;
            }
            Log.w("NotifManCompat", "Giving up on delivering " + aVar.f16076d.size() + " tasks to " + aVar.f16073a + " after " + aVar.f16077e + " retries");
            aVar.f16076d.clear();
        }

        private void j() {
            Set<String> setJ = q.j(this.f16068q);
            if (setJ.equals(this.f16072x)) {
                return;
            }
            this.f16072x = setJ;
            List<ResolveInfo> listQueryIntentServices = this.f16068q.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
            HashSet<ComponentName> hashSet = new HashSet();
            for (ResolveInfo resolveInfo : listQueryIntentServices) {
                if (setJ.contains(resolveInfo.serviceInfo.packageName)) {
                    ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                    ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                    if (resolveInfo.serviceInfo.permission != null) {
                        Log.w("NotifManCompat", "Permission present on component " + componentName + ", not adding listener record.");
                    } else {
                        hashSet.add(componentName);
                    }
                }
            }
            for (ComponentName componentName2 : hashSet) {
                if (!this.f16071w.containsKey(componentName2)) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Adding listener record for " + componentName2);
                    }
                    this.f16071w.put(componentName2, new a(componentName2));
                }
            }
            Iterator<Map.Entry<ComponentName, a>> it = this.f16071w.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<ComponentName, a> next = it.next();
                if (!hashSet.contains(next.getKey())) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Removing listener record for " + next.getKey());
                    }
                    b(next.getValue());
                    it.remove();
                }
            }
        }

        public void h(g gVar) {
            this.f16070v.obtainMessage(0, gVar).sendToTarget();
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 0) {
                c((g) message.obj);
                return true;
            }
            if (i10 == 1) {
                e eVar = (e) message.obj;
                e(eVar.f16066a, eVar.f16067b);
                return true;
            }
            if (i10 == 2) {
                f((ComponentName) message.obj);
                return true;
            }
            if (i10 != 3) {
                return false;
            }
            d((ComponentName) message.obj);
            return true;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Connected to service " + componentName);
            }
            this.f16070v.obtainMessage(1, new e(componentName, iBinder)).sendToTarget();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Disconnected from service " + componentName);
            }
            this.f16070v.obtainMessage(2, componentName).sendToTarget();
        }
    }

    /* JADX INFO: compiled from: NotificationManagerCompat.java */
    private interface g {
        void a(INotificationSideChannel iNotificationSideChannel);
    }

    private q(Context context) {
        this.f16060a = context;
        this.f16061b = (NotificationManager) context.getSystemService("notification");
    }

    public static q i(Context context) {
        return new q(context);
    }

    public static Set<String> j(Context context) {
        Set<String> set;
        String string = Settings.Secure.getString(context.getContentResolver(), "enabled_notification_listeners");
        synchronized (f16055c) {
            if (string != null) {
                try {
                    if (!string.equals(f16056d)) {
                        String[] strArrSplit = string.split(":", -1);
                        HashSet hashSet = new HashSet(strArrSplit.length);
                        for (String str : strArrSplit) {
                            ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                            if (componentNameUnflattenFromString != null) {
                                hashSet.add(componentNameUnflattenFromString.getPackageName());
                            }
                        }
                        f16057e = hashSet;
                        f16056d = string;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            set = f16057e;
        }
        return set;
    }

    private void q(g gVar) {
        synchronized (f16058f) {
            try {
                if (f16059g == null) {
                    f16059g = new f(this.f16060a.getApplicationContext());
                }
                f16059g.h(gVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static boolean r(Notification notification) {
        Bundle bundleA = m.a(notification);
        return bundleA != null && bundleA.getBoolean("android.support.useSideChannel");
    }

    public boolean a() {
        return a.a(this.f16061b);
    }

    public void b(int i10) {
        c(null, i10);
    }

    public void c(String str, int i10) {
        this.f16061b.cancel(str, i10);
    }

    public void d() {
        this.f16061b.cancelAll();
    }

    public void e(NotificationChannel notificationChannel) {
        b.a(this.f16061b, notificationChannel);
    }

    public void f(NotificationChannelGroup notificationChannelGroup) {
        b.b(this.f16061b, notificationChannelGroup);
    }

    public void g(String str) {
        b.e(this.f16061b, str);
    }

    public void h(String str) {
        b.f(this.f16061b, str);
    }

    public NotificationChannel k(String str) {
        return b.i(this.f16061b, str);
    }

    public NotificationChannelGroup l(String str) {
        if (Build.VERSION.SDK_INT >= 28) {
            return c.a(this.f16061b, str);
        }
        for (NotificationChannelGroup notificationChannelGroup : m()) {
            if (b.h(notificationChannelGroup).equals(str)) {
                return notificationChannelGroup;
            }
        }
        return null;
    }

    public List<NotificationChannelGroup> m() {
        return b.j(this.f16061b);
    }

    public List<NotificationChannel> n() {
        return b.k(this.f16061b);
    }

    public void o(int i10, Notification notification) {
        p(null, i10, notification);
    }

    public void p(String str, int i10, Notification notification) {
        if (!r(notification)) {
            this.f16061b.notify(str, i10, notification);
        } else {
            q(new d(this.f16060a.getPackageName(), i10, str, notification));
            this.f16061b.cancel(str, i10);
        }
    }
}
