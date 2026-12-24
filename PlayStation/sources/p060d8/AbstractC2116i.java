package p060d8;

import java.io.Serializable;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: d8.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2116i implements Map, Serializable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private transient AbstractC2117j f31060q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private transient AbstractC2117j f31061u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private transient AbstractC2110c f31062v;

    AbstractC2116i() {
    }

    public static AbstractC2116i c(Object obj, Object obj2) {
        b0.a("optional-module-barcode", "com.google.android.gms.vision.barcode");
        return C2124q.h(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    }

    abstract AbstractC2110c a();

    @Override // java.util.Map
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final AbstractC2110c values() {
        AbstractC2110c abstractC2110c = this.f31062v;
        if (abstractC2110c != null) {
            return abstractC2110c;
        }
        AbstractC2110c abstractC2110cA = a();
        this.f31062v = abstractC2110cA;
        return abstractC2110cA;
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    abstract AbstractC2117j d();

    abstract AbstractC2117j e();

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final AbstractC2117j entrySet() {
        AbstractC2117j abstractC2117j = this.f31060q;
        if (abstractC2117j != null) {
            return abstractC2117j;
        }
        AbstractC2117j abstractC2117jD = d();
        this.f31060q = abstractC2117jD;
        return abstractC2117jD;
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return r.a(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        AbstractC2117j abstractC2117j = this.f31061u;
        if (abstractC2117j != null) {
            return abstractC2117j;
        }
        AbstractC2117j abstractC2117jE = e();
        this.f31061u = abstractC2117jE;
        return abstractC2117jE;
    }

    @Override // java.util.Map
    @Deprecated
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        int size = size();
        if (size < 0) {
            throw new IllegalArgumentException("size cannot be negative but was: " + size);
        }
        StringBuilder sb2 = new StringBuilder((int) Math.min(((long) size) * 8, 1073741824L));
        sb2.append('{');
        boolean z10 = true;
        for (Map.Entry entry : entrySet()) {
            if (!z10) {
                sb2.append(", ");
            }
            sb2.append(entry.getKey());
            sb2.append('=');
            sb2.append(entry.getValue());
            z10 = false;
        }
        sb2.append('}');
        return sb2.toString();
    }
}
