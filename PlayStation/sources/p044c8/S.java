package p044c8;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class S extends A {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final A f22645y = new S(new Object[0], 0);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final transient Object[] f22646w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final transient int f22647x;

    S(Object[] objArr, int i10) {
        this.f22646w = objArr;
        this.f22647x = i10;
    }

    @Override // p044c8.A, p044c8.AbstractC1837w
    final int b(Object[] objArr, int i10) {
        System.arraycopy(this.f22646w, 0, objArr, 0, this.f22647x);
        return this.f22647x;
    }

    @Override // p044c8.AbstractC1837w
    final int c() {
        return this.f22647x;
    }

    @Override // p044c8.AbstractC1837w
    final int f() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C1826q.a(i10, this.f22647x, "index");
        Object obj = this.f22646w[i10];
        obj.getClass();
        return obj;
    }

    @Override // p044c8.AbstractC1837w
    final Object[] n() {
        return this.f22646w;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f22647x;
    }
}
