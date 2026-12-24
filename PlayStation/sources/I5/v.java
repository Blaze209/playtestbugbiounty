package I5;

/* JADX INFO: compiled from: InstrumentedMemoryCacheBitmapMemoryCacheFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public class v {

    /* JADX INFO: compiled from: InstrumentedMemoryCacheBitmapMemoryCacheFactory.java */
    class a implements z<F4.d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t f3763a;

        a(t tVar) {
            this.f3763a = tVar;
        }

        @Override // I5.z
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(F4.d dVar) {
            this.f3763a.c(dVar);
        }

        @Override // I5.z
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void b(F4.d dVar) {
            this.f3763a.m(dVar);
        }

        @Override // I5.z
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void c(F4.d dVar) {
            this.f3763a.j(dVar);
        }
    }

    public static u<F4.d, O5.e> a(x<F4.d, O5.e> xVar, t tVar) {
        tVar.f(xVar);
        return new u<>(xVar, new a(tVar));
    }
}
