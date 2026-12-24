package p108g8;

import java.util.Objects;

/* JADX INFO: renamed from: g8.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
final class C2573u0 extends AbstractC2407f0 {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final AbstractC2407f0 f35205y = new C2573u0(new Object[0], 0);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final transient Object[] f35206w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final transient int f35207x;

    C2573u0(Object[] objArr, int i10) {
        this.f35206w = objArr;
        this.f35207x = i10;
    }

    @Override // p108g8.AbstractC2407f0, p108g8.AbstractC2347a0
    final int b(Object[] objArr, int i10) {
        System.arraycopy(this.f35206w, 0, objArr, i10, this.f35207x);
        return i10 + this.f35207x;
    }

    @Override // p108g8.AbstractC2347a0
    final int c() {
        return this.f35207x;
    }

    @Override // p108g8.AbstractC2347a0
    final int f() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C2529q.a(i10, this.f35207x, "index");
        Object obj = this.f35206w[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // p108g8.AbstractC2347a0
    final Object[] n() {
        return this.f35206w;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f35207x;
    }
}
