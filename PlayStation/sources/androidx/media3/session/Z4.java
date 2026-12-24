package androidx.media3.session;

import android.os.Bundle;
import androidx.media3.session.legacy.MediaSessionCompat;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import p037c1.C1781h;

/* JADX INFO: compiled from: MediaSessionServiceLegacyStub.java */
/* JADX INFO: loaded from: classes.dex */
class Z4 extends androidx.media3.session.legacy.e {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final androidx.media3.session.legacy.m f19003C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final L3 f19004D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final C1523g<androidx.media3.session.legacy.m.e> f19005E;

    public Z4(L3 l10) {
        this.f19003C = androidx.media3.session.legacy.m.a(l10.U());
        this.f19004D = l10;
        this.f19005E = new C1523g<>(l10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(AtomicReference atomicReference, C1575m3.g gVar, C1781h c1781h) {
        atomicReference.set(this.f19004D.I0(gVar));
        c1781h.e();
    }

    @Override // androidx.media3.session.legacy.e
    public androidx.media3.session.legacy.e.C0244e h(String str, int i10, Bundle bundle) {
        androidx.media3.session.legacy.m.e eVarD = d();
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        final C1575m3.g gVarV = v(eVarD, bundle);
        final AtomicReference atomicReference = new AtomicReference();
        final C1781h c1781h = new C1781h();
        p037c1.S.l1(this.f19004D.S(), new Runnable() { // from class: androidx.media3.session.Y4
            @Override // java.lang.Runnable
            public final void run() {
                this.f18984q.z(atomicReference, gVarV, c1781h);
            }
        });
        try {
            c1781h.a();
            C1575m3.e eVar = (C1575m3.e) atomicReference.get();
            if (!eVar.f19651a) {
                return null;
            }
            this.f19005E.e(eVarD, gVarV, eVar.f19652b, eVar.f19653c);
            return K6.f18464a;
        } catch (InterruptedException e10) {
            p037c1.r.e("MSSLegacyStub", "Couldn't get a result from onConnect", e10);
            return null;
        }
    }

    @Override // androidx.media3.session.legacy.e
    public void i(String str, androidx.media3.session.legacy.e.l<List<androidx.media3.session.legacy.c.i>> lVar) {
        lVar.g(null);
    }

    public C1575m3.g v(androidx.media3.session.legacy.m.e eVar, Bundle bundle) {
        return new C1575m3.g(eVar, 0, 0, this.f19003C.b(eVar), null, bundle);
    }

    public final C1523g<androidx.media3.session.legacy.m.e> w() {
        return this.f19005E;
    }

    public final androidx.media3.session.legacy.m x() {
        return this.f19003C;
    }

    public void y(MediaSessionCompat.j jVar) {
        c(this.f19004D.U());
        onCreate();
        t(jVar);
    }
}
