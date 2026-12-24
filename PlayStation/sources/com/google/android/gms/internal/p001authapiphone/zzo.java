package com.google.android.gms.internal.p001authapiphone;

import M7.C0851a;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C2038u;
import com.google.android.gms.common.api.internal.IStatusCallback;
import p213n8.C3023m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-api-phone@@18.0.2 */
/* JADX INFO: loaded from: classes2.dex */
final class zzo extends IStatusCallback.Stub {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ C3023m f26935q;

    @Override // com.google.android.gms.common.api.internal.IStatusCallback
    public final void u1(Status status) {
        if (status.p() == 6) {
            this.f26935q.d(C0851a.a(status));
        } else {
            C2038u.b(status, this.f26935q);
        }
    }
}
