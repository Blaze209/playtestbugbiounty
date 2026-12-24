package com.google.android.gms.common.api.internal;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
final class E0 implements Runnable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ LifecycleCallback f26520q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final /* synthetic */ String f26521u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final /* synthetic */ F0 f26522v;

    E0(F0 f10, LifecycleCallback lifecycleCallback, String str) {
        this.f26522v = f10;
        this.f26520q = lifecycleCallback;
        this.f26521u = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle;
        F0 f10 = this.f26522v;
        if (f10.f26526u > 0) {
            LifecycleCallback lifecycleCallback = this.f26520q;
            if (f10.f26527v != null) {
                bundle = f10.f26527v.getBundle(this.f26521u);
            } else {
                bundle = null;
            }
            lifecycleCallback.f(bundle);
        }
        if (this.f26522v.f26526u >= 2) {
            this.f26520q.j();
        }
        if (this.f26522v.f26526u >= 3) {
            this.f26520q.h();
        }
        if (this.f26522v.f26526u >= 4) {
            this.f26520q.k();
        }
        if (this.f26522v.f26526u >= 5) {
            this.f26520q.g();
        }
    }
}
