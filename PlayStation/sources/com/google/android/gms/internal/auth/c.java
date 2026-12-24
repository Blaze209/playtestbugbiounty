package com.google.android.gms.internal.auth;

import android.accounts.Account;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
/* JADX INFO: loaded from: classes2.dex */
final class c implements L7.m {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final Account f26984v = new Account("DUMMY_NAME", "com.google");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Status f26985q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Account f26986u;

    public c(Status status, Account account) {
        this.f26985q = status;
        this.f26986u = account == null ? f26984v : account;
    }

    @Override // L7.m
    public final Status a() {
        return this.f26985q;
    }
}
