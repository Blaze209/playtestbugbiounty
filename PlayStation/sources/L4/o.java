package L4;

/* JADX INFO: compiled from: Suppliers.java */
/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n<Boolean> f5598a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n<Boolean> f5599b = new c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n<String> f5600c = new d();

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Suppliers.java */
    class a<T> implements n<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f5601a;

        a(Object obj) {
            this.f5601a = obj;
        }

        @Override // L4.n
        public T get() {
            return (T) this.f5601a;
        }
    }

    /* JADX INFO: compiled from: Suppliers.java */
    class b implements n<Boolean> {
        b() {
        }

        @Override // L4.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean get() {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: compiled from: Suppliers.java */
    class c implements n<Boolean> {
        c() {
        }

        @Override // L4.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean get() {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: compiled from: Suppliers.java */
    class d implements n<String> {
        d() {
        }

        @Override // L4.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String get() {
            return "";
        }
    }

    public static <T> n<T> a(T t10) {
        return new a(t10);
    }
}
