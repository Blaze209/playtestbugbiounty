package p029b9;

import p199m9.a;
import p199m9.b;

/* JADX INFO: compiled from: OptionalProvider.java */
/* JADX INFO: loaded from: classes2.dex */
class B<T> implements b<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final a<Object> f21956c = new a() { // from class: b9.z
        @Override // p199m9.a
        public final void a(b bVar) {
            B.d(bVar);
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final b<Object> f21957d = new b() { // from class: b9.A
        @Override // p199m9.b
        public final Object get() {
            return B.e();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a<T> f21958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile b<T> f21959b;

    private B(a<T> aVar, b<T> bVar) {
        this.f21958a = aVar;
        this.f21959b = bVar;
    }

    static <T> B<T> c() {
        return new B<>(f21956c, f21957d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object e() {
        return null;
    }

    void f(b<T> bVar) {
        a<T> aVar;
        if (this.f21959b != f21957d) {
            throw new IllegalStateException("provide() can be called only once.");
        }
        synchronized (this) {
            aVar = this.f21958a;
            this.f21958a = null;
            this.f21959b = bVar;
        }
        aVar.a(bVar);
    }

    @Override // p199m9.b
    public T get() {
        return this.f21959b.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(b bVar) {
    }
}
