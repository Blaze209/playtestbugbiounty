package p044c8;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class Y extends D {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final transient Object f22666v;

    Y(Object obj) {
        obj.getClass();
        this.f22666v = obj;
    }

    @Override // p044c8.AbstractC1837w
    final int b(Object[] objArr, int i10) {
        objArr[0] = this.f22666v;
        return 1;
    }

    @Override // p044c8.AbstractC1837w, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f22666v.equals(obj);
    }

    @Override // p044c8.D, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f22666v.hashCode();
    }

    @Override // p044c8.D, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new L(this.f22666v);
    }

    @Override // p044c8.D, p044c8.AbstractC1837w
    /* JADX INFO: renamed from: m */
    public final AbstractC1799c0 iterator() {
        return new L(this.f22666v);
    }

    @Override // p044c8.D
    public final A r() {
        return A.s(this.f22666v);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return "[" + this.f22666v.toString() + "]";
    }
}
