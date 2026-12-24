package p092f8;

/* JADX INFO: renamed from: f8.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2233j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f33277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EnumC2251m f33278b = EnumC2251m.DEFAULT;

    public final C2233j a(int i10) {
        this.f33277a = i10;
        return this;
    }

    public final InterfaceC2257n b() {
        return new C2227i(this.f33277a, this.f33278b);
    }
}
