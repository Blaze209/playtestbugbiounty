package com.google.android.gms.common;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"HandlerLeak"})
final class k extends Z7.i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f26835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ d f26836c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(d dVar, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper());
        this.f26836c = dVar;
        this.f26835b = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i10 = message.what;
        if (i10 != 1) {
            Log.w("GoogleApiAvailability", "Don't know how to handle this message: " + i10);
            return;
        }
        d dVar = this.f26836c;
        int iG = dVar.g(this.f26835b);
        if (dVar.j(iG)) {
            this.f26836c.q(this.f26835b, iG);
        }
    }
}
