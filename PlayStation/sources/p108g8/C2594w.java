package p108g8;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: g8.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
final class C2594w extends AbstractC2519p0 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final transient Map f35258v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final /* synthetic */ E f35259w;

    C2594w(E e10, Map map) {
        this.f35259w = e10;
        this.f35258v = map;
    }

    @Override // p108g8.AbstractC2519p0
    protected final Set a() {
        return new C2572u(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Collection get(Object obj) {
        Collection collection = (Collection) C2530q0.a(this.f35258v, obj);
        if (collection == null) {
            return null;
        }
        return this.f35259w.f(obj, collection);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        E e10 = this.f35259w;
        if (this.f35258v == e10.f34120v) {
            e10.m();
        } else {
            C2453j0.a(new C2583v(this));
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return C2530q0.b(this.f35258v, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        return this == obj || this.f35258v.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.f35258v.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return this.f35259w.J();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        Collection collection = (Collection) this.f35258v.remove(obj);
        if (collection == null) {
            return null;
        }
        Collection collectionE = this.f35259w.e();
        collectionE.addAll(collection);
        this.f35259w.f34121w -= collection.size();
        collection.clear();
        return collectionE;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f35258v.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.f35258v.toString();
    }
}
