package androidx.media3.session;

import T8.AbstractC1090v;
import T8.AbstractC1093y;
import Z0.C1259c;
import android.app.PendingIntent;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.Surface;
import androidx.media3.common.BundleListRetriever;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import p037c1.C1774a;
import p037c1.C1777d;
import p037c1.InterfaceC1782i;

/* JADX INFO: loaded from: classes.dex */
final class MediaSessionStub extends IMediaSession.Stub {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final WeakReference<L3> f18545q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final androidx.media3.session.legacy.m f18546u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final C1523g<IBinder> f18547v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Set<C1575m3.g> f18548w = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private AbstractC1090v<Z0.a0, String> f18549x = AbstractC1090v.p();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f18550y;

    static final class a implements C1575m3.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final IMediaController f18551a;

        public a(IMediaController iMediaController) {
            this.f18551a = iMediaController;
        }

        @Override // androidx.media3.session.C1575m3.f
        public void A(int i10) {
            this.f18551a.A(i10);
        }

        public IBinder F() {
            return this.f18551a.asBinder();
        }

        @Override // androidx.media3.session.C1575m3.f
        public void b(int i10, PlayerInfo playerInfo, Z0.N.b bVar, boolean z10, boolean z11, int i11) {
            C1774a.h(i11 != 0);
            boolean z12 = z10 || !bVar.c(17);
            boolean z13 = z11 || !bVar.c(30);
            if (i11 < 2) {
                this.f18551a.d4(i10, playerInfo.A(bVar, z10, true).E(i11), z12);
            } else {
                PlayerInfo playerInfoA = playerInfo.A(bVar, z10, z11);
                this.f18551a.d2(i10, this.f18551a instanceof MediaControllerStub ? playerInfoA.F() : playerInfoA.E(i11), new PlayerInfo.c(z12, z13).b());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != a.class) {
                return false;
            }
            return p037c1.S.f(F(), ((a) obj).F());
        }

        @Override // androidx.media3.session.C1575m3.f
        public void h(int i10, Z0.N.b bVar) {
            this.f18551a.O1(i10, bVar.h());
        }

        public int hashCode() {
            return p340w0.b.b(F());
        }

        @Override // androidx.media3.session.C1575m3.f
        public void m(int i10, C1603q<?> c1603q) {
            this.f18551a.u2(i10, c1603q.g());
        }

        @Override // androidx.media3.session.C1575m3.f
        public void q(int i10, Z6 z10, boolean z11, boolean z12, int i11) {
            this.f18551a.R1(i10, z10.a(z11, z12).c(i11));
        }

        @Override // androidx.media3.session.C1575m3.f
        public void v(int i10) {
            this.f18551a.v(i10);
        }

