package p123h8;

/* JADX INFO: renamed from: h8.o5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes2.dex */
final class C2742o5 extends AbstractC2769s5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f36345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f36346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f36347c;

    /* synthetic */ C2742o5(String str, boolean z10, int i10, C2728m5 c2728m5) {
        this.f36345a = str;
        this.f36346b = z10;
        this.f36347c = i10;
    }

    @Override // p123h8.AbstractC2769s5
    public final int a() {
        return this.f36347c;
    }

    @Override // p123h8.AbstractC2769s5
    public final String b() {
        return this.f36345a;
    }

    @Override // p123h8.AbstractC2769s5
    public final boolean c() {
        return this.f36346b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC2769s5) {
            AbstractC2769s5 abstractC2769s5 = (AbstractC2769s5) obj;
            if (this.f36345a.equals(abstractC2769s5.b()) && this.f36346b == abstractC2769s5.c() && this.f36347c == abstractC2769s5.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f36345a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f36346b ? 1237 : 1231)) * 1000003) ^ this.f36347c;
    }

    public final String toString() {
        return "MLKitLoggingOptions{libraryName=" + this.f36345a + ", enableFirelog=" + this.f36346b + ", firelogEventType=" + this.f36347c + "}";
    }
}
