package p060d8;

import java.util.List;

/* JADX INFO: renamed from: d8.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes2.dex */
final class C2112e extends AbstractC2113f {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final transient int f31049w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final transient int f31050x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final /* synthetic */ AbstractC2113f f31051y;

    C2112e(AbstractC2113f abstractC2113f, int i10, int i11) {
        this.f31051y = abstractC2113f;
        this.f31049w = i10;
        this.f31050x = i11;
    }

    @Override // p060d8.AbstractC2110c
    final int c() {
        return this.f31051y.f() + this.f31049w + this.f31050x;
    }

    @Override // p060d8.AbstractC2110c
    final int f() {
        return this.f31051y.f() + this.f31049w;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        Y.a(i10, this.f31050x, "index");
        return this.f31051y.get(i10 + this.f31049w);
    }

    @Override // p060d8.AbstractC2110c
    final Object[] m() {
        return this.f31051y.m();
    }

    @Override // p060d8.AbstractC2113f
    /* JADX INFO: renamed from: n */
    public final AbstractC2113f subList(int i10, int i11) {
        Y.c(i10, i11, this.f31050x);
        int i12 = this.f31049w;
        return this.f31051y.subList(i10 + i12, i11 + i12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f31050x;
    }

    @Override // p060d8.AbstractC2113f, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }
}
