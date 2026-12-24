package androidx.media3.session;

import T8.AbstractC1093y;
import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p037c1.C1774a;
import p037c1.C1781h;

/* JADX INFO: renamed from: androidx.media3.session.a3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MediaLibraryServiceLegacyStub.java */
/* JADX INFO: loaded from: classes.dex */
class ServiceC1479a3 extends Z4 {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final C1575m3.f f19038F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final C1487b3 f19039G;

    /* JADX INFO: renamed from: androidx.media3.session.a3$b */
    /* JADX INFO: compiled from: MediaLibraryServiceLegacyStub.java */
    private final class b implements C1575m3.f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.media3.session.legacy.m.e f19041b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f19040a = new Object();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List<d> f19042c = new ArrayList();

        public b(androidx.media3.session.legacy.m.e eVar) {
            this.f19041b = eVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void G(C1575m3.g gVar, String str, Bundle bundle, androidx.media3.session.legacy.e.l<List<androidx.media3.session.legacy.c.i>> lVar) {
            synchronized (this.f19040a) {
                this.f19042c.add(new d(gVar, gVar.g(), str, bundle, lVar));
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                return p037c1.S.f(this.f19041b, ((b) obj).f19041b);
            }
            return false;
        }

        public int hashCode() {
            return p340w0.b.b(this.f19041b);
        }
    }

    /* JADX INFO: renamed from: androidx.media3.session.a3$c */
    /* JADX INFO: compiled from: MediaLibraryServiceLegacyStub.java */
    private final class c implements C1575m3.f {
        private c() {
        }
    }

