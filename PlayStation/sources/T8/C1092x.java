package T8;

import java.io.Serializable;

/* JADX INFO: renamed from: T8.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ImmutableEntry.java */
/* JADX INFO: loaded from: classes2.dex */
class C1092x<K, V> extends AbstractC1074e<K, V> implements Serializable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final K f8770q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final V f8771u;

    C1092x(K k10, V v10) {
        this.f8770q = k10;
        this.f8771u = v10;
    }

    @Override // T8.AbstractC1074e, java.util.Map.Entry
    public final K getKey() {
        return this.f8770q;
    }

    @Override // T8.AbstractC1074e, java.util.Map.Entry
    public final V getValue() {
        return this.f8771u;
    }

    @Override // java.util.Map.Entry
    public final V setValue(V v10) {
        throw new UnsupportedOperationException();
    }
}
