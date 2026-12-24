package com.google.android.gms.internal.p000authapi;

import G7.b;
import G7.c;
import G7.j;
import G7.k;
import G7.z;
import L7.a;
import L7.f;
import L7.g;
import M7.C0860j;
import N7.e;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.AbstractC2037t;
import com.google.android.gms.common.api.internal.C2023g;
import com.google.android.gms.common.api.internal.InterfaceC2034p;
import java.util.Iterator;
import p213n8.AbstractC3022l;
import p213n8.C3023m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class i extends f implements j {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final a.g f26953l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final a.AbstractC0076a f26954m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final a f26955n;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f26956k;

    static {
        a.g gVar = new a.g();
        f26953l = gVar;
        h hVar = new h();
        f26954m = hVar;
        f26955n = new a("Auth.Api.Identity.SignIn.API", hVar, gVar);
    }

    public i(Activity activity, z zVar) {
        super(activity, (a<z>) f26955n, zVar, f.a.f5621c);
        this.f26956k = l.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    final /* synthetic */ void B(j jVar, C3023m c3023m) {
        ((x) jVar.C()).F4(new zbam(this, c3023m), this.f26956k);
    }

    @Override // G7.j
    public final AbstractC3022l<c> a(b bVar) {
        C0860j.l(bVar);
        b.a aVarY = b.y(bVar);
        aVarY.h(this.f26956k);
        final b bVarA = aVarY.a();
        return l(AbstractC2037t.a().d(new com.google.android.gms.common.c("auth_api_credentials_begin_sign_in", 8L)).b(new InterfaceC2034p() { // from class: com.google.android.gms.internal.auth-api.f
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.InterfaceC2034p
            public final void a(Object obj, Object obj2) {
                ((x) ((j) obj).C()).o0(new zbal(this.f26949a, (C3023m) obj2), (b) C0860j.l(bVarA));
            }
        }).c(false).e(1553).a());
    }

    @Override // G7.j
    public final k c(Intent intent) throws L7.b {
        if (intent == null) {
            throw new L7.b(Status.f26483A);
        }
        Status status = (Status) e.b(intent, "status", Status.CREATOR);
        if (status == null) {
            throw new L7.b(Status.f26485C);
        }
        if (!status.t()) {
            throw new L7.b(status);
        }
        k kVar = (k) e.b(intent, "sign_in_credential", k.CREATOR);
        if (kVar != null) {
            return kVar;
        }
        throw new L7.b(Status.f26483A);
    }

    @Override // G7.j
    public final AbstractC3022l<PendingIntent> e(G7.e eVar) {
        C0860j.l(eVar);
        G7.e.a aVarW = G7.e.w(eVar);
        aVarW.f(this.f26956k);
        final G7.e eVarA = aVarW.a();
        return l(AbstractC2037t.a().d(k.f26963f).b(new InterfaceC2034p() { // from class: com.google.android.gms.internal.auth-api.g
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.InterfaceC2034p
            public final void a(Object obj, Object obj2) {
                ((x) ((j) obj).C()).E4(new zban(this.f26951a, (C3023m) obj2), (G7.e) C0860j.l(eVarA));
            }
        }).e(1555).a());
    }

    @Override // G7.j
    public final AbstractC3022l<Void> h() {
        s().getSharedPreferences("com.google.android.gms.signin", 0).edit().clear().apply();
        Iterator<g> it = g.b().iterator();
        while (it.hasNext()) {
            it.next().e();
        }
        C2023g.a();
        return p(AbstractC2037t.a().d(k.f26959b).b(new InterfaceC2034p() { // from class: com.google.android.gms.internal.auth-api.e
            @Override // com.google.android.gms.common.api.internal.InterfaceC2034p
            public final void a(Object obj, Object obj2) {
                this.f26948a.B((j) obj, (C3023m) obj2);
            }
        }).c(false).e(1554).a());
    }

    public i(Context context, z zVar) {
        super(context, (a<z>) f26955n, zVar, f.a.f5621c);
        this.f26956k = l.a();
    }
}
