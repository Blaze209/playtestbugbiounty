package p092f8;

/* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class H4 extends M4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f32631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f32632b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f32633c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte f32634d;

    H4() {
    }

    @Override // p092f8.M4
    public final M4 a(boolean z10) {
        this.f32632b = true;
        this.f32634d = (byte) (1 | this.f32634d);
        return this;
    }

    @Override // p092f8.M4
    public final M4 b(int i10) {
        this.f32633c = 1;
        this.f32634d = (byte) (this.f32634d | 2);
        return this;
    }

    @Override // p092f8.M4
    public final N4 c() {
        String str;
        if (this.f32634d == 3 && (str = this.f32631a) != null) {
            return new J4(str, this.f32632b, this.f32633c, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f32631a == null) {
            sb2.append(" libraryName");
        }
        if ((this.f32634d & 1) == 0) {
            sb2.append(" enableFirelog");
        }
        if ((this.f32634d & 2) == 0) {
            sb2.append(" firelogEventType");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }

    public final M4 d(String str) {
        this.f32631a = str;
        return this;
    }
}
