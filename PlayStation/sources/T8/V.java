package T8;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: RegularImmutableMap.java */
/* JADX INFO: loaded from: classes2.dex */
final class V<K, V> extends A<K, V> {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    static final A<Object, Object> f8652A = new V(null, new Object[0], 0);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final transient Object f8653x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final transient Object[] f8654y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final transient int f8655z;

    /* JADX INFO: compiled from: RegularImmutableMap.java */
    static class a<K, V> extends C<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final transient A<K, V> f8656v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final transient Object[] f8657w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final transient int f8658x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final transient int f8659y;

        /* JADX INFO: renamed from: T8.V$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RegularImmutableMap.java */
        class C0125a extends AbstractC1093y<Map.Entry<K, V>> {
            C0125a() {
            }

            @Override // java.util.List
            /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> get(int i10) {
                S8.n.h(i10, a.this.f8659y);
                int i11 = i10 * 2;
                Object obj = a.this.f8657w[a.this.f8658x + i11];
                Objects.requireNonNull(obj);
                Object obj2 = a.this.f8657w[i11 + (a.this.f8658x ^ 1)];
                Objects.requireNonNull(obj2);
                return new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }

            @Override // T8.AbstractC1091w
            public boolean o() {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return a.this.f8659y;
            }
        }

        a(A<K, V> a10, Object[] objArr, int i10, int i11) {
            this.f8656v = a10;
            this.f8657w = objArr;
            this.f8658x = i10;
            this.f8659y = i11;
        }

        @Override // T8.AbstractC1091w
        int c(Object[] objArr, int i10) {
            return b().c(objArr, i10);
        }

