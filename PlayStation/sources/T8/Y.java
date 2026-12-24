package T8;

import java.io.Serializable;

/* JADX INFO: compiled from: ReverseOrdering.java */
/* JADX INFO: loaded from: classes2.dex */
final class Y<T> extends Q<T> implements Serializable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final Q<? super T> f8674q;

    Y(Q<? super T> q10) {
        this.f8674q = (Q) S8.n.j(q10);
    }

    @Override // T8.Q, java.util.Comparator
    public int compare(T t10, T t11) {
        return this.f8674q.compare(t11, t10);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Y) {
            return this.f8674q.equals(((Y) obj).f8674q);
        }
        return false;
    }

    @Override // T8.Q
    public <S extends T> Q<S> g() {
        return this.f8674q;
    }

    public int hashCode() {
        return -this.f8674q.hashCode();
    }

    public String toString() {
        return this.f8674q + ".reverse()";
    }
}
