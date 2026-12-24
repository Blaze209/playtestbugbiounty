package com.google.android.gms.auth.api.signin.internal;

import android.content.Context;
import android.os.Binder;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zbt extends zbo {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Context f26471q;

    public zbt(Context context) {
        this.f26471q = context;
    }

    private final void h0() {
        if (T7.o.a(this.f26471q, Binder.getCallingUid())) {
            return;
        }
        throw new SecurityException("Calling UID " + Binder.getCallingUid() + " is not Google Play services.");
    }

    @Override // com.google.android.gms.auth.api.signin.internal.n
    public final void G0() {
        h0();
        m.a(this.f26471q).b();
    }

    @Override // com.google.android.gms.auth.api.signin.internal.n
    public final void h1() {
        h0();
        c cVarB = c.b(this.f26471q);
        GoogleSignInAccount googleSignInAccountC = cVarB.c();
        GoogleSignInOptions googleSignInOptionsD = GoogleSignInOptions.f26408E;
        if (googleSignInAccountC != null) {
            googleSignInOptionsD = cVarB.d();
        }
        com.google.android.gms.auth.api.signin.b bVarA = com.google.android.gms.auth.api.signin.a.a(this.f26471q, googleSignInOptionsD);
        if (googleSignInAccountC != null) {
            bVarA.B();
        } else {
            bVarA.h();
        }
    }
}
