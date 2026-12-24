package T8;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: Iterators.java */
/* JADX INFO: loaded from: classes2.dex */
public final class E {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Iterators.java */
    class a<T> extends AbstractC1071b<T> {

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Iterator f8615v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ S8.o f8616w;

        a(Iterator it, S8.o oVar) {
            this.f8615v = it;
            this.f8616w = oVar;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // T8.AbstractC1071b
        protected T a() {
            while (this.f8615v.hasNext()) {
                T t10 = (T) this.f8615v.next();
                if (this.f8616w.apply(t10)) {
                    return t10;
                }
            }
            return c();
        }
    }

    /* JADX INFO: compiled from: Iterators.java */
    private static final class b<T> extends AbstractC1070a<T> {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        static final f0<Object> f8617w = new b(new Object[0], 0);

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final T[] f8618v;

        b(T[] tArr, int i10) {
            super(tArr.length, i10);
            this.f8618v = tArr;
        }

        @Override // T8.AbstractC1070a
        protected T a(int i10) {
            return this.f8618v[i10];
        }
    }

    /* JADX INFO: compiled from: Iterators.java */
    private enum c implements Iterator<Object> {
        INSTANCE;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            C1080k.c(false);
        }
    }

    /* JADX INFO: compiled from: Iterators.java */
    private static final class d<T> extends e0<T> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final T f8621q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private boolean f8622u;

        d(T t10) {
            this.f8621q = t10;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f8622u;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.f8622u) {
                throw new NoSuchElementException();
            }
            this.f8622u = true;
            return this.f8621q;
        }
    }

    public static <T> boolean a(Collection<T> collection, Iterator<? extends T> it) {
        S8.n.j(collection);
        S8.n.j(it);
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= collection.add(it.next());
        }
        return zAdd;
    }

    public static <T> boolean b(Iterator<T> it, S8.o<? super T> oVar) {
        return o(it, oVar) != -1;
    }

    static void c(Iterator<?> it) {
        S8.n.j(it);
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }

    public static boolean d(Iterator<?> it, Object obj) {
        if (obj == null) {
            while (it.hasNext()) {
                if (it.next() == null) {
                    return true;
                }
            }
            return false;
        }
        while (it.hasNext()) {
            if (obj.equals(it.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean e(Iterator<?> it, Iterator<?> it2) {
        while (it.hasNext()) {
            if (!it2.hasNext() || !S8.j.a(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    static <T> e0<T> f() {
        return g();
    }

    static <T> f0<T> g() {
        return (f0<T>) b.f8617w;
    }

    static <T> Iterator<T> h() {
        return c.INSTANCE;
    }

    public static <T> e0<T> i(Iterator<T> it, S8.o<? super T> oVar) {
        S8.n.j(it);
        S8.n.j(oVar);
        return new a(it, oVar);
    }

    public static <T> T j(Iterator<T> it, S8.o<? super T> oVar) {
        S8.n.j(it);
        S8.n.j(oVar);
        while (it.hasNext()) {
            T next = it.next();
            if (oVar.apply(next)) {
                return next;
            }
        }
        throw new NoSuchElementException();
    }

    public static <T> T k(Iterator<T> it) {
        T next;
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    public static <T> T l(Iterator<? extends T> it, T t10) {
        return it.hasNext() ? (T) k(it) : t10;
    }

    public static <T> T m(Iterator<? extends T> it, T t10) {
        return it.hasNext() ? it.next() : t10;
    }

    public static <T> T n(Iterator<T> it) {
        T next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("expected one element but was: <");
        sb2.append(next);
        for (int i10 = 0; i10 < 4 && it.hasNext(); i10++) {
            sb2.append(", ");
            sb2.append(it.next());
        }
        if (it.hasNext()) {
            sb2.append(", ...");
        }
        sb2.append('>');
        throw new IllegalArgumentException(sb2.toString());
    }

    public static <T> int o(Iterator<T> it, S8.o<? super T> oVar) {
        S8.n.k(oVar, "predicate");
        int i10 = 0;
        while (it.hasNext()) {
            if (oVar.apply(it.next())) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    static <T> T p(Iterator<T> it) {
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        it.remove();
        return next;
    }

    public static boolean q(Iterator<?> it, Collection<?> collection) {
        S8.n.j(collection);
        boolean z10 = false;
        while (it.hasNext()) {
            if (collection.contains(it.next())) {
                it.remove();
                z10 = true;
            }
        }
        return z10;
    }

    public static <T> boolean r(Iterator<T> it, S8.o<? super T> oVar) {
        S8.n.j(oVar);
        boolean z10 = false;
        while (it.hasNext()) {
            if (oVar.apply(it.next())) {
                it.remove();
                z10 = true;
            }
        }
        return z10;
    }

    public static <T> e0<T> s(T t10) {
        return new d(t10);
    }
}
