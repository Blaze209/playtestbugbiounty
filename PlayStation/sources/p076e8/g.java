package p076e8;

/* JADX INFO: compiled from: com.google.mlkit:language-id@@17.0.6 */
/* JADX INFO: loaded from: classes2.dex */
final class g extends e {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final i f32031v;

    g(i iVar, int i10) {
        super(iVar.size(), i10);
        this.f32031v = iVar;
    }

    @Override // p076e8.e
    protected final Object a(int i10) {
        return this.f32031v.get(i10);
    }
}
