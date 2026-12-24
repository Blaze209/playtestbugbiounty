package com.google.android.gms.fido.fido2;

import android.app.PendingIntent;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C2038u;
import p213n8.C3023m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzf extends com.google.android.gms.internal.fido.zzq {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ C3023m f26920q;

    zzf(a aVar, C3023m c3023m) {
        this.f26920q = c3023m;
    }

    @Override // p044c8.d1
    public final void t(Status status, PendingIntent pendingIntent) {
        C2038u.a(status, pendingIntent, this.f26920q);
    }
}
