package com.google.android.gms.internal.p000authapi;

import G7.g;
import M7.C0851a;
import com.google.android.gms.common.api.Status;
import p213n8.C3023m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zbad extends zbr {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ C3023m f26971q;

    @Override // com.google.android.gms.internal.p000authapi.v
    public final void C2(Status status, g gVar) {
        if (status.t()) {
            this.f26971q.c(gVar);
        } else {
            this.f26971q.b(C0851a.a(status));
        }
    }
}
