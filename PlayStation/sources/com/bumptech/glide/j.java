package com.bumptech.glide;

import Z3.t;
import Z3.v;
import com.bumptech.glide.load.ImageHeaderParser;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p056d4.n;
import p056d4.o;
import p056d4.p;

/* JADX INFO: compiled from: Registry.java */
/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f23302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p224o4.a f23303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p224o4.e f23304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p224o4.f f23305d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.bumptech.glide.load.data.f f23306e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p179l4.f f23307f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p224o4.b f23308g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p224o4.d f23309h = new p224o4.d();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p224o4.c f23310i = new p224o4.c();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final p340w0.d<List<Throwable>> f23311j;

    /* JADX INFO: compiled from: Registry.java */
    public static class a extends RuntimeException {
        public a(String str) {
            super(str);
        }
    }

    /* JADX INFO: compiled from: Registry.java */
    public static final class b extends a {
        public b() {
            super("Failed to find image header parser.");
        }
    }

    /* JADX INFO: compiled from: Registry.java */
    public static class c extends a {
        public c(Object obj) {
            super("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }

        public <M> c(M m10, List<n<M, ?>> list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + m10);
        }

        public c(Class<?> cls, Class<?> cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }
    }

    /* JADX INFO: compiled from: Registry.java */
    public static class d extends a {
        public d(Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    /* JADX INFO: compiled from: Registry.java */
    public static class e extends a {
        public e(Class<?> cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    public j() {
        p340w0.d<List<Throwable>> dVarE = p299t4.a.e();
        this.f23311j = dVarE;
        this.f23302a = new p(dVarE);
        this.f23303b = new p224o4.a();
        this.f23304c = new p224o4.e();
        this.f23305d = new p224o4.f();
        this.f23306e = new com.bumptech.glide.load.data.f();
        this.f23307f = new p179l4.f();
        this.f23308g = new p224o4.b();
        u(Arrays.asList("Gif", "Bitmap", "BitmapDrawable"));
    }

    private <Data, TResource, Transcode> List<Z3.i<Data, TResource, Transcode>> f(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        ArrayList arrayList = new ArrayList();
        for (Class cls4 : this.f23304c.d(cls, cls2)) {
            for (Class cls5 : this.f23307f.b(cls4, cls3)) {
                arrayList.add(new Z3.i(cls, cls4, cls5, this.f23304c.b(cls, cls4), this.f23307f.a(cls4, cls5), this.f23311j));
            }
        }
        return arrayList;
    }

    public <Data> j a(Class<Data> cls, X3.d<Data> dVar) {
        this.f23303b.a(cls, dVar);
        return this;
    }

    public <TResource> j b(Class<TResource> cls, X3.l<TResource> lVar) {
        this.f23305d.a(cls, lVar);
        return this;
    }

    public <Data, TResource> j c(Class<Data> cls, Class<TResource> cls2, X3.k<Data, TResource> kVar) {
        e("legacy_append", cls, cls2, kVar);
        return this;
    }

    public <Model, Data> j d(Class<Model> cls, Class<Data> cls2, o<Model, Data> oVar) {
        this.f23302a.a(cls, cls2, oVar);
        return this;
    }

    public <Data, TResource> j e(String str, Class<Data> cls, Class<TResource> cls2, X3.k<Data, TResource> kVar) {
        this.f23304c.a(str, kVar, cls, cls2);
        return this;
    }

    public List<ImageHeaderParser> g() {
        List<ImageHeaderParser> listB = this.f23308g.b();
        if (listB.isEmpty()) {
            throw new b();
        }
        return listB;
    }

    public <Data, TResource, Transcode> t<Data, TResource, Transcode> h(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        t<Data, TResource, Transcode> tVarA = this.f23310i.a(cls, cls2, cls3);
        if (this.f23310i.c(tVarA)) {
            return null;
        }
        if (tVarA == null) {
            List<Z3.i<Data, TResource, Transcode>> listF = f(cls, cls2, cls3);
            tVarA = listF.isEmpty() ? null : new t<>(cls, cls2, cls3, listF, this.f23311j);
            this.f23310i.d(cls, cls2, cls3, tVarA);
        }
        return tVarA;
    }

    public <Model> List<n<Model, ?>> i(Model model) {
        return this.f23302a.d(model);
    }

    public <Model, TResource, Transcode> List<Class<?>> j(Class<Model> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        List<Class<?>> listA = this.f23309h.a(cls, cls2, cls3);
        if (listA == null) {
            listA = new ArrayList<>();
            Iterator<Class<?>> it = this.f23302a.c(cls).iterator();
            while (it.hasNext()) {
                for (Class<?> cls4 : this.f23304c.d(it.next(), cls2)) {
                    if (!this.f23307f.b(cls4, cls3).isEmpty() && !listA.contains(cls4)) {
                        listA.add(cls4);
                    }
                }
            }
            this.f23309h.b(cls, cls2, cls3, Collections.unmodifiableList(listA));
        }
        return listA;
    }

    public <X> X3.l<X> k(v<X> vVar) {
        X3.l<X> lVarB = this.f23305d.b(vVar.b());
        if (lVarB != null) {
            return lVarB;
        }
        throw new d(vVar.b());
    }

    public <X> com.bumptech.glide.load.data.e<X> l(X x10) {
        return this.f23306e.a(x10);
    }

    public <X> X3.d<X> m(X x10) {
        X3.d<X> dVarB = this.f23303b.b(x10.getClass());
        if (dVarB != null) {
            return dVarB;
        }
        throw new e(x10.getClass());
    }

    public boolean n(v<?> vVar) {
        return this.f23305d.b(vVar.b()) != null;
    }

    public <Data, TResource> j o(Class<Data> cls, Class<TResource> cls2, X3.k<Data, TResource> kVar) {
        p("legacy_prepend_all", cls, cls2, kVar);
        return this;
    }

    public <Data, TResource> j p(String str, Class<Data> cls, Class<TResource> cls2, X3.k<Data, TResource> kVar) {
        this.f23304c.e(str, kVar, cls, cls2);
        return this;
    }

    public j q(ImageHeaderParser imageHeaderParser) {
        this.f23308g.a(imageHeaderParser);
        return this;
    }

    public j r(com.bumptech.glide.load.data.e.a<?> aVar) {
        this.f23306e.b(aVar);
        return this;
    }

    public <TResource, Transcode> j s(Class<TResource> cls, Class<Transcode> cls2, p179l4.e<TResource, Transcode> eVar) {
        this.f23307f.c(cls, cls2, eVar);
        return this;
    }

    public <Model, Data> j t(Class<Model> cls, Class<Data> cls2, o<? extends Model, ? extends Data> oVar) {
        this.f23302a.f(cls, cls2, oVar);
        return this;
    }

    public final j u(List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.add("legacy_prepend_all");
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        arrayList.add("legacy_append");
        this.f23304c.f(arrayList);
        return this;
    }
}
