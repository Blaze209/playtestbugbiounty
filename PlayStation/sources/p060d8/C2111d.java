package p060d8;

/* JADX INFO: renamed from: d8.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes2.dex */
final class C2111d extends a0 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final AbstractC2113f f31048v;

    C2111d(AbstractC2113f abstractC2113f, int i10) {
        super(abstractC2113f.size(), i10);
        this.f31048v = abstractC2113f;
    }

    @Override // p060d8.a0
    protected final Object a(int i10) {
        return this.f31048v.get(i10);
    }
}
