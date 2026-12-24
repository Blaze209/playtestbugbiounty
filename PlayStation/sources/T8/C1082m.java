package T8;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: renamed from: T8.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CompactHashMap.java */
/* JADX INFO: loaded from: classes2.dex */
class C1082m<K, V> extends AbstractMap<K, V> implements Serializable {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final Object f8736C = new Object();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private transient Set<Map.Entry<K, V>> f8737A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private transient Collection<V> f8738B;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private transient Object f8739q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    transient int[] f8740u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    transient Object[] f8741v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    transient Object[] f8742w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private transient int f8743x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private transient int f8744y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private transient Set<K> f8745z;

    /* JADX INFO: renamed from: T8.m$a */
    /* JADX INFO: compiled from: CompactHashMap.java */
    class a extends C1082m<K, V>.e<K> {
        a() {
            super(C1082m.this, null);
        }

        @Override // T8.C1082m.e
        K c(int i10) {
            return (K) C1082m.this.I(i10);
        }
    }

    /* JADX INFO: renamed from: T8.m$b */
    /* JADX INFO: compiled from: CompactHashMap.java */
    class b extends C1082m<K, V>.e<Map.Entry<K, V>> {
        b() {
            super(C1082m.this, null);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // T8.C1082m.e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> c(int i10) {
            return new g(i10);
        }
    }

    /* JADX INFO: renamed from: T8.m$c */
    /* JADX INFO: compiled from: CompactHashMap.java */
    class c extends C1082m<K, V>.e<V> {
        c() {
            super(C1082m.this, null);
        }

        @Override // T8.C1082m.e
        V c(int i10) {
            return (V) C1082m.this.Y(i10);
        }
    }

    /* JADX INFO: renamed from: T8.m$d */
    /* JADX INFO: compiled from: CompactHashMap.java */
    class d extends AbstractSet<Map.Entry<K, V>> {
        d() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C1082m.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map<K, V> mapY = C1082m.this.y();
            if (mapY != null) {
                return mapY.entrySet().contains(obj);
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            int iF = C1082m.this.F(entry.getKey());
            return iF != -1 && S8.j.a(C1082m.this.Y(iF), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return C1082m.this.A();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map<K, V> mapY = C1082m.this.y();
            if (mapY != null) {
                return mapY.entrySet().remove(obj);
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (C1082m.this.L()) {
                return false;
            }
            int iD = C1082m.this.D();
            int iF = C1083n.f(entry.getKey(), entry.getValue(), iD, C1082m.this.P(), C1082m.this.N(), C1082m.this.O(), C1082m.this.Q());
            if (iF == -1) {
                return false;
            }
            C1082m.this.K(iF, iD);
            C1082m.e(C1082m.this);
            C1082m.this.E();
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C1082m.this.size();
        }
    }

    /* JADX INFO: renamed from: T8.m$f */
    /* JADX INFO: compiled from: CompactHashMap.java */
    class f extends AbstractSet<K> {
        f() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C1082m.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return C1082m.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return C1082m.this.J();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map<K, V> mapY = C1082m.this.y();
            if (mapY != null) {
                return mapY.keySet().remove(obj);
            }
            return C1082m.this.M(obj) != C1082m.f8736C;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C1082m.this.size();
        }
    }

    /* JADX INFO: renamed from: T8.m$g */
    /* JADX INFO: compiled from: CompactHashMap.java */
    final class g extends AbstractC1074e<K, V> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final K f8755q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f8756u;

        g(int i10) {
            this.f8755q = (K) C1082m.this.I(i10);
            this.f8756u = i10;
        }

        private void a() {
            int i10 = this.f8756u;
            if (i10 == -1 || i10 >= C1082m.this.size() || !S8.j.a(this.f8755q, C1082m.this.I(this.f8756u))) {
                this.f8756u = C1082m.this.F(this.f8755q);
            }
        }

        @Override // T8.AbstractC1074e, java.util.Map.Entry
        public K getKey() {
            return this.f8755q;
        }

