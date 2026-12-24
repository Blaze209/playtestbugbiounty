package L3;

/* JADX INFO: compiled from: LottieValueCallback.java */
/* JADX INFO: loaded from: classes.dex */
public class c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b<T> f5584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private A3.a<?, ?> f5585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected T f5586c;

    public c() {
        this.f5584a = new b<>();
        this.f5586c = null;
    }

    public T a(b<T> bVar) {
        return this.f5586c;
    }

    public final T b(float f10, float f11, T t10, T t11, float f12, float f13, float f14) {
        return a(this.f5584a.h(f10, f11, t10, t11, f12, f13, f14));
    }

    public final void c(A3.a<?, ?> aVar) {
        this.f5585b = aVar;
    }

    public c(T t10) {
        this.f5584a = new b<>();
        this.f5586c = t10;
    }
}
