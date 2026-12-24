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
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: SyncTask.java */
/* JADX INFO: loaded from: classes2.dex */
class d0 implements Runnable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final long f28785q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final PowerManager.WakeLock f28786u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final FirebaseMessaging f28787v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @SuppressLint({"ThreadPoolCreation"})
    ExecutorService f28788w = new ThreadPoolExecutor(0, 1, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(), new U7.b("firebase-iid-executor"));

    /* JADX INFO: compiled from: SyncTask.java */
    static class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private d0 f28789a;

        public a(d0 d0Var) {
            this.f28789a = d0Var;
        }

        public void a() {
            if (d0.c()) {
                Log.d("FirebaseMessaging", "Connectivity change received registered");
            }
            this.f28789a.b().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            d0 d0Var = this.f28789a;
            if (d0Var != null && d0Var.d()) {
                if (d0.c()) {
                    Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
                }
                this.f28789a.f28787v.r(this.f28789a, 0L);
                this.f28789a.b().unregisterReceiver(this);
                this.f28789a = null;
            }
        }
    }

    @SuppressLint({"InvalidWakeLockTag"})
    public d0(FirebaseMessaging firebaseMessaging, long j10) {
        this.f28787v = firebaseMessaging;
        this.f28785q = j10;
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) b().getSystemService("power")).newWakeLock(1, "fiid-sync");
        this.f28786u = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
    }

    static boolean c() {
        return Log.isLoggable("FirebaseMessaging", 3);
    }

    Context b() {
        return this.f28787v.s();
    }

    boolean d() {
        ConnectivityManager connectivityManager = (ConnectivityManager) b().getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    boolean e() throws IOException {
        try {
            if (this.f28787v.o() == null) {
                Log.e("FirebaseMessaging", "Token retrieval failed: null");
                return false;
            }
            if (!Log.isLoggable("FirebaseMessaging", 3)) {
                return true;
            }
            Log.d("FirebaseMessaging", "Token successfully retrieved");
            return true;
        } catch (IOException e10) {
            if (!F.i(e10.getMessage())) {
                if (e10.getMessage() != null) {
                    throw e10;
                }
                Log.w("FirebaseMessaging", "Token retrieval failed without exception message. Will retry token retrieval");
                return false;
            }
            Log.w("FirebaseMessaging", "Token retrieval failed: " + e10.getMessage() + ". Will retry token retrieval");
            return false;
        } catch (SecurityException unused) {
            Log.w("FirebaseMessaging", "Token retrieval failed with SecurityException. Will retry token retrieval");
            return false;
        }
    }

    @Override // java.lang.Runnable
    @SuppressLint({"WakelockTimeout"})
    public void run() {
        if (Z.b().e(b())) {
            this.f28786u.acquire();
        }
        try {
            this.f28787v.T(true);
            if (!this.f28787v.D()) {
                this.f28787v.T(false);
            } else if (Z.b().d(b()) && !d()) {
                new a(this).a();
            } else {
                if (e()) {
                    this.f28787v.T(false);
                } else {
                    this.f28787v.Y(this.f28785q);
                }
            }
        } catch (IOException e10) {
            Log.e("FirebaseMessaging", "Topic sync or token retrieval failed on hard failure exceptions: " + e10.getMessage() + ". Won't retry the operation.");
            this.f28787v.T(false);
        } finally {
            if (Z.b().e(b())) {
                this.f28786u.release();
            }
        }
    }
}
