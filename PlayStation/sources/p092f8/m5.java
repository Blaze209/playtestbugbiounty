package p092f8;

/* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class m5 extends g5 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final o5 f33439v;

    m5(o5 o5Var, int i10) {
        super(o5Var.size(), i10);
        this.f33439v = o5Var;
    }

    @Override // p092f8.g5
    protected final Object a(int i10) {
        return this.f33439v.get(i10);
    }
}
