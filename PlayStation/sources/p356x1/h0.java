package p356x1;

import android.util.SparseArray;
import p037c1.C1774a;
import p037c1.InterfaceC1782i;

/* JADX INFO: compiled from: SpannedData.java */
/* JADX INFO: loaded from: classes.dex */
final class h0<V> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC1782i<V> f49098c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray<V> f49097b = new SparseArray<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f49096a = -1;

    public h0(InterfaceC1782i<V> interfaceC1782i) {
        this.f49098c = interfaceC1782i;
    }

    public void a(int i10, V v10) {
        if (this.f49096a == -1) {
            C1774a.h(this.f49097b.size() == 0);
            this.f49096a = 0;
        }
        if (this.f49097b.size() > 0) {
            SparseArray<V> sparseArray = this.f49097b;
            int iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
            C1774a.a(i10 >= iKeyAt);
            if (iKeyAt == i10) {
                InterfaceC1782i<V> interfaceC1782i = this.f49098c;
                SparseArray<V> sparseArray2 = this.f49097b;
                interfaceC1782i.accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        this.f49097b.append(i10, v10);
    }

    public void b() {
        for (int i10 = 0; i10 < this.f49097b.size(); i10++) {
            this.f49098c.accept(this.f49097b.valueAt(i10));
        }
        this.f49096a = -1;
        this.f49097b.clear();
    }

    public void c(int i10) {
        for (int size = this.f49097b.size() - 1; size >= 0 && i10 < this.f49097b.keyAt(size); size--) {
            this.f49098c.accept(this.f49097b.valueAt(size));
            this.f49097b.removeAt(size);
        }
        this.f49096a = this.f49097b.size() > 0 ? Math.min(this.f49096a, this.f49097b.size() - 1) : -1;
    }

    public void d(int i10) {
        int i11 = 0;
        while (i11 < this.f49097b.size() - 1) {
            int i12 = i11 + 1;
            if (i10 < this.f49097b.keyAt(i12)) {
                return;
            }
            this.f49098c.accept(this.f49097b.valueAt(i11));
            this.f49097b.removeAt(i11);
            int i13 = this.f49096a;
            if (i13 > 0) {
                this.f49096a = i13 - 1;
            }
            i11 = i12;
        }
    }

    public V e(int i10) {
        if (this.f49096a == -1) {
            this.f49096a = 0;
        }
        while (true) {
            int i11 = this.f49096a;
            if (i11 <= 0 || i10 >= this.f49097b.keyAt(i11)) {
                break;
            }
            this.f49096a--;
        }
        while (this.f49096a < this.f49097b.size() - 1 && i10 >= this.f49097b.keyAt(this.f49096a + 1)) {
            this.f49096a++;
        }
        return this.f49097b.valueAt(this.f49096a);
    }

    public V f() {
        SparseArray<V> sparseArray = this.f49097b;
        return sparseArray.valueAt(sparseArray.size() - 1);
    }

    public boolean g() {
        return this.f49097b.size() == 0;
    }
}
