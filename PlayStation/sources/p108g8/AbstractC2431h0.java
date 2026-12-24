package p108g8;

import java.io.Serializable;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: g8.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2431h0 implements Map, Serializable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private transient AbstractC2442i0 f35012q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private transient AbstractC2442i0 f35013u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private transient AbstractC2347a0 f35014v;

    AbstractC2431h0() {
    }

    public static AbstractC2431h0 c(Object obj, Object obj2) {
        J.b("optional-module-barcode", "com.google.android.gms.vision.barcode");
        return C2628z0.h(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    }

    abstract AbstractC2347a0 a();

    @Override // java.util.Map
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final AbstractC2347a0 values() {
        AbstractC2347a0 abstractC2347a0 = this.f35014v;
        if (abstractC2347a0 != null) {
            return abstractC2347a0;
        }
        AbstractC2347a0 abstractC2347a0A = a();
        this.f35014v = abstractC2347a0A;
        return abstractC2347a0A;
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

    abstract AbstractC2442i0 d();

    abstract AbstractC2442i0 e();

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
    public final AbstractC2442i0 entrySet() {
        AbstractC2442i0 abstractC2442i0 = this.f35012q;
        if (abstractC2442i0 != null) {
            return abstractC2442i0;
        }
        AbstractC2442i0 abstractC2442i0D = d();
        this.f35012q = abstractC2442i0D;
        return abstractC2442i0D;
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
        return B0.a(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        AbstractC2442i0 abstractC2442i0 = this.f35013u;
        if (abstractC2442i0 != null) {
            return abstractC2442i0;
        }
        AbstractC2442i0 abstractC2442i0E = e();
        this.f35013u = abstractC2442i0E;
        return abstractC2442i0E;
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
        J.a(size, "size");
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
