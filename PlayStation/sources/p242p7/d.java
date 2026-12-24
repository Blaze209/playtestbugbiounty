package p242p7;

/* JADX INFO: compiled from: Event.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d<T> {
    public static <T> d<T> e(T t10) {
        return new a(null, t10, e.DEFAULT, null);
    }

    public static <T> d<T> f(T t10, f fVar) {
        return new a(null, t10, e.DEFAULT, fVar);
    }

    public static <T> d<T> g(T t10) {
        return new a(null, t10, e.VERY_LOW, null);
    }

    public abstract Integer a();

    public abstract T b();

    public abstract e c();

    public abstract f d();
}
