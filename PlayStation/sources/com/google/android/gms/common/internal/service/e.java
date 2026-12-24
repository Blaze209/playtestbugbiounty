package com.google.android.gms.common.internal.service;

import M7.C0864n;
import M7.C0867q;
import M7.InterfaceC0866p;
import android.content.Context;
import com.google.android.gms.common.api.internal.AbstractC2037t;
import com.google.android.gms.common.api.internal.InterfaceC2034p;
import p213n8.AbstractC3022l;
import p213n8.C3023m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends L7.f implements InterfaceC0866p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final L7.a.g f26805k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final L7.a.AbstractC0076a f26806l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final L7.a f26807m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f26808n = 0;

    static {
        L7.a.g gVar = new L7.a.g();
        f26805k = gVar;
        d dVar = new d();
        f26806l = dVar;
        f26807m = new L7.a("ClientTelemetry.API", dVar, gVar);
    }

    public e(Context context, C0867q c0867q) {
        super(context, (L7.a<C0867q>) f26807m, c0867q, L7.f.a.f5621c);
    }

    @Override // M7.InterfaceC0866p
    public final AbstractC3022l<Void> g(final C0864n c0864n) {
        AbstractC2037t.a aVarA = AbstractC2037t.a();
        aVarA.d(Z7.e.f12797a);
        aVarA.c(false);
        aVarA.b(new InterfaceC2034p() { // from class: com.google.android.gms.common.internal.service.c
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.InterfaceC2034p
            public final void a(Object obj, Object obj2) {
                int i10 = e.f26808n;
                ((a) ((f) obj).C()).E4(c0864n);
                ((C3023m) obj2).c(null);
            }
        });
        return k(aVarA.a());
    }
}
