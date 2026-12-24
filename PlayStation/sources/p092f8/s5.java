package p092f8;

/* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class s5 extends o5 {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final o5 f33549x = new s5(new Object[0], 0);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final transient Object[] f33550v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final transient int f33551w;

    s5(Object[] objArr, int i10) {
        this.f33550v = objArr;
        this.f33551w = i10;
    }

    @Override // p092f8.o5, p092f8.k5
    final int b(Object[] objArr, int i10) {
        System.arraycopy(this.f33550v, 0, objArr, 0, this.f33551w);
        return this.f33551w;
    }

    @Override // p092f8.k5
    final int c() {
        return this.f33551w;
    }

    @Override // p092f8.k5
    final int f() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C2238j4.a(i10, this.f33551w, "index");
        Object obj = this.f33550v[i10];
        obj.getClass();
        return obj;
    }

    @Override // p092f8.k5
    final Object[] m() {
        return this.f33550v;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f33551w;
    }
}
