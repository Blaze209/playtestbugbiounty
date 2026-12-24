package com.google.android.gms.internal.p000authapi;

import G7.h;
import G7.i;
import G7.p;
import L7.a;
import L7.f;
import M7.C0860j;
import android.app.Activity;
import com.google.android.gms.common.api.internal.AbstractC2037t;
import com.google.android.gms.common.api.internal.InterfaceC2034p;
import p213n8.AbstractC3022l;
import p213n8.C3023m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends f implements G7.d {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final a.g f26944l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final a.AbstractC0076a f26945m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final a f26946n;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f26947k;

    static {
        a.g gVar = new a.g();
        f26944l = gVar;
        c cVar = new c();
        f26945m = cVar;
        f26946n = new a("Auth.Api.Identity.CredentialSaving.API", cVar, gVar);
    }

    public d(Activity activity, p pVar) {
        super(activity, (a<p>) f26946n, pVar, f.a.f5621c);
        this.f26947k = l.a();
    }

    @Override // G7.d
    public final AbstractC3022l<i> d(h hVar) {
        C0860j.l(hVar);
        h.a aVarR = h.r(hVar);
        aVarR.c(this.f26947k);
        final h hVarA = aVarR.a();
        return l(AbstractC2037t.a().d(k.f26962e).b(new InterfaceC2034p() { // from class: com.google.android.gms.internal.auth-api.b
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.InterfaceC2034p
            public final void a(Object obj, Object obj2) {
                ((s) ((p) obj).C()).o0(new zbae(this.f26942a, (C3023m) obj2), (h) C0860j.l(hVarA));
            }
        }).c(false).e(1536).a());
    }
}
