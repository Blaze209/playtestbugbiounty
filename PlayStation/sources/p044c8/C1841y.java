package p044c8;

import java.util.List;

/* JADX INFO: renamed from: c8.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class C1841y extends A {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final transient A f22744w;

    C1841y(A a10) {
        this.f22744w = a10;
    }

    private final int u(int i10) {
        return (this.f22744w.size() - 1) - i10;
    }

    @Override // p044c8.A, p044c8.AbstractC1837w, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f22744w.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C1826q.a(i10, this.f22744w.size(), "index");
        return this.f22744w.get(u(i10));
    }

    @Override // p044c8.A, java.util.List
    public final int indexOf(Object obj) {
        int iLastIndexOf = this.f22744w.lastIndexOf(obj);
        if (iLastIndexOf >= 0) {
            return u(iLastIndexOf);
        }
        return -1;
    }

    @Override // p044c8.A, java.util.List
    public final int lastIndexOf(Object obj) {
        int iIndexOf = this.f22744w.indexOf(obj);
        if (iIndexOf >= 0) {
            return u(iIndexOf);
        }
        return -1;
    }

    @Override // p044c8.A
    public final A o() {
        return this.f22744w;
    }

    @Override // p044c8.A
    /* JADX INFO: renamed from: p */
    public final A subList(int i10, int i11) {
        C1826q.e(i10, i11, this.f22744w.size());
        A a10 = this.f22744w;
        return a10.subList(a10.size() - i11, this.f22744w.size() - i10).o();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f22744w.size();
    }

    @Override // p044c8.A, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }
}
