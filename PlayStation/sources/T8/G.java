package T8;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.AbstractSequentialList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: Lists.java */
/* JADX INFO: loaded from: classes2.dex */
public final class G {

    /* JADX INFO: compiled from: Lists.java */
    private static class a<F, T> extends AbstractList<T> implements RandomAccess, Serializable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final List<F> f8623q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final S8.f<? super F, ? extends T> f8624u;

        /* JADX INFO: renamed from: T8.G$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Lists.java */
        class C0123a extends d0<F, T> {
            C0123a(ListIterator listIterator) {
                super(listIterator);
            }

            @Override // T8.c0
            T a(F f10) {
                return a.this.f8624u.apply(f10);
            }
        }

        a(List<F> list, S8.f<? super F, ? extends T> fVar) {
            this.f8623q = (List) S8.n.j(list);
            this.f8624u = (S8.f) S8.n.j(fVar);
        }

        @Override // java.util.AbstractList, java.util.List
        public T get(int i10) {
            return this.f8624u.apply(this.f8623q.get(i10));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.f8623q.isEmpty();
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator<T> iterator() {
            return listIterator();
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator<T> listIterator(int i10) {
            return new C0123a(this.f8623q.listIterator(i10));
        }

        @Override // java.util.AbstractList, java.util.List
        public T remove(int i10) {
            return this.f8624u.apply(this.f8623q.remove(i10));
        }

        @Override // java.util.AbstractList
        protected void removeRange(int i10, int i11) {
            this.f8623q.subList(i10, i11).clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f8623q.size();
        }
    }

    /* JADX INFO: compiled from: Lists.java */
    private static class b<F, T> extends AbstractSequentialList<T> implements Serializable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final List<F> f8626q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final S8.f<? super F, ? extends T> f8627u;

        /* JADX INFO: compiled from: Lists.java */
        class a extends d0<F, T> {
            a(ListIterator listIterator) {
                super(listIterator);
            }

            @Override // T8.c0
            T a(F f10) {
                return b.this.f8627u.apply(f10);
            }
        }

        b(List<F> list, S8.f<? super F, ? extends T> fVar) {
            this.f8626q = (List) S8.n.j(list);
            this.f8627u = (S8.f) S8.n.j(fVar);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.f8626q.isEmpty();
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator<T> listIterator(int i10) {
            return new a(this.f8626q.listIterator(i10));
        }

        @Override // java.util.AbstractList
        protected void removeRange(int i10, int i11) {
            this.f8626q.subList(i10, i11).clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f8626q.size();
        }
    }

    static <T> List<T> a(Iterable<T> iterable) {
        return (List) iterable;
    }

    static int b(int i10) {
        C1080k.b(i10, "arraySize");
        return W8.f.l(((long) i10) + 5 + ((long) (i10 / 10)));
    }

    static boolean c(List<?> list, Object obj) {
        if (obj == S8.n.j(list)) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        List list2 = (List) obj;
        int size = list.size();
        if (size != list2.size()) {
            return false;
        }
        if (!(list instanceof RandomAccess) || !(list2 instanceof RandomAccess)) {
            return E.e(list.iterator(), list2.iterator());
        }
        for (int i10 = 0; i10 < size; i10++) {
            if (!S8.j.a(list.get(i10), list2.get(i10))) {
                return false;
            }
        }
        return true;
    }

    static int d(List<?> list, Object obj) {
        if (list instanceof RandomAccess) {
            return e(list, obj);
        }
        ListIterator<?> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            if (S8.j.a(obj, listIterator.next())) {
                return listIterator.previousIndex();
            }
        }
        return -1;
    }

    private static int e(List<?> list, Object obj) {
        int size = list.size();
        int i10 = 0;
        if (obj == null) {
            while (i10 < size) {
                if (list.get(i10) == null) {
                    return i10;
                }
                i10++;
            }
            return -1;
        }
        while (i10 < size) {
            if (obj.equals(list.get(i10))) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    static int f(List<?> list, Object obj) {
        if (list instanceof RandomAccess) {
            return g(list, obj);
        }
        ListIterator<?> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            if (S8.j.a(obj, listIterator.previous())) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    private static int g(List<?> list, Object obj) {
        if (obj == null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                if (list.get(size) == null) {
                    return size;
                }
            }
            return -1;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            if (obj.equals(list.get(size2))) {
                return size2;
            }
        }
        return -1;
    }

    public static <E> ArrayList<E> h() {
        return new ArrayList<>();
    }

    public static <E> ArrayList<E> i(Iterator<? extends E> it) {
        ArrayList<E> arrayListH = h();
        E.a(arrayListH, it);
        return arrayListH;
    }

    @SafeVarargs
    public static <E> ArrayList<E> j(E... eArr) {
        S8.n.j(eArr);
        ArrayList<E> arrayList = new ArrayList<>(b(eArr.length));
        Collections.addAll(arrayList, eArr);
        return arrayList;
    }

    public static <F, T> List<T> k(List<F> list, S8.f<? super F, ? extends T> fVar) {
        return list instanceof RandomAccess ? new a(list, fVar) : new b(list, fVar);
    }
}
