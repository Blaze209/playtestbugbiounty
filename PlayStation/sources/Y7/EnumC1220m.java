package Y7;

/* JADX INFO: renamed from: Y7.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC1220m implements InterfaceC1206a {
    ED256(-260),
    ED512(-261),
    ED25519(-8),
    ES256(-7),
    ECDH_HKDF_256(-25),
    ES384(-35),
    ES512(-36);


    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f11224q;

    EnumC1220m(int i10) {
        this.f11224q = i10;
    }

    @Override // Y7.InterfaceC1206a
    public int b() {
        return this.f11224q;
    }
}
