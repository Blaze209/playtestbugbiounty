package com.google.android.gms.internal.auth;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.IStatusCallback;
import p213n8.C3023m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
/* JADX INFO: loaded from: classes2.dex */
final class zzx extends IStatusCallback.Stub {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ C3023m f27000q;

    @Override // com.google.android.gms.common.api.internal.IStatusCallback
    public final void u1(Status status) {
        b.B(status, null, this.f27000q);
    }
}
