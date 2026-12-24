package T8;

import java.io.Serializable;

/* JADX INFO: compiled from: ReverseNaturalOrdering.java */
/* JADX INFO: loaded from: classes2.dex */
final class X extends Q<Comparable<?>> implements Serializable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final X f8673q = new X();

    private X() {
    }

    @Override // T8.Q
    public <S extends Comparable<?>> Q<S> g() {
        return Q.d();
    }

    @Override // T8.Q, java.util.Comparator
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public int compare(Comparable<?> comparable, Comparable<?> comparable2) {
        S8.n.j(comparable);
        if (comparable == comparable2) {
            return 0;
        }
        return comparable2.compareTo(comparable);
    }

    public String toString() {
        return "Ordering.natural().reverse()";
    }
}
