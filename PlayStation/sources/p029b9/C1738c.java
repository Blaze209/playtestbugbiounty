package p029b9;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: b9.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Component.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C1738c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f21973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<D<? super T>> f21974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<q> f21975c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f21976d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f21977e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final g<T> f21978f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Set<Class<?>> f21979g;

    public static <T> b<T> c(D<T> d10) {
        return new b<>(d10, new D[0]);
    }

    @SafeVarargs
    public static <T> b<T> d(D<T> d10, D<? super T>... dArr) {
        return new b<>(d10, dArr);
    }

    public static <T> b<T> e(Class<T> cls) {
        return new b<>(cls, new Class[0]);
    }

    @SafeVarargs
    public static <T> b<T> f(Class<T> cls, Class<? super T>... clsArr) {
        return new b<>(cls, clsArr);
    }

    public static <T> C1738c<T> l(final T t10, Class<T> cls) {
        return m(cls).e(new g() { // from class: b9.a
            @Override // p029b9.g
            public final Object a(InterfaceC1739d interfaceC1739d) {
                return C1738c.q(t10, interfaceC1739d);
            }
        }).d();
    }

    public static <T> b<T> m(Class<T> cls) {
        return e(cls).f();
    }

    @SafeVarargs
    public static <T> C1738c<T> s(final T t10, Class<T> cls, Class<? super T>... clsArr) {
        return f(cls, clsArr).e(new g() { // from class: b9.b
            @Override // p029b9.g
            public final Object a(InterfaceC1739d interfaceC1739d) {
                return C1738c.r(t10, interfaceC1739d);
            }
        }).d();
    }

    public Set<q> g() {
        return this.f21975c;
    }

    public g<T> h() {
        return this.f21978f;
    }

    public String i() {
        return this.f21973a;
    }

    public Set<D<? super T>> j() {
        return this.f21974b;
    }

    public Set<Class<?>> k() {
        return this.f21979g;
    }

    public boolean n() {
        return this.f21976d == 1;
    }

    public boolean o() {
        return this.f21976d == 2;
    }

    public boolean p() {
        return this.f21977e == 0;
    }

    public C1738c<T> t(g<T> gVar) {
        return new C1738c<>(this.f21973a, this.f21974b, this.f21975c, this.f21976d, this.f21977e, gVar, this.f21979g);
    }

    public String toString() {
        return "Component<" + Arrays.toString(this.f21974b.toArray()) + ">{" + this.f21976d + ", type=" + this.f21977e + ", deps=" + Arrays.toString(this.f21975c.toArray()) + "}";
    }

    /* JADX INFO: renamed from: b9.c$b */
    /* JADX INFO: compiled from: Component.java */
    public static class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f21980a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Set<D<? super T>> f21981b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Set<q> f21982c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f21983d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f21984e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private g<T> f21985f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Set<Class<?>> f21986g;

        /* JADX INFO: Access modifiers changed from: private */
        public b<T> f() {
            this.f21984e = 1;
            return this;
        }

        private b<T> h(int i10) {
            C.d(this.f21983d == 0, "Instantiation type has already been set.");
            this.f21983d = i10;
            return this;
        }

        private void i(D<?> d10) {
            C.a(!this.f21981b.contains(d10), "Components are not allowed to depend on interfaces they themselves provide.");
        }

        public b<T> b(q qVar) {
            C.c(qVar, "Null dependency");
            i(qVar.b());
            this.f21982c.add(qVar);
            return this;
        }

        public b<T> c() {
            return h(1);
        }

        public C1738c<T> d() {
            C.d(this.f21985f != null, "Missing required property: factory.");
            return new C1738c<>(this.f21980a, new HashSet(this.f21981b), new HashSet(this.f21982c), this.f21983d, this.f21984e, this.f21985f, this.f21986g);
        }

        public b<T> e(g<T> gVar) {
            this.f21985f = (g) C.c(gVar, "Null factory");
            return this;
        }

        public b<T> g(String str) {
            this.f21980a = str;
            return this;
        }

        @SafeVarargs
        private b(Class<T> cls, Class<? super T>... clsArr) {
            this.f21980a = null;
            HashSet hashSet = new HashSet();
            this.f21981b = hashSet;
            this.f21982c = new HashSet();
            this.f21983d = 0;
            this.f21984e = 0;
            this.f21986g = new HashSet();
            C.c(cls, "Null interface");
            hashSet.add(D.b(cls));
            for (Class<? super T> cls2 : clsArr) {
                C.c(cls2, "Null interface");
                this.f21981b.add(D.b(cls2));
            }
        }

        @SafeVarargs
        private b(D<T> d10, D<? super T>... dArr) {
            this.f21980a = null;
            HashSet hashSet = new HashSet();
            this.f21981b = hashSet;
            this.f21982c = new HashSet();
            this.f21983d = 0;
            this.f21984e = 0;
            this.f21986g = new HashSet();
            C.c(d10, "Null interface");
            hashSet.add(d10);
            for (D<? super T> d11 : dArr) {
                C.c(d11, "Null interface");
            }
            Collections.addAll(this.f21981b, dArr);
        }
    }

    private C1738c(String str, Set<D<? super T>> set, Set<q> set2, int i10, int i11, g<T> gVar, Set<Class<?>> set3) {
        this.f21973a = str;
        this.f21974b = Collections.unmodifiableSet(set);
        this.f21975c = Collections.unmodifiableSet(set2);
        this.f21976d = i10;
        this.f21977e = i11;
        this.f21978f = gVar;
        this.f21979g = Collections.unmodifiableSet(set3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object q(Object obj, InterfaceC1739d interfaceC1739d) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object r(Object obj, InterfaceC1739d interfaceC1739d) {
        return obj;
    }
}
