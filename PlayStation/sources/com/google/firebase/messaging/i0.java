package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: TopicsSyncTask.java */
/* JADX INFO: loaded from: classes2.dex */
class i0 implements Runnable {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static Boolean f28823A;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final Object f28824y = new Object();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static Boolean f28825z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Context f28826q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final K f28827u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final PowerManager.WakeLock f28828v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final h0 f28829w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final long f28830x;

    /* JADX INFO: compiled from: TopicsSyncTask.java */
    class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private i0 f28831a;

        public a(i0 i0Var) {
            this.f28831a = i0Var;
        }

        public void a() {
            if (i0.j()) {
                Log.d("FirebaseMessaging", "Connectivity change received registered");
            }
            i0.this.f28826q.registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }

        @Override // android.content.BroadcastReceiver
        public synchronized void onReceive(Context context, Intent intent) {
            try {
                i0 i0Var = this.f28831a;
                if (i0Var == null) {
                    return;
                }
                if (i0Var.i()) {
                    if (i0.j()) {
                        Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
                    }
                    this.f28831a.f28829w.m(this.f28831a, 0L);
                    context.unregisterReceiver(this);
                    this.f28831a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    i0(h0 h0Var, Context context, K k10, long j10) {
        this.f28829w = h0Var;
        this.f28826q = context;
        this.f28830x = j10;
        this.f28827u = k10;
        this.f28828v = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "wake:com.google.firebase.messaging");
    }

    private static String e(String str) {
        return "Missing Permission: " + str + ". This permission should normally be included by the manifest merger, but may needed to be manually added to your manifest";
    }

    private static boolean f(Context context) {
        boolean zBooleanValue;
        synchronized (f28824y) {
            try {
                Boolean bool = f28823A;
                Boolean boolValueOf = Boolean.valueOf(bool == null ? g(context, "android.permission.ACCESS_NETWORK_STATE", bool) : bool.booleanValue());
                f28823A = boolValueOf;
                zBooleanValue = boolValueOf.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    private static boolean g(Context context, String str, Boolean bool) {
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z10 = context.checkCallingOrSelfPermission(str) == 0;
        if (!z10 && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", e(str));
        }
        return z10;
    }

    private static boolean h(Context context) {
        boolean zBooleanValue;
        synchronized (f28824y) {
            try {
                Boolean bool = f28825z;
                Boolean boolValueOf = Boolean.valueOf(bool == null ? g(context, "android.permission.WAKE_LOCK", bool) : bool.booleanValue());
                f28825z = boolValueOf;
                zBooleanValue = boolValueOf.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean i() {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f28826q.getSystemService("connectivity");
            activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        } catch (Throwable th) {
            throw th;
        }
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean j() {
        return Log.isLoggable("FirebaseMessaging", 3);
    }

    @Override // java.lang.Runnable
    @SuppressLint({"Wakelock"})
    public void run() {
        PowerManager.WakeLock wakeLock;
        if (h(this.f28826q)) {
            this.f28828v.acquire(C2050d.f28784a);
        }
        try {
            try {
                try {
                    this.f28829w.o(true);
                    if (!this.f28827u.g()) {
                        this.f28829w.o(false);
                        if (h(this.f28826q)) {
                            try {
                                this.f28828v.release();
                                return;
                            } catch (RuntimeException unused) {
                                Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                                return;
                            }
                        }
                        return;
                    }
                    if (f(this.f28826q) && !i()) {
                        new a(this).a();
                        if (h(this.f28826q)) {
                            try {
                                this.f28828v.release();
                                return;
                            } catch (RuntimeException unused2) {
                                Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                                return;
                            }
                        }
                        return;
                    }
                    if (this.f28829w.s()) {
                        this.f28829w.o(false);
                    } else {
                        this.f28829w.t(this.f28830x);
                    }
                    if (h(this.f28826q)) {
                        wakeLock = this.f28828v;
                        wakeLock.release();
                    }
                } catch (Throwable th) {
                    if (h(this.f28826q)) {
                        try {
                            this.f28828v.release();
                        } catch (RuntimeException unused3) {
                            Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                        }
                    }
                    throw th;
                }
            } catch (IOException e10) {
                Log.e("FirebaseMessaging", "Failed to sync topics. Won't retry sync. " + e10.getMessage());
                this.f28829w.o(false);
                if (!h(this.f28826q)) {
                } else {
                    wakeLock = this.f28828v;
                }
            }
        } catch (RuntimeException unused4) {
            Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
        }
    }
}
