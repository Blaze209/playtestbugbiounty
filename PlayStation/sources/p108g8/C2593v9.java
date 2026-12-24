package p108g8;

/* JADX INFO: renamed from: g8.v9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
final class C2593v9 extends A9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f35254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f35255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f35256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte f35257d;

    C2593v9() {
    }

    @Override // p108g8.A9
    public final A9 a(boolean z10) {
        this.f35255b = true;
        this.f35257d = (byte) (1 | this.f35257d);
        return this;
    }

    @Override // p108g8.A9
    public final A9 b(int i10) {
        this.f35256c = 1;
        this.f35257d = (byte) (this.f35257d | 2);
        return this;
    }

    @Override // p108g8.A9
    public final B9 c() {
        String str;
        if (this.f35257d == 3 && (str = this.f35254a) != null) {
            return new C2615x9(str, this.f35255b, this.f35256c, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f35254a == null) {
            sb2.append(" libraryName");
        }
        if ((this.f35257d & 1) == 0) {
            sb2.append(" enableFirelog");
        }
        if ((this.f35257d & 2) == 0) {
            sb2.append(" firelogEventType");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }

    public final A9 d(String str) {
        this.f35254a = str;
        return this;
    }
}
