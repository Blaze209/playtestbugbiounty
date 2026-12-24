package com.google.android.gms.common.api.internal;

import M7.C0860j;
import android.app.Activity;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2043z extends A0 {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final p145j0.b f26690y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final C2023g f26691z;

    C2043z(InterfaceC2027i interfaceC2027i, C2023g c2023g, com.google.android.gms.common.d dVar) {
        super(interfaceC2027i, dVar);
        this.f26690y = new p145j0.b();
        this.f26691z = c2023g;
        this.f26541q.a("ConnectionlessLifecycleHelper", this);
    }

    public static void u(Activity activity, C2023g c2023g, C2013b c2013b) {
        InterfaceC2027i interfaceC2027iC = LifecycleCallback.c(activity);
        C2043z c2043z = (C2043z) interfaceC2027iC.g("ConnectionlessLifecycleHelper", C2043z.class);
        if (c2043z == null) {
            c2043z = new C2043z(interfaceC2027iC, c2023g, com.google.android.gms.common.d.n());
        }
        C0860j.m(c2013b, "ApiKey cannot be null");
        c2043z.f26690y.add(c2013b);
        c2023g.b(c2043z);
    }

    private final void v() {
        if (this.f26690y.isEmpty()) {
            return;
        }
        this.f26691z.b(this);
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void h() {
        super.h();
        v();
    }

    @Override // com.google.android.gms.common.api.internal.A0, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void j() {
        super.j();
        v();
    }

    @Override // com.google.android.gms.common.api.internal.A0, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void k() {
        super.k();
        this.f26691z.c(this);
    }

    @Override // com.google.android.gms.common.api.internal.A0
    protected final void m(com.google.android.gms.common.a aVar, int i10) {
        this.f26691z.F(aVar, i10);
    }

    @Override // com.google.android.gms.common.api.internal.A0
    protected final void n() {
        this.f26691z.G();
    }

    final p145j0.b t() {
        return this.f26690y;
    }
}
