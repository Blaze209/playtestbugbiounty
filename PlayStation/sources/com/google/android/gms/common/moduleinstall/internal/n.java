package com.google.android.gms.common.moduleinstall.internal;

import M7.C0860j;
import android.content.Context;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.AbstractC2037t;
import com.google.android.gms.common.api.internal.C2028j;
import com.google.android.gms.common.api.internal.C2029k;
import com.google.android.gms.common.api.internal.C2033o;
import com.google.android.gms.common.api.internal.InterfaceC2034p;
import java.util.Arrays;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import p213n8.AbstractC3022l;
import p213n8.C3023m;
import p213n8.C3025o;
import p213n8.InterfaceC3021k;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class n extends L7.f implements P7.d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final L7.a.g f26856k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final L7.a.AbstractC0076a f26857l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final L7.a f26858m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f26859n = 0;

    static {
        L7.a.g gVar = new L7.a.g();
        f26856k = gVar;
        m mVar = new m();
        f26857l = mVar;
        f26858m = new L7.a("ModuleInstall.API", mVar, gVar);
    }

    public n(Context context) {
        super(context, (L7.a<L7.a.d.c>) f26858m, L7.a.d.f5608b, L7.f.a.f5621c);
    }

    static final a B(boolean z10, L7.h... hVarArr) {
        C0860j.m(hVarArr, "Requested APIs must not be null.");
        C0860j.b(hVarArr.length > 0, "Please provide at least one OptionalModuleApi.");
        for (L7.h hVar : hVarArr) {
            C0860j.m(hVar, "Requested API must not be null.");
        }
        return a.r(Arrays.asList(hVarArr), z10);
    }

    @Override // P7.d
    public final AbstractC3022l<P7.b> b(L7.h... hVarArr) {
        final a aVarB = B(false, hVarArr);
        if (aVarB.p().isEmpty()) {
            return C3025o.f(new P7.b(true, 0));
        }
        AbstractC2037t.a aVarA = AbstractC2037t.a();
        aVarA.d(Z7.j.f12801a);
        aVarA.e(27301);
        aVarA.c(false);
        aVarA.b(new InterfaceC2034p() { // from class: com.google.android.gms.common.moduleinstall.internal.k
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.InterfaceC2034p
            public final void a(Object obj, Object obj2) {
                ((f) ((o) obj).C()).E4(new zar(this.f26852a, (C3023m) obj2), aVarB);
            }
        });
        return l(aVarA.a());
    }

    @Override // P7.d
    public final AbstractC3022l<P7.g> f(P7.f fVar) {
        final a aVarI = a.i(fVar);
        final P7.a aVarB = fVar.b();
        Executor executorC = fVar.c();
        if (aVarI.p().isEmpty()) {
            return C3025o.f(new P7.g(0));
        }
        if (aVarB == null) {
            AbstractC2037t.a aVarA = AbstractC2037t.a();
            aVarA.d(Z7.j.f12801a);
            aVarA.c(true);
            aVarA.e(27304);
            aVarA.b(new InterfaceC2034p() { // from class: com.google.android.gms.common.moduleinstall.internal.l
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.google.android.gms.common.api.internal.InterfaceC2034p
                public final void a(Object obj, Object obj2) {
                    ((f) ((o) obj).C()).F4(new zat(this.f26854a, (C3023m) obj2), aVarI, null);
                }
            });
            return l(aVarA.a());
        }
        C0860j.l(aVarB);
        C2028j c2028jV = executorC == null ? v(aVarB, P7.a.class.getSimpleName()) : C2029k.b(aVarB, executorC, P7.a.class.getSimpleName());
        final zaab zaabVar = new zaab(c2028jV);
        final AtomicReference atomicReference = new AtomicReference();
        InterfaceC2034p interfaceC2034p = new InterfaceC2034p() { // from class: com.google.android.gms.common.moduleinstall.internal.h
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.InterfaceC2034p
            public final void a(Object obj, Object obj2) {
                ((f) ((o) obj).C()).F4(new zau(this.f26844a, atomicReference, (C3023m) obj2, aVarB), aVarI, zaabVar);
            }
        };
        InterfaceC2034p interfaceC2034p2 = new InterfaceC2034p() { // from class: com.google.android.gms.common.moduleinstall.internal.i
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.InterfaceC2034p
            public final void a(Object obj, Object obj2) {
                ((f) ((o) obj).C()).G4(new zav(this.f26849a, (C3023m) obj2), zaabVar);
            }
        };
        C2033o.a aVarA2 = C2033o.a();
        aVarA2.g(c2028jV);
        aVarA2.d(Z7.j.f12801a);
        aVarA2.c(true);
        aVarA2.b(interfaceC2034p);
        aVarA2.f(interfaceC2034p2);
        aVarA2.e(27305);
        return m(aVarA2.a()).q(new InterfaceC3021k() { // from class: com.google.android.gms.common.moduleinstall.internal.j
            @Override // p213n8.InterfaceC3021k
            public final AbstractC3022l a(Object obj) {
                int i10 = n.f26859n;
                AtomicReference atomicReference2 = atomicReference;
                return atomicReference2.get() != null ? C3025o.f((P7.g) atomicReference2.get()) : C3025o.e(new L7.b(Status.f26483A));
            }
        });
    }
}
