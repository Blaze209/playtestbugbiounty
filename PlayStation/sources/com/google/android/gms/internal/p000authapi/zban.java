package com.google.android.gms.internal.p000authapi;

import android.app.PendingIntent;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C2038u;
import p213n8.C3023m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zban extends zbp {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ C3023m f26975q;

    zban(i iVar, C3023m c3023m) {
        this.f26975q = c3023m;
    }

    @Override // com.google.android.gms.internal.p000authapi.u
    public final void Y(Status status, PendingIntent pendingIntent) {
        C2038u.a(status, pendingIntent, this.f26975q);
    }
}
