package p123h8;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes2.dex */
final class X5 extends P5 {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final P5 f36072y = new X5(null, new Object[0], 0);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final transient Object[] f36073w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final transient int f36074x;

    private X5(Object obj, Object[] objArr, int i10) {
        this.f36073w = objArr;
        this.f36074x = i10;
    }

    static X5 h(int i10, Object[] objArr, O5 o10) {
        Object obj = objArr[0];
        obj.getClass();
        Object obj2 = objArr[1];
        obj2.getClass();
        C2705j3.a(obj, obj2);
        return new X5(null, objArr, 1);
    }

    @Override // p123h8.P5
    final M4 a() {
        return new W5(this.f36073w, 1, this.f36074x);
    }

    @Override // p123h8.P5
    final Q5 d() {
        return new U5(this, this.f36073w, 0, this.f36074x);
    }

    @Override // p123h8.P5
    final Q5 e() {
        return new V5(this, new W5(this.f36073w, 0, this.f36074x));
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0007  */
    @Override // p123h8.P5, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        Object[] objArr = this.f36073w;
        int i10 = this.f36074x;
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
        return this.f36074x;
    }
}
