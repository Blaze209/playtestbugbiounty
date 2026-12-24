package Z3;

import android.util.Log;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: SourceGenerator.java */
/* JADX INFO: loaded from: classes.dex */
class z implements f, f.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final g<?> f12710q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final f.a f12711u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f12712v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private c f12713w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Object f12714x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private volatile d4.n.a<?> f12715y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private d f12716z;

    /* JADX INFO: compiled from: SourceGenerator.java */
    class a implements com.bumptech.glide.load.data.d.a<Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ d4.n.a f12717q;

        a(d4.n.a aVar) {
            this.f12717q = aVar;
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void c(Exception exc) {
            if (z.this.g(this.f12717q)) {
                z.this.i(this.f12717q, exc);
            }
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void f(Object obj) {
            if (z.this.g(this.f12717q)) {
                z.this.h(this.f12717q, obj);
            }
        }
    }

    z(g<?> gVar, f.a aVar) {
        this.f12710q = gVar;
        this.f12711u = aVar;
    }

    private void c(Object obj) {
        long jB = p284s4.f.b();
        try {
            X3.d<X> dVarP = this.f12710q.p(obj);
            e eVar = new e(dVarP, obj, this.f12710q.k());
            this.f12716z = new d(this.f12715y.f30905a, this.f12710q.o());
            this.f12710q.d().a(this.f12716z, eVar);
            if (Log.isLoggable("SourceGenerator", 2)) {
                Log.v("SourceGenerator", "Finished encoding source to cache, key: " + this.f12716z + ", data: " + obj + ", encoder: " + dVarP + ", duration: " + p284s4.f.a(jB));
            }
            this.f12715y.f30907c.b();
            this.f12713w = new c(Collections.singletonList(this.f12715y.f30905a), this.f12710q, this);
        } catch (Throwable th) {
            this.f12715y.f30907c.b();
            throw th;
        }
    }

    private boolean f() {
        return this.f12712v < this.f12710q.g().size();
    }

    private void j(d4.n.a<?> aVar) {
        this.f12715y.f30907c.e(this.f12710q.l(), new a(aVar));
    }

    @Override // Z3.f
    public boolean a() {
        Object obj = this.f12714x;
        if (obj != null) {
            this.f12714x = null;
            c(obj);
        }
        c cVar = this.f12713w;
        if (cVar != null && cVar.a()) {
            return true;
        }
        this.f12713w = null;
        this.f12715y = null;
        boolean z10 = false;
        while (!z10 && f()) {
            List<d4.n.a<?>> listG = this.f12710q.g();
            int i10 = this.f12712v;
            this.f12712v = i10 + 1;
            this.f12715y = listG.get(i10);
            if (this.f12715y != null && (this.f12710q.e().c(this.f12715y.f30907c.d()) || this.f12710q.t(this.f12715y.f30907c.a()))) {
                j(this.f12715y);
                z10 = true;
            }
        }
        return z10;
    }

    @Override // Z3.f.a
    public void b(X3.f fVar, Object obj, com.bumptech.glide.load.data.d<?> dVar, X3.a aVar, X3.f fVar2) {
        this.f12711u.b(fVar, obj, dVar, this.f12715y.f30907c.d(), fVar);
    }

    @Override // Z3.f
    public void cancel() {
        d4.n.a<?> aVar = this.f12715y;
        if (aVar != null) {
            aVar.f30907c.cancel();
        }
    }

    @Override // Z3.f.a
    public void d() {
        throw new UnsupportedOperationException();
    }

    @Override // Z3.f.a
    public void e(X3.f fVar, Exception exc, com.bumptech.glide.load.data.d<?> dVar, X3.a aVar) {
        this.f12711u.e(fVar, exc, dVar, this.f12715y.f30907c.d());
    }

    boolean g(d4.n.a<?> aVar) {
        d4.n.a<?> aVar2 = this.f12715y;
        return aVar2 != null && aVar2 == aVar;
    }

    void h(d4.n.a<?> aVar, Object obj) {
        j jVarE = this.f12710q.e();
        if (obj != null && jVarE.c(aVar.f30907c.d())) {
            this.f12714x = obj;
            this.f12711u.d();
        } else {
            f.a aVar2 = this.f12711u;
            X3.f fVar = aVar.f30905a;
            com.bumptech.glide.load.data.d<?> dVar = aVar.f30907c;
            aVar2.b(fVar, obj, dVar, dVar.d(), this.f12716z);
        }
    }

    void i(d4.n.a<?> aVar, Exception exc) {
        f.a aVar2 = this.f12711u;
        d dVar = this.f12716z;
        com.bumptech.glide.load.data.d<?> dVar2 = aVar.f30907c;
        aVar2.e(dVar, exc, dVar2, dVar2.d());
    }
}
