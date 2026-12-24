package G9;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: G9.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0724e<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f3351a = new HashMap();

    protected abstract V a(K k10);

    public V b(K k10) {
        synchronized (this.f3351a) {
            try {
                if (this.f3351a.containsKey(k10)) {
                    return (V) this.f3351a.get(k10);
                }
                V vA = a(k10);
                this.f3351a.put(k10, vA);
                return vA;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
