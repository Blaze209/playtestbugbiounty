package com.google.android.gms.internal.auth;

import M7.C0860j;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
/* JADX INFO: loaded from: classes2.dex */
public final class l implements L7.m {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Status f26992q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f26993u;

    public l(Status status) {
        this.f26992q = (Status) C0860j.l(status);
        this.f26993u = "";
    }

    @Override // L7.m
    public final Status a() {
        return this.f26992q;
    }

    public l(String str) {
        this.f26993u = (String) C0860j.l(str);
        this.f26992q = Status.f26489y;
    }
}
