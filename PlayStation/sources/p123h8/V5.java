package p123h8;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes2.dex */
final class V5 extends Q5 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final transient P5 f36038v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final transient N5 f36039w;

    V5(P5 p10, N5 n10) {
        this.f36038v = p10;
        this.f36039w = n10;
    }

    @Override // p123h8.M4
    final int b(Object[] objArr, int i10) {
        return this.f36039w.b(objArr, 0);
    }

    @Override // p123h8.M4, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f36038v.get(obj) != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f36039w.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f36038v.size();
    }
}
