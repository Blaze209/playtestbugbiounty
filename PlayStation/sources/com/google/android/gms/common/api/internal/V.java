package com.google.android.gms.common.api.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class V extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f26568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final U f26569b;

    public V(U u10) {
        this.f26569b = u10;
    }

    public final void a(Context context) {
        this.f26568a = context;
    }

    public final synchronized void b() {
        try {
            Context context = this.f26568a;
            if (context != null) {
                context.unregisterReceiver(this);
            }
            this.f26568a = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
            this.f26569b.a();
            b();
        }
    }
}
