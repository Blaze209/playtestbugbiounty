package com.google.android.gms.common.api.internal;

import android.app.Dialog;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
final class y0 extends U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Dialog f26688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ z0 f26689b;

    y0(z0 z0Var, Dialog dialog) {
        this.f26689b = z0Var;
        this.f26688a = dialog;
    }

    @Override // com.google.android.gms.common.api.internal.U
    public final void a() {
        this.f26689b.f26693u.o();
        if (this.f26688a.isShowing()) {
            this.f26688a.dismiss();
        }
    }
}
