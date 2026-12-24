package p108g8;

import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
final class T extends F {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Object f34442q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f34443u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final /* synthetic */ V f34444v;

    T(V v10, int i10) {
        this.f34444v = v10;
        this.f34442q = V.k(v10, i10);
        this.f34443u = i10;
    }

    private final void a() {
        int i10 = this.f34443u;
        if (i10 == -1 || i10 >= this.f34444v.size() || !C2507o.a(this.f34442q, V.k(this.f34444v, this.f34443u))) {
            this.f34443u = this.f34444v.A(this.f34442q);
        }
    }

    @Override // p108g8.F, java.util.Map.Entry
    public final Object getKey() {
        return this.f34442q;
    }

    @Override // p108g8.F, java.util.Map.Entry
    public final Object getValue() {
        Map mapP = this.f34444v.p();
        if (mapP != null) {
            return mapP.get(this.f34442q);
        }
        a();
        int i10 = this.f34443u;
        if (i10 == -1) {
            return null;
        }
        return V.n(this.f34444v, i10);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        Map mapP = this.f34444v.p();
        if (mapP != null) {
            return mapP.put(this.f34442q, obj);
        }
        a();
        int i10 = this.f34443u;
        if (i10 == -1) {
            this.f34444v.put(this.f34442q, obj);
            return null;
        }
        V v10 = this.f34444v;
        Object objN = V.n(v10, i10);
        V.r(v10, this.f34443u, obj);
        return objN;
    }
}
