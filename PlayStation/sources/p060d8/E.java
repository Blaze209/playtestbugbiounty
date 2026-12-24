package p060d8;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes2.dex */
final class E extends I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f31022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f31023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f31024c;

    /* synthetic */ E(String str, boolean z10, int i10, D d10) {
        this.f31022a = str;
        this.f31023b = z10;
        this.f31024c = i10;
    }

    @Override // p060d8.I
    public final int a() {
        return this.f31024c;
    }

    @Override // p060d8.I
    public final String b() {
        return this.f31022a;
    }

    @Override // p060d8.I
    public final boolean c() {
        return this.f31023b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof I) {
            I i10 = (I) obj;
            if (this.f31022a.equals(i10.b()) && this.f31023b == i10.c() && this.f31024c == i10.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f31022a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f31023b ? 1237 : 1231)) * 1000003) ^ this.f31024c;
    }

    public final String toString() {
        return "MLKitLoggingOptions{libraryName=" + this.f31022a + ", enableFirelog=" + this.f31023b + ", firelogEventType=" + this.f31024c + "}";
    }
}
