package p123h8;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes2.dex */
final class L5 extends I2 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final N5 f35923v;

    L5(N5 n10, int i10) {
        super(n10.size(), i10);
        this.f35923v = n10;
    }

    @Override // p123h8.I2
    protected final Object a(int i10) {
        return this.f35923v.get(i10);
    }
}
