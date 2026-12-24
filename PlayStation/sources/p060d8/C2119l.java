package p060d8;

import java.util.Objects;

/* JADX INFO: renamed from: d8.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes2.dex */
final class C2119l extends AbstractC2113f {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final AbstractC2113f f31064y = new C2119l(new Object[0], 0);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final transient Object[] f31065w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final transient int f31066x;

    C2119l(Object[] objArr, int i10) {
        this.f31065w = objArr;
        this.f31066x = i10;
    }

    @Override // p060d8.AbstractC2113f, p060d8.AbstractC2110c
    final int b(Object[] objArr, int i10) {
        System.arraycopy(this.f31065w, 0, objArr, 0, this.f31066x);
        return this.f31066x;
    }

    @Override // p060d8.AbstractC2110c
    final int c() {
        return this.f31066x;
    }

    @Override // p060d8.AbstractC2110c
    final int f() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        Y.a(i10, this.f31066x, "index");
        Object obj = this.f31065w[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // p060d8.AbstractC2110c
    final Object[] m() {
        return this.f31065w;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f31066x;
    }
}
