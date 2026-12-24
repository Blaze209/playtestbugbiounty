package p044c8;

import java.util.List;

/* JADX INFO: renamed from: c8.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class C1843z extends A {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final transient int f22745w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final transient int f22746x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final /* synthetic */ A f22747y;

    C1843z(A a10, int i10, int i11) {
        this.f22747y = a10;
        this.f22745w = i10;
        this.f22746x = i11;
    }

    @Override // p044c8.AbstractC1837w
    final int c() {
        return this.f22747y.f() + this.f22745w + this.f22746x;
    }

    @Override // p044c8.AbstractC1837w
    final int f() {
        return this.f22747y.f() + this.f22745w;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C1826q.a(i10, this.f22746x, "index");
        return this.f22747y.get(i10 + this.f22745w);
    }

    @Override // p044c8.AbstractC1837w
    final Object[] n() {
        return this.f22747y.n();
    }

    @Override // p044c8.A
    /* JADX INFO: renamed from: p */
    public final A subList(int i10, int i11) {
        C1826q.e(i10, i11, this.f22746x);
        A a10 = this.f22747y;
        int i12 = this.f22745w;
        return a10.subList(i10 + i12, i11 + i12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f22746x;
    }

    @Override // p044c8.A, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }
}
