package p123h8;

import java.util.List;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes2.dex */
final class M5 extends N5 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final transient int f35936v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final transient int f35937w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final /* synthetic */ N5 f35938x;

    M5(N5 n10, int i10, int i11) {
        this.f35938x = n10;
        this.f35936v = i10;
        this.f35937w = i11;
    }

    @Override // p123h8.M4
    final int c() {
        return this.f35938x.f() + this.f35936v + this.f35937w;
    }

    @Override // p123h8.M4
    final int f() {
        return this.f35938x.f() + this.f35936v;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        G1.a(i10, this.f35937w, "index");
        return this.f35938x.get(i10 + this.f35936v);
    }

    @Override // p123h8.M4
    final Object[] m() {
        return this.f35938x.m();
    }

    @Override // p123h8.N5
    /* JADX INFO: renamed from: n */
    public final N5 subList(int i10, int i11) {
        G1.c(i10, i11, this.f35937w);
        N5 n10 = this.f35938x;
        int i12 = this.f35936v;
        return n10.subList(i10 + i12, i11 + i12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f35937w;
    }

    @Override // p123h8.N5, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }
}
