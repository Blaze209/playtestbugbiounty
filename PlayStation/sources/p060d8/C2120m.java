package p060d8;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: renamed from: d8.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes2.dex */
final class C2120m extends AbstractC2113f {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final /* synthetic */ C2121n f31067w;

    C2120m(C2121n c2121n) {
        this.f31067w = c2121n;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i10) {
        Y.a(i10, this.f31067w.f31070x, "index");
        int i11 = i10 + i10;
        Object obj = this.f31067w.f31069w[i11];
        Objects.requireNonNull(obj);
        Object obj2 = this.f31067w.f31069w[i11 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f31067w.f31070x;
    }
}
