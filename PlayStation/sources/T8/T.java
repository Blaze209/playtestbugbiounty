package T8;

import java.util.Map;

/* JADX INFO: compiled from: RegularImmutableBiMap.java */
/* JADX INFO: loaded from: classes2.dex */
final class T<K, V> extends AbstractC1090v<K, V> {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    static final T<Object, Object> f8643C = new T<>();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final transient int f8644A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final transient T<V, K> f8645B;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final transient Object f8646x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final transient Object[] f8647y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final transient int f8648z;

    /* JADX WARN: Multi-variable type inference failed */
    private T() {
        this.f8646x = null;
        this.f8647y = new Object[0];
        this.f8648z = 0;
        this.f8644A = 0;
        this.f8645B = this;
    }

    @Override // T8.A
    C<Map.Entry<K, V>> d() {
        return new V.a(this, this.f8647y, this.f8648z, this.f8644A);
    }

    @Override // T8.A
    C<K> e() {
        return new V.b(this, new V.c(this.f8647y, this.f8648z, this.f8644A));
    }

    @Override // T8.A, java.util.Map
    public V get(Object obj) {
        V v10 = (V) V.p(this.f8646x, this.f8647y, this.f8644A, this.f8648z, obj);
        if (v10 == null) {
            return null;
        }
        return v10;
    }

    @Override // T8.A
    boolean i() {
        return false;
    }

    @Override // T8.AbstractC1090v
    public AbstractC1090v<V, K> o() {
        return this.f8645B;
    }

    @Override // java.util.Map
    public int size() {
        return this.f8644A;
    }

    T(Object[] objArr, int i10) {
        this.f8647y = objArr;
        this.f8644A = i10;
        this.f8648z = 0;
        int iS = i10 >= 2 ? C.s(i10) : 0;
        this.f8646x = V.o(objArr, i10, iS, 0);
        this.f8645B = new T<>(V.o(objArr, i10, iS, 1), objArr, i10, this);
    }

    private T(Object obj, Object[] objArr, int i10, T<V, K> t10) {
        this.f8646x = obj;
        this.f8647y = objArr;
        this.f8648z = 1;
        this.f8644A = i10;
        this.f8645B = t10;
    }
}
