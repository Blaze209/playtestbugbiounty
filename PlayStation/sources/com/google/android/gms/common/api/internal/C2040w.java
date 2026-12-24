package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Status;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
final class C2040w implements L7.i.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ BasePendingResult f26675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ C2042y f26676b;

    C2040w(C2042y c2042y, BasePendingResult basePendingResult) {
        this.f26676b = c2042y;
        this.f26675a = basePendingResult;
    }

    @Override // L7.i.a
    public final void a(Status status) {
        this.f26676b.f26686a.remove(this.f26675a);
    }
}
