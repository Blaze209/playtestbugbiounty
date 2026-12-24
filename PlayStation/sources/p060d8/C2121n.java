package p060d8;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: d8.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes2.dex */
final class C2121n extends AbstractC2117j {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final transient AbstractC2116i f31068v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final transient Object[] f31069w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final transient int f31070x;

    C2121n(AbstractC2116i abstractC2116i, Object[] objArr, int i10, int i11) {
        this.f31068v = abstractC2116i;
        this.f31069w = objArr;
        this.f31070x = i11;
    }

    @Override // p060d8.AbstractC2110c
    final int b(Object[] objArr, int i10) {
        return n().b(objArr, 0);
    }

    @Override // p060d8.AbstractC2110c, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f31068v.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return n().listIterator(0);
    }

    @Override // p060d8.AbstractC2117j
    final AbstractC2113f o() {
        return new C2120m(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f31070x;
    }
}
