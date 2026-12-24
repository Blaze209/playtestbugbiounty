package androidx.work.impl.foreground;

import G2.i;
import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.p018lifecycle.r;

/* JADX INFO: loaded from: classes.dex */
public class SystemForegroundService extends r implements androidx.work.impl.foreground.b.InterfaceC0267b {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f21347y = i.i("SystemFgService");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static SystemForegroundService f21348z = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Handler f21349u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f21350v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    androidx.work.impl.foreground.b f21351w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    NotificationManager f21352x;

    class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f21353q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Notification f21354u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ int f21355v;

        a(int i10, Notification notification, int i11) {
            this.f21353q = i10;
            this.f21354u = notification;
            this.f21355v = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 31) {
                e.a(SystemForegroundService.this, this.f21353q, this.f21354u, this.f21355v);
            } else if (i10 >= 29) {
                d.a(SystemForegroundService.this, this.f21353q, this.f21354u, this.f21355v);
            } else {
                SystemForegroundService.this.startForeground(this.f21353q, this.f21354u);
            }
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f21357q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Notification f21358u;

        b(int i10, Notification notification) {
            this.f21357q = i10;
            this.f21358u = notification;
        }

        @Override // java.lang.Runnable
        public void run() {
            SystemForegroundService.this.f21352x.notify(this.f21357q, this.f21358u);
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f21360q;

        c(int i10) {
            this.f21360q = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            SystemForegroundService.this.f21352x.cancel(this.f21360q);
        }
    }

    static class d {
        static void a(Service service, int i10, Notification notification, int i11) {
            service.startForeground(i10, notification, i11);
        }
    }

    static class e {
        static void a(Service service, int i10, Notification notification, int i11) {
            try {
                service.startForeground(i10, notification, i11);
            } catch (ForegroundServiceStartNotAllowedException e10) {
                i.e().l(SystemForegroundService.f21347y, "Unable to start foreground service", e10);
            }
        }
    }

    private void f() {
        this.f21349u = new Handler(Looper.getMainLooper());
        this.f21352x = (NotificationManager) getApplicationContext().getSystemService("notification");
        androidx.work.impl.foreground.b bVar = new androidx.work.impl.foreground.b(getApplicationContext());
        this.f21351w = bVar;
        bVar.n(this);
    }

    @Override // androidx.work.impl.foreground.b.InterfaceC0267b
    public void b(int i10, int i11, Notification notification) {
        this.f21349u.post(new a(i10, notification, i11));
    }

    @Override // androidx.work.impl.foreground.b.InterfaceC0267b
    public void c(int i10, Notification notification) {
        this.f21349u.post(new b(i10, notification));
    }

    @Override // androidx.work.impl.foreground.b.InterfaceC0267b
    public void d(int i10) {
        this.f21349u.post(new c(i10));
    }

    @Override // androidx.p018lifecycle.r, android.app.Service
    public void onCreate() {
        super.onCreate();
        f21348z = this;
        f();
    }

    @Override // androidx.p018lifecycle.r, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f21351w.l();
    }

    @Override // androidx.p018lifecycle.r, android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        super.onStartCommand(intent, i10, i11);
        if (this.f21350v) {
            i.e().f(f21347y, "Re-initializing SystemForegroundService after a request to shut-down.");
            this.f21351w.l();
            f();
            this.f21350v = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f21351w.m(intent);
        return 3;
    }

    @Override // androidx.work.impl.foreground.b.InterfaceC0267b
    public void stop() {
        this.f21350v = true;
        i.e().a(f21347y, "All commands completed.");
        stopForeground(true);
        f21348z = null;
        stopSelf();
    }
}
