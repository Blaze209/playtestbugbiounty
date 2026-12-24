package com.google.android.gms.common.moduleinstall.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C2038u;
import com.google.android.gms.common.api.internal.IStatusCallback;
import p213n8.C3023m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zav extends IStatusCallback.Stub {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ C3023m f26868q;

    zav(n nVar, C3023m c3023m) {
        this.f26868q = c3023m;
    }

    @Override // com.google.android.gms.common.api.internal.IStatusCallback
    public final void u1(Status status) {
        C2038u.c(status, Boolean.TRUE, this.f26868q);
    }
}
