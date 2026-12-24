package p108g8;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
final class S extends AbstractSet {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ V f34426q;

    S(V v10) {
        this.f34426q = v10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f34426q.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f34426q.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        V v10 = this.f34426q;
        Map mapP = v10.p();
        return mapP != null ? mapP.keySet().iterator() : new K(v10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        Map mapP = this.f34426q.p();
        if (mapP != null) {
            return mapP.keySet().remove(obj);
        }
        return this.f34426q.C(obj) != V.f34541C;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f34426q.size();
    }
}
