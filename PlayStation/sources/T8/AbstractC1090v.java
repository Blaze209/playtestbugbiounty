package T8;

import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: T8.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ImmutableBiMap.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1090v<K, V> extends A<K, V> implements Map {

    /* JADX INFO: renamed from: T8.v$a */
    /* JADX INFO: compiled from: ImmutableBiMap.java */
    public static final class a<K, V> extends A.a<K, V> {
        @Override // T8.A.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public AbstractC1090v<K, V> a() {
            return c();
        }

        @Override // T8.A.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public AbstractC1090v<K, V> c() {
            int i10 = this.f8591c;
            if (i10 == 0) {
                return AbstractC1090v.p();
            }
            if (this.f8589a != null) {
                if (this.f8592d) {
                    this.f8590b = Arrays.copyOf(this.f8590b, i10 * 2);
                }
                A.a.i(this.f8590b, this.f8591c, this.f8589a);
            }
            this.f8592d = true;
            return new T(this.f8590b, this.f8591c);
        }

        @Override // T8.A.a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public a<K, V> f(K k10, V v10) {
            super.f(k10, v10);
            return this;
        }

        @Override // T8.A.a
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public a<K, V> g(Map.Entry<? extends K, ? extends V> entry) {
            super.g(entry);
            return this;
        }

        @Override // T8.A.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public a<K, V> h(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
            super.h(iterable);
            return this;
        }
    }

    AbstractC1090v() {
    }

    public static <K, V> a<K, V> m() {
        return new a<>();
    }

    public static <K, V> AbstractC1090v<K, V> p() {
        return T.f8643C;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // T8.A
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final C<V> g() {
        throw new AssertionError("should never be called");
    }

    public abstract AbstractC1090v<V, K> o();

    @Override // T8.A, java.util.Map
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public C<V> values() {
        return o().keySet();
    }
}
