package com.google.android.gms.auth.api.signin.internal;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class s implements androidx.loader.app.a.InterfaceC0229a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ SignInHubActivity f26468a;

    /* synthetic */ s(SignInHubActivity signInHubActivity, r rVar) {
        this.f26468a = signInHubActivity;
    }

    @Override // androidx.loader.app.a.InterfaceC0229a
    public final W0.c a(int i10, Bundle bundle) {
        return new f(this.f26468a, L7.g.b());
    }

    @Override // androidx.loader.app.a.InterfaceC0229a
    public final /* bridge */ /* synthetic */ void b(W0.c cVar, Object obj) {
        SignInHubActivity signInHubActivity = this.f26468a;
        signInHubActivity.setResult(signInHubActivity.f26447X, signInHubActivity.f26448Y);
        this.f26468a.finish();
    }

    @Override // androidx.loader.app.a.InterfaceC0229a
    public final void c(W0.c cVar) {
    }
}
