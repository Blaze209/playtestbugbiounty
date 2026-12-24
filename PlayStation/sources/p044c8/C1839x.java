package p044c8;

/* JADX INFO: renamed from: c8.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class C1839x extends AbstractC1829s {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final A f22742v;

    C1839x(A a10, int i10) {
        super(a10.size(), i10);
        this.f22742v = a10;
    }

    @Override // p044c8.AbstractC1829s
    protected final Object a(int i10) {
        return this.f22742v.get(i10);
    }
}
