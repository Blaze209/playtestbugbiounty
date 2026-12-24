package com.google.android.play.core.review;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import com.google.android.play.core.common.PlayCoreDialogWrapperActivity;
import p213n8.AbstractC3022l;
import p213n8.C3023m;
import p213n8.C3025o;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.1 */
/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"RestrictedApi"})
public final class h implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f28483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f28484b = new Handler(Looper.getMainLooper());

    h(k kVar) {
        this.f28483a = kVar;
    }

    @Override // com.google.android.play.core.review.c
    public final AbstractC3022l<Void> a(Activity activity, b bVar) {
        if (bVar.b()) {
            return C3025o.f(null);
        }
        Intent intent = new Intent(activity, (Class<?>) PlayCoreDialogWrapperActivity.class);
        intent.putExtra("confirmation_intent", bVar.a());
        intent.putExtra("window_flags", activity.getWindow().getDecorView().getWindowSystemUiVisibility());
        C3023m c3023m = new C3023m();
        intent.putExtra("result_receiver", new g(this, this.f28484b, c3023m));
        activity.startActivity(intent);
        return c3023m.a();
    }

    @Override // com.google.android.play.core.review.c
    public final AbstractC3022l<b> b() {
        return this.f28483a.a();
    }
}
