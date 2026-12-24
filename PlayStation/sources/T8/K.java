package T8;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: MultimapBuilder.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class K<K0, V0> {

    /* JADX INFO: compiled from: MultimapBuilder.java */
    class a extends e<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f8636a;

        a(int i10) {
            this.f8636a = i10;
        }

        @Override // T8.K.e
        <K, V> Map<K, Collection<V>> c() {
            return S.c(this.f8636a);
        }
    }

    /* JADX INFO: compiled from: MultimapBuilder.java */
    class b extends e<K0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Comparator f8637a;

        b(Comparator comparator) {
            this.f8637a = comparator;
        }

        @Override // T8.K.e
        <K extends K0, V> Map<K, Collection<V>> c() {
            return new TreeMap(this.f8637a);
        }
    }

    /* JADX INFO: compiled from: MultimapBuilder.java */
    private static final class c<V> implements S8.s<List<V>>, Serializable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f8638q;

        c(int i10) {
            this.f8638q = C1080k.b(i10, "expectedValuesPerKey");
        }

        @Override // S8.s
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<V> get() {
            return new ArrayList(this.f8638q);
        }
    }

    /* JADX INFO: compiled from: MultimapBuilder.java */
    public static abstract class d<K0, V0> extends K<K0, V0> {
        d() {
            super(null);
        }

        public abstract <K extends K0, V extends V0> F<K, V> e();
    }

    /* JADX INFO: compiled from: MultimapBuilder.java */
    public static abstract class e<K0> {

        /* JADX INFO: compiled from: MultimapBuilder.java */
        class a extends d<K0, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f8639a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ e f8640b;

            a(e eVar, int i10) {
                this.f8639a = i10;
                this.f8640b = eVar;
            }

            @Override // T8.K.d
            public <K extends K0, V> F<K, V> e() {
                return L.b(this.f8640b.c(), new c(this.f8639a));
            }
        }

        e() {
        }

        public d<K0, Object> a() {
            return b(2);
        }

        public d<K0, Object> b(int i10) {
            C1080k.b(i10, "expectedValuesPerKey");
            return new a(this, i10);
        }

        abstract <K extends K0, V> Map<K, Collection<V>> c();
    }

    /* synthetic */ K(a aVar) {
        this();
    }

    public static e<Object> a() {
        return b(8);
    }

    public static e<Object> b(int i10) {
        C1080k.b(i10, "expectedKeys");
        return new a(i10);
    }

    public static e<Comparable> c() {
        return d(Q.d());
    }

    public static <K0> e<K0> d(Comparator<K0> comparator) {
        S8.n.j(comparator);
        return new b(comparator);
    }

    private K() {
    }
}
