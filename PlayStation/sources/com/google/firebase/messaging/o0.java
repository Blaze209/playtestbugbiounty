package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p213n8.AbstractC3022l;
import p213n8.C3023m;
import p213n8.InterfaceC3016f;

/* JADX INFO: compiled from: WithinAppServiceConnection.java */
/* JADX INFO: loaded from: classes2.dex */
class o0 implements ServiceConnection {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Context f28848q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Intent f28849u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final ScheduledExecutorService f28850v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Queue<a> f28851w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private WithinAppServiceBinder f28852x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f28853y;

    /* JADX INFO: compiled from: WithinAppServiceConnection.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Intent f28854a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C3023m<Void> f28855b = new C3023m<>();

        a(Intent intent) {
            this.f28854a = intent;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void f() {
            Log.w("FirebaseMessaging", "Service took too long to process intent: " + this.f28854a.getAction() + " finishing.");
            d();
        }

        void c(ScheduledExecutorService scheduledExecutorService) {
            final ScheduledFuture<?> scheduledFutureSchedule = scheduledExecutorService.schedule(new Runnable() { // from class: com.google.firebase.messaging.m0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f28845q.f();
                }
            }, 20L, TimeUnit.SECONDS);
            e().b(scheduledExecutorService, new InterfaceC3016f() { // from class: com.google.firebase.messaging.n0
                @Override // p213n8.InterfaceC3016f
                public final void a(AbstractC3022l abstractC3022l) {
                    scheduledFutureSchedule.cancel(false);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void d() {
            this.f28855b.e(null);
        }

        AbstractC3022l<Void> e() {
            return this.f28855b.a();
        }
    }

    @SuppressLint({"ThreadPoolCreation"})
    o0(Context context, String str) {
        this(context, str, new ScheduledThreadPoolExecutor(0, new U7.b("Firebase-FirebaseInstanceIdServiceConnection")));
    }

    private void a() {
        while (!this.f28851w.isEmpty()) {
            this.f28851w.poll().d();
        }
    }

    private synchronized void b() {
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "flush queue called");
            }
            while (!this.f28851w.isEmpty()) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "found intent to be delivered");
                }
                WithinAppServiceBinder withinAppServiceBinder = this.f28852x;
                if (withinAppServiceBinder == null || !withinAppServiceBinder.isBinderAlive()) {
                    d();
                    return;
                }
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "binder is alive, sending the intent.");
                }
                this.f28852x.c(this.f28851w.poll());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void d() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("binder is dead. start connection? ");
            sb2.append(!this.f28853y);
            Log.d("FirebaseMessaging", sb2.toString());
        }
        if (this.f28853y) {
            return;
        }
        this.f28853y = true;
        try {
            if (S7.b.b().a(this.f28848q, this.f28849u, this, 65)) {
                return;
            } else {
                Log.e("FirebaseMessaging", "binding to the service failed");
            }
        } catch (SecurityException e10) {
            Log.e("FirebaseMessaging", "Exception while binding the service", e10);
        }
        this.f28853y = false;
        a();
    }

    synchronized AbstractC3022l<Void> c(Intent intent) {
        a aVar;
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "new intent queued in the bind-strategy delivery");
            }
            aVar = new a(intent);
            aVar.c(this.f28850v);
            this.f28851w.add(aVar);
            b();
        } catch (Throwable th) {
            throw th;
        }
        return aVar.e();
    }

    @Override // android.content.ServiceConnection
    public synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "onServiceConnected: " + componentName);
            }
            this.f28853y = false;
            if (iBinder instanceof WithinAppServiceBinder) {
                this.f28852x = (WithinAppServiceBinder) iBinder;
                b();
                return;
            }
            Log.e("FirebaseMessaging", "Invalid service connection: " + iBinder);
            a();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "onServiceDisconnected: " + componentName);
        }
        b();
    }

    o0(Context context, String str, ScheduledExecutorService scheduledExecutorService) {
        this.f28851w = new ArrayDeque();
        this.f28853y = false;
        Context applicationContext = context.getApplicationContext();
        this.f28848q = applicationContext;
        this.f28849u = new Intent(str).setPackage(applicationContext.getPackageName());
        this.f28850v = scheduledExecutorService;
    }
}
