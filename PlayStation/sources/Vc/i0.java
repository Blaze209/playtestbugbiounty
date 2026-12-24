package Vc;

/* JADX INFO: compiled from: SourceElement.java */
/* JADX INFO: loaded from: classes3.dex */
public interface i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i0 f10124a = new a();

    /* JADX INFO: compiled from: SourceElement.java */
    static class a implements i0 {
        a() {
        }

        private static /* synthetic */ void d(int i10) {
            throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/descriptors/SourceElement$1", "getContainingFile"));
        }

        @Override // Vc.i0
        public j0 a() {
            j0 j0Var = j0.f10126a;
            if (j0Var == null) {
                d(0);
            }
            return j0Var;
        }

        public String toString() {
            return "NO_SOURCE";
        }
    }

    j0 a();
}
