package com.google.android.gms.internal.auth;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C2038u;
import p213n8.C3023m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
/* JADX INFO: loaded from: classes2.dex */
final class b extends L7.f {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final L7.a.g f26980k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final L7.a.AbstractC0076a f26981l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final L7.a f26982m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final O7.a f26983n;

    static {
        L7.a.g gVar = new L7.a.g();
        f26980k = gVar;
        t tVar = new t();
        f26981l = tVar;
        f26982m = new L7.a("GoogleAuthService.API", tVar, gVar);
        f26983n = D7.e.a("GoogleAuthServiceClient");
    }

    static /* bridge */ /* synthetic */ void B(Status status, Object obj, C3023m c3023m) {
        if (C2038u.c(status, obj, c3023m)) {
            return;
        }
        f26983n.e("The task is already complete.", new Object[0]);
    }
}
