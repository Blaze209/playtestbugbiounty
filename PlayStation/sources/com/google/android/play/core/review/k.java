package com.google.android.play.core.review;

import P8.p;
import P8.s;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import p213n8.AbstractC3022l;
import p213n8.C3023m;
import p213n8.C3025o;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.1 */
/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"RestrictedApi"})
public final class k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final P8.e f28488c = new P8.e("ReviewService");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    p f28489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f28490b;

    public k(Context context) {
        this.f28490b = context.getPackageName();
        if (s.a(context)) {
            this.f28489a = new p(context, f28488c, "com.google.android.finsky.inappreviewservice.InAppReviewService", new Intent("com.google.android.finsky.BIND_IN_APP_REVIEW_SERVICE").setPackage("com.android.vending"), i.f28485a, null, null);
        }
    }

    public final AbstractC3022l a() {
        P8.e eVar = f28488c;
        eVar.d("requestInAppReview (%s)", this.f28490b);
        if (this.f28489a == null) {
            eVar.b("Play Store app is either not installed or not the official version", new Object[0]);
            return C3025o.e(new a(-1));
        }
        C3023m c3023m = new C3023m();
        this.f28489a.p(new j(this, c3023m, c3023m), c3023m);
        return c3023m.a();
    }
}
