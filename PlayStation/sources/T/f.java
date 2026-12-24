package T;

import A.X0;
import androidx.p018lifecycle.AbstractC1440j;
import androidx.p018lifecycle.InterfaceC1443m;
import androidx.p018lifecycle.InterfaceC1444n;
import androidx.p018lifecycle.y;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p354x.AbstractC3243k;
import p354x.K0;
import p354x.L0;

/* JADX INFO: compiled from: LifecycleCameraRepository.java */
/* JADX INFO: loaded from: classes.dex */
final class f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f8466f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static f f8467g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f8468a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<a, T.b> f8469b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<b, Set<a>> f8470c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayDeque<InterfaceC1444n> f8471d = new ArrayDeque<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    p369y.a f8472e;

    /* JADX INFO: compiled from: LifecycleCameraRepository.java */
    static abstract class a {
        a() {
        }

        static a a(InterfaceC1444n interfaceC1444n, G.f.b bVar) {
            return new T.a(interfaceC1444n, bVar);
        }

        public abstract G.f.b b();

        public abstract InterfaceC1444n c();
    }

    /* JADX INFO: compiled from: LifecycleCameraRepository.java */
    private static class b implements InterfaceC1443m {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final f f8473q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final InterfaceC1444n f8474u;

        b(InterfaceC1444n interfaceC1444n, f fVar) {
            this.f8474u = interfaceC1444n;
            this.f8473q = fVar;
        }

        InterfaceC1444n a() {
            return this.f8474u;
        }

        @y(AbstractC1440j.a.ON_DESTROY)
        public void onDestroy(InterfaceC1444n interfaceC1444n) {
            this.f8473q.o(interfaceC1444n);
        }

        @y(AbstractC1440j.a.ON_START)
        public void onStart(InterfaceC1444n interfaceC1444n) {
            this.f8473q.j(interfaceC1444n);
        }

        @y(AbstractC1440j.a.ON_STOP)
        public void onStop(InterfaceC1444n interfaceC1444n) {
            this.f8473q.k(interfaceC1444n);
        }
    }

    f() {
    }

    static f d() {
        f fVar;
        synchronized (f8466f) {
            try {
                if (f8467g == null) {
                    f8467g = new f();
                }
                fVar = f8467g;
            } catch (Throwable th) {
                throw th;
            }
        }
        return fVar;
    }

    private b f(InterfaceC1444n interfaceC1444n) {
        synchronized (this.f8468a) {
            try {
                for (b bVar : this.f8470c.keySet()) {
                    if (interfaceC1444n.equals(bVar.a())) {
                        return bVar;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean h(InterfaceC1444n interfaceC1444n) {
        synchronized (this.f8468a) {
            try {
                b bVarF = f(interfaceC1444n);
                if (bVarF == null) {
                    return false;
                }
                Iterator<a> it = this.f8470c.get(bVarF).iterator();
                while (it.hasNext()) {
                    if (!((T.b) p340w0.f.g(this.f8469b.get(it.next()))).t().isEmpty()) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void i(T.b bVar) {
        synchronized (this.f8468a) {
            try {
                InterfaceC1444n interfaceC1444nN = bVar.n();
                a aVarA = a.a(interfaceC1444nN, G.f.B((X0) bVar.d(), (X0) bVar.s()));
                b bVarF = f(interfaceC1444nN);
                Set<a> hashSet = bVarF != null ? this.f8470c.get(bVarF) : new HashSet<>();
                hashSet.add(aVarA);
                this.f8469b.put(aVarA, bVar);
                if (bVarF == null) {
                    b bVar2 = new b(interfaceC1444nN, this);
                    this.f8470c.put(bVar2, hashSet);
                    interfaceC1444nN.p().a(bVar2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void l(InterfaceC1444n interfaceC1444n) {
        synchronized (this.f8468a) {
            try {
                b bVarF = f(interfaceC1444n);
                if (bVarF == null) {
                    return;
                }
                Iterator<a> it = this.f8470c.get(bVarF).iterator();
                while (it.hasNext()) {
                    ((T.b) p340w0.f.g(this.f8469b.get(it.next()))).v();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void p(InterfaceC1444n interfaceC1444n) {
        synchronized (this.f8468a) {
            try {
                Iterator<a> it = this.f8470c.get(f(interfaceC1444n)).iterator();
                while (it.hasNext()) {
                    T.b bVar = this.f8469b.get(it.next());
                    if (!((T.b) p340w0.f.g(bVar)).t().isEmpty()) {
                        bVar.y();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void a(T.b bVar, L0 l10, List<AbstractC3243k> list, Collection<K0> collection, p369y.a aVar) {
        synchronized (this.f8468a) {
            try {
                p340w0.f.a(!collection.isEmpty());
                this.f8472e = aVar;
                InterfaceC1444n interfaceC1444nN = bVar.n();
                b bVarF = f(interfaceC1444nN);
                if (bVarF == null) {
                    return;
                }
                Set<a> set = this.f8470c.get(bVarF);
                p369y.a aVar2 = this.f8472e;
                if (aVar2 == null || aVar2.a() != 2) {
                    Iterator<a> it = set.iterator();
                    while (it.hasNext()) {
                        T.b bVar2 = (T.b) p340w0.f.g(this.f8469b.get(it.next()));
                        if (!bVar2.equals(bVar) && !bVar2.t().isEmpty()) {
                            throw new IllegalArgumentException("Multiple LifecycleCameras with use cases are registered to the same LifecycleOwner.");
                        }
                    }
                }
                try {
                    bVar.g().e0(l10);
                    bVar.g().c0(list);
                    bVar.f(collection);
                    if (interfaceC1444nN.p().getState().d(AbstractC1440j.b.STARTED)) {
                        j(interfaceC1444nN);
                    }
                } catch (G.f.a e10) {
                    throw new IllegalArgumentException(e10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void b() {
        synchronized (this.f8468a) {
            try {
                Iterator it = new HashSet(this.f8470c.keySet()).iterator();
                while (it.hasNext()) {
                    o(((b) it.next()).a());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    T.b c(InterfaceC1444n interfaceC1444n, G.f fVar) {
        synchronized (this.f8468a) {
            try {
                p340w0.f.b(this.f8469b.get(a.a(interfaceC1444n, fVar.D())) == null, "LifecycleCamera already exists for the given LifecycleOwner and set of cameras");
                T.b bVar = new T.b(interfaceC1444n, fVar);
                if (fVar.J().isEmpty()) {
                    bVar.v();
                }
                if (interfaceC1444n.p().getState() == AbstractC1440j.b.DESTROYED) {
                    return bVar;
                }
                i(bVar);
                return bVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    T.b e(InterfaceC1444n interfaceC1444n, G.f.b bVar) {
        T.b bVar2;
        synchronized (this.f8468a) {
            bVar2 = this.f8469b.get(a.a(interfaceC1444n, bVar));
        }
        return bVar2;
    }

    Collection<T.b> g() {
        Collection<T.b> collectionUnmodifiableCollection;
        synchronized (this.f8468a) {
            collectionUnmodifiableCollection = Collections.unmodifiableCollection(this.f8469b.values());
        }
        return collectionUnmodifiableCollection;
    }

    void j(InterfaceC1444n interfaceC1444n) {
        synchronized (this.f8468a) {
            try {
                if (h(interfaceC1444n)) {
                    if (this.f8471d.isEmpty()) {
                        this.f8471d.push(interfaceC1444n);
                    } else {
                        p369y.a aVar = this.f8472e;
                        if (aVar == null || aVar.a() != 2) {
                            InterfaceC1444n interfaceC1444nPeek = this.f8471d.peek();
                            if (!interfaceC1444n.equals(interfaceC1444nPeek)) {
                                l(interfaceC1444nPeek);
                                this.f8471d.remove(interfaceC1444n);
                                this.f8471d.push(interfaceC1444n);
                            }
                        }
                    }
                    p(interfaceC1444n);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void k(InterfaceC1444n interfaceC1444n) {
        synchronized (this.f8468a) {
            try {
                this.f8471d.remove(interfaceC1444n);
                l(interfaceC1444n);
                if (!this.f8471d.isEmpty()) {
                    p(this.f8471d.peek());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void m(Collection<K0> collection) {
        synchronized (this.f8468a) {
            try {
                Iterator<a> it = this.f8469b.keySet().iterator();
                while (it.hasNext()) {
                    T.b bVar = this.f8469b.get(it.next());
                    boolean zIsEmpty = bVar.t().isEmpty();
                    bVar.w(collection);
                    if (!zIsEmpty && bVar.t().isEmpty()) {
                        k(bVar.n());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void n() {
        synchronized (this.f8468a) {
            try {
                Iterator<a> it = this.f8469b.keySet().iterator();
                while (it.hasNext()) {
                    T.b bVar = this.f8469b.get(it.next());
                    bVar.x();
                    k(bVar.n());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void o(InterfaceC1444n interfaceC1444n) {
        synchronized (this.f8468a) {
            try {
                b bVarF = f(interfaceC1444n);
                if (bVarF == null) {
                    return;
                }
                k(interfaceC1444n);
                Iterator<a> it = this.f8470c.get(bVarF).iterator();
                while (it.hasNext()) {
                    this.f8469b.remove(it.next());
                }
                this.f8470c.remove(bVarF);
                bVarF.a().p().c(bVarF);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
