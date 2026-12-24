package com.google.android.play.core.review;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import p213n8.C3023m;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class g extends ResultReceiver {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ C3023m f28482q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    g(h hVar, Handler handler, C3023m c3023m) {
        super(handler);
        this.f28482q = c3023m;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i10, Bundle bundle) {
        this.f28482q.e(null);
    }
}
