package D3;

/* JADX INFO: compiled from: MutablePair.java */
/* JADX INFO: loaded from: classes.dex */
public class i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    T f1595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    T f1596b;

    private static boolean a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public void b(T t10, T t11) {
        this.f1595a = t10;
        this.f1596b = t11;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof p340w0.c)) {
            return false;
        }
        p340w0.c cVar = (p340w0.c) obj;
        return a(cVar.f47942a, this.f1595a) && a(cVar.f47943b, this.f1596b);
    }

    public int hashCode() {
        T t10 = this.f1595a;
        int iHashCode = t10 == null ? 0 : t10.hashCode();
        T t11 = this.f1596b;
        return iHashCode ^ (t11 != null ? t11.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.f1595a + " " + this.f1596b + "}";
    }
}
