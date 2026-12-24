package I5;

/* JADX INFO: compiled from: EncodedMemoryCacheFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public class s {

    /* JADX INFO: compiled from: EncodedMemoryCacheFactory.java */
    class a implements z<F4.d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t f3760a;

        a(t tVar) {
            this.f3760a = tVar;
        }

        @Override // I5.z
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(F4.d dVar) {
            this.f3760a.n(dVar);
        }

        @Override // I5.z
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void b(F4.d dVar) {
            this.f3760a.d(dVar);
        }

        @Override // I5.z
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void c(F4.d dVar) {
            this.f3760a.h(dVar);
        }
    }

    public static u<F4.d, O4.h> a(x<F4.d, O4.h> xVar, t tVar) {
        tVar.a(xVar);
        return new u<>(xVar, new a(tVar));
    }
}
