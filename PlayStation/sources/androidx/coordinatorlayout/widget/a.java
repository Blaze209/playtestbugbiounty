package androidx.coordinatorlayout.widget;

import androidx.core.util.Pools$SimplePool;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import p145j0.k;
import p340w0.d;

/* JADX INFO: compiled from: DirectedAcyclicGraph.java */
/* JADX INFO: loaded from: classes.dex */
public final class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d<ArrayList<T>> f15905a = new Pools$SimplePool(10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k<T, ArrayList<T>> f15906b = new k<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList<T> f15907c = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashSet<T> f15908d = new HashSet<>();

    private void e(T t10, ArrayList<T> arrayList, HashSet<T> hashSet) {
        if (arrayList.contains(t10)) {
            return;
        }
        if (hashSet.contains(t10)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(t10);
        ArrayList<T> arrayList2 = this.f15906b.get(t10);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i10 = 0; i10 < size; i10++) {
                e(arrayList2.get(i10), arrayList, hashSet);
            }
        }
        hashSet.remove(t10);
        arrayList.add(t10);
    }

    private ArrayList<T> f() {
        ArrayList<T> arrayListB = this.f15905a.b();
        return arrayListB == null ? new ArrayList<>() : arrayListB;
    }

    private void l(ArrayList<T> arrayList) {
        arrayList.clear();
        this.f15905a.a(arrayList);
    }

    public void a(T t10, T t11) {
        if (!this.f15906b.containsKey(t10) || !this.f15906b.containsKey(t11)) {
            throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
        }
        ArrayList<T> arrayListF = this.f15906b.get(t10);
        if (arrayListF == null) {
            arrayListF = f();
            this.f15906b.put(t10, arrayListF);
        }
        arrayListF.add(t11);
    }

    public void b(T t10) {
        if (this.f15906b.containsKey(t10)) {
            return;
        }
        this.f15906b.put(t10, null);
    }

    public void c() {
        int size = this.f15906b.getSize();
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList<T> arrayListK = this.f15906b.k(i10);
            if (arrayListK != null) {
                l(arrayListK);
            }
        }
        this.f15906b.clear();
    }

    public boolean d(T t10) {
        return this.f15906b.containsKey(t10);
    }

    public List<T> g(T t10) {
        ArrayList<T> arrayListH = h(t10);
        if (arrayListH == null) {
            return null;
        }
        return new ArrayList(arrayListH);
    }

    ArrayList<T> h(T t10) {
        return this.f15906b.get(t10);
    }

    public List<T> i(T t10) {
        int size = this.f15906b.getSize();
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList<T> arrayListK = this.f15906b.k(i10);
            if (arrayListK != null && arrayListK.contains(t10)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(this.f15906b.g(i10));
            }
        }
        return arrayList;
    }

    public ArrayList<T> j() {
        this.f15907c.clear();
        this.f15908d.clear();
        int size = this.f15906b.getSize();
        for (int i10 = 0; i10 < size; i10++) {
            e(this.f15906b.g(i10), this.f15907c, this.f15908d);
        }
        return this.f15907c;
    }

    public boolean k(T t10) {
        int size = this.f15906b.getSize();
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList<T> arrayListK = this.f15906b.k(i10);
            if (arrayListK != null && arrayListK.contains(t10)) {
                return true;
            }
        }
        return false;
    }
}
