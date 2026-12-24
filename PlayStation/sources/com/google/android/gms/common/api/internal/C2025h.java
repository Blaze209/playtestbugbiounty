package com.google.android.gms.common.api.internal;

import M7.C0860j;
import android.app.Activity;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public class C2025h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f26623a;

    public C2025h(Activity activity) {
        C0860j.m(activity, "Activity must not be null");
        this.f26623a = activity;
    }

    public final Activity a() {
        return (Activity) this.f26623a;
    }

    public final androidx.fragment.app.j b() {
        return (androidx.fragment.app.j) this.f26623a;
    }

    public final boolean c() {
        return this.f26623a instanceof Activity;
    }

    public final boolean d() {
        return this.f26623a instanceof androidx.fragment.app.j;
    }
}
