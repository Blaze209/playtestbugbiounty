package com.google.android.gms.common.api.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
final class I implements ComponentCallbacks2C2015c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ C2023g f26536a;

    I(C2023g c2023g) {
        this.f26536a = c2023g;
    }

    @Override // com.google.android.gms.common.api.internal.ComponentCallbacks2C2015c.a
    public final void a(boolean z10) {
        C2023g c2023g = this.f26536a;
        c2023g.f26613G.sendMessage(c2023g.f26613G.obtainMessage(1, Boolean.valueOf(z10)));
    }
}
