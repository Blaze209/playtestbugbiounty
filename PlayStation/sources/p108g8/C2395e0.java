package p108g8;

import java.util.List;

/* JADX INFO: renamed from: g8.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
final class C2395e0 extends AbstractC2407f0 {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final transient int f34954w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final transient int f34955x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final /* synthetic */ AbstractC2407f0 f34956y;

    C2395e0(AbstractC2407f0 abstractC2407f0, int i10, int i11) {
        this.f34956y = abstractC2407f0;
        this.f34954w = i10;
        this.f34955x = i11;
    }

    @Override // p108g8.AbstractC2347a0
    final int c() {
        return this.f34956y.f() + this.f34954w + this.f34955x;
    }

    @Override // p108g8.AbstractC2347a0
    final int f() {
        return this.f34956y.f() + this.f34954w;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C2529q.a(i10, this.f34955x, "index");
        return this.f34956y.get(i10 + this.f34954w);
    }

    @Override // p108g8.AbstractC2347a0
    final Object[] n() {
        return this.f34956y.n();
    }

    @Override // p108g8.AbstractC2407f0
    /* JADX INFO: renamed from: o */
    public final AbstractC2407f0 subList(int i10, int i11) {
        C2529q.d(i10, i11, this.f34955x);
        int i12 = this.f34954w;
        return this.f34956y.subList(i10 + i12, i11 + i12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f34955x;
    }

    @Override // p108g8.AbstractC2407f0, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }
}
