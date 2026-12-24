package p044c8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class H extends I implements NavigableMap {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final /* synthetic */ int f22624A = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final Comparator f22625y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final H f22626z;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final transient U f22627v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final transient A f22628w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final transient H f22629x;

    static {
        O o10 = O.f22641q;
        f22625y = o10;
        U uA = J.A(o10);
        int i10 = A.f22602v;
        f22626z = new H(uA, S.f22645y, null);
    }

    H(U u10, A a10, H h10) {
        this.f22627v = u10;
        this.f22628w = a10;
        this.f22629x = h10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static H e(Map map) {
        final Comparator comparator = f22625y;
        Comparator comparator2 = map.comparator();
        int i10 = 1;
        boolean zEquals = comparator2 == null ? true : comparator.equals(comparator2);
        Collection collectionEntrySet = map.entrySet();
        Map.Entry[] entryArr = B.f22607u;
        if (collectionEntrySet == null) {
            Iterator it = collectionEntrySet.iterator();
            ArrayList arrayList = new ArrayList();
            it.getClass();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            collectionEntrySet = arrayList;
        }
        Map.Entry[] entryArr2 = (Map.Entry[]) collectionEntrySet.toArray(entryArr);
        int length = entryArr2.length;
        if (length == 0) {
            return g(comparator);
        }
        if (length == 1) {
            Map.Entry entry = entryArr2[0];
            entry.getClass();
            return new H(new U(A.s(entry.getKey()), comparator), A.s(entry.getValue()), null);
        }
        Object[] objArr = new Object[length];
        Object[] objArr2 = new Object[length];
        if (zEquals) {
            for (int i11 = 0; i11 < length; i11++) {
                Map.Entry entry2 = entryArr2[i11];
                entry2.getClass();
                Object key = entry2.getKey();
                Object value = entry2.getValue();
                C1831t.a(key, value);
                objArr[i11] = key;
                objArr2[i11] = value;
            }
        } else {
            Arrays.sort(entryArr2, 0, length, new Comparator() { // from class: c8.E
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    Comparator comparator3 = comparator;
                    Map.Entry entry3 = (Map.Entry) obj;
                    Map.Entry entry4 = (Map.Entry) obj2;
                    int i12 = H.f22624A;
                    entry3.getClass();
                    entry4.getClass();
                    return comparator3.compare(entry3.getKey(), entry4.getKey());
                }
            });
            Map.Entry entry3 = entryArr2[0];
            entry3.getClass();
            Object key2 = entry3.getKey();
            objArr[0] = key2;
            Object value2 = entry3.getValue();
            objArr2[0] = value2;
            C1831t.a(objArr[0], value2);
            while (i10 < length) {
                Map.Entry entry4 = entryArr2[i10 - 1];
                entry4.getClass();
                Map.Entry entry5 = entryArr2[i10];
                entry5.getClass();
                Object key3 = entry5.getKey();
                Object value3 = entry5.getValue();
                C1831t.a(key3, value3);
                objArr[i10] = key3;
                objArr2[i10] = value3;
                if (comparator.compare(key2, key3) == 0) {
                    throw new IllegalArgumentException("Multiple entries with same key: " + String.valueOf(entry4) + " and " + String.valueOf(entry5));
                }
                i10++;
                key2 = key3;
            }
        }
        return new H(new U(A.q(objArr, length), comparator), A.q(objArr2, length), null);
    }

    static H g(Comparator comparator) {
        if (O.f22641q.equals(comparator)) {
            return f22626z;
        }
        U uA = J.A(comparator);
        int i10 = A.f22602v;
        return new H(uA, S.f22645y, null);
    }

    private final H l(int i10, int i11) {
        if (i10 == 0) {
            if (i11 == this.f22628w.size()) {
                return this;
            }
            i10 = 0;
        }
        return i10 == i11 ? g(this.f22627v.f22632v) : new H(this.f22627v.E(i10, i11), this.f22628w.subList(i10, i11), null);
    }

    @Override // p044c8.B
    public final AbstractC1837w a() {
        return this.f22628w;
    }

    @Override // p044c8.B
    final D b() {
        return isEmpty() ? T.f22649B : new G(this);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry ceilingEntry(Object obj) {
        return tailMap(obj, true).firstEntry();
    }

    @Override // java.util.NavigableMap
    public final Object ceilingKey(Object obj) {
        return M.a(ceilingEntry(obj));
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return this.f22627v.f22632v;
    }

    @Override // java.util.NavigableMap
    public final /* synthetic */ NavigableSet descendingKeySet() {
        return this.f22627v.descendingSet();
    }

    @Override // java.util.NavigableMap
    public final /* bridge */ /* synthetic */ NavigableMap descendingMap() {
        H h10 = this.f22629x;
        if (h10 != null) {
            return h10;
        }
        if (!isEmpty()) {
            return new H((U) this.f22627v.descendingSet(), this.f22628w.o(), this);
        }
        Comparator comparator = this.f22627v.f22632v;
        return g((comparator instanceof Q ? (Q) comparator : new C1833u(comparator)).a());
    }

    @Override // java.util.Map, java.util.SortedMap
    public final /* bridge */ /* synthetic */ Set entrySet() {
        return c();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry firstEntry() {
        if (isEmpty()) {
            return null;
        }
        return (Map.Entry) c().r().get(0);
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return this.f22627v.first();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry floorEntry(Object obj) {
        return headMap(obj, true).lastEntry();
    }

    @Override // java.util.NavigableMap
    public final Object floorKey(Object obj) {
        return M.a(floorEntry(obj));
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0005  */
    @Override // p044c8.B, java.util.Map
    public final Object get(Object obj) {
        int iBinarySearch;
        U u10 = this.f22627v;
        if (obj == null) {
            iBinarySearch = -1;
        } else {
            try {
                iBinarySearch = Collections.binarySearch(u10.f22658x, obj, u10.f22632v);
                if (iBinarySearch < 0) {
                    iBinarySearch = -1;
                }
            } catch (ClassCastException unused) {
            }
        }
        if (iBinarySearch == -1) {
            return null;
        }
        return this.f22628w.get(iBinarySearch);
    }

    @Override // java.util.NavigableMap
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final H headMap(Object obj, boolean z10) {
        U u10 = this.f22627v;
        obj.getClass();
        return l(0, u10.C(obj, z10));
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public final /* synthetic */ SortedMap headMap(Object obj) {
        return headMap(obj, false);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry higherEntry(Object obj) {
        return tailMap(obj, false).firstEntry();
    }

    @Override // java.util.NavigableMap
    public final Object higherKey(Object obj) {
        return M.a(higherEntry(obj));
    }

    @Override // java.util.NavigableMap
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final H subMap(Object obj, boolean z10, Object obj2, boolean z11) {
        obj.getClass();
        obj2.getClass();
        if (this.f22627v.f22632v.compare(obj, obj2) <= 0) {
            return headMap(obj2, z11).tailMap(obj, z10);
        }
        throw new IllegalArgumentException(r.a("expected fromKey <= toKey but %s > %s", obj, obj2));
    }

    @Override // java.util.NavigableMap
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final H tailMap(Object obj, boolean z10) {
        U u10 = this.f22627v;
        obj.getClass();
        return l(u10.D(obj, z10), this.f22628w.size());
    }

    @Override // java.util.Map, java.util.SortedMap
    public final /* synthetic */ Set keySet() {
        return this.f22627v;
    }

    @Override // java.util.NavigableMap
    public final Map.Entry lastEntry() {
        if (isEmpty()) {
            return null;
        }
        return (Map.Entry) c().r().get(this.f22628w.size() - 1);
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return this.f22627v.last();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry lowerEntry(Object obj) {
        return headMap(obj, false).lastEntry();
    }

    @Override // java.util.NavigableMap
    public final Object lowerKey(Object obj) {
        return M.a(lowerEntry(obj));
    }

    @Override // java.util.NavigableMap
    public final /* synthetic */ NavigableSet navigableKeySet() {
        return this.f22627v;
    }

    @Override // java.util.NavigableMap
    @Deprecated
    public final Map.Entry pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableMap
    @Deprecated
    public final Map.Entry pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final int size() {
        return this.f22628w.size();
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public final /* bridge */ /* synthetic */ SortedMap subMap(Object obj, Object obj2) {
        return subMap(obj, true, obj2, false);
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public final /* synthetic */ SortedMap tailMap(Object obj) {
        return tailMap(obj, true);
    }

    @Override // java.util.Map, java.util.SortedMap
    public final /* synthetic */ Collection values() {
        return this.f22628w;
    }
}
