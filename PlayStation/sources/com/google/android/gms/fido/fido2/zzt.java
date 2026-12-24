package com.google.android.gms.fido.fido2;

import android.app.PendingIntent;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C2038u;
import com.google.android.gms.internal.fido.zzl;
import p044c8.Z0;
import p213n8.C3023m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzt extends zzl {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ C3023m f26928q;

    @Override // p044c8.a1
    public final void t(Status status, PendingIntent pendingIntent) {
        C2038u.a(status, new Z0(pendingIntent), this.f26928q);
    }
}
