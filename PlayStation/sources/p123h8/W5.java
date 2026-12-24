package p123h8;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes2.dex */
final class W5 extends N5 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final transient Object[] f36058v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final transient int f36059w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final transient int f36060x;

    W5(Object[] objArr, int i10, int i11) {
        this.f36058v = objArr;
        this.f36059w = i10;
        this.f36060x = i11;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        G1.a(i10, this.f36060x, "index");
        Object obj = this.f36058v[i10 + i10 + this.f36059w];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f36060x;
    }
}
