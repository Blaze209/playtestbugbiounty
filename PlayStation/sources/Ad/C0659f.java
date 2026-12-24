package Ad;

/* JADX INFO: renamed from: Ad.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ClassLiteralValue.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0659f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p323ud.b f553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f554b;

    public C0659f(p323ud.b classId, int i10) {
        kotlin.jvm.internal.l.g(classId, "classId");
        this.f553a = classId;
        this.f554b = i10;
    }

    public final p323ud.b a() {
        return this.f553a;
    }

    public final int b() {
        return this.f554b;
    }

    public final int c() {
        return this.f554b;
    }

    public final p323ud.b d() {
        return this.f553a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0659f)) {
            return false;
        }
        C0659f c0659f = (C0659f) obj;
        return kotlin.jvm.internal.l.c(this.f553a, c0659f.f553a) && this.f554b == c0659f.f554b;
    }

    public int hashCode() {
        return (this.f553a.hashCode() * 31) + Integer.hashCode(this.f554b);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        int i10 = this.f554b;
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append("kotlin/Array<");
        }
        sb2.append(this.f553a);
        int i12 = this.f554b;
        for (int i13 = 0; i13 < i12; i13++) {
            sb2.append(">");
        }
        String string = sb2.toString();
        kotlin.jvm.internal.l.f(string, "toString(...)");
        return string;
    }
}
