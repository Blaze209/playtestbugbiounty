package p076e8;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.mlkit:language-id@@17.0.6 */
/* JADX INFO: loaded from: classes2.dex */
final class j extends i {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final i f32036x = new j(new Object[0], 0);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final transient Object[] f32037v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final transient int f32038w;

    j(Object[] objArr, int i10) {
        this.f32037v = objArr;
        this.f32038w = i10;
    }

    @Override // p076e8.i, p076e8.f
    final int b(Object[] objArr, int i10) {
        System.arraycopy(this.f32037v, 0, objArr, 0, this.f32038w);
        return this.f32038w;
    }

    @Override // p076e8.f
    final int c() {
        return this.f32038w;
    }

    @Override // p076e8.f
    final int f() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        c.a(i10, this.f32038w, "index");
        Object obj = this.f32037v[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // p076e8.f
    final Object[] m() {
        return this.f32037v;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f32038w;
    }
}
