package com.google.android.gms.internal.p000authapi;

import G7.C0719a;
import M7.C0851a;
import com.google.android.gms.common.api.Status;
import p213n8.C3023m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zby extends zbh {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ C3023m f26977q;

    @Override // com.google.android.gms.internal.p000authapi.q
    public final void i4(Status status, C0719a c0719a) {
        if (status.t()) {
            this.f26977q.c(c0719a);
        } else {
            this.f26977q.b(C0851a.a(status));
        }
    }
}
