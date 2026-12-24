package p060d8;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes2.dex */
final class C extends H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f31018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f31019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f31020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte f31021d;

    C() {
    }

    @Override // p060d8.H
    public final H a(boolean z10) {
        this.f31019b = true;
        this.f31021d = (byte) (1 | this.f31021d);
        return this;
    }

    @Override // p060d8.H
    public final H b(int i10) {
        this.f31020c = 1;
        this.f31021d = (byte) (this.f31021d | 2);
        return this;
    }

    @Override // p060d8.H
    public final I c() {
        String str;
        if (this.f31021d == 3 && (str = this.f31018a) != null) {
            return new E(str, this.f31019b, this.f31020c, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f31018a == null) {
            sb2.append(" libraryName");
        }
        if ((this.f31021d & 1) == 0) {
            sb2.append(" enableFirelog");
        }
        if ((this.f31021d & 2) == 0) {
            sb2.append(" firelogEventType");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }

    public final H d(String str) {
        this.f31018a = "common";
        return this;
    }
}
