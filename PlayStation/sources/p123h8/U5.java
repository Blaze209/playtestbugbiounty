package p123h8;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes2.dex */
final class U5 extends Q5 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final transient P5 f36023v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final transient Object[] f36024w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final transient int f36025x;

    U5(P5 p10, Object[] objArr, int i10, int i11) {
        this.f36023v = p10;
        this.f36024w = objArr;
        this.f36025x = i11;
    }

    @Override // p123h8.M4
    final int b(Object[] objArr, int i10) {
        return n().b(objArr, 0);
    }

    @Override // p123h8.M4, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f36023v.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return n().listIterator(0);
    }

    @Override // p123h8.Q5
    final N5 o() {
        return new T5(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f36025x;
    }
}
