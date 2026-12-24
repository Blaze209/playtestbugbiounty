package com.facebook.imagepipeline.producers;

import android.util.Pair;
import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: MultiplexProducer.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class V<K, T extends Closeable> implements e0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map<K, V<K, T>.a> f23887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e0<T> f23888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f23889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f23890d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f23891e;

    /* JADX INFO: compiled from: MultiplexProducer.java */
    class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final K f23892a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final CopyOnWriteArraySet<Pair<InterfaceC1882n<T>, f0>> f23893b = L4.m.a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private T f23894c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f23895d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f23896e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private C1873e f23897f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private V<K, T>.a.b f23898g;

        /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.V$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MultiplexProducer.java */
        class C0301a extends C1874f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Pair f23900a;

            C0301a(Pair pair) {
                this.f23900a = pair;
            }

            @Override // com.facebook.imagepipeline.producers.g0
            public void a() {
                boolean zRemove;
                List list;
                C1873e c1873e;
                List listT;
                List listR;
                synchronized (a.this) {
                    try {
                        zRemove = a.this.f23893b.remove(this.f23900a);
                        list = null;
                        if (!zRemove) {
                            c1873e = null;
                            listT = null;
                        } else if (a.this.f23893b.isEmpty()) {
                            c1873e = a.this.f23897f;
                            listT = null;
                        } else {
                            List listS = a.this.s();
                            listT = a.this.t();
                            listR = a.this.r();
                            c1873e = null;
                            list = listS;
                        }
                        listR = listT;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                C1873e.e(list);
                C1873e.f(listT);
                C1873e.d(listR);
                if (c1873e != null) {
                    if (!V.this.f23889c || c1873e.S()) {
                        c1873e.g();
                    } else {
                        C1873e.f(c1873e.k(J5.e.LOW));
                    }
                }
                if (zRemove) {
                    ((InterfaceC1882n) this.f23900a.first).b();
                }
            }

            @Override // com.facebook.imagepipeline.producers.C1874f, com.facebook.imagepipeline.producers.g0
            public void b() {
                C1873e.d(a.this.r());
            }

            @Override // com.facebook.imagepipeline.producers.C1874f, com.facebook.imagepipeline.producers.g0
            public void c() {
                C1873e.f(a.this.t());
            }

            @Override // com.facebook.imagepipeline.producers.C1874f, com.facebook.imagepipeline.producers.g0
            public void d() {
                C1873e.e(a.this.s());
            }
        }

        /* JADX INFO: compiled from: MultiplexProducer.java */
        private class b extends AbstractC1871c<T> {
            @Override // com.facebook.imagepipeline.producers.AbstractC1871c
            protected void g() {
                try {
                    if (V5.b.d()) {
                        V5.b.a("MultiplexProducer#onCancellation");
                    }
                    a.this.m(this);
                } finally {
                    if (V5.b.d()) {
                        V5.b.b();
                    }
                }
            }

            @Override // com.facebook.imagepipeline.producers.AbstractC1871c
            protected void h(Throwable th) {
                try {
                    if (V5.b.d()) {
                        V5.b.a("MultiplexProducer#onFailure");
                    }
                    a.this.n(this, th);
                } finally {
                    if (V5.b.d()) {
                        V5.b.b();
                    }
                }
            }

            @Override // com.facebook.imagepipeline.producers.AbstractC1871c
            protected void j(float f10) {
                try {
                    if (V5.b.d()) {
                        V5.b.a("MultiplexProducer#onProgressUpdate");
                    }
                    a.this.p(this, f10);
                } finally {
                    if (V5.b.d()) {
                        V5.b.b();
                    }
                }
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.facebook.imagepipeline.producers.AbstractC1871c
            /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
            public void i(T t10, int i10) {
                try {
                    if (V5.b.d()) {
                        V5.b.a("MultiplexProducer#onNewResult");
                    }
                    a.this.o(this, t10, i10);
                } finally {
                    if (V5.b.d()) {
                        V5.b.b();
                    }
                }
            }

            private b() {
            }
        }

        public a(K k10) {
            this.f23892a = k10;
        }

        private void g(Pair<InterfaceC1882n<T>, f0> pair, f0 f0Var) {
            f0Var.t(new C0301a(pair));
        }

        private void i(Closeable closeable) {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (IOException e10) {
                    throw new RuntimeException(e10);
                }
            }
        }

        private synchronized boolean j() {
            Iterator<Pair<InterfaceC1882n<T>, f0>> it = this.f23893b.iterator();
            while (it.hasNext()) {
                if (((f0) it.next().second).m0()) {
                    return true;
                }
            }
            return false;
        }

        private synchronized boolean k() {
            Iterator<Pair<InterfaceC1882n<T>, f0>> it = this.f23893b.iterator();
            while (it.hasNext()) {
                if (!((f0) it.next().second).S()) {
                    return false;
                }
            }
            return true;
        }

        private synchronized J5.e l() {
            J5.e eVarD;
            eVarD = J5.e.LOW;
            Iterator<Pair<InterfaceC1882n<T>, f0>> it = this.f23893b.iterator();
            while (it.hasNext()) {
                eVarD = J5.e.d(eVarD, ((f0) it.next().second).b());
            }
            return eVarD;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void q(T4.e eVar) {
            synchronized (this) {
                try {
                    L4.k.b(Boolean.valueOf(this.f23897f == null));
                    L4.k.b(Boolean.valueOf(this.f23898g == null));
                    if (this.f23893b.isEmpty()) {
                        V.this.k(this.f23892a, this);
                        return;
                    }
                    f0 f0Var = (f0) this.f23893b.iterator().next().second;
                    C1873e c1873e = new C1873e(f0Var.p(), f0Var.getId(), f0Var.j0(), f0Var.c(), f0Var.v0(), k(), j(), l(), f0Var.A());
                    this.f23897f = c1873e;
                    c1873e.I(f0Var.getExtras());
                    if (eVar.d()) {
                        this.f23897f.e0("started_as_prefetch", Boolean.valueOf(eVar.b()));
                    }
                    V<K, T>.a.b bVar = new b();
                    this.f23898g = bVar;
                    V.this.f23888b.b(bVar, this.f23897f);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized List<g0> r() {
            C1873e c1873e = this.f23897f;
            if (c1873e == null) {
                return null;
            }
            return c1873e.i(j());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized List<g0> s() {
            C1873e c1873e = this.f23897f;
            if (c1873e == null) {
                return null;
            }
            return c1873e.j(k());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized List<g0> t() {
            C1873e c1873e = this.f23897f;
            if (c1873e == null) {
                return null;
            }
            return c1873e.k(l());
        }

        /* JADX WARN: Multi-variable type inference failed */
        public boolean h(InterfaceC1882n<T> interfaceC1882n, f0 f0Var) {
            Pair<InterfaceC1882n<T>, f0> pairCreate = Pair.create(interfaceC1882n, f0Var);
            synchronized (this) {
                try {
                    if (V.this.i(this.f23892a) != this) {
                        return false;
                    }
                    this.f23893b.add(pairCreate);
                    List<g0> listS = s();
                    List<g0> listT = t();
                    List<g0> listR = r();
                    Closeable closeableG = this.f23894c;
                    float f10 = this.f23895d;
                    int i10 = this.f23896e;
                    C1873e.e(listS);
                    C1873e.f(listT);
                    C1873e.d(listR);
                    synchronized (pairCreate) {
                        try {
                            synchronized (this) {
                                try {
                                    if (closeableG != this.f23894c) {
                                        closeableG = null;
                                    } else if (closeableG != null) {
                                        closeableG = V.this.g(closeableG);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            if (closeableG != null) {
                                if (f10 > 0.0f) {
                                    interfaceC1882n.c(f10);
                                }
                                interfaceC1882n.d(closeableG, i10);
                                i(closeableG);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    g(pairCreate, f0Var);
                    return true;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }

        public void m(V<K, T>.a.b bVar) {
            synchronized (this) {
                try {
                    if (this.f23898g != bVar) {
                        return;
                    }
                    this.f23898g = null;
                    this.f23897f = null;
                    i(this.f23894c);
                    this.f23894c = null;
                    q(T4.e.UNSET);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void n(V<K, T>.a.b bVar, Throwable th) {
            synchronized (this) {
                try {
                    if (this.f23898g != bVar) {
                        return;
                    }
                    this.f23893b.clear();
                    V.this.k(this.f23892a, this);
                    i(this.f23894c);
                    this.f23894c = null;
                    for (Pair<InterfaceC1882n<T>, f0> pair : this.f23893b) {
                        synchronized (pair) {
                            try {
                                ((f0) pair.second).j0().k((f0) pair.second, V.this.f23890d, th, null);
                                C1873e c1873e = this.f23897f;
                                if (c1873e != null) {
                                    ((f0) pair.second).I(c1873e.getExtras());
                                }
                                ((InterfaceC1882n) pair.first).a(th);
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }

        public void o(V<K, T>.a.b bVar, T t10, int i10) {
            synchronized (this) {
                try {
                    if (this.f23898g != bVar) {
                        return;
                    }
                    i(this.f23894c);
                    this.f23894c = null;
                    int size = this.f23893b.size();
                    if (AbstractC1871c.f(i10)) {
                        this.f23894c = (T) V.this.g(t10);
                        this.f23896e = i10;
                    } else {
                        this.f23893b.clear();
                        V.this.k(this.f23892a, this);
                    }
                    for (Pair<InterfaceC1882n<T>, f0> pair : this.f23893b) {
                        synchronized (pair) {
                            try {
                                if (AbstractC1871c.e(i10)) {
                                    ((f0) pair.second).j0().j((f0) pair.second, V.this.f23890d, null);
                                    C1873e c1873e = this.f23897f;
                                    if (c1873e != null) {
                                        ((f0) pair.second).I(c1873e.getExtras());
                                    }
                                    ((f0) pair.second).e0(V.this.f23891e, Integer.valueOf(size));
                                }
                                ((InterfaceC1882n) pair.first).d(t10, i10);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public void p(V<K, T>.a.b bVar, float f10) {
            synchronized (this) {
                try {
                    if (this.f23898g != bVar) {
                        return;
                    }
                    this.f23895d = f10;
                    for (Pair<InterfaceC1882n<T>, f0> pair : this.f23893b) {
                        synchronized (pair) {
                            ((InterfaceC1882n) pair.first).c(f10);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    protected V(e0<T> e0Var, String str, String str2) {
        this(e0Var, str, str2, false);
    }

    private synchronized V<K, T>.a h(K k10) {
        V<K, T>.a aVar;
        aVar = new a(k10);
        this.f23887a.put(k10, aVar);
        return aVar;
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public void b(InterfaceC1882n<T> interfaceC1882n, f0 f0Var) {
        V<K, T>.a aVarI;
        boolean z10;
        try {
            if (V5.b.d()) {
                V5.b.a("MultiplexProducer#produceResults");
            }
            f0Var.j0().e(f0Var, this.f23890d);
            K kJ = j(f0Var);
            do {
                synchronized (this) {
                    try {
                        aVarI = i(kJ);
                        if (aVarI == null) {
                            aVarI = h(kJ);
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } while (!aVarI.h(interfaceC1882n, f0Var));
            if (z10) {
                aVarI.q(T4.e.e(f0Var.S()));
            }
            if (V5.b.d()) {
                V5.b.b();
            }
        } catch (Throwable th2) {
            if (V5.b.d()) {
                V5.b.b();
            }
            throw th2;
        }
    }

    protected abstract T g(T t10);

    protected synchronized V<K, T>.a i(K k10) {
        return this.f23887a.get(k10);
    }

    protected abstract K j(f0 f0Var);

    protected synchronized void k(K k10, V<K, T>.a aVar) {
        if (this.f23887a.get(k10) == aVar) {
            this.f23887a.remove(k10);
        }
    }

    protected V(e0<T> e0Var, String str, String str2, boolean z10) {
        this.f23888b = e0Var;
        this.f23887a = new HashMap();
        this.f23889c = z10;
        this.f23890d = str;
        this.f23891e = str2;
    }
}
