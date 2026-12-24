package T8;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: renamed from: T8.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CompoundOrdering.java */
/* JADX INFO: loaded from: classes2.dex */
final class C1086q<T> extends Q<T> implements Serializable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final Comparator<? super T>[] f8764q;

    C1086q(Comparator<? super T> comparator, Comparator<? super T> comparator2) {
        this.f8764q = new Comparator[]{comparator, comparator2};
    }

    @Override // T8.Q, java.util.Comparator
    public int compare(T t10, T t11) {
        int i10 = 0;
        while (true) {
            Comparator<? super T>[] comparatorArr = this.f8764q;
            if (i10 >= comparatorArr.length) {
                return 0;
            }
            int iCompare = comparatorArr[i10].compare(t10, t11);
            if (iCompare != 0) {
                return iCompare;
            }
            i10++;
        }
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1086q) {
            return Arrays.equals(this.f8764q, ((C1086q) obj).f8764q);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f8764q);
    }

    public String toString() {
        return "Ordering.compound(" + Arrays.toString(this.f8764q) + ")";
    }
}
