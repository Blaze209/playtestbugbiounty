package p056d4;

import com.bumptech.glide.j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p340w0.d;

/* JADX INFO: compiled from: ModelLoaderRegistry.java */
/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f30908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f30909b;

    /* JADX INFO: compiled from: ModelLoaderRegistry.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<Class<?>, C0379a<?>> f30910a = new HashMap();

        /* JADX INFO: renamed from: d4.p$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ModelLoaderRegistry.java */
        private static class C0379a<Model> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final List<n<Model, ?>> f30911a;

            public C0379a(List<n<Model, ?>> list) {
                this.f30911a = list;
            }
        }

        a() {
        }

        public void a() {
            this.f30910a.clear();
        }

        public <Model> List<n<Model, ?>> b(Class<Model> cls) {
            C0379a<?> c0379a = this.f30910a.get(cls);
            if (c0379a == null) {
                return null;
            }
            return (List<n<Model, ?>>) c0379a.f30911a;
        }

        public <Model> void c(Class<Model> cls, List<n<Model, ?>> list) {
            if (this.f30910a.put(cls, new C0379a<>(list)) == null) {
                return;
            }
            throw new IllegalStateException("Already cached loaders for model: " + cls);
        }
    }

    public p(d<List<Throwable>> dVar) {
        this(new r(dVar));
    }

    private static <A> Class<A> b(A a10) {
        return (Class<A>) a10.getClass();
    }

    private synchronized <A> List<n<A, ?>> e(Class<A> cls) {
        List<n<A, ?>> listB;
        listB = this.f30909b.b(cls);
        if (listB == null) {
            listB = Collections.unmodifiableList(this.f30908a.e(cls));
            this.f30909b.c(cls, listB);
        }
        return listB;
    }

    private <Model, Data> void g(List<o<? extends Model, ? extends Data>> list) {
        Iterator<o<? extends Model, ? extends Data>> it = list.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    public synchronized <Model, Data> void a(Class<Model> cls, Class<Data> cls2, o<? extends Model, ? extends Data> oVar) {
        this.f30908a.b(cls, cls2, oVar);
        this.f30909b.a();
    }

    public synchronized List<Class<?>> c(Class<?> cls) {
        return this.f30908a.g(cls);
    }

    public <A> List<n<A, ?>> d(A a10) {
        List<n<A, ?>> listE = e(b(a10));
        if (listE.isEmpty()) {
            throw new j.c(a10);
        }
        int size = listE.size();
        List<n<A, ?>> listEmptyList = Collections.emptyList();
        boolean z10 = true;
        for (int i10 = 0; i10 < size; i10++) {
            n<A, ?> nVar = listE.get(i10);
            if (nVar.a(a10)) {
                if (z10) {
                    listEmptyList = new ArrayList<>(size - i10);
                    z10 = false;
                }
                listEmptyList.add(nVar);
            }
        }
        if (listEmptyList.isEmpty()) {
            throw new j.c(a10, listE);
        }
        return listEmptyList;
    }

    public synchronized <Model, Data> void f(Class<Model> cls, Class<Data> cls2, o<? extends Model, ? extends Data> oVar) {
        g(this.f30908a.j(cls, cls2, oVar));
        this.f30909b.a();
    }

    private p(r rVar) {
        this.f30909b = new a();
        this.f30908a = rVar;
    }
}
