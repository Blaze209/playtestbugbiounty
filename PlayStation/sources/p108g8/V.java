package p108g8;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
final class V extends AbstractMap implements Serializable {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final Object f34541C = new Object();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private transient Set f34542A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private transient Collection f34543B;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private transient Object f34544q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    transient int[] f34545u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    transient Object[] f34546v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    transient Object[] f34547w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private transient int f34548x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private transient int f34549y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private transient Set f34550z;

    V(int i10) {
        t(12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int A(Object obj) {
        if (v()) {
            return -1;
        }
        int iA = X.a(obj);
        int iZ = z();
        Object obj2 = this.f34544q;
        Objects.requireNonNull(obj2);
        int iC = W.c(obj2, iA & iZ);
        if (iC != 0) {
            int i10 = ~iZ;
            int i11 = iA & i10;
            do {
                int i12 = iC - 1;
                int i13 = a()[i12];
                if ((i13 & i10) == i11 && C2507o.a(obj, b()[i12])) {
                    return i12;
                }
                iC = i13 & iZ;
            } while (iC != 0);
        }
        return -1;
    }

    private final int B(int i10, int i11, int i12, int i13) {
        int i14 = i11 - 1;
        Object objD = W.d(i11);
        if (i13 != 0) {
            W.e(objD, i12 & i14, i13 + 1);
        }
        Object obj = this.f34544q;
        Objects.requireNonNull(obj);
        int[] iArrA = a();
        for (int i15 = 0; i15 <= i10; i15++) {
            int iC = W.c(obj, i15);
            while (iC != 0) {
                int i16 = iC - 1;
                int i17 = iArrA[i16];
                int i18 = ((~i10) & i17) | i15;
                int i19 = i18 & i14;
                int iC2 = W.c(objD, i19);
                W.e(objD, i19, iC);
                iArrA[i16] = ((~i14) & i18) | (iC2 & i14);
                iC = i17 & i10;
            }
        }
        this.f34544q = objD;
        D(i14);
        return i14;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object C(Object obj) {
        if (!v()) {
            int iZ = z();
            Object obj2 = this.f34544q;
            Objects.requireNonNull(obj2);
            int iB = W.b(obj, null, iZ, obj2, a(), b(), null);
            if (iB != -1) {
                Object obj3 = c()[iB];
                u(iB, iZ);
                this.f34549y--;
                s();
                return obj3;
            }
        }
        return f34541C;
    }

    private final void D(int i10) {
        this.f34548x = ((32 - Integer.numberOfLeadingZeros(i10)) & 31) | (this.f34548x & (-32));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int[] a() {
        int[] iArr = this.f34545u;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object[] b() {
        Object[] objArr = this.f34546v;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object[] c() {
        Object[] objArr = this.f34547w;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    static /* synthetic */ Object k(V v10, int i10) {
        return v10.b()[i10];
    }

    static /* synthetic */ Object m(V v10) {
        Object obj = v10.f34544q;
        Objects.requireNonNull(obj);
        return obj;
    }

    static /* synthetic */ Object n(V v10, int i10) {
        return v10.c()[i10];
    }

    static /* synthetic */ void r(V v10, int i10, Object obj) {
        v10.c()[i10] = obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int z() {
        return (1 << (this.f34548x & 31)) - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (v()) {
            return;
        }
        s();
        Map mapP = p();
        if (mapP != null) {
            this.f34548x = F0.a(size(), 3, 1073741823);
            mapP.clear();
            this.f34544q = null;
            this.f34549y = 0;
            return;
        }
        Arrays.fill(b(), 0, this.f34549y, (Object) null);
        Arrays.fill(c(), 0, this.f34549y, (Object) null);
        Object obj = this.f34544q;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(a(), 0, this.f34549y, 0);
        this.f34549y = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map mapP = p();
        if (mapP != null) {
            return mapP.containsKey(obj);
        }
        return A(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map mapP = p();
        if (mapP != null) {
            return mapP.containsValue(obj);
        }
        for (int i10 = 0; i10 < this.f34549y; i10++) {
            if (C2507o.a(obj, c()[i10])) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set set = this.f34542A;
        if (set != null) {
            return set;
        }
        O o10 = new O(this);
        this.f34542A = o10;
        return o10;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map mapP = p();
        if (mapP != null) {
            return mapP.get(obj);
        }
        int iA = A(obj);
        if (iA == -1) {
            return null;
        }
        return c()[iA];
    }

    final int i() {
        return isEmpty() ? -1 : 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    final int j(int i10) {
        int i11 = i10 + 1;
        if (i11 < this.f34549y) {
            return i11;
        }
        return -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        Set set = this.f34550z;
        if (set != null) {
            return set;
        }
        S s10 = new S(this);
        this.f34550z = s10;
        return s10;
    }

    final Map p() {
        Object obj = this.f34544q;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        int iMin;
        if (v()) {
            C2529q.e(v(), "Arrays already allocated");
            int i10 = this.f34548x;
            int iMax = Math.max(i10 + 1, 2);
            int iHighestOneBit = Integer.highestOneBit(iMax);
            if (iMax > iHighestOneBit && (iHighestOneBit = iHighestOneBit + iHighestOneBit) <= 0) {
                iHighestOneBit = 1073741824;
            }
            int iMax2 = Math.max(4, iHighestOneBit);
            this.f34544q = W.d(iMax2);
            D(iMax2 - 1);
            this.f34545u = new int[i10];
            this.f34546v = new Object[i10];
            this.f34547w = new Object[i10];
        }
        Map mapP = p();
        if (mapP != null) {
            return mapP.put(obj, obj2);
        }
        int[] iArrA = a();
        Object[] objArrB = b();
        Object[] objArrC = c();
        int i11 = this.f34549y;
        int i12 = i11 + 1;
        int iA = X.a(obj);
        int iZ = z();
        int i13 = iA & iZ;
        Object obj3 = this.f34544q;
        Objects.requireNonNull(obj3);
        int iC = W.c(obj3, i13);
        if (iC != 0) {
            int i14 = ~iZ;
            int i15 = iA & i14;
            int i16 = 0;
            while (true) {
                int i17 = iC - 1;
                int i18 = iArrA[i17];
                int i19 = i18 & i14;
                if (i19 == i15 && C2507o.a(obj, objArrB[i17])) {
                    Object obj4 = objArrC[i17];
                    objArrC[i17] = obj2;
                    return obj4;
                }
                int i20 = i18 & iZ;
                i16++;
                if (i20 == 0) {
                    if (i16 < 9) {
                        if (i12 <= iZ) {
                            iArrA[i17] = (i12 & iZ) | i19;
                            break;
                        }
                        iZ = B(iZ, W.a(iZ), iA, i11);
                        break;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(z() + 1, 1.0f);
                    int i21 = i();
                    while (i21 >= 0) {
                        linkedHashMap.put(b()[i21], c()[i21]);
                        i21 = j(i21);
                    }
                    this.f34544q = linkedHashMap;
                    this.f34545u = null;
                    this.f34546v = null;
                    this.f34547w = null;
                    s();
                    return linkedHashMap.put(obj, obj2);
                }
                iC = i20;
            }
        } else if (i12 > iZ) {
            iZ = B(iZ, W.a(iZ), iA, i11);
        } else {
            Object obj5 = this.f34544q;
            Objects.requireNonNull(obj5);
            W.e(obj5, i13, i12);
        }
        int length = a().length;
        if (i12 > length && (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) != length) {
            this.f34545u = Arrays.copyOf(a(), iMin);
            this.f34546v = Arrays.copyOf(b(), iMin);
            this.f34547w = Arrays.copyOf(c(), iMin);
        }
        a()[i11] = (~iZ) & iA;
        b()[i11] = obj;
        c()[i11] = obj2;
        this.f34549y = i12;
        s();
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map mapP = p();
        if (mapP != null) {
            return mapP.remove(obj);
        }
        Object objC = C(obj);
        if (objC == f34541C) {
            return null;
        }
        return objC;
    }

    final void s() {
        this.f34548x += 32;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map mapP = p();
        return mapP != null ? mapP.size() : this.f34549y;
    }

    final void t(int i10) {
        this.f34548x = F0.a(i10, 1, 1073741823);
    }

    final void u(int i10, int i11) {
        Object obj = this.f34544q;
        Objects.requireNonNull(obj);
        int[] iArrA = a();
        Object[] objArrB = b();
        Object[] objArrC = c();
        int size = size();
        int i12 = size - 1;
        if (i10 >= i12) {
            objArrB[i10] = null;
            objArrC[i10] = null;
            iArrA[i10] = 0;
            return;
        }
        int i13 = i10 + 1;
        Object obj2 = objArrB[i12];
        objArrB[i10] = obj2;
        objArrC[i10] = objArrC[i12];
        objArrB[i12] = null;
        objArrC[i12] = null;
        iArrA[i10] = iArrA[i12];
        iArrA[i12] = 0;
        int iA = X.a(obj2) & i11;
        int iC = W.c(obj, iA);
        if (iC == size) {
            W.e(obj, iA, i13);
            return;
        }
        while (true) {
            int i14 = iC - 1;
            int i15 = iArrA[i14];
            int i16 = i15 & i11;
            if (i16 == size) {
                iArrA[i14] = (i15 & (~i11)) | (i11 & i13);
                return;
            }
            iC = i16;
        }
    }

    final boolean v() {
        return this.f34544q == null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        Collection collection = this.f34543B;
        if (collection != null) {
            return collection;
        }
        U u10 = new U(this);
        this.f34543B = u10;
        return u10;
    }
}
