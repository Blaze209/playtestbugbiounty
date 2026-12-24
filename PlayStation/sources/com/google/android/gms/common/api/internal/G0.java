package com.google.android.gms.common.api.internal;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
final class G0 implements Runnable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ LifecycleCallback f26528q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final /* synthetic */ String f26529u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final /* synthetic */ H0 f26530v;

    G0(H0 h10, LifecycleCallback lifecycleCallback, String str) {
        this.f26530v = h10;
        this.f26528q = lifecycleCallback;
        this.f26529u = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle;
        H0 h10 = this.f26530v;
        if (h10.f26534x0 > 0) {
            LifecycleCallback lifecycleCallback = this.f26528q;
            if (h10.f26535y0 != null) {
                bundle = h10.f26535y0.getBundle(this.f26529u);
            } else {
                bundle = null;
            }
            lifecycleCallback.f(bundle);
        }
        if (this.f26530v.f26534x0 >= 2) {
            this.f26528q.j();
        }
        if (this.f26530v.f26534x0 >= 3) {
            this.f26528q.h();
        }
        if (this.f26530v.f26534x0 >= 4) {
            this.f26528q.k();
        }
        if (this.f26530v.f26534x0 >= 5) {
            this.f26528q.g();
        }
    }
}