        @Override // T8.AbstractC1074e, java.util.Map.Entry
        public V getValue() {
            Map<K, V> mapY = C1082m.this.y();
            if (mapY != null) {
                return (V) O.a(mapY.get(this.f8755q));
            }
            a();
            int i10 = this.f8756u;
            return i10 == -1 ? (V) O.b() : (V) C1082m.this.Y(i10);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v10) {
            Map<K, V> mapY = C1082m.this.y();
            if (mapY != null) {
                return (V) O.a(mapY.put(this.f8755q, v10));
            }
            a();
            int i10 = this.f8756u;
            if (i10 == -1) {
                C1082m.this.put(this.f8755q, v10);
                return (V) O.b();
            }
            V v11 = (V) C1082m.this.Y(i10);
            C1082m.this.X(this.f8756u, v10);
            return v11;
        }
    }

    /* JADX INFO: renamed from: T8.m$h */
    /* JADX INFO: compiled from: CompactHashMap.java */
    class h extends AbstractCollection<V> {
        h() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            C1082m.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return C1082m.this.Z();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return C1082m.this.size();
        }
    }

    C1082m() {
        G(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int D() {
        return (1 << (this.f8743x & 31)) - 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int F(Object obj) {
        if (L()) {
            return -1;
        }
        int iC = C1089u.c(obj);
        int iD = D();
        int iH = C1083n.h(P(), iC & iD);
        if (iH == 0) {
            return -1;
        }
        int iB = C1083n.b(iC, iD);
        do {
            int i10 = iH - 1;
            int iZ = z(i10);
            if (C1083n.b(iZ, iD) == iB && S8.j.a(obj, I(i10))) {
                return i10;
            }
            iH = C1083n.c(iZ, iD);
        } while (iH != 0);
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public K I(int i10) {
        return (K) O()[i10];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object M(Object obj) {
        if (L()) {
            return f8736C;
        }
        int iD = D();
        int iF = C1083n.f(obj, null, iD, P(), N(), O(), null);
        if (iF == -1) {
            return f8736C;
        }
        V vY = Y(iF);
        K(iF, iD);
        this.f8744y--;
        E();
        return vY;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int[] N() {
        int[] iArr = this.f8740u;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object[] O() {
        Object[] objArr = this.f8741v;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object P() {
        Object obj = this.f8739q;
        Objects.requireNonNull(obj);
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object[] Q() {
        Object[] objArr = this.f8742w;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    private void S(int i10) {
        int iMin;
        int length = N().length;
        if (i10 <= length || (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) == length) {
            return;
        }
        R(iMin);
    }

    private int T(int i10, int i11, int i12, int i13) {
        Object objA = C1083n.a(i11);
        int i14 = i11 - 1;
        if (i13 != 0) {
            C1083n.i(objA, i12 & i14, i13 + 1);
        }
        Object objP = P();
        int[] iArrN = N();
        for (int i15 = 0; i15 <= i10; i15++) {
            int iH = C1083n.h(objP, i15);
            while (iH != 0) {
                int i16 = iH - 1;
                int i17 = iArrN[i16];
                int iB = C1083n.b(i17, i10) | i15;
                int i18 = iB & i14;
                int iH2 = C1083n.h(objA, i18);
                C1083n.i(objA, i18, iH);
                iArrN[i16] = C1083n.d(iB, iH2, i14);
                iH = C1083n.c(i17, i10);
            }
        }
        this.f8739q = objA;
        V(i14);
        return i14;
    }

    private void U(int i10, int i11) {
        N()[i10] = i11;
    }

    private void V(int i10) {
        this.f8743x = C1083n.d(this.f8743x, 32 - Integer.numberOfLeadingZeros(i10), 31);
    }

    private void W(int i10, K k10) {
        O()[i10] = k10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X(int i10, V v10) {
        Q()[i10] = v10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public V Y(int i10) {
        return (V) Q()[i10];
    }

    static /* synthetic */ int e(C1082m c1082m) {
        int i10 = c1082m.f8744y;
        c1082m.f8744y = i10 - 1;
        return i10;
    }

    public static <K, V> C1082m<K, V> s() {
        return new C1082m<>();
    }

    public static <K, V> C1082m<K, V> x(int i10) {
        return new C1082m<>(i10);
    }

    private int z(int i10) {
        return N()[i10];
    }

    Iterator<Map.Entry<K, V>> A() {
        Map<K, V> mapY = y();
        return mapY != null ? mapY.entrySet().iterator() : new b();
    }

    int B() {
        return isEmpty() ? -1 : 0;
    }

    int C(int i10) {
        int i11 = i10 + 1;
        if (i11 < this.f8744y) {
            return i11;
        }
        return -1;
    }

    void E() {
        this.f8743x += 32;
    }

    void G(int i10) {
        S8.n.e(i10 >= 0, "Expected size must be >= 0");
        this.f8743x = W8.f.e(i10, 1, 1073741823);
    }

    void H(int i10, K k10, V v10, int i11, int i12) {
        U(i10, C1083n.d(i11, 0, i12));
        W(i10, k10);
        X(i10, v10);
    }

    Iterator<K> J() {
        Map<K, V> mapY = y();
        return mapY != null ? mapY.keySet().iterator() : new a();
    }

    void K(int i10, int i11) {
        Object objP = P();
        int[] iArrN = N();
        Object[] objArrO = O();
        Object[] objArrQ = Q();
        int size = size();
        int i12 = size - 1;
        if (i10 >= i12) {
            objArrO[i10] = null;
            objArrQ[i10] = null;
            iArrN[i10] = 0;
            return;
        }
        Object obj = objArrO[i12];
        objArrO[i10] = obj;
        objArrQ[i10] = objArrQ[i12];
        objArrO[i12] = null;
        objArrQ[i12] = null;
        iArrN[i10] = iArrN[i12];
        iArrN[i12] = 0;
        int iC = C1089u.c(obj) & i11;
        int iH = C1083n.h(objP, iC);
        if (iH == size) {
            C1083n.i(objP, iC, i10 + 1);
            return;
        }
        while (true) {
            int i13 = iH - 1;
            int i14 = iArrN[i13];
            int iC2 = C1083n.c(i14, i11);
            if (iC2 == size) {
                iArrN[i13] = C1083n.d(i14, i10 + 1, i11);
                return;
            }
            iH = iC2;
        }
    }

    boolean L() {
        return this.f8739q == null;
    }

    void R(int i10) {
        this.f8740u = Arrays.copyOf(N(), i10);
        this.f8741v = Arrays.copyOf(O(), i10);
        this.f8742w = Arrays.copyOf(Q(), i10);
    }

    Iterator<V> Z() {
        Map<K, V> mapY = y();
        return mapY != null ? mapY.values().iterator() : new c();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        if (L()) {
            return;
        }
        E();
        Map<K, V> mapY = y();
        if (mapY != null) {
            this.f8743x = W8.f.e(size(), 3, 1073741823);
            mapY.clear();
            this.f8739q = null;
            this.f8744y = 0;
            return;
        }
        Arrays.fill(O(), 0, this.f8744y, (Object) null);
        Arrays.fill(Q(), 0, this.f8744y, (Object) null);
        C1083n.g(P());
        Arrays.fill(N(), 0, this.f8744y, 0);
        this.f8744y = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Map<K, V> mapY = y();
        if (mapY != null) {
            return mapY.containsKey(obj);
        }
        return F(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        Map<K, V> mapY = y();
        if (mapY != null) {
            return mapY.containsValue(obj);
        }
        for (int i10 = 0; i10 < this.f8744y; i10++) {
            if (S8.j.a(obj, Y(i10))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.f8737A;
        if (set != null) {
            return set;
        }
        Set<Map.Entry<K, V>> setT = t();
        this.f8737A = setT;
        return setT;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Map<K, V> mapY = y();
        if (mapY != null) {
            return mapY.get(obj);
        }
        int iF = F(obj);
        if (iF == -1) {
            return null;
        }
        o(iF);
        return Y(iF);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.f8745z;
        if (set != null) {
            return set;
        }
        Set<K> setV = v();
        this.f8745z = setV;
        return setV;
    }

    int p(int i10, int i11) {
        return i10 - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k10, V v10) {
        int iT;
        int i10;
        if (L()) {
            q();
        }
        Map<K, V> mapY = y();
        if (mapY != null) {
            return mapY.put(k10, v10);
        }
        int[] iArrN = N();
        Object[] objArrO = O();
        Object[] objArrQ = Q();
        int i11 = this.f8744y;
        int i12 = i11 + 1;
        int iC = C1089u.c(k10);
        int iD = D();
        int i13 = iC & iD;
        int iH = C1083n.h(P(), i13);
        if (iH != 0) {
            int iB = C1083n.b(iC, iD);
            int i14 = 0;
            while (true) {
                int i15 = iH - 1;
                int i16 = iArrN[i15];
                if (C1083n.b(i16, iD) == iB && S8.j.a(k10, objArrO[i15])) {
                    V v11 = (V) objArrQ[i15];
                    objArrQ[i15] = v10;
                    o(i15);
                    return v11;
                }
                int iC2 = C1083n.c(i16, iD);
                i14++;
                if (iC2 != 0) {
                    iH = iC2;
                } else {
                    if (i14 >= 9) {
                        return r().put(k10, v10);
                    }
                    if (i12 > iD) {
                        iT = T(iD, C1083n.e(iD), iC, i11);
                        i10 = iT;
                    } else {
                        iArrN[i15] = C1083n.d(i16, i12, iD);
                        i10 = iD;
                    }
                }
            }
        } else if (i12 > iD) {
            iT = T(iD, C1083n.e(iD), iC, i11);
            i10 = iT;
        } else {
            C1083n.i(P(), i13, i12);
            i10 = iD;
        }
        S(i12);
        H(i11, k10, v10, iC, i10);
        this.f8744y = i12;
        E();
        return null;
    }

    int q() {
        S8.n.q(L(), "Arrays already allocated");
        int i10 = this.f8743x;
        int iJ = C1083n.j(i10);
        this.f8739q = C1083n.a(iJ);
        V(iJ - 1);
        this.f8740u = new int[i10];
        this.f8741v = new Object[i10];
        this.f8742w = new Object[i10];
        return i10;
    }

    Map<K, V> r() {
        Map<K, V> mapU = u(D() + 1);
        int iB = B();
        while (iB >= 0) {
            mapU.put(I(iB), Y(iB));
            iB = C(iB);
        }
        this.f8739q = mapU;
        this.f8740u = null;
        this.f8741v = null;
        this.f8742w = null;
        E();
        return mapU;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        Map<K, V> mapY = y();
        if (mapY != null) {
            return mapY.remove(obj);
        }
        V v10 = (V) M(obj);
        if (v10 == f8736C) {
            return null;
        }
        return v10;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        Map<K, V> mapY = y();
        return mapY != null ? mapY.size() : this.f8744y;
    }

    Set<Map.Entry<K, V>> t() {
        return new d();
    }

    Map<K, V> u(int i10) {
        return new LinkedHashMap(i10, 1.0f);
    }

    Set<K> v() {
        return new f();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.f8738B;
        if (collection != null) {
            return collection;
        }
        Collection<V> collectionW = w();
        this.f8738B = collectionW;
        return collectionW;
    }

    Collection<V> w() {
        return new h();
    }

    Map<K, V> y() {
        Object obj = this.f8739q;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    C1082m(int i10) {
        G(i10);
    }

    /* JADX INFO: renamed from: T8.m$e */
    /* JADX INFO: compiled from: CompactHashMap.java */
    private abstract class e<T> implements Iterator<T> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f8750q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f8751u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f8752v;

        private e() {
            this.f8750q = C1082m.this.f8743x;
            this.f8751u = C1082m.this.B();
            this.f8752v = -1;
        }

        private void a() {
            if (C1082m.this.f8743x != this.f8750q) {
                throw new ConcurrentModificationException();
            }
        }

        abstract T c(int i10);

        void d() {
            this.f8750q += 32;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f8751u >= 0;
        }

        @Override // java.util.Iterator
        public T next() {
            a();
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int i10 = this.f8751u;
            this.f8752v = i10;
            T tC = c(i10);
            this.f8751u = C1082m.this.C(this.f8751u);
            return tC;
        }

        @Override // java.util.Iterator
        public void remove() {
            a();
            C1080k.c(this.f8752v >= 0);
            d();
            C1082m c1082m = C1082m.this;
            c1082m.remove(c1082m.I(this.f8752v));
            this.f8751u = C1082m.this.p(this.f8751u, this.f8752v);
            this.f8752v = -1;
        }

        /* synthetic */ e(C1082m c1082m, a aVar) {
            this();
        }
    }

    void o(int i10) {
    }
}
