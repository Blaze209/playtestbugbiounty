package com.google.android.gms.internal.p000authapi;

import F7.f;
import F7.g;
import M7.C0852b;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.internal.c;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class n extends c {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private final g f26969b0;

    public n(Context context, Looper looper, C0852b c0852b, g gVar, L7.g.a aVar, L7.g.b bVar) {
        super(context, looper, 68, c0852b, aVar, bVar);
        f fVar = new f(gVar == null ? g.f2536w : gVar);
        fVar.a(l.a());
        this.f26969b0 = new g(fVar);
    }

    @Override // com.google.android.gms.common.internal.a
    protected final String D() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    @Override // com.google.android.gms.common.internal.a
    protected final String E() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }

    @Override // com.google.android.gms.common.internal.a
    protected final /* synthetic */ IInterface e(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        return iInterfaceQueryLocalInterface instanceof o ? (o) iInterfaceQueryLocalInterface : new o(iBinder);
    }

    @Override // com.google.android.gms.common.internal.a, L7.a.f
    public final int p() {
        return 12800000;
    }

    @Override // com.google.android.gms.common.internal.a
    protected final Bundle z() {
        return this.f26969b0.a();
    }
}
