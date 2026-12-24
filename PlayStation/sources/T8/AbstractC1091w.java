package T8;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Spliterator;
import java.util.Spliterators;

/* JADX INFO: renamed from: T8.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ImmutableCollection.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1091w<E> extends AbstractCollection<E> implements Serializable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Object[] f8766q = new Object[0];

    /* JADX INFO: renamed from: T8.w$a */
    /* JADX INFO: compiled from: ImmutableCollection.java */
    static abstract class a<E> extends b<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object[] f8767a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f8768b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f8769c;

        a(int i10) {
            C1080k.b(i10, "initialCapacity");
            this.f8767a = new Object[i10];
            this.f8768b = 0;
        }

        private void g(int i10) {
            Object[] objArr = this.f8767a;
            int iC = b.c(objArr.length, this.f8768b + i10);
            if (iC > objArr.length || this.f8769c) {
                this.f8767a = Arrays.copyOf(this.f8767a, iC);
                this.f8769c = false;
            }
        }

        @Override // T8.AbstractC1091w.b
        public b<E> b(Iterable<? extends E> iterable) {
            if (iterable instanceof Collection) {
                Collection collection = (Collection) iterable;
                g(collection.size());
                if (collection instanceof AbstractC1091w) {
                    this.f8768b = ((AbstractC1091w) collection).c(this.f8767a, this.f8768b);
                    return this;
                }
            }
            super.b(iterable);
            return this;
        }

        public a<E> d(E e10) {
            S8.n.j(e10);
            g(1);
            Object[] objArr = this.f8767a;
            int i10 = this.f8768b;
            this.f8768b = i10 + 1;
            objArr[i10] = e10;
            return this;
        }

        public b<E> e(E... eArr) {
            f(eArr, eArr.length);
            return this;
        }

        final void f(Object[] objArr, int i10) {
            P.c(objArr, i10);
            g(i10);
            System.arraycopy(objArr, 0, this.f8767a, this.f8768b, i10);
            this.f8768b += i10;
        }
    }

    /* JADX INFO: renamed from: T8.w$b */
    /* JADX INFO: compiled from: ImmutableCollection.java */
    public static abstract class b<E> {
        b() {
        }

        static int c(int i10, int i11) {
            if (i11 < 0) {
                throw new IllegalArgumentException("cannot store more than MAX_VALUE elements");
            }
            if (i11 <= i10) {
                return i10;
            }
            int iHighestOneBit = i10 + (i10 >> 1) + 1;
            if (iHighestOneBit < i11) {
                iHighestOneBit = Integer.highestOneBit(i11 - 1) << 1;
            }
            if (iHighestOneBit < 0) {
                return Integer.MAX_VALUE;
            }
            return iHighestOneBit;
        }

        public abstract b<E> a(E e10);

        public b<E> b(Iterable<? extends E> iterable) {
            Iterator<? extends E> it = iterable.iterator();
            while (it.hasNext()) {
                a(it.next());
            }
            return this;
        }
    }

    AbstractC1091w() {
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean add(E e10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean addAll(Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    public AbstractC1093y<E> b() {
        return isEmpty() ? AbstractC1093y.z() : AbstractC1093y.q(toArray());
    }

    int c(Object[] objArr, int i10) {
        e0<E> it = iterator();
        while (it.hasNext()) {
            objArr[i10] = it.next();
            i10++;
        }
        return i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public abstract boolean contains(Object obj);

    Object[] f() {
        return null;
    }

    int m() {
        throw new UnsupportedOperationException();
    }

    int n() {
        throw new UnsupportedOperationException();
    }

    abstract boolean o();

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: p */
    public abstract e0<E> iterator();

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Spliterator<E> spliterator() {
        return Spliterators.spliterator(this, 1296);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(f8766q);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        S8.n.j(tArr);
        int size = size();
        if (tArr.length < size) {
            Object[] objArrF = f();
            if (objArrF != null) {
                return (T[]) S.a(objArrF, n(), m(), tArr);
            }
            tArr = (T[]) P.d(tArr, size);
        } else if (tArr.length > size) {
            tArr[size] = null;
        }
        c(tArr, 0);
        return tArr;
    }
}
