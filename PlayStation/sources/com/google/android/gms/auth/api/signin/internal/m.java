package com.google.android.gms.auth.api.signin.internal;

import android.content.Context;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static m f26464d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final c f26465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    GoogleSignInAccount f26466b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    GoogleSignInOptions f26467c;

    private m(Context context) {
        c cVarB = c.b(context);
        this.f26465a = cVarB;
        this.f26466b = cVarB.c();
        this.f26467c = cVarB.d();
    }

    public static synchronized m a(Context context) {
        return d(context.getApplicationContext());
    }

    private static synchronized m d(Context context) {
        m mVar = f26464d;
        if (mVar != null) {
            return mVar;
        }
        m mVar2 = new m(context);
        f26464d = mVar2;
        return mVar2;
    }

    public final synchronized void b() {
        this.f26465a.a();
        this.f26466b = null;
        this.f26467c = null;
    }

    public final synchronized void c(GoogleSignInOptions googleSignInOptions, GoogleSignInAccount googleSignInAccount) {
        this.f26465a.f(googleSignInAccount, googleSignInOptions);
        this.f26466b = googleSignInAccount;
        this.f26467c = googleSignInOptions;
    }
}
