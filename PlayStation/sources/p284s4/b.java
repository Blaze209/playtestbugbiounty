package p284s4;

import p145j0.a;
import p145j0.k;

/* JADX INFO: compiled from: CachedHashCodeArrayMap.java */
/* JADX INFO: loaded from: classes.dex */
public final class b<K, V> extends a<K, V> {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f46111z;

    @Override // p145j0.k, java.util.Map
    public void clear() {
        this.f46111z = 0;
        super.clear();
    }

    @Override // p145j0.k
    public void h(k<? extends K, ? extends V> kVar) {
        this.f46111z = 0;
        super.h(kVar);
    }

    @Override // p145j0.k, java.util.Map
    public int hashCode() {
        if (this.f46111z == 0) {
            this.f46111z = super.hashCode();
        }
        return this.f46111z;
    }

    @Override // p145j0.k
    public V i(int i10) {
        this.f46111z = 0;
        return (V) super.i(i10);
    }

    @Override // p145j0.k
    public V j(int i10, V v10) {
        this.f46111z = 0;
        return (V) super.j(i10, v10);
    }

    @Override // p145j0.k, java.util.Map
    public V put(K k10, V v10) {
        this.f46111z = 0;
        return (V) super.put(k10, v10);
    }
}
