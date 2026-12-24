package com.google.android.gms.common.internal;

import M7.C0860j;
import M7.O;
import M7.Q;
import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
final class u implements Handler.Callback {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ v f26818q;

    /* synthetic */ u(v vVar, Q q10) {
        this.f26818q = vVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i10 = message.what;
        if (i10 == 0) {
            synchronized (this.f26818q.f26819f) {
                try {
                    O o10 = (O) message.obj;
                    t tVar = (t) this.f26818q.f26819f.get(o10);
                    if (tVar != null && tVar.i()) {
                        if (tVar.j()) {
                            tVar.g("GmsClientSupervisor");
                        }
                        this.f26818q.f26819f.remove(o10);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        }
        if (i10 != 1) {
            return false;
        }
        synchronized (this.f26818q.f26819f) {
            try {
                O o11 = (O) message.obj;
                t tVar2 = (t) this.f26818q.f26819f.get(o11);
                if (tVar2 != null && tVar2.a() == 3) {
                    Log.e("GmsClientSupervisor", "Timeout waiting for ServiceConnection callback " + String.valueOf(o11), new Exception());
                    ComponentName componentNameB = tVar2.b();
                    if (componentNameB == null) {
                        componentNameB = o11.a();
                    }
                    if (componentNameB == null) {
                        String strC = o11.c();
                        C0860j.l(strC);
                        componentNameB = new ComponentName(strC, "unknown");
                    }
                    tVar2.onServiceDisconnected(componentNameB);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }
}
