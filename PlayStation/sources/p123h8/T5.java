package p123h8;

import java.util.AbstractMap;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes2.dex */
final class T5 extends N5 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final /* synthetic */ U5 f36013v;

    T5(U5 u10) {
        this.f36013v = u10;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i10) {
        G1.a(i10, this.f36013v.f36025x, "index");
        U5 u10 = this.f36013v;
        int i11 = i10 + i10;
        Object obj = u10.f36024w[i11];
        obj.getClass();
        Object obj2 = u10.f36024w[i11 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f36013v.f36025x;
    }
}
