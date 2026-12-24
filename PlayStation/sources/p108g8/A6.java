package p108g8;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public enum A6 implements K0 {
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
    private final int f34076q;

    A6(int i10) {
        this.f34076q = i10;
    }

    @Override // p108g8.K0
    public final int zza() {
        return this.f34076q;
    }
}
