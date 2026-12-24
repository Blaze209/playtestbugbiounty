package com.google.android.gms.auth.api.signin.internal;

import android.content.Context;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C2023g;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final O7.a f26463a = new O7.a("GoogleSignInCommon", new String[0]);

    public static L7.i a(L7.g gVar, Context context, boolean z10) {
        f26463a.a("Revoking access", new Object[0]);
        String strE = c.b(context).e();
        c(context);
        return z10 ? e.a(strE) : gVar.a(new j(gVar));
    }

    public static L7.i b(L7.g gVar, Context context, boolean z10) {
        f26463a.a("Signing out", new Object[0]);
        c(context);
        return z10 ? L7.j.b(Status.f26489y, gVar) : gVar.a(new i(gVar));
    }

    private static void c(Context context) {
        m.a(context).b();
        Iterator<L7.g> it = L7.g.b().iterator();
        while (it.hasNext()) {
            it.next().e();
        }
        C2023g.a();
    }
}
