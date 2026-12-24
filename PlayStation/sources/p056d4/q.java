package p056d4;

import X3.f;
import X3.i;
import com.bumptech.glide.h;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p284s4.j;
import p340w0.d;

/* JADX INFO: compiled from: MultiModelLoader.java */
/* JADX INFO: loaded from: classes.dex */
class q<Model, Data> implements n<Model, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<n<Model, Data>> f30912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d<List<Throwable>> f30913b;

    /* JADX INFO: compiled from: MultiModelLoader.java */
    static class a<Data> implements com.bumptech.glide.load.data.d<Data>, com.bumptech.glide.load.data.d.a<Data> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final List<com.bumptech.glide.load.data.d<Data>> f30914q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final d<List<Throwable>> f30915u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f30916v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private h f30917w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private com.bumptech.glide.load.data.d.a<? super Data> f30918x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private List<Throwable> f30919y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private boolean f30920z;

        a(List<com.bumptech.glide.load.data.d<Data>> list, d<List<Throwable>> dVar) {
            this.f30915u = dVar;
            j.c(list);
            this.f30914q = list;
            this.f30916v = 0;
        }

        private void g() {
            if (this.f30920z) {
                return;
            }
            if (this.f30916v < this.f30914q.size() - 1) {
                this.f30916v++;
                e(this.f30917w, this.f30918x);
            } else {
                j.d(this.f30919y);
                this.f30918x.c(new Z3.q("Fetch failed", new ArrayList(this.f30919y)));
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public Class<Data> a() {
            return this.f30914q.get(0).a();
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
            List<Throwable> list = this.f30919y;
            if (list != null) {
                this.f30915u.a(list);
            }
            this.f30919y = null;
            Iterator<com.bumptech.glide.load.data.d<Data>> it = this.f30914q.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void c(Exception exc) {
            ((List) j.d(this.f30919y)).add(exc);
            g();
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
            this.f30920z = true;
            Iterator<com.bumptech.glide.load.data.d<Data>> it = this.f30914q.iterator();
            while (it.hasNext()) {
                it.next().cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public X3.a d() {
            return this.f30914q.get(0).d();
        }

        @Override // com.bumptech.glide.load.data.d
        public void e(h hVar, com.bumptech.glide.load.data.d.a<? super Data> aVar) {
            this.f30917w = hVar;
            this.f30918x = aVar;
            this.f30919y = this.f30915u.b();
            this.f30914q.get(this.f30916v).e(hVar, this);
            if (this.f30920z) {
                cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void f(Data data) {
            if (data != null) {
                this.f30918x.f(data);
            } else {
                g();
            }
        }
    }

    q(List<n<Model, Data>> list, d<List<Throwable>> dVar) {
        this.f30912a = list;
        this.f30913b = dVar;
    }

    @Override // p056d4.n
    public boolean a(Model model) {
        Iterator<n<Model, Data>> it = this.f30912a.iterator();
        while (it.hasNext()) {
            if (it.next().a(model)) {
                return true;
            }
        }
        return false;
    }

    @Override // p056d4.n
    public n.a<Data> b(Model model, int i10, int i11, i iVar) {
        n.a<Data> aVarB;
        int size = this.f30912a.size();
        ArrayList arrayList = new ArrayList(size);
        f fVar = null;
        for (int i12 = 0; i12 < size; i12++) {
            n<Model, Data> nVar = this.f30912a.get(i12);
            if (nVar.a(model) && (aVarB = nVar.b(model, i10, i11, iVar)) != null) {
                fVar = aVarB.f30905a;
                arrayList.add(aVarB.f30907c);
            }
        }
        if (arrayList.isEmpty() || fVar == null) {
            return null;
        }
        return new n.a<>(fVar, new a(arrayList, this.f30913b));
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.f30912a.toArray()) + '}';
    }
}
