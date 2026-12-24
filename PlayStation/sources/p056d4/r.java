package p056d4;

import X3.i;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p284s4.j;
import p340w0.d;

/* JADX INFO: compiled from: MultiModelLoaderFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final c f30921e = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final n<Object, Object> f30922f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<b<?, ?>> f30923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f30924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<b<?, ?>> f30925c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d<List<Throwable>> f30926d;

    /* JADX INFO: compiled from: MultiModelLoaderFactory.java */
    private static class a implements n<Object, Object> {
        a() {
        }

        @Override // p056d4.n
        public boolean a(Object obj) {
            return false;
        }

        @Override // p056d4.n
        public n.a<Object> b(Object obj, int i10, int i11, i iVar) {
            return null;
        }
    }

    /* JADX INFO: compiled from: MultiModelLoaderFactory.java */
    private static class b<Model, Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<Model> f30927a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Class<Data> f30928b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final o<? extends Model, ? extends Data> f30929c;

        public b(Class<Model> cls, Class<Data> cls2, o<? extends Model, ? extends Data> oVar) {
            this.f30927a = cls;
            this.f30928b = cls2;
            this.f30929c = oVar;
        }

        public boolean a(Class<?> cls) {
            return this.f30927a.isAssignableFrom(cls);
        }

        public boolean b(Class<?> cls, Class<?> cls2) {
            return a(cls) && this.f30928b.isAssignableFrom(cls2);
        }
    }

    /* JADX INFO: compiled from: MultiModelLoaderFactory.java */
    static class c {
        c() {
        }

        public <Model, Data> q<Model, Data> a(List<n<Model, Data>> list, d<List<Throwable>> dVar) {
            return new q<>(list, dVar);
        }
    }

    public r(d<List<Throwable>> dVar) {
        this(dVar, f30921e);
    }

    private <Model, Data> void a(Class<Model> cls, Class<Data> cls2, o<? extends Model, ? extends Data> oVar, boolean z10) {
        b<?, ?> bVar = new b<>(cls, cls2, oVar);
        List<b<?, ?>> list = this.f30923a;
        list.add(z10 ? list.size() : 0, bVar);
    }

    private <Model, Data> n<Model, Data> c(b<?, ?> bVar) {
        return (n) j.d(bVar.f30929c.a(this));
    }

    private static <Model, Data> n<Model, Data> f() {
        return (n<Model, Data>) f30922f;
    }

    private <Model, Data> o<Model, Data> h(b<?, ?> bVar) {
        return (o<Model, Data>) bVar.f30929c;
    }

    synchronized <Model, Data> void b(Class<Model> cls, Class<Data> cls2, o<? extends Model, ? extends Data> oVar) {
        a(cls, cls2, oVar, true);
    }

    public synchronized <Model, Data> n<Model, Data> d(Class<Model> cls, Class<Data> cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z10 = false;
            for (b<?, ?> bVar : this.f30923a) {
                if (this.f30925c.contains(bVar)) {
                    z10 = true;
                } else if (bVar.b(cls, cls2)) {
                    this.f30925c.add(bVar);
                    arrayList.add(c(bVar));
                    this.f30925c.remove(bVar);
                }
            }
            if (arrayList.size() > 1) {
                return this.f30924b.a(arrayList, this.f30926d);
            }
            if (arrayList.size() == 1) {
                return (n) arrayList.get(0);
            }
            if (!z10) {
                throw new com.bumptech.glide.j.c((Class<?>) cls, (Class<?>) cls2);
            }
            return f();
        } catch (Throwable th) {
            this.f30925c.clear();
            throw th;
        }
    }

    synchronized <Model> List<n<Model, ?>> e(Class<Model> cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (b<?, ?> bVar : this.f30923a) {
                if (!this.f30925c.contains(bVar) && bVar.a(cls)) {
                    this.f30925c.add(bVar);
                    arrayList.add(c(bVar));
                    this.f30925c.remove(bVar);
                }
            }
        } catch (Throwable th) {
            this.f30925c.clear();
            throw th;
        }
        return arrayList;
    }

    synchronized List<Class<?>> g(Class<?> cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (b<?, ?> bVar : this.f30923a) {
            if (!arrayList.contains(bVar.f30928b) && bVar.a(cls)) {
                arrayList.add(bVar.f30928b);
            }
        }
        return arrayList;
    }

    synchronized <Model, Data> List<o<? extends Model, ? extends Data>> i(Class<Model> cls, Class<Data> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<b<?, ?>> it = this.f30923a.iterator();
        while (it.hasNext()) {
            b<?, ?> next = it.next();
            if (next.b(cls, cls2)) {
                it.remove();
                arrayList.add(h(next));
            }
        }
        return arrayList;
    }

    synchronized <Model, Data> List<o<? extends Model, ? extends Data>> j(Class<Model> cls, Class<Data> cls2, o<? extends Model, ? extends Data> oVar) {
        List<o<? extends Model, ? extends Data>> listI;
        listI = i(cls, cls2);
        b(cls, cls2, oVar);
        return listI;
    }

    r(d<List<Throwable>> dVar, c cVar) {
        this.f30923a = new ArrayList();
        this.f30925c = new HashSet();
        this.f30926d = dVar;
        this.f30924b = cVar;
    }
}
