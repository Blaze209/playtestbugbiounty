package com.google.android.gms.common.api.internal;

import android.app.Activity;
import com.google.android.gms.common.api.Status;
import java.util.concurrent.CancellationException;
import p213n8.AbstractC3022l;
import p213n8.C3023m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class Y extends A0 {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private C3023m f26572y;

    private Y(InterfaceC2027i interfaceC2027i) {
        super(interfaceC2027i, com.google.android.gms.common.d.n());
        this.f26572y = new C3023m();
        this.f26541q.a("GmsAvailabilityHelper", this);
    }

    public static Y t(Activity activity) {
        InterfaceC2027i interfaceC2027iC = LifecycleCallback.c(activity);
        Y y10 = (Y) interfaceC2027iC.g("GmsAvailabilityHelper", Y.class);
        if (y10 == null) {
            return new Y(interfaceC2027iC);
        }
        if (y10.f26572y.a().n()) {
            y10.f26572y = new C3023m();
        }
        return y10;
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void g() {
        super.g();
        this.f26572y.d(new CancellationException("Host activity was destroyed before Google Play services could be made available."));
    }

    @Override // com.google.android.gms.common.api.internal.A0
    protected final void m(com.google.android.gms.common.a aVar, int i10) {
        String strP = aVar.p();
        if (strP == null) {
            strP = "Error connecting to Google Play services";
        }
        this.f26572y.b(new L7.b(new Status(aVar, strP, aVar.i())));
    }

    @Override // com.google.android.gms.common.api.internal.A0
    protected final void n() {
        Activity activityH = this.f26541q.h();
        if (activityH == null) {
            this.f26572y.d(new L7.b(new Status(8)));
            return;
        }
        int iG = this.f26500x.g(activityH);
        if (iG == 0) {
            this.f26572y.e(null);
        } else {
            if (this.f26572y.a().n()) {
                return;
            }
            s(new com.google.android.gms.common.a(iG, null), 0);
        }
    }

    public final AbstractC3022l u() {
        return this.f26572y.a();
    }
}
