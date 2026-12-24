package com.google.android.play.core.review;

import P8.p;
import android.os.Bundle;
import p213n8.C3023m;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.1 */
/* JADX INFO: loaded from: classes2.dex */
class zzg extends com.google.android.play.core.review.internal.zzg {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final P8.e f28494q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final C3023m f28495u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final /* synthetic */ k f28496v;

    zzg(k kVar, P8.e eVar, C3023m c3023m) {
        this.f28496v = kVar;
        this.f28494q = eVar;
        this.f28495u = c3023m;
    }

    @Override // P8.d
    public void Z2(Bundle bundle) {
        p pVar = this.f28496v.f28489a;
        if (pVar != null) {
            pVar.r(this.f28495u);
        }
        this.f28494q.d("onGetLaunchReviewFlowInfo", new Object[0]);
    }
}
