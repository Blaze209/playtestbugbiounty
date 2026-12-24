package p092f8;

/* JADX INFO: renamed from: f8.f3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC2213f3 implements InterfaceC2245l {
    TYPE_UNKNOWN(0),
    TYPE_THIN(1),
    TYPE_THICK(2),
    TYPE_GMV(3);


    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f32994q;

    EnumC2213f3(int i10) {
        this.f32994q = i10;
    }

    @Override // p092f8.InterfaceC2245l
    public final int zza() {
        return this.f32994q;
    }
}
