package com.reactnativecommunity.netinfo;

import Ha.f;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;

/* JADX INFO: compiled from: AmazonFireDeviceConnectivityPoller.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f29702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f29703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC0359a f29704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Runnable f29705d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Handler f29706e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f29707f = false;

    /* JADX INFO: renamed from: com.reactnativecommunity.netinfo.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AmazonFireDeviceConnectivityPoller.java */
    public interface InterfaceC0359a {
        void onAmazonFireDeviceConnectivityChanged(boolean z10);
    }

    /* JADX INFO: compiled from: AmazonFireDeviceConnectivityPoller.java */
    private class b implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            if (a.this.f29707f) {
                a.this.f29703b.sendBroadcast(new Intent("com.amazon.tv.networkmonitor.CONNECTIVITY_CHECK"));
                a.this.f29706e.postDelayed(a.this.f29705d, 10000L);
            }
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: AmazonFireDeviceConnectivityPoller.java */
    private class c extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f29709a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Boolean f29710b;

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean z10;
            String action = intent == null ? null : intent.getAction();
            if ("com.amazon.tv.networkmonitor.INTERNET_DOWN".equals(action)) {
                z10 = false;
            } else if (!"com.amazon.tv.networkmonitor.INTERNET_UP".equals(action)) {
                return;
            } else {
                z10 = true;
            }
            Boolean bool = this.f29710b;
            if (bool == null || bool.booleanValue() != z10) {
                this.f29710b = Boolean.valueOf(z10);
                a.this.f29704c.onAmazonFireDeviceConnectivityChanged(z10);
            }
        }

        private c() {
            this.f29709a = false;
        }
    }

    a(Context context, InterfaceC0359a interfaceC0359a) {
        this.f29702a = new c();
        this.f29705d = new b();
        this.f29703b = context;
        this.f29704c = interfaceC0359a;
    }

    private boolean f() {
        if (Build.MANUFACTURER.equals("Amazon")) {
            String str = Build.MODEL;
            if (str.startsWith("AF") || str.startsWith("KF")) {
                return true;
            }
        }
        return false;
    }

    private void h() {
        if (this.f29702a.f29709a) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.amazon.tv.networkmonitor.INTERNET_DOWN");
        intentFilter.addAction("com.amazon.tv.networkmonitor.INTERNET_UP");
        f.a(this.f29703b, this.f29702a, intentFilter, false);
        this.f29702a.f29709a = true;
    }

    private void i() {
        if (this.f29707f) {
            return;
        }
        Handler handler = new Handler();
        this.f29706e = handler;
        this.f29707f = true;
        handler.post(this.f29705d);
    }

    private void j() {
        if (this.f29707f) {
            this.f29707f = false;
            this.f29706e.removeCallbacksAndMessages(null);
            this.f29706e = null;
        }
    }

    private void l() {
        c cVar = this.f29702a;
        if (cVar.f29709a) {
            this.f29703b.unregisterReceiver(cVar);
            this.f29702a.f29709a = false;
        }
    }

    public void g() {
        if (f()) {
            h();
            i();
        }
    }

    public void k() {
        if (f()) {
            j();
            l();
        }
    }
}