        @Override // T8.AbstractC1091w, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            return value != null && value.equals(this.f8656v.get(key));
        }

        @Override // T8.AbstractC1091w
        boolean o() {
            return true;
        }

        @Override // T8.C, T8.AbstractC1091w, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        /* JADX INFO: renamed from: p */
        public e0<Map.Entry<K, V>> iterator() {
            return b().iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f8659y;
        }

        @Override // T8.C
        AbstractC1093y<Map.Entry<K, V>> w() {
            return new C0125a();
        }
    }

    /* JADX INFO: compiled from: RegularImmutableMap.java */
    static final class b<K> extends C<K> {

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final transient A<K, ?> f8661v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final transient AbstractC1093y<K> f8662w;

        b(A<K, ?> a10, AbstractC1093y<K> abstractC1093y) {
            this.f8661v = a10;
            this.f8662w = abstractC1093y;
        }

        @Override // T8.C, T8.AbstractC1091w
        public AbstractC1093y<K> b() {
            return this.f8662w;
        }

        @Override // T8.AbstractC1091w
        int c(Object[] objArr, int i10) {
            return b().c(objArr, i10);
        }

        @Override // T8.AbstractC1091w, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return this.f8661v.get(obj) != null;
        }

        @Override // T8.AbstractC1091w
        boolean o() {
            return true;
        }

        @Override // T8.C, T8.AbstractC1091w, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        /* JADX INFO: renamed from: p */
        public e0<K> iterator() {
            return b().iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f8661v.size();
        }
    }

    /* JADX INFO: compiled from: RegularImmutableMap.java */
    static final class c extends AbstractC1093y<Object> {

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final transient Object[] f8663v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final transient int f8664w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final transient int f8665x;

        c(Object[] objArr, int i10, int i11) {
            this.f8663v = objArr;
            this.f8664w = i10;
            this.f8665x = i11;
        }

        @Override // java.util.List
        public Object get(int i10) {
            S8.n.h(i10, this.f8665x);
            Object obj = this.f8663v[(i10 * 2) + this.f8664w];
            Objects.requireNonNull(obj);
            return obj;
        }

        @Override // T8.AbstractC1091w
        boolean o() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f8665x;
        }
    }

    private V(Object obj, Object[] objArr, int i10) {
        this.f8653x = obj;
        this.f8654y = objArr;
        this.f8655z = i10;
    }

    static <K, V> V<K, V> m(int i10, Object[] objArr, A.a<K, V> aVar) {
        if (i10 == 0) {
            return (V) f8652A;
        }
        if (i10 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            Object obj2 = objArr[1];
            Objects.requireNonNull(obj2);
            C1080k.a(obj, obj2);
            return new V<>(null, objArr, 1);
        }
        S8.n.m(i10, objArr.length >> 1);
        Object objN = n(objArr, i10, C.s(i10), 0);
        if (objN instanceof Object[]) {
            Object[] objArr2 = (Object[]) objN;
            A.a.C0122a c0122a = (A.a.C0122a) objArr2[2];
            if (aVar == null) {
                throw c0122a.a();
            }
            aVar.f8593e = c0122a;
            Object obj3 = objArr2[0];
            int iIntValue = ((Integer) objArr2[1]).intValue();
            objArr = Arrays.copyOf(objArr, iIntValue * 2);
            objN = obj3;
            i10 = iIntValue;
        }
        return new V<>(objN, objArr, i10);
    }

    private static Object n(Object[] objArr, int i10, int i11, int i12) {
        A.a.C0122a c0122a = null;
        if (i10 == 1) {
            Object obj = objArr[i12];
            Objects.requireNonNull(obj);
            Object obj2 = objArr[i12 ^ 1];
            Objects.requireNonNull(obj2);
            C1080k.a(obj, obj2);
            return null;
        }
        int i13 = i11 - 1;
        int i14 = -1;
        if (i11 <= 128) {
            byte[] bArr = new byte[i11];
            Arrays.fill(bArr, (byte) -1);
            int i15 = 0;
            for (int i16 = 0; i16 < i10; i16++) {
                int i17 = (i16 * 2) + i12;
                int i18 = (i15 * 2) + i12;
                Object obj3 = objArr[i17];
                Objects.requireNonNull(obj3);
                Object obj4 = objArr[i17 ^ 1];
                Objects.requireNonNull(obj4);
                C1080k.a(obj3, obj4);
                int iB = C1089u.b(obj3.hashCode());
                while (true) {
                    int i19 = iB & i13;
                    int i20 = bArr[i19] & 255;
                    if (i20 == 255) {
                        bArr[i19] = (byte) i18;
                        if (i15 < i16) {
                            objArr[i18] = obj3;
                            objArr[i18 ^ 1] = obj4;
                        }
                        i15++;
                        break;
                    }
                    if (obj3.equals(objArr[i20])) {
                        int i21 = i20 ^ 1;
                        Object obj5 = objArr[i21];
                        Objects.requireNonNull(obj5);
                        c0122a = new A.a.C0122a(obj3, obj4, obj5);
                        objArr[i21] = obj4;
                        break;
                    }
                    iB = i19 + 1;
                }
            }
            return i15 == i10 ? bArr : new Object[]{bArr, Integer.valueOf(i15), c0122a};
        }
        if (i11 <= 32768) {
            short[] sArr = new short[i11];
            Arrays.fill(sArr, (short) -1);
            int i22 = 0;
            for (int i23 = 0; i23 < i10; i23++) {
                int i24 = (i23 * 2) + i12;
                int i25 = (i22 * 2) + i12;
                Object obj6 = objArr[i24];
                Objects.requireNonNull(obj6);
                Object obj7 = objArr[i24 ^ 1];
                Objects.requireNonNull(obj7);
                C1080k.a(obj6, obj7);
                int iB2 = C1089u.b(obj6.hashCode());
                while (true) {
                    int i26 = iB2 & i13;
                    int i27 = sArr[i26] & 65535;
                    if (i27 == 65535) {
                        sArr[i26] = (short) i25;
                        if (i22 < i23) {
                            objArr[i25] = obj6;
                            objArr[i25 ^ 1] = obj7;
                        }
                        i22++;
                        break;
                    }
                    if (obj6.equals(objArr[i27])) {
                        int i28 = i27 ^ 1;
                        Object obj8 = objArr[i28];
                        Objects.requireNonNull(obj8);
                        c0122a = new A.a.C0122a(obj6, obj7, obj8);
                        objArr[i28] = obj7;
                        break;
                    }
                    iB2 = i26 + 1;
                }
            }
            return i22 == i10 ? sArr : new Object[]{sArr, Integer.valueOf(i22), c0122a};
        }
        int[] iArr = new int[i11];
        Arrays.fill(iArr, -1);
        int i29 = 0;
        int i30 = 0;
        while (i29 < i10) {
            int i31 = (i29 * 2) + i12;
            int i32 = (i30 * 2) + i12;
            Object obj9 = objArr[i31];
            Objects.requireNonNull(obj9);
            Object obj10 = objArr[i31 ^ 1];
            Objects.requireNonNull(obj10);
            C1080k.a(obj9, obj10);
            int iB3 = C1089u.b(obj9.hashCode());
            while (true) {
                int i33 = iB3 & i13;
                int i34 = iArr[i33];
                if (i34 == i14) {
                    iArr[i33] = i32;
                    if (i30 < i29) {
                        objArr[i32] = obj9;
                        objArr[i32 ^ 1] = obj10;
                    }
                    i30++;
                    break;
                }
                if (obj9.equals(objArr[i34])) {
                    int i35 = i34 ^ 1;
                    Object obj11 = objArr[i35];
                    Objects.requireNonNull(obj11);
                    c0122a = new A.a.C0122a(obj9, obj10, obj11);
                    objArr[i35] = obj10;
                    break;
                }
                iB3 = i33 + 1;
                i14 = -1;
            }
            i29++;
            i14 = -1;
        }
        return i30 == i10 ? iArr : new Object[]{iArr, Integer.valueOf(i30), c0122a};
    }

    static Object o(Object[] objArr, int i10, int i11, int i12) {
        Object objN = n(objArr, i10, i11, i12);
        if (objN instanceof Object[]) {
            throw ((A.a.C0122a) ((Object[]) objN)[2]).a();
        }
        return objN;
    }

    static Object p(Object obj, Object[] objArr, int i10, int i11, Object obj2) {
        if (obj2 == null) {
            return null;
        }
        if (i10 == 1) {
            Object obj3 = objArr[i11];
            Objects.requireNonNull(obj3);
            if (!obj3.equals(obj2)) {
                return null;
            }
            Object obj4 = objArr[i11 ^ 1];
            Objects.requireNonNull(obj4);
            return obj4;
        }
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length - 1;
            int iB = C1089u.b(obj2.hashCode());
            while (true) {
                int i12 = iB & length;
                int i13 = bArr[i12] & 255;
                if (i13 == 255) {
                    return null;
                }
                if (obj2.equals(objArr[i13])) {
                    return objArr[i13 ^ 1];
                }
                iB = i12 + 1;
            }
        } else if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            int length2 = sArr.length - 1;
            int iB2 = C1089u.b(obj2.hashCode());
            while (true) {
                int i14 = iB2 & length2;
                int i15 = sArr[i14] & 65535;
                if (i15 == 65535) {
                    return null;
                }
                if (obj2.equals(objArr[i15])) {
                    return objArr[i15 ^ 1];
                }
                iB2 = i14 + 1;
            }
        } else {
            int[] iArr = (int[]) obj;
            int length3 = iArr.length - 1;
            int iB3 = C1089u.b(obj2.hashCode());
            while (true) {
                int i16 = iB3 & length3;
                int i17 = iArr[i16];
                if (i17 == -1) {
                    return null;
                }
                if (obj2.equals(objArr[i17])) {
                    return objArr[i17 ^ 1];
                }
                iB3 = i16 + 1;
            }
        }
    }

    @Override // T8.A
    C<Map.Entry<K, V>> d() {
        return new a(this, this.f8654y, 0, this.f8655z);
    }

    @Override // T8.A
    C<K> e() {
        return new b(this, new c(this.f8654y, 0, this.f8655z));
    }

    @Override // T8.A
    AbstractC1091w<V> g() {
        return new c(this.f8654y, 1, this.f8655z);
    }

    @Override // T8.A, java.util.Map
    public V get(Object obj) {
        V v10 = (V) p(this.f8653x, this.f8654y, this.f8655z, 0, obj);
        if (v10 == null) {
            return null;
        }
        return v10;
    }

    @Override // T8.A
    boolean i() {
        return false;
    }

    @Override // java.util.Map
    public int size() {
        return this.f8655z;
    }
}
