package p092f8;

/* JADX INFO: renamed from: f8.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class C2197d extends o5 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final transient Object[] f32935v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final transient int f32936w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final transient int f32937x;

    C2197d(Object[] objArr, int i10, int i11) {
        this.f32935v = objArr;
        this.f32936w = i10;
        this.f32937x = i11;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C2238j4.a(i10, this.f32937x, "index");
        Object obj = this.f32935v[i10 + i10 + this.f32936w];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f32937x;
    }
}
