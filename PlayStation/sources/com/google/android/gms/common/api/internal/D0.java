package com.google.android.gms.common.api.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
final class D0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ BasePendingResult f26519a;

    /* synthetic */ D0(BasePendingResult basePendingResult, C0 c10) {
        this.f26519a = basePendingResult;
    }

    protected final void finalize() throws Throwable {
        BasePendingResult.l(this.f26519a.f26510h);
        super.finalize();
    }
}
