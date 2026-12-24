package T8;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: compiled from: ImmutableSet.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class C<E> extends AbstractC1091w<E> implements Set<E> {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private transient AbstractC1093y<E> f8612u;

    /* JADX INFO: compiled from: ImmutableSet.java */
    public static class a<E> extends AbstractC1091w.a<E> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object[] f8613d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f8614e;

        public a() {
            super(4);
        }

        private void k(E e10) {
            Objects.requireNonNull(this.f8613d);
            int length = this.f8613d.length - 1;
            int iHashCode = e10.hashCode();
            int iB = C1089u.b(iHashCode);
            while (true) {
                int i10 = iB & length;
                Object[] objArr = this.f8613d;
                Object obj = objArr[i10];
                if (obj == null) {
                    objArr[i10] = e10;
                    this.f8614e += iHashCode;
                    super.d(e10);
                    return;
                } else if (obj.equals(e10)) {
                    return;
                } else {
                    iB = i10 + 1;
                }
            }
        }

        @Override // T8.AbstractC1091w.b
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public a<E> a(E e10) {
            S8.n.j(e10);
            if (this.f8613d != null && C.s(this.f8768b) <= this.f8613d.length) {
                k(e10);
                return this;
            }
            this.f8613d = null;
            super.d(e10);
            return this;
        }

        public a<E> i(E... eArr) {
            if (this.f8613d != null) {
                for (E e10 : eArr) {
                    a(e10);
                }
            } else {
                super.e(eArr);
            }
            return this;
        }

        public a<E> j(Iterable<? extends E> iterable) {
            S8.n.j(iterable);
            if (this.f8613d != null) {
                Iterator<? extends E> it = iterable.iterator();
                while (it.hasNext()) {
                    a(it.next());
                }
            } else {
                super.b(iterable);
            }
            return this;
        }

        public C<E> l() {
            C<E> cT;
            int i10 = this.f8768b;
            if (i10 == 0) {
                return C.y();
            }
            if (i10 == 1) {
                Object obj = this.f8767a[0];
                Objects.requireNonNull(obj);
                return C.z(obj);
            }
            if (this.f8613d == null || C.s(i10) != this.f8613d.length) {
                cT = C.t(this.f8768b, this.f8767a);
                this.f8768b = cT.size();
            } else {
                Object[] objArrCopyOf = C.E(this.f8768b, this.f8767a.length) ? Arrays.copyOf(this.f8767a, this.f8768b) : this.f8767a;
                int i11 = this.f8614e;
                Object[] objArr = this.f8613d;
                cT = new W<>(objArrCopyOf, i11, objArr, objArr.length - 1, this.f8768b);
            }
            this.f8769c = true;
            this.f8613d = null;
            return cT;
        }
    }

    C() {
    }

    public static <E> C<E> A(E e10, E e11) {
        return t(2, e10, e11);
    }

    public static <E> C<E> B(E e10, E e11, E e12) {
        return t(3, e10, e11, e12);
    }

    public static <E> C<E> C(E e10, E e11, E e12, E e13, E e14) {
        return t(5, e10, e11, e12, e13, e14);
    }

    @SafeVarargs
    public static <E> C<E> D(E e10, E e11, E e12, E e13, E e14, E e15, E... eArr) {
        S8.n.e(eArr.length <= 2147483641, "the total number of elements must fit in an int");
        int length = eArr.length + 6;
        Object[] objArr = new Object[length];
        objArr[0] = e10;
        objArr[1] = e11;
        objArr[2] = e12;
        objArr[3] = e13;
        objArr[4] = e14;
        objArr[5] = e15;
        System.arraycopy(eArr, 0, objArr, 6, eArr.length);
        return t(length, objArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean E(int i10, int i11) {
        return i10 < (i11 >> 1) + (i11 >> 2);
    }

    static int s(int i10) {
        int iMax = Math.max(i10, 2);
        if (iMax >= 751619276) {
            S8.n.e(iMax < 1073741824, "collection too large");
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> C<E> t(int i10, Object... objArr) {
        if (i10 == 0) {
            return y();
        }
        if (i10 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return z(obj);
        }
        int iS = s(i10);
        Object[] objArr2 = new Object[iS];
        int i11 = iS - 1;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < i10; i14++) {
            Object objA = P.a(objArr[i14], i14);
            int iHashCode = objA.hashCode();
            int iB = C1089u.b(iHashCode);
            while (true) {
                int i15 = iB & i11;
                Object obj2 = objArr2[i15];
                if (obj2 == null) {
                    objArr[i13] = objA;
                    objArr2[i15] = objA;
                    i12 += iHashCode;
                    i13++;
                    break;
                }
                if (obj2.equals(objA)) {
                    break;
                }
                iB++;
            }
        }
        Arrays.fill(objArr, i13, i10, (Object) null);
        if (i13 == 1) {
            Object obj3 = objArr[0];
            Objects.requireNonNull(obj3);
            return new b0(obj3);
        }
        if (s(i13) < iS / 2) {
            return t(i13, objArr);
        }
        if (E(i13, objArr.length)) {
            objArr = Arrays.copyOf(objArr, i13);
        }
        return new W(objArr, i12, objArr2, i11, i13);
    }

    public static <E> C<E> u(Collection<? extends E> collection) {
        if ((collection instanceof C) && !(collection instanceof SortedSet)) {
            C<E> c10 = (C) collection;
            if (!c10.o()) {
                return c10;
            }
        }
        Object[] array = collection.toArray();
        return t(array.length, array);
    }

    public static <E> C<E> v(E[] eArr) {
        int length = eArr.length;
        if (length != 0) {
            return length != 1 ? t(eArr.length, (Object[]) eArr.clone()) : z(eArr[0]);
        }
        return y();
    }

    public static <E> C<E> y() {
        return W.f8667B;
    }

    public static <E> C<E> z(E e10) {
        return new b0(e10);
    }

    @Override // T8.AbstractC1091w
    public AbstractC1093y<E> b() {
        AbstractC1093y<E> abstractC1093y = this.f8612u;
        if (abstractC1093y != null) {
            return abstractC1093y;
        }
        AbstractC1093y<E> abstractC1093yW = w();
        this.f8612u = abstractC1093yW;
        return abstractC1093yW;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof C) && x() && ((C) obj).x() && hashCode() != obj.hashCode()) {
            return false;
        }
        return a0.a(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return a0.d(this);
    }

    @Override // T8.AbstractC1091w, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public abstract e0<E> iterator();

    AbstractC1093y<E> w() {
        return AbstractC1093y.q(toArray());
    }

    boolean x() {
        return false;
    }
}
