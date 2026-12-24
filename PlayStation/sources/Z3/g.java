package Z3;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DecodeHelper.java */
/* JADX INFO: loaded from: classes.dex */
final class g<Transcode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<d4.n.a<?>> f12512a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<X3.f> f12513b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.bumptech.glide.e f12514c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f12515d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f12516e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f12517f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Class<?> f12518g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private h.e f12519h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private X3.i f12520i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Map<Class<?>, X3.m<?>> f12521j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Class<Transcode> f12522k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f12523l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f12524m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private X3.f f12525n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private com.bumptech.glide.h f12526o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private j f12527p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f12528q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f12529r;

    g() {
    }

    void a() {
        this.f12514c = null;
        this.f12515d = null;
        this.f12525n = null;
        this.f12518g = null;
        this.f12522k = null;
        this.f12520i = null;
        this.f12526o = null;
        this.f12521j = null;
        this.f12527p = null;
        this.f12512a.clear();
        this.f12523l = false;
        this.f12513b.clear();
        this.f12524m = false;
    }

    p007a4.b b() {
        return this.f12514c.b();
    }

    List<X3.f> c() {
        if (!this.f12524m) {
            this.f12524m = true;
            this.f12513b.clear();
            List<d4.n.a<?>> listG = g();
            int size = listG.size();
            for (int i10 = 0; i10 < size; i10++) {
                d4.n.a<?> aVar = listG.get(i10);
                if (!this.f12513b.contains(aVar.f30905a)) {
                    this.f12513b.add(aVar.f30905a);
                }
                for (int i11 = 0; i11 < aVar.f30906b.size(); i11++) {
                    if (!this.f12513b.contains(aVar.f30906b.get(i11))) {
                        this.f12513b.add(aVar.f30906b.get(i11));
                    }
                }
            }
        }
        return this.f12513b;
    }

    p024b4.a d() {
        return this.f12519h.a();
    }

    j e() {
        return this.f12527p;
    }

    int f() {
        return this.f12517f;
    }

    List<d4.n.a<?>> g() {
        if (!this.f12523l) {
            this.f12523l = true;
            this.f12512a.clear();
            List listI = this.f12514c.i().i(this.f12515d);
            int size = listI.size();
            for (int i10 = 0; i10 < size; i10++) {
                d4.n.a<?> aVarB = ((p056d4.n) listI.get(i10)).b(this.f12515d, this.f12516e, this.f12517f, this.f12520i);
                if (aVarB != null) {
                    this.f12512a.add(aVarB);
                }
            }
        }
        return this.f12512a;
    }

    <Data> t<Data, ?, Transcode> h(Class<Data> cls) {
        return this.f12514c.i().h(cls, this.f12518g, this.f12522k);
    }

    Class<?> i() {
        return this.f12515d.getClass();
    }

    List<p056d4.n<File, ?>> j(File file) {
        return this.f12514c.i().i(file);
    }

    X3.i k() {
        return this.f12520i;
    }

    com.bumptech.glide.h l() {
        return this.f12526o;
    }

    List<Class<?>> m() {
        return this.f12514c.i().j(this.f12515d.getClass(), this.f12518g, this.f12522k);
    }

    <Z> X3.l<Z> n(v<Z> vVar) {
        return this.f12514c.i().k(vVar);
    }

    X3.f o() {
        return this.f12525n;
    }

    <X> X3.d<X> p(X x10) {
        return this.f12514c.i().m(x10);
    }

    Class<?> q() {
        return this.f12522k;
    }

    <Z> X3.m<Z> r(Class<Z> cls) {
        X3.m<Z> mVar = (X3.m) this.f12521j.get(cls);
        if (mVar == null) {
            for (Map.Entry<Class<?>, X3.m<?>> entry : this.f12521j.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    mVar = (X3.m) entry.getValue();
                    break;
                }
            }
        }
        if (mVar != null) {
            return mVar;
        }
        if (!this.f12521j.isEmpty() || !this.f12528q) {
            return p088f4.e.c();
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    int s() {
        return this.f12516e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    boolean t(Class<?> cls) {
        return h(cls) != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    <R> void u(com.bumptech.glide.e eVar, Object obj, X3.f fVar, int i10, int i11, j jVar, Class<?> cls, Class<R> cls2, com.bumptech.glide.h hVar, X3.i iVar, Map<Class<?>, X3.m<?>> map, boolean z10, boolean z11, h.e eVar2) {
        this.f12514c = eVar;
        this.f12515d = obj;
        this.f12525n = fVar;
        this.f12516e = i10;
        this.f12517f = i11;
        this.f12527p = jVar;
        this.f12518g = cls;
        this.f12519h = eVar2;
        this.f12522k = cls2;
        this.f12526o = hVar;
        this.f12520i = iVar;
        this.f12521j = map;
        this.f12528q = z10;
        this.f12529r = z11;
    }

    boolean v(v<?> vVar) {
        return this.f12514c.i().n(vVar);
    }

    boolean w() {
        return this.f12529r;
    }

    boolean x(X3.f fVar) {
        List<d4.n.a<?>> listG = g();
        int size = listG.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (listG.get(i10).f30905a.equals(fVar)) {
                return true;
            }
        }
        return false;
    }
}
