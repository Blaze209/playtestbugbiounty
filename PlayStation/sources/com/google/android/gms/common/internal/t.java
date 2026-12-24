package com.google.android.gms.common.internal;

import M7.O;
import M7.S;
import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
final class t implements ServiceConnection, S {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Map f26811q = new HashMap();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f26812u = 2;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f26813v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private IBinder f26814w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final O f26815x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ComponentName f26816y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    final /* synthetic */ v f26817z;

    public t(v vVar, O o10) {
        this.f26817z = vVar;
        this.f26815x = o10;
    }

    public final int a() {
        return this.f26812u;
    }

    public final ComponentName b() {
        return this.f26816y;
    }

    public final IBinder c() {
        return this.f26814w;
    }

    public final void d(ServiceConnection serviceConnection, ServiceConnection serviceConnection2, String str) {
        this.f26811q.put(serviceConnection, serviceConnection2);
    }

    public final void e(String str, Executor executor) {
        this.f26812u = 3;
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        if (T7.l.l()) {
            StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder(vmPolicy).permitUnsafeIntentLaunch().build());
        }
        try {
            v vVar = this.f26817z;
            boolean zD = vVar.f26823j.d(vVar.f26820g, str, this.f26815x.b(vVar.f26820g), this, 4225, executor);
            this.f26813v = zD;
            if (zD) {
                this.f26817z.f26821h.sendMessageDelayed(this.f26817z.f26821h.obtainMessage(1, this.f26815x), this.f26817z.f26825l);
            } else {
                this.f26812u = 2;
                try {
                    v vVar2 = this.f26817z;
                    vVar2.f26823j.c(vVar2.f26820g, this);
                } catch (IllegalArgumentException unused) {
                }
            }
        } finally {
            StrictMode.setVmPolicy(vmPolicy);
        }
    }

    public final void f(ServiceConnection serviceConnection, String str) {
        this.f26811q.remove(serviceConnection);
    }

    public final void g(String str) {
        this.f26817z.f26821h.removeMessages(1, this.f26815x);
        v vVar = this.f26817z;
        vVar.f26823j.c(vVar.f26820g, this);
        this.f26813v = false;
        this.f26812u = 2;
    }

    public final boolean h(ServiceConnection serviceConnection) {
        return this.f26811q.containsKey(serviceConnection);
    }

    public final boolean i() {
        return this.f26811q.isEmpty();
    }

    public final boolean j() {
        return this.f26813v;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.f26817z.f26819f) {
            try {
                this.f26817z.f26821h.removeMessages(1, this.f26815x);
                this.f26814w = iBinder;
                this.f26816y = componentName;
                Iterator it = this.f26811q.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.f26812u = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.f26817z.f26819f) {
            try {
                this.f26817z.f26821h.removeMessages(1, this.f26815x);
                this.f26814w = null;
                this.f26816y = componentName;
                Iterator it = this.f26811q.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.f26812u = 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
