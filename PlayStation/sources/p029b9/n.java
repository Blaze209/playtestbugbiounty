package p029b9;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import p068e0.i;
import p154j9.c;
import p154j9.d;

/* JADX INFO: compiled from: ComponentRuntime.java */
/* JADX INFO: loaded from: classes2.dex */
public class n implements InterfaceC1739d, p077e9.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final p199m9.b<Set<Object>> f21998i = new p199m9.b() { // from class: b9.j
        @Override // p199m9.b
        public final Object get() {
            return Collections.emptySet();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<C1738c<?>, p199m9.b<?>> f21999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<D<?>, p199m9.b<?>> f22000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<D<?>, x<?>> f22001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<p199m9.b<ComponentRegistrar>> f22002d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Set<String> f22003e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final u f22004f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicReference<Boolean> f22005g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final i f22006h;

    public static b k(Executor executor) {
        return new b(executor);
    }

    private void l(List<C1738c<?>> list) {
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator<p199m9.b<ComponentRegistrar>> it = this.f22002d.iterator();
            while (it.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = it.next().get();
                    if (componentRegistrar != null) {
                        list.addAll(this.f22006h.a(componentRegistrar));
                        it.remove();
                    }
                } catch (v e10) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e10);
                }
            }
            Iterator<C1738c<?>> it2 = list.iterator();
            while (it2.hasNext()) {
                for (Object obj : it2.next().j().toArray()) {
                    if (obj.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                        if (this.f22003e.contains(obj.toString())) {
                            it2.remove();
                            break;
                        }
                        this.f22003e.add(obj.toString());
                    }
                }
            }
            if (this.f21999a.isEmpty()) {
                p.a(list);
            } else {
                ArrayList arrayList2 = new ArrayList(this.f21999a.keySet());
                arrayList2.addAll(list);
                p.a(arrayList2);
            }
            for (final C1738c<?> c1738c : list) {
                this.f21999a.put(c1738c, new w(new p199m9.b() { // from class: b9.k
                    @Override // p199m9.b
                    public final Object get() {
                        return this.f21992a.p(c1738c);
                    }
                }));
            }
            arrayList.addAll(u(list));
            arrayList.addAll(v());
            t();
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            ((Runnable) it3.next()).run();
        }
        s();
    }

    private void m(Map<C1738c<?>, p199m9.b<?>> map, boolean z10) {
        for (Map.Entry<C1738c<?>, p199m9.b<?>> entry : map.entrySet()) {
            C1738c<?> key = entry.getKey();
            p199m9.b<?> value = entry.getValue();
            if (key.n() || (key.o() && z10)) {
                value.get();
            }
        }
        this.f22004f.e();
    }

    private static <T> List<T> o(Iterable<T> iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object p(C1738c c1738c) {
        return c1738c.h().a(new E(c1738c, this));
    }

    private void s() {
        Boolean bool = this.f22005g.get();
        if (bool != null) {
            m(this.f21999a, bool.booleanValue());
        }
    }

    private void t() {
        for (C1738c<?> c1738c : this.f21999a.keySet()) {
            for (q qVar : c1738c.g()) {
                if (qVar.f() && !this.f22001c.containsKey(qVar.b())) {
                    this.f22001c.put(qVar.b(), x.b(Collections.emptySet()));
                } else if (this.f22000b.containsKey(qVar.b())) {
                    continue;
                } else {
                    if (qVar.e()) {
                        throw new y(String.format("Unsatisfied dependency for component %s: %s", c1738c, qVar.b()));
                    }
                    if (!qVar.f()) {
                        this.f22000b.put(qVar.b(), B.c());
                    }
                }
            }
        }
    }

    private List<Runnable> u(List<C1738c<?>> list) {
        ArrayList arrayList = new ArrayList();
        for (C1738c<?> c1738c : list) {
            if (c1738c.p()) {
                final p199m9.b<?> bVar = this.f21999a.get(c1738c);
                for (D<? super Object> d10 : c1738c.j()) {
                    if (this.f22000b.containsKey(d10)) {
                        final B b10 = (B) this.f22000b.get(d10);
                        arrayList.add(new Runnable() { // from class: b9.l
                            @Override // java.lang.Runnable
                            public final void run() {
                                b10.f(bVar);
                            }
                        });
                    } else {
                        this.f22000b.put(d10, bVar);
                    }
                }
            }
        }
        return arrayList;
    }

    private List<Runnable> v() {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (Map.Entry<C1738c<?>, p199m9.b<?>> entry : this.f21999a.entrySet()) {
            C1738c<?> key = entry.getKey();
            if (!key.p()) {
                p199m9.b<?> value = entry.getValue();
                for (D<? super Object> d10 : key.j()) {
                    if (!map.containsKey(d10)) {
                        map.put(d10, new HashSet());
                    }
                    ((Set) map.get(d10)).add(value);
                }
            }
        }
        for (Map.Entry entry2 : map.entrySet()) {
            if (this.f22001c.containsKey(entry2.getKey())) {
                final x<?> xVar = this.f22001c.get(entry2.getKey());
                for (final p199m9.b bVar : (Set) entry2.getValue()) {
                    arrayList.add(new Runnable() { // from class: b9.m
                        @Override // java.lang.Runnable
                        public final void run() {
                            xVar.a(bVar);
                        }
                    });
                }
            } else {
                this.f22001c.put((D) entry2.getKey(), x.b((Collection) entry2.getValue()));
            }
        }
        return arrayList;
    }

    @Override // p029b9.InterfaceC1739d
    public synchronized <T> p199m9.b<Set<T>> b(D<T> d10) {
        x<?> xVar = this.f22001c.get(d10);
        if (xVar != null) {
            return xVar;
        }
        return (p199m9.b<Set<T>>) f21998i;
    }

    @Override // p029b9.InterfaceC1739d
    public synchronized <T> p199m9.b<T> g(D<T> d10) {
        C.c(d10, "Null interface requested.");
        return (p199m9.b) this.f22000b.get(d10);
    }

    public void n(boolean z10) {
        HashMap map;
        if (i.a(this.f22005g, null, Boolean.valueOf(z10))) {
            synchronized (this) {
                map = new HashMap(this.f21999a);
            }
            m(map, z10);
        }
    }

    private n(Executor executor, Iterable<p199m9.b<ComponentRegistrar>> iterable, Collection<C1738c<?>> collection, i iVar) {
        this.f21999a = new HashMap();
        this.f22000b = new HashMap();
        this.f22001c = new HashMap();
        this.f22003e = new HashSet();
        this.f22005g = new AtomicReference<>();
        u uVar = new u(executor);
        this.f22004f = uVar;
        this.f22006h = iVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(C1738c.s(uVar, u.class, d.class, c.class));
        arrayList.add(C1738c.s(this, p077e9.a.class, new Class[0]));
        for (C1738c<?> c1738c : collection) {
            if (c1738c != null) {
                arrayList.add(c1738c);
            }
        }
        this.f22002d = o(iterable);
        l(arrayList);
    }

    /* JADX INFO: compiled from: ComponentRuntime.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Executor f22007a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<p199m9.b<ComponentRegistrar>> f22008b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List<C1738c<?>> f22009c = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private i f22010d = i.f21991a;

        b(Executor executor) {
            this.f22007a = executor;
        }

        public b b(C1738c<?> c1738c) {
            this.f22009c.add(c1738c);
            return this;
        }

        public b c(final ComponentRegistrar componentRegistrar) {
            this.f22008b.add(new p199m9.b() { // from class: b9.o
                @Override // p199m9.b
                public final Object get() {
                    return n.b.f(componentRegistrar);
                }
            });
            return this;
        }

        public b d(Collection<p199m9.b<ComponentRegistrar>> collection) {
            this.f22008b.addAll(collection);
            return this;
        }

        public n e() {
            return new n(this.f22007a, this.f22008b, this.f22009c, this.f22010d);
        }

        public b g(i iVar) {
            this.f22010d = iVar;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ ComponentRegistrar f(ComponentRegistrar componentRegistrar) {
            return componentRegistrar;
        }
    }
}
