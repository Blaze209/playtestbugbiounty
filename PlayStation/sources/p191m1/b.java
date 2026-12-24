package p191m1;

import T8.D;
import android.os.SystemClock;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import p037c1.S;
import p206n1.b;

/* JADX INFO: compiled from: BaseUrlExclusionList.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, Long> f39780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Integer, Long> f39781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<List<Pair<String, Integer>>, p206n1.b> f39782c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Random f39783d;

    public b() {
        this(new Random());
    }

    private static <T> void b(T t10, long j10, Map<T, Long> map) {
        if (map.containsKey(t10)) {
            j10 = Math.max(j10, ((Long) S.l(map.get(t10))).longValue());
        }
        map.put(t10, Long.valueOf(j10));
    }

    private List<p206n1.b> c(List<p206n1.b> list) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        h(jElapsedRealtime, this.f39780a);
        h(jElapsedRealtime, this.f39781b);
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            p206n1.b bVar = list.get(i10);
            if (!this.f39780a.containsKey(bVar.f40511b) && !this.f39781b.containsKey(Integer.valueOf(bVar.f40512c))) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int d(p206n1.b bVar, p206n1.b bVar2) {
        int iCompare = Integer.compare(bVar.f40512c, bVar2.f40512c);
        return iCompare != 0 ? iCompare : bVar.f40511b.compareTo(bVar2.f40511b);
    }

    public static int f(List<p206n1.b> list) {
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < list.size(); i10++) {
            hashSet.add(Integer.valueOf(list.get(i10).f40512c));
        }
        return hashSet.size();
    }

    private static <T> void h(long j10, Map<T, Long> map) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<T, Long> entry : map.entrySet()) {
            if (entry.getValue().longValue() <= j10) {
                arrayList.add(entry.getKey());
            }
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            map.remove(arrayList.get(i10));
        }
    }

    private p206n1.b k(List<p206n1.b> list) {
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            i10 += list.get(i11).f40513d;
        }
        int iNextInt = this.f39783d.nextInt(i10);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            p206n1.b bVar = list.get(i13);
            i12 += bVar.f40513d;
            if (iNextInt < i12) {
                return bVar;
            }
        }
        return (p206n1.b) D.d(list);
    }

    public void e(p206n1.b bVar, long j10) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() + j10;
        b(bVar.f40511b, jElapsedRealtime, this.f39780a);
        int i10 = bVar.f40512c;
        if (i10 != Integer.MIN_VALUE) {
            b(Integer.valueOf(i10), jElapsedRealtime, this.f39781b);
        }
    }

    public int g(List<p206n1.b> list) {
        HashSet hashSet = new HashSet();
        List<p206n1.b> listC = c(list);
        for (int i10 = 0; i10 < listC.size(); i10++) {
            hashSet.add(Integer.valueOf(listC.get(i10).f40512c));
        }
        return hashSet.size();
    }

    public void i() {
        this.f39780a.clear();
        this.f39781b.clear();
        this.f39782c.clear();
    }

    public p206n1.b j(List<p206n1.b> list) {
        List<p206n1.b> listC = c(list);
        if (listC.size() < 2) {
            return (p206n1.b) D.c(listC, null);
        }
        Collections.sort(listC, new Comparator() { // from class: m1.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return b.d((b) obj, (b) obj2);
            }
        });
        ArrayList arrayList = new ArrayList();
        int i10 = listC.get(0).f40512c;
        for (int i11 = 0; i11 < listC.size(); i11++) {
            p206n1.b bVar = listC.get(i11);
            if (i10 != bVar.f40512c) {
                if (arrayList.size() != 1) {
                    break;
                }
                return listC.get(0);
            }
            arrayList.add(new Pair(bVar.f40511b, Integer.valueOf(bVar.f40513d)));
        }
        p206n1.b bVar2 = this.f39782c.get(arrayList);
        if (bVar2 != null) {
            return bVar2;
        }
        p206n1.b bVarK = k(listC.subList(0, arrayList.size()));
        this.f39782c.put(arrayList, bVarK);
        return bVarK;
    }

    b(Random random) {
        this.f39782c = new HashMap();
        this.f39783d = random;
        this.f39780a = new HashMap();
        this.f39781b = new HashMap();
    }
}
