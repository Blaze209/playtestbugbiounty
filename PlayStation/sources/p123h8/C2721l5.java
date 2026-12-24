package p123h8;

/* JADX INFO: renamed from: h8.l5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes2.dex */
final class C2721l5 extends AbstractC2762r5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f36288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f36289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f36290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte f36291d;

    C2721l5() {
    }

    @Override // p123h8.AbstractC2762r5
    public final AbstractC2762r5 a(boolean z10) {
        this.f36289b = true;
        this.f36291d = (byte) (1 | this.f36291d);
        return this;
    }

    @Override // p123h8.AbstractC2762r5
    public final AbstractC2762r5 b(int i10) {
        this.f36290c = 1;
        this.f36291d = (byte) (this.f36291d | 2);
        return this;
    }

    @Override // p123h8.AbstractC2762r5
    public final AbstractC2769s5 c() {
        String str;
        if (this.f36291d == 3 && (str = this.f36288a) != null) {
            return new C2742o5(str, this.f36289b, this.f36290c, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f36288a == null) {
            sb2.append(" libraryName");
        }
        if ((this.f36291d & 1) == 0) {
            sb2.append(" enableFirelog");
        }
        if ((this.f36291d & 2) == 0) {
            sb2.append(" firelogEventType");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }

    public final AbstractC2762r5 d(String str) {
        this.f36288a = "vision-common";
        return this;
    }
}
