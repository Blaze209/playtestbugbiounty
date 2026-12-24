package T8;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: renamed from: T8.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ImmutableList.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1093y<E> extends AbstractC1091w<E> implements List<E>, RandomAccess {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final f0<Object> f8772u = new b(U.f8649x, 0);

    /* JADX INFO: renamed from: T8.y$a */
    /* JADX INFO: compiled from: ImmutableList.java */
    public static final class a<E> extends AbstractC1091w.a<E> {
        public a() {
            this(4);
        }

        @Override // T8.AbstractC1091w.b
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public a<E> a(E e10) {
            super.d(e10);
            return this;
        }

        public a<E> i(E... eArr) {
            super.e(eArr);
            return this;
        }

        public a<E> j(Iterable<? extends E> iterable) {
            super.b(iterable);
            return this;
        }

        public AbstractC1093y<E> k() {
            this.f8769c = true;
            return AbstractC1093y.r(this.f8767a, this.f8768b);
        }

        AbstractC1093y<E> l(Comparator<? super E> comparator) {
            this.f8769c = true;
            Arrays.sort(this.f8767a, 0, this.f8768b, comparator);
            return AbstractC1093y.r(this.f8767a, this.f8768b);
        }

        a(int i10) {
            super(i10);
        }
    }

    /* JADX INFO: renamed from: T8.y$b */
    /* JADX INFO: compiled from: ImmutableList.java */
    static class b<E> extends AbstractC1070a<E> {

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final AbstractC1093y<E> f8773v;

        b(AbstractC1093y<E> abstractC1093y, int i10) {
            super(abstractC1093y.size(), i10);
            this.f8773v = abstractC1093y;
        }

        @Override // T8.AbstractC1070a
        protected E a(int i10) {
            return this.f8773v.get(i10);
        }
    }

    /* JADX INFO: renamed from: T8.y$c */
    /* JADX INFO: compiled from: ImmutableList.java */
    class c extends AbstractC1093y<E> {

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final transient int f8774v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final transient int f8775w;

        c(int i10, int i11) {
            this.f8774v = i10;
            this.f8775w = i11;
        }

        @Override // T8.AbstractC1093y, java.util.List
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public AbstractC1093y<E> subList(int i10, int i11) {
            S8.n.o(i10, i11, this.f8775w);
            AbstractC1093y abstractC1093y = AbstractC1093y.this;
            int i12 = this.f8774v;
            return abstractC1093y.subList(i10 + i12, i11 + i12);
        }

        @Override // T8.AbstractC1091w
        Object[] f() {
            return AbstractC1093y.this.f();
        }

        @Override // java.util.List
        public E get(int i10) {
            S8.n.h(i10, this.f8775w);
            return AbstractC1093y.this.get(i10 + this.f8774v);
        }

        @Override // T8.AbstractC1093y, T8.AbstractC1091w, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // T8.AbstractC1093y, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // T8.AbstractC1091w
        int m() {
            return AbstractC1093y.this.n() + this.f8774v + this.f8775w;
        }

        @Override // T8.AbstractC1091w
        int n() {
            return AbstractC1093y.this.n() + this.f8774v;
        }

        @Override // T8.AbstractC1091w
        boolean o() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f8775w;
        }

        @Override // T8.AbstractC1093y, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i10) {
            return super.listIterator(i10);
        }
    }

    AbstractC1093y() {
    }

    public static <E> AbstractC1093y<E> A(E e10) {
        return u(e10);
    }

    public static <E> AbstractC1093y<E> B(E e10, E e11) {
        return u(e10, e11);
    }

    public static <E> AbstractC1093y<E> C(E e10, E e11, E e12) {
        return u(e10, e11, e12);
    }

    public static <E> AbstractC1093y<E> D(E e10, E e11, E e12, E e13, E e14) {
        return u(e10, e11, e12, e13, e14);
    }

    public static <E> AbstractC1093y<E> E(E e10, E e11, E e12, E e13, E e14, E e15, E e16) {
        return u(e10, e11, e12, e13, e14, e15, e16);
    }

    @SafeVarargs
    public static <E> AbstractC1093y<E> F(E e10, E e11, E e12, E e13, E e14, E e15, E e16, E e17, E e18, E e19, E e20, E e21, E... eArr) {
        S8.n.e(eArr.length <= 2147483635, "the total number of elements must fit in an int");
        Object[] objArr = new Object[eArr.length + 12];
        objArr[0] = e10;
        objArr[1] = e11;
        objArr[2] = e12;
        objArr[3] = e13;
        objArr[4] = e14;
        objArr[5] = e15;
        objArr[6] = e16;
        objArr[7] = e17;
        objArr[8] = e18;
        objArr[9] = e19;
        objArr[10] = e20;
        objArr[11] = e21;
        System.arraycopy(eArr, 0, objArr, 12, eArr.length);
        return u(objArr);
    }

    public static <E> AbstractC1093y<E> G(Comparator<? super E> comparator, Iterable<? extends E> iterable) {
        S8.n.j(comparator);
        Object[] objArrK = D.k(iterable);
        P.b(objArrK);
        Arrays.sort(objArrK, comparator);
        return q(objArrK);
    }

    static <E> AbstractC1093y<E> q(Object[] objArr) {
        return r(objArr, objArr.length);
    }

    static <E> AbstractC1093y<E> r(Object[] objArr, int i10) {
        return i10 == 0 ? z() : new U(objArr, i10);
    }

    public static <E> a<E> s() {
        return new a<>();
    }

    public static <E> a<E> t(int i10) {
        C1080k.b(i10, "expectedSize");
        return new a<>(i10);
    }

    private static <E> AbstractC1093y<E> u(Object... objArr) {
        return q(P.b(objArr));
    }

    public static <E> AbstractC1093y<E> v(Collection<? extends E> collection) {
        if (!(collection instanceof AbstractC1091w)) {
            return u(collection.toArray());
        }
        AbstractC1093y<E> abstractC1093yB = ((AbstractC1091w) collection).b();
        return abstractC1093yB.o() ? q(abstractC1093yB.toArray()) : abstractC1093yB;
    }

    public static <E> AbstractC1093y<E> w(E[] eArr) {
        return eArr.length == 0 ? z() : u((Object[]) eArr.clone());
    }

    public static <E> AbstractC1093y<E> z() {
        return (AbstractC1093y<E>) U.f8649x;
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: H */
    public AbstractC1093y<E> subList(int i10, int i11) {
        S8.n.o(i10, i11, size());
        int i12 = i11 - i10;
        if (i12 == size()) {
            return this;
        }
        return i12 == 0 ? z() : I(i10, i11);
    }

    AbstractC1093y<E> I(int i10, int i11) {
        return new c(i10, i11 - i10);
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int i10, E e10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int i10, Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // T8.AbstractC1091w
    int c(Object[] objArr, int i10) {
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            objArr[i10 + i11] = get(i11);
        }
        return i10 + size;
    }

    @Override // T8.AbstractC1091w, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return G.c(this, obj);
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int size = size();
        int i10 = 1;
        for (int i11 = 0; i11 < size; i11++) {
            i10 = ~(~((i10 * 31) + get(i11).hashCode()));
        }
        return i10;
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return G.d(this, obj);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return G.f(this, obj);
    }

    @Override // T8.AbstractC1091w, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: p */
    public e0<E> iterator() {
        return listIterator();
    }

    @Override // java.util.List
    @Deprecated
    public final E remove(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final E set(int i10, E e10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public f0<E> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public f0<E> listIterator(int i10) {
        S8.n.m(i10, size());
        return isEmpty() ? (f0<E>) f8772u : new b(this, i10);
    }

    @Override // T8.AbstractC1091w
    @Deprecated
    public final AbstractC1093y<E> b() {
        return this;
    }
}
