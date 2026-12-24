package T8;

import java.io.Serializable;

/* JADX INFO: renamed from: T8.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ByFunctionOrdering.java */
/* JADX INFO: loaded from: classes2.dex */
final class C1079j<F, T> extends Q<F> implements Serializable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final S8.f<F, ? extends T> f8732q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final Q<T> f8733u;

    C1079j(S8.f<F, ? extends T> fVar, Q<T> q10) {
        this.f8732q = (S8.f) S8.n.j(fVar);
        this.f8733u = (Q) S8.n.j(q10);
    }

    @Override // T8.Q, java.util.Comparator
    public int compare(F f10, F f11) {
        return this.f8733u.compare(this.f8732q.apply(f10), this.f8732q.apply(f11));
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1079j)) {
            return false;
        }
        C1079j c1079j = (C1079j) obj;
        return this.f8732q.equals(c1079j.f8732q) && this.f8733u.equals(c1079j.f8733u);
    }

    public int hashCode() {
        return S8.j.b(this.f8732q, this.f8733u);
    }

    public String toString() {
        return this.f8733u + ".onResultOf(" + this.f8732q + ")";
    }
}
