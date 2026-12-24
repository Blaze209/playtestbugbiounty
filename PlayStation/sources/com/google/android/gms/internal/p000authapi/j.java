package com.google.android.gms.internal.p000authapi;

import G7.z;
import M7.C0852b;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.internal.InterfaceC2021f;
import com.google.android.gms.common.api.internal.InterfaceC2031m;
import com.google.android.gms.common.internal.c;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class j extends c {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private final Bundle f26957b0;

    public j(Context context, Looper looper, z zVar, C0852b c0852b, InterfaceC2021f interfaceC2021f, InterfaceC2031m interfaceC2031m) {
        super(context, looper, 212, c0852b, interfaceC2021f, interfaceC2031m);
        this.f26957b0 = new Bundle();
    }

    @Override // com.google.android.gms.common.internal.a
    protected final String D() {
        return "com.google.android.gms.auth.api.identity.internal.ISignInService";
    }

    @Override // com.google.android.gms.common.internal.a
    protected final String E() {
        return "com.google.android.gms.auth.api.identity.service.signin.START";
    }

    @Override // com.google.android.gms.common.internal.a
    protected final boolean H() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.a
    public final boolean Q() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.a
    protected final /* synthetic */ IInterface e(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.identity.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof x ? (x) iInterfaceQueryLocalInterface : new x(iBinder);
    }

    @Override // com.google.android.gms.common.internal.a, L7.a.f
    public final int p() {
        return 17895000;
    }

    @Override // com.google.android.gms.common.internal.a
    public final com.google.android.gms.common.c[] u() {
        return k.f26967j;
    }

    @Override // com.google.android.gms.common.internal.a
    protected final Bundle z() {
        return this.f26957b0;
    }
}
