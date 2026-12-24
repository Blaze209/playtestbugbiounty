package T8;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: renamed from: T8.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ComparatorOrdering.java */
/* JADX INFO: loaded from: classes2.dex */
final class C1084o<T> extends Q<T> implements Serializable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final Comparator<T> f8759q;

    C1084o(Comparator<T> comparator) {
        this.f8759q = (Comparator) S8.n.j(comparator);
    }

    @Override // T8.Q, java.util.Comparator
    public int compare(T t10, T t11) {
        return this.f8759q.compare(t10, t11);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1084o) {
            return this.f8759q.equals(((C1084o) obj).f8759q);
        }
        return false;
    }

    public int hashCode() {
        return this.f8759q.hashCode();
    }

    public String toString() {
        return this.f8759q.toString();
    }
}
