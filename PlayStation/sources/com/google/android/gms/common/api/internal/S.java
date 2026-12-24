package com.google.android.gms.common.api.internal;

import android.util.Log;
import com.google.android.gms.common.internal.IAccountAccessor;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
final class S implements com.google.android.gms.common.internal.a.c, m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final L7.a.f f26560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C2013b f26561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private IAccountAccessor f26562c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Set f26563d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f26564e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ C2023g f26565f;

    public S(C2023g c2023g, L7.a.f fVar, C2013b c2013b) {
        this.f26565f = c2023g;
        this.f26560a = fVar;
        this.f26561b = c2013b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        IAccountAccessor iAccountAccessor;
        if (!this.f26564e || (iAccountAccessor = this.f26562c) == null) {
            return;
        }
        this.f26560a.i(iAccountAccessor, this.f26563d);
    }

    @Override // com.google.android.gms.common.internal.a.c
    public final void a(com.google.android.gms.common.a aVar) {
        this.f26565f.f26613G.post(new Q(this, aVar));
    }

    @Override // com.google.android.gms.common.api.internal.m0
    public final void b(com.google.android.gms.common.a aVar) {
        N n10 = (N) this.f26565f.f26609C.get(this.f26561b);
        if (n10 != null) {
            n10.G(aVar);
        }
    }

    @Override // com.google.android.gms.common.api.internal.m0
    public final void c(IAccountAccessor iAccountAccessor, Set set) {
        if (iAccountAccessor == null || set == null) {
            Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
            b(new com.google.android.gms.common.a(4));
        } else {
            this.f26562c = iAccountAccessor;
            this.f26563d = set;
            i();
        }
    }

    @Override // com.google.android.gms.common.api.internal.m0
    public final void d(int i10) {
        N n10 = (N) this.f26565f.f26609C.get(this.f26561b);
        if (n10 != null) {
            if (n10.f26544B) {
                n10.G(new com.google.android.gms.common.a(17));
            } else {
                n10.Z(i10);
            }
        }
    }
}