        @Override // androidx.media3.session.C1575m3.f
        public void x(int i10, a7 a7Var) {
            this.f18551a.A4(i10, a7Var.b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface b {
        void a(N6 n10, C1575m3.g gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface c {
        void a(N6 n10, C1575m3.g gVar, List<Z0.A> list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface d {
        void a(N6 n10, C1575m3.i iVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface e<T, K extends L3> {
        T a(K k10, C1575m3.g gVar, int i10);
    }

    public MediaSessionStub(L3 l10) {
        this.f18545q = new WeakReference<>(l10);
        this.f18546u = androidx.media3.session.legacy.m.a(l10.U());
        this.f18547v = new C1523g<>(l10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.q A6(e eVar, final c cVar, final L3 l10, final C1575m3.g gVar, int i10) {
        return l10.l0() ? com.google.common.util.concurrent.k.d(new a7(-100)) : p037c1.S.K1((com.google.common.util.concurrent.q) eVar.a(l10, gVar, i10), new com.google.common.util.concurrent.e() { // from class: androidx.media3.session.w6
            @Override // com.google.common.util.concurrent.e
            public final com.google.common.util.concurrent.q apply(Object obj) {
                return MediaSessionStub.z6(l10, gVar, cVar, (List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.q A7(String str, J2 j10, C1487b3 c1487b3, C1575m3.g gVar, int i10) {
        return c1487b3.l1(gVar, str, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void B6(L3 l10, d dVar, C1575m3.i iVar) {
        if (l10.l0()) {
            return;
        }
        dVar.a(l10.a0(), iVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.q B7(String str, C1487b3 c1487b3, C1575m3.g gVar, int i10) {
        return c1487b3.m1(gVar, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.q C6(final L3 l10, C1575m3.g gVar, final d dVar, final C1575m3.i iVar) {
        return p037c1.S.m1(l10.S(), l10.I(gVar, new Runnable() { // from class: androidx.media3.session.D6
            @Override // java.lang.Runnable
            public final void run() {
                MediaSessionStub.B6(l10, dVar, iVar);
            }
        }), new a7(0));
    }

    private int C7(C1575m3.g gVar, N6 n10, int i10) {
        return (n10.S0(17) && !this.f18547v.o(gVar, 17) && this.f18547v.o(gVar, 16)) ? i10 + n10.n0() : i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.q D6(e eVar, final d dVar, final L3 l10, final C1575m3.g gVar, int i10) {
        return l10.l0() ? com.google.common.util.concurrent.k.d(new a7(-100)) : p037c1.S.K1((com.google.common.util.concurrent.q) eVar.a(l10, gVar, i10), new com.google.common.util.concurrent.e() { // from class: androidx.media3.session.v6
            @Override // com.google.common.util.concurrent.e
            public final com.google.common.util.concurrent.q apply(Object obj) {
                return MediaSessionStub.C6(l10, gVar, dVar, (C1575m3.i) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void E6(L3 l10, com.google.common.util.concurrent.x xVar, InterfaceC1782i interfaceC1782i, com.google.common.util.concurrent.q qVar) {
        if (l10.l0()) {
            xVar.E(null);
            return;
        }
        try {
            interfaceC1782i.accept(qVar);
            xVar.E(null);
        } catch (Throwable th) {
            xVar.F(th);
        }
    }

    private <K extends L3> void F7(IMediaController iMediaController, int i10, int i11, e<com.google.common.util.concurrent.q<Void>, K> eVar) {
        C1575m3.g gVarK = this.f18547v.k(iMediaController.asBinder());
        if (gVarK != null) {
            G7(gVarK, i10, i11, eVar);
        }
    }

    private <K extends L3> void G7(final C1575m3.g gVar, final int i10, final int i11, final e<com.google.common.util.concurrent.q<Void>, K> eVar) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final L3 l10 = this.f18545q.get();
            if (l10 != null && !l10.l0()) {
                p037c1.S.l1(l10.S(), new Runnable() { // from class: androidx.media3.session.n6
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f19726q.N6(gVar, i11, i10, l10, eVar);
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.q J6(W6 w10, Bundle bundle, L3 l10, C1575m3.g gVar, int i10) {
        return l10.J0(gVar, w10, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K6(C1575m3.g gVar, N6 n10) {
        L3 l10 = this.f18545q.get();
        if (l10 == null || l10.l0()) {
            return;
        }
        l10.h0(gVar, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.q M6(e eVar, L3 l10, C1575m3.g gVar, int i10) {
        return (com.google.common.util.concurrent.q) eVar.a(l10, gVar, i10);
    }

    private static void M7(C1575m3.g gVar, int i10, C1603q<?> c1603q) {
        try {
            ((C1575m3.f) C1774a.j(gVar.c())).m(i10, c1603q);
        } catch (RemoteException e10) {
            p037c1.r.j("MediaSessionStub", "Failed to send result to browser " + gVar, e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N6(final C1575m3.g gVar, int i10, final int i11, final L3 l10, final e eVar) {
        if (!this.f18547v.o(gVar, i10)) {
            O7(gVar, i11, new a7(-4));
            return;
        }
        int iP0 = l10.P0(gVar, i10);
        if (iP0 != 0) {
            O7(gVar, i11, new a7(iP0));
        } else if (i10 != 27) {
            this.f18547v.f(gVar, i10, new C1523g.a() { // from class: androidx.media3.session.A6
                @Override // androidx.media3.session.C1523g.a
                public final com.google.common.util.concurrent.q run() {
                    return MediaSessionStub.M6(eVar, l10, gVar, i11);
                }
            });
        } else {
            l10.I(gVar, new Runnable() { // from class: androidx.media3.session.x6
                @Override // java.lang.Runnable
                public final void run() {
                    eVar.a(l10, gVar, i11);
                }
            }).run();
            this.f18547v.f(gVar, i10, new C1523g.a() { // from class: androidx.media3.session.y6
                @Override // androidx.media3.session.C1523g.a
                public final com.google.common.util.concurrent.q run() {
                    return com.google.common.util.concurrent.k.e();
                }
            });
        }
    }

    private static <V, K extends C1487b3> e<com.google.common.util.concurrent.q<Void>, K> N7(final e<com.google.common.util.concurrent.q<C1603q<V>>, K> eVar) {
        return new e() { // from class: androidx.media3.session.r6
            @Override // androidx.media3.session.MediaSessionStub.e
            public final Object a(L3 l10, C1575m3.g gVar, int i10) {
                return MediaSessionStub.b7(eVar, (C1487b3) l10, gVar, i10);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O6(IMediaController iMediaController) {
        this.f18547v.w(iMediaController.asBinder());
    }

    private static void O7(C1575m3.g gVar, int i10, a7 a7Var) {
        try {
            ((C1575m3.f) C1774a.j(gVar.c())).x(i10, a7Var);
        } catch (RemoteException e10) {
            p037c1.r.j("MediaSessionStub", "Failed to send result to controller " + gVar, e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P6(int i10, N6 n10, C1575m3.g gVar) {
        n10.T(C7(gVar, n10, i10));
    }

    private static <K extends L3> e<com.google.common.util.concurrent.q<Void>, K> P7(final b bVar) {
        return new e() { // from class: androidx.media3.session.l6
            @Override // androidx.media3.session.MediaSessionStub.e
            public final Object a(L3 l10, C1575m3.g gVar, int i10) {
                return MediaSessionStub.d7(bVar, l10, gVar, i10);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q6(int i10, int i11, N6 n10, C1575m3.g gVar) {
        n10.U(C7(gVar, n10, i10), C7(gVar, n10, i11));
    }

    private static <K extends L3> e<com.google.common.util.concurrent.q<Void>, K> Q7(final InterfaceC1782i<N6> interfaceC1782i) {
        return P7(new b() { // from class: androidx.media3.session.q6
            @Override // androidx.media3.session.MediaSessionStub.b
            public final void a(N6 n10, C1575m3.g gVar) {
                interfaceC1782i.accept(n10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.q R6(Z0.A a10, L3 l10, C1575m3.g gVar, int i10) {
        return l10.H0(gVar, AbstractC1093y.A(a10));
    }

    private static <K extends L3> e<com.google.common.util.concurrent.q<Void>, K> R7(final e<com.google.common.util.concurrent.q<a7>, K> eVar) {
        return new e() { // from class: androidx.media3.session.s6
            @Override // androidx.media3.session.MediaSessionStub.e
            public final Object a(L3 l10, C1575m3.g gVar, int i10) {
                return MediaSessionStub.f7(eVar, l10, gVar, i10);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S6(int i10, N6 n10, C1575m3.g gVar, List list) {
        if (list.size() == 1) {
            n10.H0(C7(gVar, n10, i10), (Z0.A) list.get(0));
        } else {
            n10.S(C7(gVar, n10, i10), C7(gVar, n10, i10 + 1), list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.q T6(AbstractC1093y abstractC1093y, L3 l10, C1575m3.g gVar, int i10) {
        return l10.H0(gVar, abstractC1093y);
    }

    private Z0.d0 T7(Z0.d0 d0Var) {
        if (d0Var.f12135A.isEmpty()) {
            return d0Var;
        }
        Z0.d0.c cVarE = d0Var.F().E();
        T8.e0<Z0.b0> it = d0Var.f12135A.values().iterator();
        while (it.hasNext()) {
            Z0.b0 next = it.next();
            Z0.a0 a0Var = this.f18549x.o().get(next.f12082a.f12076b);
            if (a0Var == null || next.f12082a.f12075a != a0Var.f12075a) {
                cVarE.C(next);
            } else {
                cVarE.C(new Z0.b0(a0Var, next.f12083b));
            }
        }
        return cVarE.D();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U6(int i10, int i11, N6 n10, C1575m3.g gVar, List list) {
        n10.S(C7(gVar, n10, i10), C7(gVar, n10, i11), list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.q V6(String str, J2 j10, C1487b3 c1487b3, C1575m3.g gVar, int i10) {
        return c1487b3.k1(gVar, str, j10);
    }

    private <K extends L3> void Y5(IMediaController iMediaController, int i10, int i11, e<com.google.common.util.concurrent.q<Void>, K> eVar) {
        Z5(iMediaController, i10, null, i11, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y6(int i10, N6 n10, C1575m3.g gVar) {
        n10.Z(C7(gVar, n10, i10));
    }

    private <K extends L3> void Z5(IMediaController iMediaController, final int i10, final W6 w10, final int i11, final e<com.google.common.util.concurrent.q<Void>, K> eVar) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final L3 l10 = this.f18545q.get();
            if (l10 != null && !l10.l0()) {
                final C1575m3.g gVarK = this.f18547v.k(iMediaController.asBinder());
                if (gVarK == null) {
                    return;
                }
                p037c1.S.l1(l10.S(), new Runnable() { // from class: androidx.media3.session.m6
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f19674q.s6(gVarK, w10, i10, i11, eVar, l10);
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z6(int i10, long j10, N6 n10, C1575m3.g gVar) {
        n10.t(C7(gVar, n10, i10), j10);
    }

    private <K extends L3> void a6(IMediaController iMediaController, int i10, W6 w10, e<com.google.common.util.concurrent.q<Void>, K> eVar) {
        Z5(iMediaController, i10, w10, 0, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void a7(C1575m3.g gVar, int i10, com.google.common.util.concurrent.q qVar) {
        C1603q c1603qC;
        try {
            c1603qC = (C1603q) C1774a.g((C1603q) qVar.get(), "LibraryResult must not be null");
        } catch (InterruptedException e10) {
            e = e10;
            p037c1.r.j("MediaSessionStub", "Library operation failed", e);
            c1603qC = C1603q.c(-1);
        } catch (CancellationException e11) {
            p037c1.r.j("MediaSessionStub", "Library operation cancelled", e11);
            c1603qC = C1603q.c(1);
        } catch (ExecutionException e12) {
            e = e12;
            p037c1.r.j("MediaSessionStub", "Library operation failed", e);
            c1603qC = C1603q.c(-1);
        }
        M7(gVar, i10, c1603qC);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.q b7(e eVar, C1487b3 c1487b3, final C1575m3.g gVar, final int i10) {
        return g6(c1487b3, gVar, i10, eVar, new InterfaceC1782i() { // from class: androidx.media3.session.u6
            @Override // p037c1.InterfaceC1782i
            public final void accept(Object obj) {
                MediaSessionStub.a7(gVar, i10, (com.google.common.util.concurrent.q) obj);
            }
        });
    }

    private String c6(Z0.a0 a0Var) {
        StringBuilder sb2 = new StringBuilder();
        int i10 = this.f18550y;
        this.f18550y = i10 + 1;
        sb2.append(p037c1.S.L0(i10));
        sb2.append("-");
        sb2.append(a0Var.f12076b);
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.q d7(b bVar, L3 l10, C1575m3.g gVar, int i10) {
        if (l10.l0()) {
            return com.google.common.util.concurrent.k.e();
        }
        bVar.a(l10.a0(), gVar);
        O7(gVar, i10, new a7(0));
        return com.google.common.util.concurrent.k.e();
    }

    private static <K extends L3> e<com.google.common.util.concurrent.q<a7>, K> e6(final e<com.google.common.util.concurrent.q<List<Z0.A>>, K> eVar, final c cVar) {
        return new e() { // from class: androidx.media3.session.t6
            @Override // androidx.media3.session.MediaSessionStub.e
            public final Object a(L3 l10, C1575m3.g gVar, int i10) {
                return MediaSessionStub.A6(eVar, cVar, l10, gVar, i10);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    /* JADX WARN: Code duplicated, block: B:14:0x0028  */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void e7(C1575m3.g gVar, int i10, com.google.common.util.concurrent.q qVar) {
        a7 a7Var;
        int i11;
        try {
            a7Var = (a7) C1774a.g((a7) qVar.get(), "SessionResult must not be null");
        } catch (InterruptedException e10) {
            e = e10;
            p037c1.r.j("MediaSessionStub", "Session operation failed", e);
            if (e.getCause() instanceof UnsupportedOperationException) {
                i11 = -6;
            } else {
                i11 = -1;
            }
            a7Var = new a7(i11);
        } catch (CancellationException e11) {
            p037c1.r.j("MediaSessionStub", "Session operation cancelled", e11);
            a7Var = new a7(1);
        } catch (ExecutionException e12) {
            e = e12;
            p037c1.r.j("MediaSessionStub", "Session operation failed", e);
            if (e.getCause() instanceof UnsupportedOperationException) {
                i11 = -6;
            } else {
                i11 = -1;
            }
            a7Var = new a7(i11);
        }
        O7(gVar, i10, a7Var);
    }

    private static <K extends L3> e<com.google.common.util.concurrent.q<a7>, K> f6(final e<com.google.common.util.concurrent.q<C1575m3.i>, K> eVar, final d dVar) {
        return new e() { // from class: androidx.media3.session.p6
            @Override // androidx.media3.session.MediaSessionStub.e
            public final Object a(L3 l10, C1575m3.g gVar, int i10) {
                return MediaSessionStub.D6(eVar, dVar, l10, gVar, i10);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.q f7(e eVar, L3 l10, final C1575m3.g gVar, final int i10) {
        return g6(l10, gVar, i10, eVar, new InterfaceC1782i() { // from class: androidx.media3.session.B6
            @Override // p037c1.InterfaceC1782i
            public final void accept(Object obj) {
                MediaSessionStub.e7(gVar, i10, (com.google.common.util.concurrent.q) obj);
            }
        });
    }

    private static <T, K extends L3> com.google.common.util.concurrent.q<Void> g6(final K k10, C1575m3.g gVar, int i10, e<com.google.common.util.concurrent.q<T>, K> eVar, final InterfaceC1782i<com.google.common.util.concurrent.q<T>> interfaceC1782i) {
        if (k10.l0()) {
            return com.google.common.util.concurrent.k.e();
        }
        final com.google.common.util.concurrent.q<T> qVarA = eVar.a(k10, gVar, i10);
        final com.google.common.util.concurrent.x xVarI = com.google.common.util.concurrent.x.I();
        qVarA.d(new Runnable() { // from class: androidx.media3.session.C6
            @Override // java.lang.Runnable
            public final void run() {
                MediaSessionStub.E6(k10, xVarI, interfaceC1782i, qVarA);
            }
        }, com.google.common.util.concurrent.t.a());
        return xVarI;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.q h6(Z0.A a10, L3 l10, C1575m3.g gVar, int i10) {
        return l10.H0(gVar, AbstractC1093y.A(a10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.q j6(Z0.A a10, L3 l10, C1575m3.g gVar, int i10) {
        return l10.H0(gVar, AbstractC1093y.A(a10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k6(int i10, N6 n10, C1575m3.g gVar, List list) {
        n10.d0(C7(gVar, n10, i10), list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.q l6(List list, L3 l10, C1575m3.g gVar, int i10) {
        return l10.H0(gVar, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.q l7(Z0.A a10, boolean z10, L3 l10, C1575m3.g gVar, int i10) {
        return l10.S0(gVar, AbstractC1093y.A(a10), z10 ? -1 : l10.a0().n0(), z10 ? -9223372036854775807L : l10.a0().I0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.q m7(Z0.A a10, long j10, L3 l10, C1575m3.g gVar, int i10) {
        return l10.S0(gVar, AbstractC1093y.A(a10), 0, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.q n6(List list, L3 l10, C1575m3.g gVar, int i10) {
        return l10.H0(gVar, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.q n7(List list, boolean z10, L3 l10, C1575m3.g gVar, int i10) {
        return l10.S0(gVar, list, z10 ? -1 : l10.a0().n0(), z10 ? -9223372036854775807L : l10.a0().I0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o6(int i10, N6 n10, C1575m3.g gVar, List list) {
        n10.d0(C7(gVar, n10, i10), list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.q o7(List list, int i10, long j10, L3 l10, C1575m3.g gVar, int i11) {
        int iN0 = i10 == -1 ? l10.a0().n0() : i10;
        if (i10 == -1) {
            j10 = l10.a0().I0();
        }
        return l10.S0(gVar, list, iN0, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p6(C1575m3.g gVar, L3 l10, IMediaController iMediaController) throws Throwable {
        int i10;
        boolean z10 = false;
        try {
            this.f18548w.remove(gVar);
            if (l10.l0()) {
                try {
                    iMediaController.v(0);
                    return;
                } catch (RemoteException unused) {
                    return;
                }
            }
            IBinder iBinderF = ((a) C1774a.j((a) gVar.c())).F();
            C1575m3.e eVarI0 = l10.I0(gVar);
            if (!eVarI0.f19651a && !gVar.h()) {
                try {
                    iMediaController.v(0);
                    return;
                } catch (RemoteException unused2) {
                    return;
                }
            }
            if (!eVarI0.f19651a) {
                eVarI0 = C1575m3.e.a(X6.f18972b, Z0.N.b.f11946b);
            }
            if (this.f18547v.n(gVar)) {
                p037c1.r.i("MediaSessionStub", "Controller " + gVar + " has sent connection request multiple times");
            }
            this.f18547v.e(iBinderF, gVar, eVarI0.f19652b, eVarI0.f19653c);
            V6 v6L = this.f18547v.l(gVar);
            if (v6L == null) {
                p037c1.r.i("MediaSessionStub", "Ignoring connection request from unknown controller info");
                try {
                    iMediaController.v(0);
                    return;
                } catch (RemoteException unused3) {
                    return;
                }
            }
            N6 n6A0 = l10.a0();
            PlayerInfo playerInfoB6 = b6(n6A0.f1());
            PendingIntent pendingIntentB0 = eVarI0.f19656f;
            if (pendingIntentB0 == null) {
                pendingIntentB0 = l10.b0();
            }
            PendingIntent pendingIntent = pendingIntentB0;
            AbstractC1093y<C1483b> abstractC1093yV = eVarI0.f19654d;
            if (abstractC1093yV == null) {
                abstractC1093yV = l10.V();
            }
            AbstractC1093y<C1483b> abstractC1093y = abstractC1093yV;
            X6 x10 = eVarI0.f19652b;
            Z0.N.b bVar = eVarI0.f19653c;
            Z0.N.b bVarU = n6A0.u();
            Bundle bundleC = l10.e0().c();
            Bundle bundleD0 = eVarI0.f19655e;
            if (bundleD0 == null) {
                bundleD0 = l10.d0();
            }
            i10 = 0;
            try {
                ConnectionState connectionState = new ConnectionState(1004001300, 4, this, pendingIntent, abstractC1093y, x10, bVar, bVarU, bundleC, bundleD0, playerInfoB6);
                if (l10.l0()) {
                    try {
                        iMediaController.v(0);
                        return;
                    } catch (RemoteException unused4) {
                        return;
                    }
                }
                try {
                    iMediaController.t1(v6L.c(), iMediaController instanceof MediaControllerStub ? connectionState.e() : connectionState.d(gVar.e()));
                    z10 = true;
                } catch (RemoteException unused5) {
                    z10 = false;
                }
                if (z10) {
                    try {
                        l10.R0(gVar);
                    } catch (Throwable th) {
                        th = th;
                    }
                }
                if (z10) {
                    return;
                }
                try {
                    iMediaController.v(0);
                    return;
                } catch (RemoteException unused6) {
                    return;
                }
            } catch (Throwable th2) {
                th = th2;
                z10 = false;
            }
            if (!z10) {
                try {
                    iMediaController.v(i10);
                } catch (RemoteException unused7) {
                }
            }
            throw th;
        } catch (Throwable th3) {
            th = th3;
            i10 = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s6(C1575m3.g gVar, W6 w10, int i10, int i11, e eVar, L3 l10) {
        if (this.f18547v.n(gVar)) {
            if (w10 != null) {
                if (!this.f18547v.q(gVar, w10)) {
                    O7(gVar, i10, new a7(-4));
                    return;
                }
            } else if (!this.f18547v.p(gVar, i11)) {
                O7(gVar, i10, new a7(-4));
                return;
            }
            eVar.a(l10, gVar, i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t6(C1575m3.g gVar) {
        this.f18547v.h(gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.q t7(Z0.Q q10, L3 l10, C1575m3.g gVar, int i10) {
        return l10.T0(gVar, q10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.q u6(String str, int i10, int i11, J2 j10, C1487b3 c1487b3, C1575m3.g gVar, int i12) {
        return c1487b3.g1(gVar, str, i10, i11, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.q u7(String str, Z0.Q q10, L3 l10, C1575m3.g gVar, int i10) {
        return l10.U0(gVar, str, q10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.q v6(String str, C1487b3 c1487b3, C1575m3.g gVar, int i10) {
        return c1487b3.h1(gVar, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.q w6(J2 j10, C1487b3 c1487b3, C1575m3.g gVar, int i10) {
        return c1487b3.i1(gVar, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.q x6(String str, int i10, int i11, J2 j10, C1487b3 c1487b3, C1575m3.g gVar, int i12) {
        return c1487b3.j1(gVar, str, i10, i11, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x7(Z0.d0 d0Var, N6 n10) {
        n10.o0(T7(d0Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void y6(L3 l10, c cVar, C1575m3.g gVar, List list) {
        if (l10.l0()) {
            return;
        }
        cVar.a(l10.a0(), gVar, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.q z6(final L3 l10, final C1575m3.g gVar, final c cVar, final List list) {
        return p037c1.S.m1(l10.S(), l10.I(gVar, new Runnable() { // from class: androidx.media3.session.E6
            @Override // java.lang.Runnable
            public final void run() {
                MediaSessionStub.y6(l10, cVar, gVar, list);
            }
        }), new a7(0));
    }

    @Override // androidx.media3.session.IMediaSession
    public void A0(IMediaController iMediaController, int i10) {
        if (iMediaController == null) {
            return;
        }
        F7(iMediaController, i10, 26, Q7(new InterfaceC1782i() { // from class: androidx.media3.session.p5
            @Override // p037c1.InterfaceC1782i
            public final void accept(Object obj) {
                ((N6) obj).y0();
            }
        }));
    }

    @Override // androidx.media3.session.IMediaSession
    public void A2(IMediaController iMediaController, int i10, IBinder iBinder) {
        l2(iMediaController, i10, iBinder, true);
    }

    @Override // androidx.media3.session.IMediaSession
    public void B0(IMediaController iMediaController, int i10, final boolean z10) {
        if (iMediaController == null) {
            return;
        }
        F7(iMediaController, i10, 26, Q7(new InterfaceC1782i() { // from class: androidx.media3.session.t5
            @Override // p037c1.InterfaceC1782i
            public final void accept(Object obj) {
                ((N6) obj).p0(z10);
            }
        }));
    }

    @Override // androidx.media3.session.IMediaSession
    public void C0(IMediaController iMediaController, int i10, final String str) {
        if (iMediaController == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            p037c1.r.i("MediaSessionStub", "unsubscribe(): Ignoring empty parentId");
        } else {
            Y5(iMediaController, i10, 50002, N7(new e() { // from class: androidx.media3.session.b5
                @Override // androidx.media3.session.MediaSessionStub.e
                public final Object a(L3 l10, C1575m3.g gVar, int i11) {
                    return MediaSessionStub.B7(str, (C1487b3) l10, gVar, i11);
                }
            }));
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void C3(IMediaController iMediaController, int i10) {
        if (iMediaController == null) {
            return;
        }
        F7(iMediaController, i10, 4, Q7(new InterfaceC1782i() { // from class: androidx.media3.session.d6
            @Override // p037c1.InterfaceC1782i
            public final void accept(Object obj) {
                ((N6) obj).J();
            }
        }));
    }

    @Override // androidx.media3.session.IMediaSession
    public void D0(IMediaController iMediaController, int i10, final String str) {
        if (iMediaController == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            p037c1.r.i("MediaSessionStub", "getItem(): Ignoring empty mediaId");
        } else {
            Y5(iMediaController, i10, 50004, N7(new e() { // from class: androidx.media3.session.I5
                @Override // androidx.media3.session.MediaSessionStub.e
                public final Object a(L3 l10, C1575m3.g gVar, int i11) {
                    return MediaSessionStub.v6(str, (C1487b3) l10, gVar, i11);
                }
            }));
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void D1(IMediaController iMediaController, int i10, Bundle bundle) {
        if (iMediaController == null || bundle == null) {
            return;
        }
        try {
            final Z0.G gB = Z0.G.b(bundle);
            F7(iMediaController, i10, 19, Q7(new InterfaceC1782i() { // from class: androidx.media3.session.c6
                @Override // p037c1.InterfaceC1782i
                public final void accept(Object obj) {
                    ((N6) obj).G(gB);
                }
            }));
        } catch (RuntimeException e10) {
            p037c1.r.j("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e10);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void D3(IMediaController iMediaController, int i10) {
        C1575m3.g gVarK;
        if (iMediaController == null || (gVarK = this.f18547v.k(iMediaController.asBinder())) == null) {
            return;
        }
        I7(gVarK, i10);
    }

    public void D7(C1575m3.g gVar, int i10) {
        G7(gVar, i10, 1, Q7(new InterfaceC1782i() { // from class: androidx.media3.session.k5
            @Override // p037c1.InterfaceC1782i
            public final void accept(Object obj) {
                ((N6) obj).a();
            }
        }));
    }

    @Override // androidx.media3.session.IMediaSession
    public void E0(IMediaController iMediaController, int i10) {
        C1575m3.g gVarK;
        if (iMediaController == null || (gVarK = this.f18547v.k(iMediaController.asBinder())) == null) {
            return;
        }
        D7(gVarK, i10);
    }

    public void E7(final C1575m3.g gVar, int i10) {
        G7(gVar, i10, 1, Q7(new InterfaceC1782i() { // from class: androidx.media3.session.B5
            @Override // p037c1.InterfaceC1782i
            public final void accept(Object obj) {
                this.f18247a.K6(gVar, (N6) obj);
            }
        }));
    }

    @Override // androidx.media3.session.IMediaSession
    public void G3(IMediaController iMediaController, int i10, final String str, Bundle bundle) {
        final J2 j2A;
        if (iMediaController == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            p037c1.r.i("MediaSessionStub", "subscribe(): Ignoring empty parentId");
            return;
        }
        if (bundle == null) {
            j2A = null;
        } else {
            try {
                j2A = J2.a(bundle);
            } catch (RuntimeException e10) {
                p037c1.r.j("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e10);
                return;
            }
        }
        Y5(iMediaController, i10, 50001, N7(new e() { // from class: androidx.media3.session.f6
            @Override // androidx.media3.session.MediaSessionStub.e
            public final Object a(L3 l10, C1575m3.g gVar, int i11) {
                return MediaSessionStub.A7(str, j2A, (C1487b3) l10, gVar, i11);
            }
        }));
    }

    public void H7() {
        Iterator<C1575m3.g> it = this.f18547v.j().iterator();
        while (it.hasNext()) {
            C1575m3.f fVarC = it.next().c();
            if (fVarC != null) {
                try {
                    fVarC.v(0);
                } catch (RemoteException unused) {
                }
            }
        }
        Iterator<C1575m3.g> it2 = this.f18548w.iterator();
        while (it2.hasNext()) {
            C1575m3.f fVarC2 = it2.next().c();
            if (fVarC2 != null) {
                try {
                    fVarC2.v(0);
                } catch (RemoteException unused2) {
                }
            }
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void I1(final IMediaController iMediaController, int i10) {
        if (iMediaController == null) {
            return;
        }
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            L3 l10 = this.f18545q.get();
            if (l10 != null && !l10.l0()) {
                p037c1.S.l1(l10.S(), new Runnable() { // from class: androidx.media3.session.d5
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f19137q.O6(iMediaController);
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void I3(IMediaController iMediaController, int i10, final int i11) {
        if (iMediaController == null) {
            return;
        }
        F7(iMediaController, i10, 34, Q7(new InterfaceC1782i() { // from class: androidx.media3.session.w5
            @Override // p037c1.InterfaceC1782i
            public final void accept(Object obj) {
                ((N6) obj).g0(i11);
            }
        }));
    }

    public void I7(C1575m3.g gVar, int i10) {
        G7(gVar, i10, 11, Q7(new InterfaceC1782i() { // from class: androidx.media3.session.s5
            @Override // p037c1.InterfaceC1782i
            public final void accept(Object obj) {
                ((N6) obj).F0();
            }
        }));
    }

    @Override // androidx.media3.session.IMediaSession
    public void J0(IMediaController iMediaController, int i10, final int i11) {
        if (iMediaController == null || i11 < 0) {
            return;
        }
        F7(iMediaController, i10, 10, P7(new b() { // from class: androidx.media3.session.g5
            @Override // androidx.media3.session.MediaSessionStub.b
            public final void a(N6 n10, C1575m3.g gVar) {
                this.f19196a.Y6(i11, n10, gVar);
            }
        }));
    }

    public void J7(C1575m3.g gVar, int i10) {
        G7(gVar, i10, 12, Q7(new InterfaceC1782i() { // from class: androidx.media3.session.J5
            @Override // p037c1.InterfaceC1782i
            public final void accept(Object obj) {
                ((N6) obj).E0();
            }
        }));
    }

    public void K7(C1575m3.g gVar, int i10) {
        G7(gVar, i10, 9, Q7(new InterfaceC1782i() { // from class: androidx.media3.session.K5
            @Override // p037c1.InterfaceC1782i
            public final void accept(Object obj) {
                ((N6) obj).D0();
            }
        }));
    }

    @Override // androidx.media3.session.IMediaSession
    public void L1(IMediaController iMediaController, int i10, final boolean z10) {
        if (iMediaController == null) {
            return;
        }
        F7(iMediaController, i10, 14, Q7(new InterfaceC1782i() { // from class: androidx.media3.session.W5
            @Override // p037c1.InterfaceC1782i
            public final void accept(Object obj) {
                ((N6) obj).y(z10);
            }
        }));
    }

    @Override // androidx.media3.session.IMediaSession
    public void L3(IMediaController iMediaController, int i10, Bundle bundle, final long j10) {
        if (iMediaController == null || bundle == null) {
            return;
        }
        try {
            final Z0.A aB = Z0.A.b(bundle);
            F7(iMediaController, i10, 31, R7(f6(new e() { // from class: androidx.media3.session.e6
                @Override // androidx.media3.session.MediaSessionStub.e
                public final Object a(L3 l10, C1575m3.g gVar, int i11) {
                    return MediaSessionStub.m7(aB, j10, l10, gVar, i11);
                }
            }, new F6())));
        } catch (RuntimeException e10) {
            p037c1.r.j("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e10);
        }
    }

    public void L7(C1575m3.g gVar, int i10) {
        G7(gVar, i10, 7, Q7(new InterfaceC1782i() { // from class: androidx.media3.session.y5
            @Override // p037c1.InterfaceC1782i
            public final void accept(Object obj) {
                ((N6) obj).W();
            }
        }));
    }

    @Override // androidx.media3.session.IMediaSession
    public void P0(IMediaController iMediaController, int i10, final int i11, final long j10) {
        if (iMediaController == null || i11 < 0) {
            return;
        }
        F7(iMediaController, i10, 10, P7(new b() { // from class: androidx.media3.session.j5
            @Override // androidx.media3.session.MediaSessionStub.b
            public final void a(N6 n10, C1575m3.g gVar) {
                this.f19247a.Z6(i11, j10, n10, gVar);
            }
        }));
    }

    @Override // androidx.media3.session.IMediaSession
    public void P1(IMediaController iMediaController, int i10) {
        if (iMediaController == null) {
            return;
        }
        F7(iMediaController, i10, 2, Q7(new InterfaceC1782i() { // from class: androidx.media3.session.a6
            @Override // p037c1.InterfaceC1782i
            public final void accept(Object obj) {
                ((N6) obj).c();
            }
        }));
    }

    @Override // androidx.media3.session.IMediaSession
    public void S0(IMediaController iMediaController, int i10, final int i11) {
        if (iMediaController == null) {
            return;
        }
        if (i11 == 2 || i11 == 0 || i11 == 1) {
            F7(iMediaController, i10, 15, Q7(new InterfaceC1782i() { // from class: androidx.media3.session.N5
                @Override // p037c1.InterfaceC1782i
                public final void accept(Object obj) {
                    ((N6) obj).f(i11);
                }
            }));
        }
    }

    public void S7(C1575m3.g gVar, int i10) {
        G7(gVar, i10, 3, Q7(new InterfaceC1782i() { // from class: androidx.media3.session.X5
            @Override // p037c1.InterfaceC1782i
            public final void accept(Object obj) {
                ((N6) obj).stop();
            }
        }));
    }

    @Override // androidx.media3.session.IMediaSession
    public void T3(IMediaController iMediaController, int i10, final int i11) {
        if (iMediaController == null || i11 < 0) {
            return;
        }
        F7(iMediaController, i10, 20, P7(new b() { // from class: androidx.media3.session.o6
            @Override // androidx.media3.session.MediaSessionStub.b
            public final void a(N6 n10, C1575m3.g gVar) {
                this.f19740a.P6(i11, n10, gVar);
            }
        }));
    }

    @Override // androidx.media3.session.IMediaSession
    public void U2(IMediaController iMediaController, int i10, Bundle bundle, final boolean z10) {
        if (iMediaController == null || bundle == null) {
            return;
        }
        try {
            final Z0.A aB = Z0.A.b(bundle);
            F7(iMediaController, i10, 31, R7(f6(new e() { // from class: androidx.media3.session.x5
                @Override // androidx.media3.session.MediaSessionStub.e
                public final Object a(L3 l10, C1575m3.g gVar, int i11) {
                    return MediaSessionStub.l7(aB, z10, l10, gVar, i11);
                }
            }, new F6())));
        } catch (RuntimeException e10) {
            p037c1.r.j("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e10);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void U3(IMediaController iMediaController, int i10) {
        if (iMediaController == null) {
            return;
        }
        F7(iMediaController, i10, 8, Q7(new InterfaceC1782i() { // from class: androidx.media3.session.o5
            @Override // p037c1.InterfaceC1782i
            public final void accept(Object obj) {
                ((N6) obj).f0();
            }
        }));
    }

    @Override // androidx.media3.session.IMediaSession
    public void V3(IMediaController iMediaController, int i10, Bundle bundle) {
        if (iMediaController == null || bundle == null) {
            return;
        }
        try {
            final Z0.Q qA = Z0.Q.a(bundle);
            Y5(iMediaController, i10, 40010, R7(new e() { // from class: androidx.media3.session.G6
                @Override // androidx.media3.session.MediaSessionStub.e
                public final Object a(L3 l10, C1575m3.g gVar, int i11) {
                    return MediaSessionStub.t7(qA, l10, gVar, i11);
                }
            }));
        } catch (RuntimeException e10) {
            p037c1.r.j("MediaSessionStub", "Ignoring malformed Bundle for Rating", e10);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void W2(IMediaController iMediaController, int i10) {
        C1575m3.g gVarK;
        if (iMediaController == null || (gVarK = this.f18547v.k(iMediaController.asBinder())) == null) {
            return;
        }
        S7(gVarK, i10);
    }

    @Override // androidx.media3.session.IMediaSession
    public void W3(IMediaController iMediaController, int i10, final long j10) {
        if (iMediaController == null) {
            return;
        }
        F7(iMediaController, i10, 5, Q7(new InterfaceC1782i() { // from class: androidx.media3.session.i6
            @Override // p037c1.InterfaceC1782i
            public final void accept(Object obj) {
                ((N6) obj).j(j10);
            }
        }));
    }

    @Override // androidx.media3.session.IMediaSession
    public void X2(IMediaController iMediaController, int i10, final String str, Bundle bundle) {
        if (iMediaController == null || str == null || bundle == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            p037c1.r.i("MediaSessionStub", "setRatingWithMediaId(): Ignoring empty mediaId");
            return;
        }
        try {
            final Z0.Q qA = Z0.Q.a(bundle);
            Y5(iMediaController, i10, 40010, R7(new e() { // from class: androidx.media3.session.L5
                @Override // androidx.media3.session.MediaSessionStub.e
                public final Object a(L3 l10, C1575m3.g gVar, int i11) {
                    return MediaSessionStub.u7(str, qA, l10, gVar, i11);
                }
            }));
        } catch (RuntimeException e10) {
            p037c1.r.j("MediaSessionStub", "Ignoring malformed Bundle for Rating", e10);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void X3(IMediaController iMediaController, int i10) {
        if (iMediaController == null) {
            return;
        }
        F7(iMediaController, i10, 26, Q7(new InterfaceC1782i() { // from class: androidx.media3.session.S5
            @Override // p037c1.InterfaceC1782i
            public final void accept(Object obj) {
                ((N6) obj).N();
            }
        }));
    }

    public void X5(final IMediaController iMediaController, final C1575m3.g gVar) {
        if (iMediaController == null || gVar == null) {
            return;
        }
        final L3 l10 = this.f18545q.get();
        if (l10 == null || l10.l0()) {
            try {
                iMediaController.v(0);
            } catch (RemoteException unused) {
            }
        } else {
            this.f18548w.add(gVar);
            p037c1.S.l1(l10.S(), new Runnable() { // from class: androidx.media3.session.H5
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    this.f18405q.p6(gVar, l10, iMediaController);
                }
            });
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void Z1(IMediaController iMediaController, int i10, Bundle bundle, final boolean z10) {
        if (iMediaController == null || bundle == null) {
            return;
        }
        try {
            final C1259c c1259cA = C1259c.a(bundle);
            F7(iMediaController, i10, 35, Q7(new InterfaceC1782i() { // from class: androidx.media3.session.O5
                @Override // p037c1.InterfaceC1782i
                public final void accept(Object obj) {
                    ((N6) obj).z(c1259cA, z10);
                }
            }));
        } catch (RuntimeException e10) {
            p037c1.r.j("MediaSessionStub", "Ignoring malformed Bundle for AudioAttributes", e10);
        }
    }

    PlayerInfo b6(PlayerInfo playerInfo) {
        AbstractC1093y<Z0.h0.a> abstractC1093yB = playerInfo.f18759D.b();
        AbstractC1093y.a aVarS = AbstractC1093y.s();
        AbstractC1090v.a aVarM = AbstractC1090v.m();
        for (int i10 = 0; i10 < abstractC1093yB.size(); i10++) {
            Z0.h0.a aVar = abstractC1093yB.get(i10);
            Z0.a0 a0VarC = aVar.c();
            String strC6 = this.f18549x.get(a0VarC);
            if (strC6 == null) {
                strC6 = c6(a0VarC);
            }
            aVarM.f(a0VarC, strC6);
            aVarS.a(aVar.a(strC6));
        }
        this.f18549x = aVarM.c();
        PlayerInfo playerInfoB = playerInfo.b(new Z0.h0(aVarS.k()));
        if (playerInfoB.f18760E.f12135A.isEmpty()) {
            return playerInfoB;
        }
        Z0.d0.c cVarE = playerInfoB.f18760E.F().E();
        T8.e0<Z0.b0> it = playerInfoB.f18760E.f12135A.values().iterator();
        while (it.hasNext()) {
            Z0.b0 next = it.next();
            Z0.a0 a0Var = next.f12082a;
            String str = this.f18549x.get(a0Var);
            if (str != null) {
                cVarE.C(new Z0.b0(a0Var.a(str), next.f12083b));
            } else {
                cVarE.C(next);
            }
        }
        return playerInfoB.x(cVarE.D());
    }

    public C1523g<IBinder> d6() {
        return this.f18547v;
    }

    @Override // androidx.media3.session.IMediaSession
    public void e1(IMediaController iMediaController, int i10) {
        if (iMediaController == null) {
            return;
        }
        F7(iMediaController, i10, 20, Q7(new InterfaceC1782i() { // from class: androidx.media3.session.j6
            @Override // p037c1.InterfaceC1782i
            public final void accept(Object obj) {
                ((N6) obj).x();
            }
        }));
    }

    @Override // androidx.media3.session.IMediaSession
    public void e3(IMediaController iMediaController, int i10, Bundle bundle) {
        if (iMediaController == null || bundle == null) {
            return;
        }
        try {
            C1531h c1531hA = C1531h.a(bundle);
            int callingUid = Binder.getCallingUid();
            int callingPid = Binder.getCallingPid();
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            if (callingPid == 0) {
                callingPid = c1531hA.f19208d;
            }
            try {
                androidx.media3.session.legacy.m.e eVar = new androidx.media3.session.legacy.m.e(c1531hA.f19207c, callingPid, callingUid);
                X5(iMediaController, new C1575m3.g(eVar, c1531hA.f19205a, c1531hA.f19206b, this.f18546u.b(eVar), new a(iMediaController), c1531hA.f19209e));
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        } catch (RuntimeException e10) {
            p037c1.r.j("MediaSessionStub", "Ignoring malformed Bundle for ConnectionRequest", e10);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void g2(IMediaController iMediaController, int i10, final int i11) {
        if (iMediaController == null || i11 < 0) {
            return;
        }
        F7(iMediaController, i10, 25, Q7(new InterfaceC1782i() { // from class: androidx.media3.session.h6
            @Override // p037c1.InterfaceC1782i
            public final void accept(Object obj) {
                ((N6) obj).C0(i11);
            }
        }));
    }

    @Override // androidx.media3.session.IMediaSession
    public void h2(IMediaController iMediaController, int i10, final String str, final int i11, final int i12, Bundle bundle) {
        final J2 j2A;
        if (iMediaController == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            p037c1.r.i("MediaSessionStub", "getChildren(): Ignoring empty parentId");
            return;
        }
        if (i11 < 0) {
            p037c1.r.i("MediaSessionStub", "getChildren(): Ignoring negative page");
            return;
        }
        if (i12 < 1) {
            p037c1.r.i("MediaSessionStub", "getChildren(): Ignoring pageSize less than 1");
            return;
        }
        if (bundle == null) {
            j2A = null;
        } else {
            try {
                j2A = J2.a(bundle);
            } catch (RuntimeException e10) {
                p037c1.r.j("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e10);
                return;
            }
        }
        Y5(iMediaController, i10, 50003, N7(new e() { // from class: androidx.media3.session.c5
            @Override // androidx.media3.session.MediaSessionStub.e
            public final Object a(L3 l10, C1575m3.g gVar, int i13) {
                return MediaSessionStub.u6(str, i11, i12, j2A, (C1487b3) l10, gVar, i13);
            }
        }));
    }

    @Override // androidx.media3.session.IMediaSession
    public void h4(IMediaController iMediaController, int i10, final boolean z10, final int i11) {
        if (iMediaController == null) {
            return;
        }
        F7(iMediaController, i10, 34, Q7(new InterfaceC1782i() { // from class: androidx.media3.session.b6
            @Override // p037c1.InterfaceC1782i
            public final void accept(Object obj) {
                ((N6) obj).v(z10, i11);
            }
        }));
    }

    @Override // androidx.media3.session.IMediaSession
    public void j4(IMediaController iMediaController, int i10, final float f10) {
        if (iMediaController == null || f10 < 0.0f || f10 > 1.0f) {
            return;
        }
        F7(iMediaController, i10, 24, Q7(new InterfaceC1782i() { // from class: androidx.media3.session.V5
            @Override // p037c1.InterfaceC1782i
            public final void accept(Object obj) {
                ((N6) obj).n(f10);
            }
        }));
    }

    @Override // androidx.media3.session.IMediaSession
    public void k2(IMediaController iMediaController) {
        if (iMediaController == null) {
            return;
        }
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            L3 l10 = this.f18545q.get();
            if (l10 != null && !l10.l0()) {
                final C1575m3.g gVarK = this.f18547v.k(iMediaController.asBinder());
                if (gVarK != null) {
                    p037c1.S.l1(l10.S(), new Runnable() { // from class: androidx.media3.session.D5
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f18307q.t6(gVarK);
                        }
                    });
                }
            }
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void k3(IMediaController iMediaController, int i10) {
        C1575m3.g gVarK;
        if (iMediaController == null || (gVarK = this.f18547v.k(iMediaController.asBinder())) == null) {
            return;
        }
        J7(gVarK, i10);
    }

    @Override // androidx.media3.session.IMediaSession
    public void k4(IMediaController iMediaController, int i10, Bundle bundle) {
        if (iMediaController == null || bundle == null) {
            return;
        }
        try {
            a7 a7VarA = a7.a(bundle);
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                V6 v6M = this.f18547v.m(iMediaController.asBinder());
                if (v6M == null) {
                    return;
                }
                v6M.e(i10, a7VarA);
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        } catch (RuntimeException e10) {
            p037c1.r.j("MediaSessionStub", "Ignoring malformed Bundle for SessionResult", e10);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void l2(IMediaController iMediaController, int i10, IBinder iBinder, final boolean z10) {
        if (iMediaController == null || iBinder == null) {
            return;
        }
        try {
            final AbstractC1093y abstractC1093yD = C1777d.d(new C1587o(), BundleListRetriever.a(iBinder));
            F7(iMediaController, i10, 20, R7(f6(new e() { // from class: androidx.media3.session.z6
                @Override // androidx.media3.session.MediaSessionStub.e
                public final Object a(L3 l10, C1575m3.g gVar, int i11) {
                    return MediaSessionStub.n7(abstractC1093yD, z10, l10, gVar, i11);
                }
            }, new F6())));
        } catch (RuntimeException e10) {
            p037c1.r.j("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e10);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void l4(IMediaController iMediaController, int i10, final int i11, final int i12) {
        if (iMediaController == null || i11 < 0 || i12 < 0) {
            return;
        }
        F7(iMediaController, i10, 20, Q7(new InterfaceC1782i() { // from class: androidx.media3.session.g6
            @Override // p037c1.InterfaceC1782i
            public final void accept(Object obj) {
                ((N6) obj).q0(i11, i12);
            }
        }));
    }

    @Override // androidx.media3.session.IMediaSession
    public void m1(IMediaController iMediaController, int i10, Bundle bundle) {
        if (iMediaController == null || bundle == null) {
            return;
        }
        try {
            final Z0.M mA = Z0.M.a(bundle);
            F7(iMediaController, i10, 13, Q7(new InterfaceC1782i() { // from class: androidx.media3.session.v5
                @Override // p037c1.InterfaceC1782i
                public final void accept(Object obj) {
                    ((N6) obj).i(mA);
                }
            }));
        } catch (RuntimeException e10) {
            p037c1.r.j("MediaSessionStub", "Ignoring malformed Bundle for PlaybackParameters", e10);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void n2(IMediaController iMediaController, int i10, final int i11, final int i12) {
        if (iMediaController == null || i11 < 0 || i12 < i11) {
            return;
        }
        F7(iMediaController, i10, 20, P7(new b() { // from class: androidx.media3.session.a5
            @Override // androidx.media3.session.MediaSessionStub.b
            public final void a(N6 n10, C1575m3.g gVar) {
                this.f19051a.Q6(i11, i12, n10, gVar);
            }
        }));
    }

    @Override // androidx.media3.session.IMediaSession
    public void o1(IMediaController iMediaController, int i10, final int i11, final int i12, final int i13) {
        if (iMediaController == null || i11 < 0 || i12 < i11 || i13 < 0) {
            return;
        }
        F7(iMediaController, i10, 20, Q7(new InterfaceC1782i() { // from class: androidx.media3.session.F5
            @Override // p037c1.InterfaceC1782i
            public final void accept(Object obj) {
                ((N6) obj).r0(i11, i12, i13);
            }
        }));
    }

    @Override // androidx.media3.session.IMediaSession
    public void o2(IMediaController iMediaController, int i10) {
        if (iMediaController == null) {
            return;
        }
        F7(iMediaController, i10, 6, Q7(new InterfaceC1782i() { // from class: androidx.media3.session.E5
            @Override // p037c1.InterfaceC1782i
            public final void accept(Object obj) {
                ((N6) obj).H();
            }
        }));
    }

    @Override // androidx.media3.session.IMediaSession
    public void o3(IMediaController iMediaController, int i10) {
        C1575m3.g gVarK;
        if (iMediaController == null || (gVarK = this.f18547v.k(iMediaController.asBinder())) == null) {
            return;
        }
        L7(gVarK, i10);
    }

    @Override // androidx.media3.session.IMediaSession
    public void p1(IMediaController iMediaController, int i10, Bundle bundle) {
        final J2 j2A;
        if (iMediaController == null) {
            return;
        }
        if (bundle == null) {
            j2A = null;
        } else {
            try {
                j2A = J2.a(bundle);
            } catch (RuntimeException e10) {
                p037c1.r.j("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e10);
                return;
            }
        }
        Y5(iMediaController, i10, 50000, N7(new e() { // from class: androidx.media3.session.Z5
            @Override // androidx.media3.session.MediaSessionStub.e
            public final Object a(L3 l10, C1575m3.g gVar, int i11) {
                return MediaSessionStub.w6(j2A, (C1487b3) l10, gVar, i11);
            }
        }));
    }

    @Override // androidx.media3.session.IMediaSession
    public void p3(IMediaController iMediaController, int i10, final int i11, final int i12, IBinder iBinder) {
        if (iMediaController == null || iBinder == null || i11 < 0 || i12 < i11) {
            return;
        }
        try {
            final AbstractC1093y abstractC1093yD = C1777d.d(new C1587o(), BundleListRetriever.a(iBinder));
            F7(iMediaController, i10, 20, R7(e6(new e() { // from class: androidx.media3.session.e5
                @Override // androidx.media3.session.MediaSessionStub.e
                public final Object a(L3 l10, C1575m3.g gVar, int i13) {
                    return MediaSessionStub.T6(abstractC1093yD, l10, gVar, i13);
                }
            }, new c() { // from class: androidx.media3.session.f5
                @Override // androidx.media3.session.MediaSessionStub.c
                public final void a(N6 n10, C1575m3.g gVar, List list) {
                    this.f19170a.U6(i11, i12, n10, gVar, list);
                }
            })));
        } catch (RuntimeException e10) {
            p037c1.r.j("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e10);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void p4(IMediaController iMediaController, int i10, Bundle bundle, final Bundle bundle2) {
        if (iMediaController == null || bundle == null || bundle2 == null) {
            return;
        }
        try {
            final W6 w6A = W6.a(bundle);
            a6(iMediaController, i10, w6A, R7(new e() { // from class: androidx.media3.session.u5
                @Override // androidx.media3.session.MediaSessionStub.e
                public final Object a(L3 l10, C1575m3.g gVar, int i11) {
                    return MediaSessionStub.J6(w6A, bundle2, l10, gVar, i11);
                }
            }));
        } catch (RuntimeException e10) {
            p037c1.r.j("MediaSessionStub", "Ignoring malformed Bundle for SessionCommand", e10);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void q2(IMediaController iMediaController, int i10) {
        C1575m3.g gVarK;
        if (iMediaController == null || (gVarK = this.f18547v.k(iMediaController.asBinder())) == null) {
            return;
        }
        K7(gVarK, i10);
    }

    @Override // androidx.media3.session.IMediaSession
    public void r0(IMediaController iMediaController, int i10, IBinder iBinder) {
        if (iMediaController == null || iBinder == null) {
            return;
        }
        try {
            final AbstractC1093y abstractC1093yD = C1777d.d(new C1587o(), BundleListRetriever.a(iBinder));
            F7(iMediaController, i10, 20, R7(e6(new e() { // from class: androidx.media3.session.P5
                @Override // androidx.media3.session.MediaSessionStub.e
                public final Object a(L3 l10, C1575m3.g gVar, int i11) {
                    return MediaSessionStub.l6(abstractC1093yD, l10, gVar, i11);
                }
            }, new c() { // from class: androidx.media3.session.Q5
                @Override // androidx.media3.session.MediaSessionStub.c
                public final void a(N6 n10, C1575m3.g gVar, List list) {
                    n10.u0(list);
                }
            })));
        } catch (RuntimeException e10) {
            p037c1.r.j("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e10);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void r3(IMediaController iMediaController, int i10) {
        C1575m3.g gVarK;
        if (iMediaController == null || (gVarK = this.f18547v.k(iMediaController.asBinder())) == null) {
            return;
        }
        E7(gVarK, i10);
    }

    @Override // androidx.media3.session.IMediaSession
    public void r4(IMediaController iMediaController, int i10, IBinder iBinder, final int i11, final long j10) {
        if (iMediaController == null || iBinder == null) {
            return;
        }
        if (i11 == -1 || i11 >= 0) {
            try {
                final AbstractC1093y abstractC1093yD = C1777d.d(new C1587o(), BundleListRetriever.a(iBinder));
                F7(iMediaController, i10, 20, R7(f6(new e() { // from class: androidx.media3.session.G5
                    @Override // androidx.media3.session.MediaSessionStub.e
                    public final Object a(L3 l10, C1575m3.g gVar, int i12) {
                        return MediaSessionStub.o7(abstractC1093yD, i11, j10, l10, gVar, i12);
                    }
                }, new F6())));
            } catch (RuntimeException e10) {
                p037c1.r.j("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e10);
            }
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void s3(IMediaController iMediaController, int i10, final boolean z10) {
        if (iMediaController == null) {
            return;
        }
        F7(iMediaController, i10, 1, Q7(new InterfaceC1782i() { // from class: androidx.media3.session.h5
            @Override // p037c1.InterfaceC1782i
            public final void accept(Object obj) {
                ((N6) obj).Y(z10);
            }
        }));
    }

    @Override // androidx.media3.session.IMediaSession
    public void s4(IMediaController iMediaController, int i10, final float f10) {
        if (iMediaController == null || f10 <= 0.0f) {
            return;
        }
        F7(iMediaController, i10, 13, Q7(new InterfaceC1782i() { // from class: androidx.media3.session.i5
            @Override // p037c1.InterfaceC1782i
            public final void accept(Object obj) {
                ((N6) obj).d(f10);
            }
        }));
    }

    @Override // androidx.media3.session.IMediaSession
    public void u4(IMediaController iMediaController, int i10, final int i11, Bundle bundle) {
        if (iMediaController == null || bundle == null || i11 < 0) {
            return;
        }
        try {
            final Z0.A aB = Z0.A.b(bundle);
            F7(iMediaController, i10, 20, R7(e6(new e() { // from class: androidx.media3.session.q5
                @Override // androidx.media3.session.MediaSessionStub.e
                public final Object a(L3 l10, C1575m3.g gVar, int i12) {
                    return MediaSessionStub.R6(aB, l10, gVar, i12);
                }
            }, new c() { // from class: androidx.media3.session.r5
                @Override // androidx.media3.session.MediaSessionStub.c
                public final void a(N6 n10, C1575m3.g gVar, List list) {
                    this.f19784a.S6(i11, n10, gVar, list);
                }
            })));
        } catch (RuntimeException e10) {
            p037c1.r.j("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e10);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void v1(IMediaController iMediaController, int i10, final Surface surface) {
        if (iMediaController == null) {
            return;
        }
        F7(iMediaController, i10, 27, Q7(new InterfaceC1782i() { // from class: androidx.media3.session.Y5
            @Override // p037c1.InterfaceC1782i
            public final void accept(Object obj) {
                ((N6) obj).p(surface);
            }
        }));
    }

    @Override // androidx.media3.session.IMediaSession
    public void v3(IMediaController iMediaController, int i10, Bundle bundle) {
        if (iMediaController == null || bundle == null) {
            return;
        }
        try {
            final Z0.A aB = Z0.A.b(bundle);
            F7(iMediaController, i10, 20, R7(e6(new e() { // from class: androidx.media3.session.R5
                @Override // androidx.media3.session.MediaSessionStub.e
                public final Object a(L3 l10, C1575m3.g gVar, int i11) {
                    return MediaSessionStub.h6(aB, l10, gVar, i11);
                }
            }, new c() { // from class: androidx.media3.session.T5
                @Override // androidx.media3.session.MediaSessionStub.c
                public final void a(N6 n10, C1575m3.g gVar, List list) {
                    n10.u0(list);
                }
            })));
        } catch (RuntimeException e10) {
            p037c1.r.j("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e10);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void w1(IMediaController iMediaController, int i10, Bundle bundle) {
        U2(iMediaController, i10, bundle, true);
    }

    @Override // androidx.media3.session.IMediaSession
    public void x1(IMediaController iMediaController, int i10, final int i11, IBinder iBinder) {
        if (iMediaController == null || iBinder == null || i11 < 0) {
            return;
        }
        try {
            final AbstractC1093y abstractC1093yD = C1777d.d(new C1587o(), BundleListRetriever.a(iBinder));
            F7(iMediaController, i10, 20, R7(e6(new e() { // from class: androidx.media3.session.z5
                @Override // androidx.media3.session.MediaSessionStub.e
                public final Object a(L3 l10, C1575m3.g gVar, int i12) {
                    return MediaSessionStub.n6(abstractC1093yD, l10, gVar, i12);
                }
            }, new c() { // from class: androidx.media3.session.A5
                @Override // androidx.media3.session.MediaSessionStub.c
                public final void a(N6 n10, C1575m3.g gVar, List list) {
                    this.f18228a.o6(i11, n10, gVar, list);
                }
            })));
        } catch (RuntimeException e10) {
            p037c1.r.j("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e10);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void y0(IMediaController iMediaController, int i10, final int i11, Bundle bundle) {
        if (iMediaController == null || bundle == null || i11 < 0) {
            return;
        }
        try {
            final Z0.A aB = Z0.A.b(bundle);
            F7(iMediaController, i10, 20, R7(e6(new e() { // from class: androidx.media3.session.m5
                @Override // androidx.media3.session.MediaSessionStub.e
                public final Object a(L3 l10, C1575m3.g gVar, int i12) {
                    return MediaSessionStub.j6(aB, l10, gVar, i12);
                }
            }, new c() { // from class: androidx.media3.session.n5
                @Override // androidx.media3.session.MediaSessionStub.c
                public final void a(N6 n10, C1575m3.g gVar, List list) {
                    this.f19724a.k6(i11, n10, gVar, list);
                }
            })));
        } catch (RuntimeException e10) {
            p037c1.r.j("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e10);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void y3(IMediaController iMediaController, int i10, final int i11) {
        if (iMediaController == null) {
            return;
        }
        F7(iMediaController, i10, 34, Q7(new InterfaceC1782i() { // from class: androidx.media3.session.C5
            @Override // p037c1.InterfaceC1782i
            public final void accept(Object obj) {
                ((N6) obj).Q(i11);
            }
        }));
    }

    @Override // androidx.media3.session.IMediaSession
    public void z0(IMediaController iMediaController, int i10, final int i11, final int i12) {
        if (iMediaController == null || i11 < 0) {
            return;
        }
        F7(iMediaController, i10, 33, Q7(new InterfaceC1782i() { // from class: androidx.media3.session.M5
            @Override // p037c1.InterfaceC1782i
            public final void accept(Object obj) {
                ((N6) obj).O(i11, i12);
            }
        }));
    }

    @Override // androidx.media3.session.IMediaSession
    public void z2(IMediaController iMediaController, int i10, final String str, final int i11, final int i12, Bundle bundle) {
        final J2 j2A;
        if (iMediaController == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            p037c1.r.i("MediaSessionStub", "getSearchResult(): Ignoring empty query");
            return;
        }
        if (i11 < 0) {
            p037c1.r.i("MediaSessionStub", "getSearchResult(): Ignoring negative page");
            return;
        }
        if (i12 < 1) {
            p037c1.r.i("MediaSessionStub", "getSearchResult(): Ignoring pageSize less than 1");
            return;
        }
        if (bundle == null) {
            j2A = null;
        } else {
            try {
                j2A = J2.a(bundle);
            } catch (RuntimeException e10) {
                p037c1.r.j("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e10);
                return;
            }
        }
        Y5(iMediaController, i10, 50006, N7(new e() { // from class: androidx.media3.session.U5
            @Override // androidx.media3.session.MediaSessionStub.e
            public final Object a(L3 l10, C1575m3.g gVar, int i13) {
                return MediaSessionStub.x6(str, i11, i12, j2A, (C1487b3) l10, gVar, i13);
            }
        }));
    }

    @Override // androidx.media3.session.IMediaSession
    public void z3(IMediaController iMediaController, int i10, final String str, Bundle bundle) {
        final J2 j2A;
        if (iMediaController == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            p037c1.r.i("MediaSessionStub", "search(): Ignoring empty query");
            return;
        }
        if (bundle == null) {
            j2A = null;
        } else {
            try {
                j2A = J2.a(bundle);
            } catch (RuntimeException e10) {
                p037c1.r.j("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e10);
                return;
            }
        }
        Y5(iMediaController, i10, 50005, N7(new e() { // from class: androidx.media3.session.k6
            @Override // androidx.media3.session.MediaSessionStub.e
            public final Object a(L3 l10, C1575m3.g gVar, int i11) {
                return MediaSessionStub.V6(str, j2A, (C1487b3) l10, gVar, i11);
            }
        }));
    }

    @Override // androidx.media3.session.IMediaSession
    public void z4(IMediaController iMediaController, int i10, Bundle bundle) {
        if (iMediaController == null || bundle == null) {
            return;
        }
        try {
            final Z0.d0 d0VarG = Z0.d0.G(bundle);
            F7(iMediaController, i10, 29, Q7(new InterfaceC1782i() { // from class: androidx.media3.session.l5
                @Override // p037c1.InterfaceC1782i
                public final void accept(Object obj) {
                    this.f19301a.x7(d0VarG, (N6) obj);
                }
            }));
        } catch (RuntimeException e10) {
            p037c1.r.j("MediaSessionStub", "Ignoring malformed Bundle for TrackSelectionParameters", e10);
        }
    }
}
