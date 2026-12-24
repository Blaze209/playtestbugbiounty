package com.google.android.gms.internal.auth;

import M7.C0852b;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.api.internal.InterfaceC2021f;
import com.google.android.gms.common.api.internal.InterfaceC2031m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
/* JADX INFO: loaded from: classes2.dex */
final class o extends com.google.android.gms.common.internal.c {
    o(Context context, Looper looper, C0852b c0852b, InterfaceC2021f interfaceC2021f, InterfaceC2031m interfaceC2031m) {
        super(context, looper, 224, c0852b, interfaceC2021f, interfaceC2031m);
    }

    @Override // com.google.android.gms.common.internal.a
    protected final String D() {
        return "com.google.android.gms.auth.account.data.IGoogleAuthService";
    }

    @Override // com.google.android.gms.common.internal.a
    protected final String E() {
        return "com.google.android.gms.auth.account.authapi.START";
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
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.account.data.IGoogleAuthService");
        return iInterfaceQueryLocalInterface instanceof s ? (s) iInterfaceQueryLocalInterface : new s(iBinder);
    }

    @Override // com.google.android.gms.common.internal.a, L7.a.f
    public final void j(String str) {
        Log.w("GoogleAuthSvcClientImpl", "GoogleAuthServiceClientImpl disconnected with reason: ".concat(String.valueOf(str)));
        super.j(str);
    }

    @Override // com.google.android.gms.common.internal.a, L7.a.f
    public final int p() {
        return 17895000;
    }

    @Override // com.google.android.gms.common.internal.a
    public final com.google.android.gms.common.c[] u() {
        return new com.google.android.gms.common.c[]{D7.f.f1630l, D7.f.f1629k, D7.f.f1619a};
    }
}
