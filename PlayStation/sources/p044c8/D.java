package p044c8;

import java.util.Arrays;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class D extends AbstractC1837w implements Set {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private transient A f22613u;

    D() {
    }

    private static D o(int i10, Object... objArr) {
        if (i10 == 0) {
            return T.f22649B;
        }
        if (i10 == 1) {
            Object obj = objArr[0];
            obj.getClass();
            return new Y(obj);
        }
        int iQ = q(i10);
        Object[] objArr2 = new Object[iQ];
        int i11 = iQ - 1;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < i10; i14++) {
            Object obj2 = objArr[i14];
            P.a(obj2, i14);
            int iHashCode = obj2.hashCode();
            int iA = C1835v.a(iHashCode);
            while (true) {
                int i15 = iA & i11;
                Object obj3 = objArr2[i15];
                if (obj3 == null) {
                    objArr[i13] = obj2;
                    objArr2[i15] = obj2;
                    i12 += iHashCode;
                    i13++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                iA++;
            }
        }
        Arrays.fill(objArr, i13, i10, (Object) null);
        if (i13 == 1) {
            Object obj4 = objArr[0];
            obj4.getClass();
            return new Y(obj4);
        }
        if (q(i13) < iQ / 2) {
            return o(i13, objArr);
        }
        if (i13 <= 0) {
            objArr = Arrays.copyOf(objArr, i13);
        }
        return new T(objArr, i12, objArr2, i11, i13);
    }

    static int q(int i10) {
        int iMax = Math.max(i10, 2);
        if (iMax >= 751619276) {
            if (iMax < 1073741824) {
                return 1073741824;
            }
            throw new IllegalArgumentException("collection too large");
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1);
        do {
            iHighestOneBit += iHighestOneBit;
        } while (((double) iHighestOneBit) * 0.7d < iMax);
        return iHighestOneBit;
    }

    public static D t(Object obj, Object obj2) {
        return o(2, obj, obj2);
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof D) && p() && ((D) obj).p() && hashCode() != obj.hashCode()) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size() && containsAll(set)) {
                    return true;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return X.a(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public abstract AbstractC1799c0 iterator();

    boolean p() {
        return false;
    }

    public A r() {
        A a10 = this.f22613u;
        if (a10 != null) {
            return a10;
        }
        A aS = s();
        this.f22613u = aS;
        return aS;
    }

    A s() {
        Object[] array = toArray();
        int i10 = A.f22602v;
        return A.q(array, array.length);
    }
}
