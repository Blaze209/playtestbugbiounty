package p092f8;

import java.util.AbstractMap;

/* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class t5 extends o5 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final /* synthetic */ C2185b f33568v;

    t5(C2185b c2185b) {
        this.f33568v = c2185b;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i10) {
        C2238j4.a(i10, this.f33568v.f32889x, "index");
        C2185b c2185b = this.f33568v;
        int i11 = i10 + i10;
        Object obj = c2185b.f32888w[i11];
        obj.getClass();
        Object obj2 = c2185b.f32888w[i11 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f33568v.f32889x;
    }
}
