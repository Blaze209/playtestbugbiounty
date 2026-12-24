package com.google.android.gms.auth.api.signin.internal;

import M7.C0852b;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends com.google.android.gms.common.internal.c {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private final GoogleSignInOptions f26462b0;

    public h(Context context, Looper looper, C0852b c0852b, GoogleSignInOptions googleSignInOptions, L7.g.a aVar, L7.g.b bVar) {
        super(context, looper, 91, c0852b, aVar, bVar);
        GoogleSignInOptions.a aVar2 = googleSignInOptions != null ? new GoogleSignInOptions.a(googleSignInOptions) : new GoogleSignInOptions.a();
        aVar2.e(com.google.android.gms.internal.p000authapi.l.a());
        if (!c0852b.d().isEmpty()) {
            Iterator<Scope> it = c0852b.d().iterator();
            while (it.hasNext()) {
                aVar2.d(it.next(), new Scope[0]);
            }
        }
        this.f26462b0 = aVar2.a();
    }

    @Override // com.google.android.gms.common.internal.a
    protected final String D() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    @Override // com.google.android.gms.common.internal.a
    protected final String E() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }

    @Override // com.google.android.gms.common.internal.a
    protected final /* synthetic */ IInterface e(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof p ? (p) iInterfaceQueryLocalInterface : new p(iBinder);
    }

    public final GoogleSignInOptions k0() {
        return this.f26462b0;
    }

    @Override // com.google.android.gms.common.internal.a, L7.a.f
    public final int p() {
        return 12451000;
    }
}
