package p092f8;

import java.util.List;

/* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class n5 extends o5 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final transient int f33453v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final transient int f33454w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final /* synthetic */ o5 f33455x;

    n5(o5 o5Var, int i10, int i11) {
        this.f33455x = o5Var;
        this.f33453v = i10;
        this.f33454w = i11;
    }

    @Override // p092f8.k5
    final int c() {
        return this.f33455x.f() + this.f33453v + this.f33454w;
    }

    @Override // p092f8.k5
    final int f() {
        return this.f33455x.f() + this.f33453v;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C2238j4.a(i10, this.f33454w, "index");
        return this.f33455x.get(i10 + this.f33453v);
    }

    @Override // p092f8.k5
    final Object[] m() {
        return this.f33455x.m();
    }

    @Override // p092f8.o5
    /* JADX INFO: renamed from: n */
    public final o5 subList(int i10, int i11) {
        C2238j4.c(i10, i11, this.f33454w);
        o5 o5Var = this.f33455x;
        int i12 = this.f33453v;
        return o5Var.subList(i10 + i12, i11 + i12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f33454w;
    }

    @Override // p092f8.o5, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }
}
