package com.google.android.gms.common.internal;

import android.app.PendingIntent;
import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
abstract class i extends m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f26787d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Bundle f26788e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ a f26789f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected i(a aVar, int i10, Bundle bundle) {
        super(aVar, Boolean.TRUE);
        this.f26789f = aVar;
        this.f26787d = i10;
        this.f26788e = bundle;
    }

    @Override // com.google.android.gms.common.internal.m
    protected final /* bridge */ /* synthetic */ void a(Object obj) {
        if (this.f26787d != 0) {
            this.f26789f.g0(1, null);
            Bundle bundle = this.f26788e;
            f(new com.google.android.gms.common.a(this.f26787d, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null));
        } else {
            if (g()) {
                return;
            }
            this.f26789f.g0(1, null);
            f(new com.google.android.gms.common.a(8, null));
        }
    }

    protected abstract void f(com.google.android.gms.common.a aVar);

    protected abstract boolean g();

    @Override // com.google.android.gms.common.internal.m
    protected final void b() {
    }
}
