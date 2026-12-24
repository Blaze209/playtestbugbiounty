package T8;

import java.util.Comparator;
import java.util.Map;

/* JADX INFO: compiled from: Ordering.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Q<T> implements Comparator<T> {
    protected Q() {
    }

    public static <T> Q<T> b(Comparator<T> comparator) {
        return comparator instanceof Q ? (Q) comparator : new C1084o(comparator);
    }

    public static <C extends Comparable> Q<C> d() {
        return N.f8642q;
    }

    public <U extends T> Q<U> a(Comparator<? super U> comparator) {
        return new C1086q(this, (Comparator) S8.n.j(comparator));
    }

    public <E extends T> AbstractC1093y<E> c(Iterable<E> iterable) {
        return AbstractC1093y.G(this, iterable);
    }

    @Override // java.util.Comparator
    public abstract int compare(T t10, T t11);

    <T2 extends T> Q<Map.Entry<T2, ?>> e() {
        return (Q<Map.Entry<T2, ?>>) f(I.e());
    }

    public <F> Q<F> f(S8.f<F, ? extends T> fVar) {
        return new C1079j(fVar, this);
    }

    public <S extends T> Q<S> g() {
        return new Y(this);
    }
}
