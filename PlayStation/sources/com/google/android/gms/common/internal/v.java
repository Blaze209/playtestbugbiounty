package com.google.android.gms.common.internal;

import M7.C0860j;
import M7.O;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
final class v extends d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashMap f26819f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Context f26820g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile Handler f26821h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final u f26822i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final S7.b f26823j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f26824k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f26825l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private volatile Executor f26826m;

    v(Context context, Looper looper, Executor executor) {
        u uVar = new u(this, null);
        this.f26822i = uVar;
        this.f26820g = context.getApplicationContext();
        this.f26821h = new p028b8.d(looper, uVar);
        this.f26823j = S7.b.b();
        this.f26824k = 5000L;
        this.f26825l = 300000L;
        this.f26826m = executor;
    }

    @Override // com.google.android.gms.common.internal.d
    protected final void d(O o10, ServiceConnection serviceConnection, String str) {
        C0860j.m(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f26819f) {
            try {
                t tVar = (t) this.f26819f.get(o10);
                if (tVar == null) {
                    throw new IllegalStateException("Nonexistent connection status for service config: " + o10.toString());
                }
                if (!tVar.h(serviceConnection)) {
                    throw new IllegalStateException("Trying to unbind a GmsServiceConnection  that was not bound before.  config=" + o10.toString());
                }
                tVar.f(serviceConnection, str);
                if (tVar.i()) {
                    this.f26821h.sendMessageDelayed(this.f26821h.obtainMessage(0, o10), this.f26824k);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.d
    protected final boolean f(O o10, ServiceConnection serviceConnection, String str, Executor executor) {
        boolean zJ;
        C0860j.m(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f26819f) {
            try {
                t tVar = (t) this.f26819f.get(o10);
                if (executor == null) {
                    executor = this.f26826m;
                }
                if (tVar == null) {
                    tVar = new t(this, o10);
                    tVar.d(serviceConnection, serviceConnection, str);
                    tVar.e(str, executor);
                    this.f26819f.put(o10, tVar);
                } else {
                    this.f26821h.removeMessages(0, o10);
                    if (tVar.h(serviceConnection)) {
                        throw new IllegalStateException("Trying to bind a GmsServiceConnection that was already connected before.  config=" + o10.toString());
                    }
                    tVar.d(serviceConnection, serviceConnection, str);
                    int iA = tVar.a();
                    if (iA == 1) {
                        serviceConnection.onServiceConnected(tVar.b(), tVar.c());
                    } else if (iA == 2) {
                        tVar.e(str, executor);
                    }
                }
                zJ = tVar.j();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zJ;
    }
}
