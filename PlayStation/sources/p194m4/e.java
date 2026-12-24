package p194m4;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;
import p284s4.j;

/* JADX INFO: compiled from: DefaultConnectivityMonitor.java */
/* JADX INFO: loaded from: classes.dex */
final class e implements c {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Context f40195q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final c.a f40196u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    boolean f40197v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f40198w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final BroadcastReceiver f40199x = new a();

    /* JADX INFO: compiled from: DefaultConnectivityMonitor.java */
    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            e eVar = e.this;
            boolean z10 = eVar.f40197v;
            eVar.f40197v = eVar.a(context);
            if (z10 != e.this.f40197v) {
                if (Log.isLoggable("ConnectivityMonitor", 3)) {
                    Log.d("ConnectivityMonitor", "connectivity changed, isConnected: " + e.this.f40197v);
                }
                e eVar2 = e.this;
                eVar2.f40196u.a(eVar2.f40197v);
            }
        }
    }

    e(Context context, c.a aVar) {
        this.f40195q = context.getApplicationContext();
        this.f40196u = aVar;
    }

    private void d() {
        if (this.f40198w) {
            return;
        }
        this.f40197v = a(this.f40195q);
        try {
            this.f40195q.registerReceiver(this.f40199x, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            this.f40198w = true;
        } catch (SecurityException e10) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to register", e10);
            }
        }
    }

    private void k() {
        if (this.f40198w) {
            this.f40195q.unregisterReceiver(this.f40199x);
            this.f40198w = false;
        }
    }

    @SuppressLint({"MissingPermission"})
    boolean a(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) j.d((ConnectivityManager) context.getSystemService("connectivity"))).getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        } catch (RuntimeException e10) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to determine connectivity status when connectivity changed", e10);
            }
            return true;
        }
    }

    @Override // p194m4.m
    public void onStart() {
        d();
    }

    @Override // p194m4.m
    public void onStop() {
        k();
    }

    @Override // p194m4.m
    public void onDestroy() {
    }
}
