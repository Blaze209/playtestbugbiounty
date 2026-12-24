package com.google.android.gms.internal.p000authapi;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C2038u;
import com.google.android.gms.common.api.internal.IStatusCallback;
import p213n8.C3023m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zbam extends IStatusCallback.Stub {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ C3023m f26974q;

    zbam(i iVar, C3023m c3023m) {
        this.f26974q = c3023m;
    }

    @Override // com.google.android.gms.common.api.internal.IStatusCallback
    public final void u1(Status status) {
        C2038u.b(status, this.f26974q);
    }
}
