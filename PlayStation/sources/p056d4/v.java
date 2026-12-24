package p056d4;

import X3.i;
import com.bumptech.glide.h;
import p269r4.d;

/* JADX INFO: compiled from: UnitModelLoader.java */
/* JADX INFO: loaded from: classes.dex */
public class v<Model> implements n<Model, Model> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final v<?> f30938a = new v<>();

    @Deprecated
    public v() {
    }

    public static <T> v<T> c() {
        return (v<T>) f30938a;
    }

    @Override // p056d4.n
    public boolean a(Model model) {
        return true;
    }

    @Override // p056d4.n
    public n.a<Model> b(Model model, int i10, int i11, i iVar) {
        return new n.a<>(new d(model), new b(model));
    }

    /* JADX INFO: compiled from: UnitModelLoader.java */
    public static class a<Model> implements o<Model, Model> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a<?> f30939a = new a<>();

        @Deprecated
        public a() {
        }

        public static <T> a<T> c() {
            return (a<T>) f30939a;
        }

        @Override // p056d4.o
        public n<Model, Model> a(r rVar) {
            return v.c();
        }

        @Override // p056d4.o
        public void b() {
        }
    }

    /* JADX INFO: compiled from: UnitModelLoader.java */
    private static class b<Model> implements com.bumptech.glide.load.data.d<Model> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Model f30940q;

        b(Model model) {
            this.f30940q = model;
        }

        @Override // com.bumptech.glide.load.data.d
        public Class<Model> a() {
            return (Class<Model>) this.f30940q.getClass();
        }

        @Override // com.bumptech.glide.load.data.d
        public X3.a d() {
            return X3.a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void e(h hVar, com.bumptech.glide.load.data.d.a<? super Model> aVar) {
            aVar.f(this.f30940q);
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }
    }
}
