package androidx.media3.session;

import T8.AbstractC1093y;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.atomic.AtomicBoolean;
import p037c1.C1774a;

/* JADX INFO: renamed from: androidx.media3.session.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConnectedControllersManager.java */
/* JADX INFO: loaded from: classes.dex */
final class C1523g<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final WeakReference<L3> f19178d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p145j0.a<T, C1575m3.g> f19176b = new p145j0.a<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p145j0.a<C1575m3.g, b<T>> f19177c = new p145j0.a<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f19175a = new Object();

    /* JADX INFO: renamed from: androidx.media3.session.g$a */
    /* JADX INFO: compiled from: ConnectedControllersManager.java */
    public interface a {
        com.google.common.util.concurrent.q<Void> run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.session.g$b */
    /* JADX INFO: compiled from: ConnectedControllersManager.java */
    static final class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f19179a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final V6 f19180b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public X6 f19182d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Z0.N.b f19183e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f19184f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Deque<a> f19181c = new ArrayDeque();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Z0.N.b f19185g = Z0.N.b.f11946b;

        public b(T t10, V6 v10, X6 x10, Z0.N.b bVar) {
            this.f19179a = t10;
            this.f19180b = v10;
            this.f19182d = x10;
            this.f19183e = bVar;
        }
    }

    public C1523g(L3 l10) {
        this.f19178d = new WeakReference<>(l10);
    }

    private void g(final b<T> bVar) {
        L3 l10 = this.f19178d.get();
        if (l10 == null) {
            return;
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        while (atomicBoolean.get()) {
            atomicBoolean.set(false);
            final a aVarPoll = bVar.f19181c.poll();
            if (aVarPoll == null) {
                bVar.f19184f = false;
                return;
            } else {
                final AtomicBoolean atomicBoolean2 = new AtomicBoolean(true);
                p037c1.S.l1(l10.S(), l10.I(k(bVar.f19179a), new Runnable() { // from class: androidx.media3.session.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f19139q.t(aVarPoll, atomicBoolean2, bVar, atomicBoolean);
                    }
                }));
                atomicBoolean2.set(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.google.common.util.concurrent.q r(C1575m3.g gVar, Z0.N.b bVar) {
        L3 l10 = this.f19178d.get();
        if (l10 != null) {
            l10.Q0(gVar, bVar);
        }
        return com.google.common.util.concurrent.k.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(AtomicBoolean atomicBoolean, b bVar, AtomicBoolean atomicBoolean2) {
        synchronized (this.f19175a) {
            try {
                if (atomicBoolean.get()) {
                    atomicBoolean2.set(true);
                } else {
                    g(bVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(a aVar, final AtomicBoolean atomicBoolean, final b bVar, final AtomicBoolean atomicBoolean2) {
        aVar.run().d(new Runnable() { // from class: androidx.media3.session.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f19158q.s(atomicBoolean, bVar, atomicBoolean2);
            }
        }, com.google.common.util.concurrent.t.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void u(L3 l10, C1575m3.g gVar) {
        if (l10.l0()) {
            return;
        }
        l10.L0(gVar);
    }

    public void e(T t10, C1575m3.g gVar, X6 x10, Z0.N.b bVar) {
        synchronized (this.f19175a) {
            try {
                C1575m3.g gVarK = k(t10);
                if (gVarK == null) {
                    this.f19176b.put(t10, gVar);
                    this.f19177c.put(gVar, new b<>(t10, new V6(), x10, bVar));
                } else {
                    b bVar2 = (b) C1774a.j(this.f19177c.get(gVarK));
                    bVar2.f19182d = x10;
                    bVar2.f19183e = bVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void f(C1575m3.g gVar, int i10, a aVar) {
        synchronized (this.f19175a) {
            try {
                b<T> bVar = this.f19177c.get(gVar);
                if (bVar != null) {
                    bVar.f19185g = bVar.f19185g.b().a(i10).f();
                    bVar.f19181c.add(aVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void h(final C1575m3.g gVar) {
        synchronized (this.f19175a) {
            try {
                b<T> bVar = this.f19177c.get(gVar);
                if (bVar == null) {
                    return;
                }
                final Z0.N.b bVar2 = bVar.f19185g;
                bVar.f19185g = Z0.N.b.f11946b;
                bVar.f19181c.add(new a() { // from class: androidx.media3.session.c
                    @Override // androidx.media3.session.C1523g.a
                    public final com.google.common.util.concurrent.q run() {
                        return this.f19096a.r(gVar, bVar2);
                    }
                });
                if (bVar.f19184f) {
                    return;
                }
                bVar.f19184f = true;
                g(bVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Z0.N.b i(C1575m3.g gVar) {
        synchronized (this.f19175a) {
            try {
                b<T> bVar = this.f19177c.get(gVar);
                if (bVar == null) {
                    return null;
                }
                return bVar.f19183e;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public AbstractC1093y<C1575m3.g> j() {
        AbstractC1093y<C1575m3.g> abstractC1093yV;
        synchronized (this.f19175a) {
            abstractC1093yV = AbstractC1093y.v(this.f19176b.values());
        }
        return abstractC1093yV;
    }

    public C1575m3.g k(T t10) {
        C1575m3.g gVar;
        synchronized (this.f19175a) {
            gVar = this.f19176b.get(t10);
        }
        return gVar;
    }

    public V6 l(C1575m3.g gVar) {
        b<T> bVar;
        synchronized (this.f19175a) {
            bVar = this.f19177c.get(gVar);
        }
        if (bVar != null) {
            return bVar.f19180b;
        }
        return null;
    }

    public V6 m(T t10) {
        b<T> bVar;
        synchronized (this.f19175a) {
            try {
                C1575m3.g gVarK = k(t10);
                bVar = gVarK != null ? this.f19177c.get(gVarK) : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bVar != null) {
            return bVar.f19180b;
        }
        return null;
    }

    public boolean n(C1575m3.g gVar) {
        boolean z10;
        synchronized (this.f19175a) {
            z10 = this.f19177c.get(gVar) != null;
        }
        return z10;
    }

    public boolean o(C1575m3.g gVar, int i10) {
        b<T> bVar;
        synchronized (this.f19175a) {
            bVar = this.f19177c.get(gVar);
        }
        L3 l10 = this.f19178d.get();
        return bVar != null && bVar.f19183e.c(i10) && l10 != null && l10.a0().u().c(i10);
    }

    public boolean p(C1575m3.g gVar, int i10) {
        b<T> bVar;
        synchronized (this.f19175a) {
            bVar = this.f19177c.get(gVar);
        }
        return bVar != null && bVar.f19182d.b(i10);
    }

    public boolean q(C1575m3.g gVar, W6 w10) {
        b<T> bVar;
        synchronized (this.f19175a) {
            bVar = this.f19177c.get(gVar);
        }
        return bVar != null && bVar.f19182d.c(w10);
    }

    public void v(final C1575m3.g gVar) {
        synchronized (this.f19175a) {
            try {
                b<T> bVarRemove = this.f19177c.remove(gVar);
                if (bVarRemove == null) {
                    return;
                }
                this.f19176b.remove(bVarRemove.f19179a);
                bVarRemove.f19180b.d();
                final L3 l10 = this.f19178d.get();
                if (l10 == null || l10.l0()) {
                    return;
                }
                p037c1.S.l1(l10.S(), new Runnable() { // from class: androidx.media3.session.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1523g.u(l10, gVar);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void w(T t10) {
        C1575m3.g gVarK = k(t10);
        if (gVarK != null) {
            v(gVarK);
        }
    }
}
