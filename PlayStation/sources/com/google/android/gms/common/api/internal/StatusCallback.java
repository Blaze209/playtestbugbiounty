package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public class StatusCallback extends IStatusCallback.Stub {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final InterfaceC2019e<Status> f26566q;

    @Override // com.google.android.gms.common.api.internal.IStatusCallback
    public void u1(Status status) {
        this.f26566q.a(status);
    }
}