    /* JADX INFO: renamed from: androidx.media3.session.a3$d */
    /* JADX INFO: compiled from: MediaLibraryServiceLegacyStub.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C1575m3.g f19045a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final androidx.media3.session.legacy.m.e f19046b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f19047c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Bundle f19048d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final androidx.media3.session.legacy.e.l<List<androidx.media3.session.legacy.c.i>> f19049e;

        public d(C1575m3.g gVar, androidx.media3.session.legacy.m.e eVar, String str, Bundle bundle, androidx.media3.session.legacy.e.l<List<androidx.media3.session.legacy.c.i>> lVar) {
            this.f19045a = gVar;
            this.f19046b = eVar;
            this.f19047c = str;
            this.f19048d = bundle;
            this.f19049e = lVar;
        }
    }

    public ServiceC1479a3(C1487b3 c1487b3) {
        super(c1487b3);
        this.f19039G = c1487b3;
        this.f19038F = new c();
    }

    private static <T> void Q(List<com.google.common.util.concurrent.q<T>> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (list.get(i10) != null) {
                list.get(i10).cancel(false);
            }
        }
    }

    private com.google.common.util.concurrent.e<C1603q<Z0.A>, androidx.media3.session.legacy.c.i> R() {
        return new com.google.common.util.concurrent.e() { // from class: androidx.media3.session.L2
            @Override // com.google.common.util.concurrent.e
            public final com.google.common.util.concurrent.q apply(Object obj) {
                return this.f18469a.Z((C1603q) obj);
            }
        };
    }

    private com.google.common.util.concurrent.e<C1603q<AbstractC1093y<Z0.A>>, List<androidx.media3.session.legacy.c.i>> S() {
        return new com.google.common.util.concurrent.e() { // from class: androidx.media3.session.Y2
            @Override // com.google.common.util.concurrent.e
            public final com.google.common.util.concurrent.q apply(Object obj) {
                return this.f18982a.c0((C1603q) obj);
            }
        };
    }

    private C1575m3.g U() {
        return w().k(d());
    }

    private void V(List<com.google.common.util.concurrent.q<Bitmap>> list, List<Z0.A> list2, com.google.common.util.concurrent.x<List<androidx.media3.session.legacy.c.i>> xVar) {
        Bitmap bitmap;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            com.google.common.util.concurrent.q<Bitmap> qVar = list.get(i10);
            if (qVar != null) {
                try {
                    bitmap = (Bitmap) com.google.common.util.concurrent.k.b(qVar);
                } catch (CancellationException | ExecutionException e10) {
                    p037c1.r.c("MLSLegacyStub", "Failed to get bitmap", e10);
                    bitmap = null;
                }
            } else {
                bitmap = null;
            }
            arrayList.add(C1579n.d(list2.get(i10), bitmap));
        }
        xVar.E(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void X(com.google.common.util.concurrent.x xVar, com.google.common.util.concurrent.q qVar) {
        if (xVar.isCancelled()) {
            qVar.cancel(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Y(com.google.common.util.concurrent.q qVar, com.google.common.util.concurrent.x xVar, Z0.A a10) {
        Bitmap bitmap;
        try {
            bitmap = (Bitmap) com.google.common.util.concurrent.k.b(qVar);
        } catch (CancellationException | ExecutionException e10) {
            p037c1.r.c("MLSLegacyStub", "failed to get bitmap", e10);
            bitmap = null;
        }
        xVar.E(C1579n.d(a10, bitmap));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ com.google.common.util.concurrent.q Z(C1603q c1603q) {
        V v10;
        C1774a.g(c1603q, "LibraryResult must not be null");
        final com.google.common.util.concurrent.x xVarI = com.google.common.util.concurrent.x.I();
        if (c1603q.f19760a != 0 || (v10 = c1603q.f19762c) == 0) {
            xVarI.E(null);
            return xVarI;
        }
        final Z0.A a10 = (Z0.A) v10;
        Z0.G g10 = a10.f11676e;
        if (g10.f11868k == null) {
            xVarI.E(C1579n.d(a10, null));
            return xVarI;
        }
        final com.google.common.util.concurrent.q<Bitmap> qVarB = this.f19039G.T().b(g10.f11868k);
        xVarI.d(new Runnable() { // from class: androidx.media3.session.N2
            @Override // java.lang.Runnable
            public final void run() {
                ServiceC1479a3.X(xVarI, qVarB);
            }
        }, com.google.common.util.concurrent.t.a());
        qVarB.d(new Runnable() { // from class: androidx.media3.session.O2
            @Override // java.lang.Runnable
            public final void run() {
                ServiceC1479a3.Y(qVarB, xVarI, a10);
            }
        }, com.google.common.util.concurrent.t.a());
        return xVarI;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a0(com.google.common.util.concurrent.x xVar, List list) {
        if (xVar.isCancelled()) {
            Q(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b0(AtomicInteger atomicInteger, AbstractC1093y abstractC1093y, List list, com.google.common.util.concurrent.x xVar) {
        if (atomicInteger.incrementAndGet() == abstractC1093y.size()) {
            V(list, abstractC1093y, xVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ com.google.common.util.concurrent.q c0(C1603q c1603q) {
        V v10;
        C1774a.g(c1603q, "LibraryResult must not be null");
        final com.google.common.util.concurrent.x xVarI = com.google.common.util.concurrent.x.I();
        if (c1603q.f19760a != 0 || (v10 = c1603q.f19762c) == 0) {
            xVarI.E(null);
            return xVarI;
        }
        final AbstractC1093y abstractC1093y = (AbstractC1093y) v10;
        if (abstractC1093y.isEmpty()) {
            xVarI.E(new ArrayList());
            return xVarI;
        }
        final ArrayList arrayList = new ArrayList();
        xVarI.d(new Runnable() { // from class: androidx.media3.session.P2
            @Override // java.lang.Runnable
            public final void run() {
                ServiceC1479a3.a0(xVarI, arrayList);
            }
        }, com.google.common.util.concurrent.t.a());
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        Runnable runnable = new Runnable() { // from class: androidx.media3.session.Q2
            @Override // java.lang.Runnable
            public final void run() {
                this.f18829q.b0(atomicInteger, abstractC1093y, arrayList, xVarI);
            }
        };
        for (int i10 = 0; i10 < abstractC1093y.size(); i10++) {
            Z0.G g10 = ((Z0.A) abstractC1093y.get(i10)).f11676e;
            if (g10.f11868k == null) {
                arrayList.add(null);
                runnable.run();
            } else {
                com.google.common.util.concurrent.q<Bitmap> qVarB = this.f19039G.T().b(g10.f11868k);
                arrayList.add(qVarB);
                qVarB.d(runnable, com.google.common.util.concurrent.t.a());
            }
        }
        return xVarI;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d0(String str, C1575m3.g gVar, androidx.media3.session.legacy.e.l lVar, Bundle bundle) {
        W6 w10 = new W6(str, Bundle.EMPTY);
        if (w().q(gVar, w10)) {
            n0(lVar, this.f19039G.J0(gVar, w10, bundle));
        } else {
            lVar.f(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e0(AtomicReference atomicReference, C1575m3.g gVar, J2 j10, C1781h c1781h) {
        atomicReference.set(this.f19039G.i1(gVar, j10));
        c1781h.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f0(C1575m3.g gVar, androidx.media3.session.legacy.e.l lVar, Bundle bundle, String str) {
        if (!w().p(gVar, 50003)) {
            lVar.g(null);
            return;
        }
        if (bundle != null) {
            bundle.setClassLoader(this.f19039G.U().getClassLoader());
            try {
                int i10 = bundle.getInt("android.media.browse.extra.PAGE");
                int i11 = bundle.getInt("android.media.browse.extra.PAGE_SIZE");
                if (i10 >= 0 && i11 > 0) {
                    p0(lVar, p037c1.S.K1(this.f19039G.g1(gVar, str, i10, i11, C1579n.t(this.f19039G.U(), bundle)), S()));
                    return;
                }
            } catch (BadParcelableException unused) {
            }
        }
        p0(lVar, p037c1.S.K1(this.f19039G.g1(gVar, str, 0, Integer.MAX_VALUE, null), S()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g0(C1575m3.g gVar, androidx.media3.session.legacy.e.l lVar, String str) {
        if (w().p(gVar, 50004)) {
            o0(lVar, p037c1.S.K1(this.f19039G.h1(gVar, str), R()));
        } else {
            lVar.g(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h0(C1575m3.g gVar, androidx.media3.session.legacy.e.l lVar, String str, Bundle bundle) {
        if (!w().p(gVar, 50005)) {
            lVar.g(null);
            return;
        }
        ((b) C1774a.j(gVar.c())).G(gVar, str, bundle, lVar);
        W(this.f19039G.k1(gVar, str, C1579n.t(this.f19039G.U(), bundle)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i0(C1575m3.g gVar, Bundle bundle, String str) {
        if (w().p(gVar, 50001)) {
            W(this.f19039G.l1(gVar, str, C1579n.t(this.f19039G.U(), bundle)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j0(C1575m3.g gVar, String str) {
        if (w().p(gVar, 50002)) {
            W(this.f19039G.m1(gVar, str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void k0(com.google.common.util.concurrent.q qVar, androidx.media3.session.legacy.e.l lVar) {
        try {
            lVar.g(((a7) C1774a.g((a7) qVar.get(), "SessionResult must not be null")).f19059b);
        } catch (InterruptedException | CancellationException | ExecutionException e10) {
            p037c1.r.j("MLSLegacyStub", "Custom action failed", e10);
            lVar.f(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void l0(com.google.common.util.concurrent.q qVar, androidx.media3.session.legacy.e.l lVar) {
        try {
            lVar.g((androidx.media3.session.legacy.c.i) qVar.get());
        } catch (InterruptedException | CancellationException | ExecutionException e10) {
            p037c1.r.j("MLSLegacyStub", "Library operation failed", e10);
            lVar.g(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void m0(com.google.common.util.concurrent.q qVar, androidx.media3.session.legacy.e.l lVar) {
        try {
            List list = (List) qVar.get();
            lVar.g(list == null ? null : K6.j(list, 262144));
        } catch (InterruptedException | CancellationException | ExecutionException e10) {
            p037c1.r.j("MLSLegacyStub", "Library operation failed", e10);
            lVar.g(null);
        }
    }

    private static void n0(final androidx.media3.session.legacy.e.l<Bundle> lVar, final com.google.common.util.concurrent.q<a7> qVar) {
        qVar.d(new Runnable() { // from class: androidx.media3.session.M2
            @Override // java.lang.Runnable
            public final void run() {
                ServiceC1479a3.k0(qVar, lVar);
            }
        }, com.google.common.util.concurrent.t.a());
    }

    private static void o0(final androidx.media3.session.legacy.e.l<androidx.media3.session.legacy.c.i> lVar, final com.google.common.util.concurrent.q<androidx.media3.session.legacy.c.i> qVar) {
        qVar.d(new Runnable() { // from class: androidx.media3.session.X2
            @Override // java.lang.Runnable
            public final void run() {
                ServiceC1479a3.l0(qVar, lVar);
            }
        }, com.google.common.util.concurrent.t.a());
    }

    private static void p0(final androidx.media3.session.legacy.e.l<List<androidx.media3.session.legacy.c.i>> lVar, final com.google.common.util.concurrent.q<List<androidx.media3.session.legacy.c.i>> qVar) {
        qVar.d(new Runnable() { // from class: androidx.media3.session.Z2
            @Override // java.lang.Runnable
            public final void run() {
                ServiceC1479a3.m0(qVar, lVar);
            }
        }, com.google.common.util.concurrent.t.a());
    }

    public C1575m3.f T() {
        return this.f19038F;
    }

    @Override // androidx.media3.session.legacy.e
    public void g(final String str, final Bundle bundle, final androidx.media3.session.legacy.e.l<Bundle> lVar) {
        final C1575m3.g gVarU = U();
        if (gVarU == null) {
            lVar.f(null);
        } else {
            lVar.a();
            p037c1.S.l1(this.f19039G.S(), new Runnable() { // from class: androidx.media3.session.S2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18859q.d0(str, gVarU, lVar, bundle);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.media3.session.Z4, androidx.media3.session.legacy.e
    public androidx.media3.session.legacy.e.C0244e h(String str, int i10, Bundle bundle) {
        final C1575m3.g gVarU;
        C1603q c1603q;
        if (super.h(str, i10, bundle) == null || (gVarU = U()) == null || !w().p(gVarU, 50000)) {
            return null;
        }
        final J2 j2T = C1579n.t(this.f19039G.U(), bundle);
        final AtomicReference atomicReference = new AtomicReference();
        final C1781h c1781h = new C1781h();
        p037c1.S.l1(this.f19039G.S(), new Runnable() { // from class: androidx.media3.session.K2
            @Override // java.lang.Runnable
            public final void run() {
                this.f18452q.e0(atomicReference, gVarU, j2T, c1781h);
            }
        });
        try {
            c1781h.a();
            c1603q = (C1603q) C1774a.g((C1603q) ((com.google.common.util.concurrent.q) atomicReference.get()).get(), "LibraryResult must not be null");
        } catch (InterruptedException | CancellationException | ExecutionException e10) {
            p037c1.r.e("MLSLegacyStub", "Couldn't get a result from onGetLibraryRoot", e10);
            c1603q = null;
        }
        if (c1603q == null || c1603q.f19760a != 0 || c1603q.f19762c == 0) {
            if (c1603q == null || c1603q.f19760a == 0) {
                return K6.f18464a;
            }
            return null;
        }
        J2 j10 = c1603q.f19764e;
        Bundle bundleV = j10 != null ? C1579n.V(j10) : new Bundle();
        ((Bundle) C1774a.f(bundleV)).putBoolean("android.media.browse.SEARCH_SUPPORTED", w().p(gVarU, 50005));
        return new androidx.media3.session.legacy.e.C0244e(((Z0.A) c1603q.f19762c).f11672a, bundleV);
    }

    @Override // androidx.media3.session.Z4, androidx.media3.session.legacy.e
    public void i(String str, androidx.media3.session.legacy.e.l<List<androidx.media3.session.legacy.c.i>> lVar) {
        j(str, lVar, null);
    }

    @Override // androidx.media3.session.legacy.e
    public void j(final String str, final androidx.media3.session.legacy.e.l<List<androidx.media3.session.legacy.c.i>> lVar, final Bundle bundle) {
        final C1575m3.g gVarU = U();
        if (gVarU == null) {
            lVar.g(null);
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            lVar.a();
            p037c1.S.l1(this.f19039G.S(), new Runnable() { // from class: androidx.media3.session.T2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18875q.f0(gVarU, lVar, bundle, str);
                }
            });
            return;
        }
        p037c1.r.i("MLSLegacyStub", "onLoadChildren(): Ignoring empty parentId from " + gVarU);
        lVar.g(null);
    }

    @Override // androidx.media3.session.legacy.e
    public void k(final String str, final androidx.media3.session.legacy.e.l<androidx.media3.session.legacy.c.i> lVar) {
        final C1575m3.g gVarU = U();
        if (gVarU == null) {
            lVar.g(null);
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            lVar.a();
            p037c1.S.l1(this.f19039G.S(), new Runnable() { // from class: androidx.media3.session.U2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18910q.g0(gVarU, lVar, str);
                }
            });
            return;
        }
        p037c1.r.i("MLSLegacyStub", "Ignoring empty itemId from " + gVarU);
        lVar.g(null);
    }

    @Override // androidx.media3.session.legacy.e
    public void l(final String str, final Bundle bundle, final androidx.media3.session.legacy.e.l<List<androidx.media3.session.legacy.c.i>> lVar) {
        final C1575m3.g gVarU = U();
        if (gVarU == null) {
            lVar.g(null);
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            if (gVarU.c() instanceof b) {
                lVar.a();
                p037c1.S.l1(this.f19039G.S(), new Runnable() { // from class: androidx.media3.session.V2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f18926q.h0(gVarU, lVar, str, bundle);
                    }
                });
                return;
            }
            return;
        }
        p037c1.r.i("MLSLegacyStub", "Ignoring empty query from " + gVarU);
        lVar.g(null);
    }

    @Override // androidx.media3.session.legacy.e
    @SuppressLint({"RestrictedApi"})
    public void m(final String str, final Bundle bundle) {
        final C1575m3.g gVarU = U();
        if (gVarU == null) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            p037c1.S.l1(this.f19039G.S(), new Runnable() { // from class: androidx.media3.session.R2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18842q.i0(gVarU, bundle, str);
                }
            });
            return;
        }
        p037c1.r.i("MLSLegacyStub", "onSubscribe(): Ignoring empty id from " + gVarU);
    }

    @Override // androidx.media3.session.legacy.e
    @SuppressLint({"RestrictedApi"})
    public void n(final String str) {
        final C1575m3.g gVarU = U();
        if (gVarU == null) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            p037c1.S.l1(this.f19039G.S(), new Runnable() { // from class: androidx.media3.session.W2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18946q.j0(gVarU, str);
                }
            });
            return;
        }
        p037c1.r.i("MLSLegacyStub", "onUnsubscribe(): Ignoring empty id from " + gVarU);
    }

    @Override // androidx.media3.session.Z4
    public C1575m3.g v(androidx.media3.session.legacy.m.e eVar, Bundle bundle) {
        return new C1575m3.g(eVar, 0, 0, x().b(eVar), new b(eVar), bundle);
    }

    private static <T> void W(Future<T> future) {
    }
}
