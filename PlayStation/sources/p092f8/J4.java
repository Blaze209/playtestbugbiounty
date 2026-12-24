package p092f8;

/* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class J4 extends N4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f32650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f32651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f32652c;

    /* synthetic */ J4(String str, boolean z10, int i10, I4 i11) {
        this.f32650a = str;
        this.f32651b = z10;
        this.f32652c = i10;
    }

    @Override // p092f8.N4
    public final int a() {
        return this.f32652c;
    }

    @Override // p092f8.N4
    public final String b() {
        return this.f32650a;
    }

    @Override // p092f8.N4
    public final boolean c() {
        return this.f32651b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof N4) {
            N4 n10 = (N4) obj;
            if (this.f32650a.equals(n10.b()) && this.f32651b == n10.c() && this.f32652c == n10.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f32650a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f32651b ? 1237 : 1231)) * 1000003) ^ this.f32652c;
    }

    public final String toString() {
        return "MLKitLoggingOptions{libraryName=" + this.f32650a + ", enableFirelog=" + this.f32651b + ", firelogEventType=" + this.f32652c + "}";
    }
}
