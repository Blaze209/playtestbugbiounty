package p108g8;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
final class O extends AbstractSet {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ V f34373q;

    O(V v10) {
        this.f34373q = v10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f34373q.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Map mapP = this.f34373q.p();
        if (mapP != null) {
            return mapP.entrySet().contains(obj);
        }
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            int iA = this.f34373q.A(entry.getKey());
            if (iA != -1 && C2507o.a(V.n(this.f34373q, iA), entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        V v10 = this.f34373q;
        Map mapP = v10.p();
        return mapP != null ? mapP.entrySet().iterator() : new M(v10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        Map mapP = this.f34373q.p();
        if (mapP != null) {
            return mapP.entrySet().remove(obj);
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        V v10 = this.f34373q;
        if (v10.v()) {
            return false;
        }
        int iZ = v10.z();
        Object key = entry.getKey();
        Object value = entry.getValue();
        V v11 = this.f34373q;
        int iB = W.b(key, value, iZ, V.m(v11), v11.a(), v11.b(), v11.c());
        if (iB == -1) {
            return false;
        }
        this.f34373q.u(iB, iZ);
        this.f34373q.f34549y--;
        this.f34373q.s();
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f34373q.size();
    }
}
