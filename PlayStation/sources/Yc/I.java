package Yc;

/* JADX INFO: compiled from: PackageViewDescriptorFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f11397a = a.f11398a;

    /* JADX INFO: compiled from: PackageViewDescriptorFactory.kt */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f11398a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Vc.H<I> f11399b = new Vc.H<>("PackageViewDescriptorFactory");

        private a() {
        }

        public final Vc.H<I> a() {
            return f11399b;
        }
    }

    /* JADX INFO: compiled from: PackageViewDescriptorFactory.kt */
    public static final class b implements I {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f11400b = new b();

        private b() {
        }

        @Override // Yc.I
        public Vc.W a(F module, p323ud.c fqName, Ld.n storageManager) {
            kotlin.jvm.internal.l.g(module, "module");
            kotlin.jvm.internal.l.g(fqName, "fqName");
            kotlin.jvm.internal.l.g(storageManager, "storageManager");
            return new C1255x(module, fqName, storageManager);
        }
    }

    Vc.W a(F f10, p323ud.c cVar, Ld.n nVar);
}
