package p060d8;

import java.util.Iterator;

/* JADX INFO: renamed from: d8.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes2.dex */
final class C2122o extends AbstractC2117j {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final transient AbstractC2116i f31071v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final transient AbstractC2113f f31072w;

    C2122o(AbstractC2116i abstractC2116i, AbstractC2113f abstractC2113f) {
        this.f31071v = abstractC2116i;
        this.f31072w = abstractC2113f;
    }

    @Override // p060d8.AbstractC2110c
    final int b(Object[] objArr, int i10) {
        return this.f31072w.b(objArr, 0);
    }

    @Override // p060d8.AbstractC2110c, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f31071v.get(obj) != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f31072w.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f31071v.size();
    }
}
