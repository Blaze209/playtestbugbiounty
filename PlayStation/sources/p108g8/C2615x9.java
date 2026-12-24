package p108g8;

/* JADX INFO: renamed from: g8.x9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
final class C2615x9 extends B9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f35286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f35287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f35288c;

    /* synthetic */ C2615x9(String str, boolean z10, int i10, C2604w9 c2604w9) {
        this.f35286a = str;
        this.f35287b = z10;
        this.f35288c = i10;
    }

    @Override // p108g8.B9
    public final int a() {
        return this.f35288c;
    }

    @Override // p108g8.B9
    public final String b() {
        return this.f35286a;
    }

    @Override // p108g8.B9
    public final boolean c() {
        return this.f35287b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof B9) {
            B9 b10 = (B9) obj;
            if (this.f35286a.equals(b10.b()) && this.f35287b == b10.c() && this.f35288c == b10.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f35286a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f35287b ? 1237 : 1231)) * 1000003) ^ this.f35288c;
    }

    public final String toString() {
        return "MLKitLoggingOptions{libraryName=" + this.f35286a + ", enableFirelog=" + this.f35287b + ", firelogEventType=" + this.f35288c + "}";
    }
}
