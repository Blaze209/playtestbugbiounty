package p108g8;

/* JADX INFO: renamed from: g8.p9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC2528p9 implements K0 {
    UNRECOGNIZED(0),
    CODE_128(1),
    CODE_39(2),
    CODE_93(3),
    CODABAR(4),
    DATA_MATRIX(5),
    EAN_13(6),
    EAN_8(7),
    ITF(8),
    QR_CODE(9),
    UPC_A(10),
    UPC_E(11),
    PDF417(12),
    AZTEC(13),
    DATABAR(14),
    TEZ_CODE(16);


    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f35167q;

    EnumC2528p9(int i10) {
        this.f35167q = i10;
    }

    @Override // p108g8.K0
    public final int zza() {
        return this.f35167q;
    }
}
