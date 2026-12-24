package com.google.android.gms.fido.fido2;

import L7.f;
import Y7.r;
import android.app.Activity;
import android.app.PendingIntent;
import com.google.android.gms.common.api.internal.AbstractC2037t;
import com.google.android.gms.common.api.internal.C2011a;
import com.google.android.gms.common.api.internal.InterfaceC2034p;
import p044c8.b1;
import p044c8.c1;
import p044c8.e1;
import p213n8.AbstractC3022l;
import p213n8.C3023m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public class a extends f<L7.a.d.c> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final L7.a.g f26916k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final L7.a f26917l;

    static {
        L7.a.g gVar = new L7.a.g();
        f26916k = gVar;
        f26917l = new L7.a("Fido.FIDO2_API", new b1(), gVar);
    }

    @Deprecated
    public a(Activity activity) {
        super(activity, (L7.a<L7.a.d.c>) f26917l, L7.a.d.f5608b, new C2011a());
    }

    public AbstractC3022l<PendingIntent> B(final r rVar) {
        return l(AbstractC2037t.a().b(new InterfaceC2034p() { // from class: com.google.android.gms.fido.fido2.b
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.InterfaceC2034p
            public final void a(Object obj, Object obj2) {
                a aVar = this.f26918a;
                r rVar2 = rVar;
                ((e1) ((c1) obj).C()).o0(new zzf(aVar, (C3023m) obj2), rVar2);
            }
        }).e(5407).a());
    }
}
