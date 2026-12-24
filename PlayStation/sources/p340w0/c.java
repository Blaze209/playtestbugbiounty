package p340w0;

/* JADX INFO: compiled from: Pair.java */
/* JADX INFO: loaded from: classes.dex */
public class c<F, S> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f47942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S f47943b;

    public c(F f10, S s10) {
        this.f47942a = f10;
        this.f47943b = s10;
    }

    public static <A, B> c<A, B> a(A a10, B b10) {
        return new c<>(a10, b10);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return b.a(cVar.f47942a, this.f47942a) && b.a(cVar.f47943b, this.f47943b);
    }

    public int hashCode() {
        F f10 = this.f47942a;
        int iHashCode = f10 == null ? 0 : f10.hashCode();
        S s10 = this.f47943b;
        return iHashCode ^ (s10 != null ? s10.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.f47942a + " " + this.f47943b + "}";
    }
}
