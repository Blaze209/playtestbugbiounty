package com.google.android.gms.auth.api.signin;

import M7.C0859i;
import android.content.Context;
import com.google.android.gms.auth.api.signin.internal.l;
import com.google.android.gms.common.api.internal.C2011a;
import com.google.android.gms.dynamite.DynamiteModule;
import p213n8.AbstractC3022l;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class b extends L7.f<GoogleSignInOptions> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final f f26439k = new f(null);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static int f26440l = 1;

    b(Context context, GoogleSignInOptions googleSignInOptions) {
        super(context, F7.a.f2521b, googleSignInOptions, new L7.f.a.C0078a().c(new C2011a()).a());
    }

    private final synchronized int C() {
        int i10;
        try {
            i10 = f26440l;
            if (i10 == 1) {
                Context contextS = s();
                com.google.android.gms.common.d dVarN = com.google.android.gms.common.d.n();
                int iH = dVarN.h(contextS, 12451000);
                if (iH == 0) {
                    i10 = 4;
                    f26440l = 4;
                } else if (dVarN.b(contextS, iH, null) != null || DynamiteModule.a(contextS, "com.google.android.gms.auth.api.fallback") == 0) {
                    i10 = 2;
                    f26440l = 2;
                } else {
                    i10 = 3;
                    f26440l = 3;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return i10;
    }

    public AbstractC3022l<Void> B() {
        return C0859i.b(l.a(i(), s(), C() == 3));
    }

    public AbstractC3022l<Void> h() {
        return C0859i.b(l.b(i(), s(), C() == 3));
    }
}
