package p092f8;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: f8.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class C2185b extends r5 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final transient q5 f32887v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final transient Object[] f32888w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final transient int f32889x;

    C2185b(q5 q5Var, Object[] objArr, int i10, int i11) {
        this.f32887v = q5Var;
        this.f32888w = objArr;
        this.f32889x = i11;
    }

    @Override // p092f8.k5
    final int b(Object[] objArr, int i10) {
        return n().b(objArr, 0);
    }

    @Override // p092f8.k5, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f32887v.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return n().listIterator(0);
    }

    @Override // p092f8.r5
    final o5 o() {
        return new t5(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f32889x;
    }
}
