package com.google.android.gms.internal.auth;

import M7.C0852b;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.text.TextUtils;
import com.google.android.gms.common.api.internal.InterfaceC2021f;
import com.google.android.gms.common.api.internal.InterfaceC2031m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends com.google.android.gms.common.internal.c {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private final Bundle f26989b0;

    public g(Context context, Looper looper, C0852b c0852b, F7.c cVar, InterfaceC2021f interfaceC2021f, InterfaceC2031m interfaceC2031m) {
        super(context, looper, 16, c0852b, interfaceC2021f, interfaceC2031m);
        this.f26989b0 = cVar == null ? new Bundle() : cVar.a();
    }

    @Override // com.google.android.gms.common.internal.a
    protected final String D() {
        return "com.google.android.gms.auth.api.internal.IAuthService";
    }

    @Override // com.google.android.gms.common.internal.a
    protected final String E() {
        return "com.google.android.gms.auth.service.START";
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
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.internal.IAuthService");
        return iInterfaceQueryLocalInterface instanceof i ? (i) iInterfaceQueryLocalInterface : new i(iBinder);
    }

    @Override // com.google.android.gms.common.internal.a, L7.a.f
    public final int p() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.a, L7.a.f
    public final boolean s() {
        C0852b c0852bH0 = h0();
        return (TextUtils.isEmpty(c0852bH0.b()) || c0852bH0.e(F7.b.f2528a).isEmpty()) ? false : true;
    }

    @Override // com.google.android.gms.common.internal.a
    protected final Bundle z() {
        return this.f26989b0;
    }
}
