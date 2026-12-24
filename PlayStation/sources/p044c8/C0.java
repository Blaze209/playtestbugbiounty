package p044c8;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class C0 extends E0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f22609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f22610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f22611d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f22612e;

    /* synthetic */ C0(byte[] bArr, int i10, int i11, boolean z10, B0 b10) {
        super(null);
        this.f22612e = Integer.MAX_VALUE;
        this.f22609b = bArr;
        this.f22610c = 0;
    }

    public final int a(int i10) {
        int i11 = this.f22612e;
        this.f22612e = 0;
        int i12 = this.f22610c + this.f22611d;
        this.f22610c = i12;
        if (i12 > 0) {
            this.f22611d = i12;
            this.f22610c = 0;
        } else {
            this.f22611d = 0;
        }
        return i11;
    }
}
