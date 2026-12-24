package p123h8;

/* JADX INFO: renamed from: h8.y3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC2809y3 implements InterfaceC2687h {
    SOURCE_UNKNOWN(0),
    BITMAP(1),
    BYTEARRAY(2),
    BYTEBUFFER(3),
    FILEPATH(4),
    ANDROID_MEDIA_IMAGE(5);


    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f36635q;

    EnumC2809y3(int i10) {
        this.f36635q = i10;
    }

    @Override // p123h8.InterfaceC2687h
    public final int zza() {
        return this.f36635q;
    }
}
