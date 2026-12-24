package p108g8;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public enum T6 implements K0 {
    TYPE_UNKNOWN(0),
    TYPE_THIN(1),
    TYPE_THICK(2),
    TYPE_GMV(3);


    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f34458q;

    T6(int i10) {
        this.f34458q = i10;
    }

    @Override // p108g8.K0
    public final int zza() {
        return this.f34458q;
    }
}
