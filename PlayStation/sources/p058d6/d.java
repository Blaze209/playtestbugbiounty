package p058d6;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: MapBuilder.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class d {

    /* JADX INFO: compiled from: MapBuilder.java */
    public static final class a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Map f31013a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f31014b;

        public Map<K, V> a() {
            if (!this.f31014b) {
                throw new IllegalStateException("Underlying map has already been built");
            }
            this.f31014b = false;
            return this.f31013a;
        }

        public a<K, V> b(K k10, V v10) {
            if (!this.f31014b) {
                throw new IllegalStateException("Underlying map has already been built");
            }
            this.f31013a.put(k10, v10);
            return this;
        }

        private a() {
            this.f31013a = d.b();
            this.f31014b = true;
        }
    }

    public static <K, V> a<K, V> a() {
        return new a<>();
    }

    public static <K, V> HashMap<K, V> b() {
        return new HashMap<>();
    }

    public static <K, V> Map<K, V> c() {
        return b();
    }

    public static <K, V> Map<K, V> d(K k10, V v10) {
        Map<K, V> mapC = c();
        mapC.put(k10, v10);
        return mapC;
    }

    public static <K, V> Map<K, V> e(K k10, V v10, K k11, V v11) {
        Map<K, V> mapC = c();
        mapC.put(k10, v10);
        mapC.put(k11, v11);
        return mapC;
    }

    public static <K, V> Map<K, V> f(K k10, V v10, K k11, V v11, K k12, V v12) {
        Map<K, V> mapC = c();
        mapC.put(k10, v10);
        mapC.put(k11, v11);
        mapC.put(k12, v12);
        return mapC;
    }

    public static <K, V> Map<K, V> g(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13) {
        Map<K, V> mapC = c();
        mapC.put(k10, v10);
        mapC.put(k11, v11);
        mapC.put(k12, v12);
        mapC.put(k13, v13);
        return mapC;
    }

    public static <K, V> Map<K, V> h(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14) {
        Map<K, V> mapC = c();
        mapC.put(k10, v10);
        mapC.put(k11, v11);
        mapC.put(k12, v12);
        mapC.put(k13, v13);
        mapC.put(k14, v14);
        return mapC;
    }
}
