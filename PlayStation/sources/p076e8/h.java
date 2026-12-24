package p076e8;

import java.util.List;

/* JADX INFO: compiled from: com.google.mlkit:language-id@@17.0.6 */
/* JADX INFO: loaded from: classes2.dex */
final class h extends i {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final transient int f32032v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final transient int f32033w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final /* synthetic */ i f32034x;

    h(i iVar, int i10, int i11) {
        this.f32034x = iVar;
        this.f32032v = i10;
        this.f32033w = i11;
    }

    @Override // p076e8.f
    final int c() {
        return this.f32034x.f() + this.f32032v + this.f32033w;
    }

    @Override // p076e8.f
    final int f() {
        return this.f32034x.f() + this.f32032v;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        c.a(i10, this.f32033w, "index");
        return this.f32034x.get(i10 + this.f32032v);
    }

    @Override // p076e8.f
    final Object[] m() {
        return this.f32034x.m();
    }

    @Override // p076e8.i
    /* JADX INFO: renamed from: n */
    public final i subList(int i10, int i11) {
        c.c(i10, i11, this.f32033w);
        int i12 = this.f32032v;
        return this.f32034x.subList(i10 + i12, i11 + i12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f32033w;
    }

    @Override // p076e8.i, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }
}
