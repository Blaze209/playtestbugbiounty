package p092f8;

/* JADX INFO: renamed from: f8.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class C2203e extends q5 {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final q5 f32946y = new C2203e(null, new Object[0], 0);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final transient Object[] f32947w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final transient int f32948x;

    private C2203e(Object obj, Object[] objArr, int i10) {
        this.f32947w = objArr;
        this.f32948x = i10;
    }

    static C2203e h(int i10, Object[] objArr, p5 p5Var) {
        Object obj = objArr[0];
        obj.getClass();
        Object obj2 = objArr[1];
        obj2.getClass();
        h5.a(obj, obj2);
        return new C2203e(null, objArr, 1);
    }

    @Override // p092f8.q5
    final k5 a() {
        return new C2197d(this.f32947w, 1, this.f32948x);
    }

    @Override // p092f8.q5
    final r5 d() {
        return new C2185b(this, this.f32947w, 0, this.f32948x);
    }

    @Override // p092f8.q5
    final r5 e() {
        return new C2191c(this, new C2197d(this.f32947w, 0, this.f32948x));
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0007  */
    @Override // p092f8.q5, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        Object[] objArr = this.f32947w;
        int i10 = this.f32948x;
        if (obj != null && i10 == 1) {
            Object obj3 = objArr[0];
            obj3.getClass();
            if (obj3.equals(obj)) {
                obj2 = objArr[1];
                obj2.getClass();
            } else {
                obj2 = null;
            }
        } else {
            obj2 = null;
        }
        if (obj2 == null) {
            return null;
        }
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f32948x;
    }
}
