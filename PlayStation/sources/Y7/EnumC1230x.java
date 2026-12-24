package Y7;

/* JADX INFO: renamed from: Y7.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC1230x implements InterfaceC1206a {
    RS256(-257),
    RS384(-258),
    RS512(-259),
    LEGACY_RS1(-262),
    PS256(-37),
    PS384(-38),
    PS512(-39),
    RS1(-65535);


    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f11303q;

    EnumC1230x(int i10) {
        this.f11303q = i10;
    }

    @Override // Y7.InterfaceC1206a
    public int b() {
        return this.f11303q;
    }
}
