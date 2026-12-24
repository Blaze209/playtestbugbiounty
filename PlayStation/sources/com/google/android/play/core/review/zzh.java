package com.google.android.play.core.review;

import android.app.PendingIntent;
import android.os.Bundle;
import p213n8.C3023m;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class zzh extends zzg {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final String f28497w;

    zzh(k kVar, C3023m c3023m, String str) {
        super(kVar, new P8.e("OnRequestInstallCallback"), c3023m);
        this.f28497w = str;
    }

    @Override // com.google.android.play.core.review.zzg, P8.d
    public final void Z2(Bundle bundle) {
        super.Z2(bundle);
        this.f28495u.e(new e((PendingIntent) bundle.get("confirmation_intent"), bundle.getBoolean("is_review_no_op")));
    }
}
