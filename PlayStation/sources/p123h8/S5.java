package p123h8;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes2.dex */
final class S5 extends N5 {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final N5 f36004x = new S5(new Object[0], 0);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final transient Object[] f36005v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final transient int f36006w;

    S5(Object[] objArr, int i10) {
        this.f36005v = objArr;
        this.f36006w = i10;
    }

    @Override // p123h8.N5, p123h8.M4
    final int b(Object[] objArr, int i10) {
        System.arraycopy(this.f36005v, 0, objArr, 0, this.f36006w);
        return this.f36006w;
    }

    @Override // p123h8.M4
    final int c() {
        return this.f36006w;
    }

    @Override // p123h8.M4
    final int f() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        G1.a(i10, this.f36006w, "index");
        Object obj = this.f36005v[i10];
        obj.getClass();
        return obj;
    }

    @Override // p123h8.M4
    final Object[] m() {
        return this.f36005v;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f36006w;
    }
}
