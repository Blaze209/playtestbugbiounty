package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class n implements ServiceConnection {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f26795q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final /* synthetic */ a f26796u;

    public n(a aVar, int i10) {
        this.f26796u = aVar;
        this.f26795q = i10;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        a aVar = this.f26796u;
        if (iBinder == null) {
            a.b0(aVar, 16);
            return;
        }
        synchronized (aVar.f26732G) {
            try {
                a aVar2 = this.f26796u;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                aVar2.f26733H = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IGmsServiceBroker)) ? new k(iBinder) : (IGmsServiceBroker) iInterfaceQueryLocalInterface;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f26796u.c0(0, null, this.f26795q);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.f26796u.f26732G) {
            this.f26796u.f26733H = null;
        }
        a aVar = this.f26796u;
        int i10 = this.f26795q;
        Handler handler = aVar.f26730E;
        handler.sendMessage(handler.obtainMessage(6, i10, 1));
    }
}
