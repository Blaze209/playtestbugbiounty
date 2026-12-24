package p123h8;

/* JADX INFO: renamed from: h8.s3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC2767s3 implements InterfaceC2687h {
    UNKNOWN_FORMAT(0),
    NV16(1),
    NV21(2),
    YV12(3),
    YUV_420_888(7),
    JPEG(8),
    BITMAP(4),
    CM_SAMPLE_BUFFER_REF(5),
    UI_IMAGE(6),
    CV_PIXEL_BUFFER_REF(9);


    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f36414q;

    EnumC2767s3(int i10) {
        this.f36414q = i10;
    }

    @Override // p123h8.InterfaceC2687h
    public final int zza() {
        return this.f36414q;
    }
}
