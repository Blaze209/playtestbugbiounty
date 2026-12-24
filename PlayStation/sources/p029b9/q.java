package p029b9;

/* JADX INFO: compiled from: Dependency.java */
/* JADX INFO: loaded from: classes2.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final D<?> f22017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f22018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f22019c;

    private q(Class<?> cls, int i10, int i11) {
        this((D<?>) D.b(cls), i10, i11);
    }

    private static String a(int i10) {
        if (i10 == 0) {
            return "direct";
        }
        if (i10 == 1) {
            return "provider";
        }
        if (i10 == 2) {
            return "deferred";
        }
        throw new AssertionError("Unsupported injection: " + i10);
    }

    @Deprecated
    public static q g(Class<?> cls) {
        return new q(cls, 0, 0);
    }

    public static q h(D<?> d10) {
        return new q(d10, 0, 1);
    }

    public static q i(Class<?> cls) {
        return new q(cls, 0, 1);
    }

    public static q j(D<?> d10) {
        return new q(d10, 1, 0);
    }

    public static q k(Class<?> cls) {
        return new q(cls, 1, 0);
    }

    public static q l(Class<?> cls) {
        return new q(cls, 1, 1);
    }

    public static q m(Class<?> cls) {
        return new q(cls, 2, 0);
    }

    public D<?> b() {
        return this.f22017a;
    }

    public boolean c() {
        return this.f22019c == 2;
    }

    public boolean d() {
        return this.f22019c == 0;
    }

    public boolean e() {
        return this.f22018b == 1;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f22017a.equals(qVar.f22017a) && this.f22018b == qVar.f22018b && this.f22019c == qVar.f22019c;
    }

    public boolean f() {
        return this.f22018b == 2;
    }

    public int hashCode() {
        return ((((this.f22017a.hashCode() ^ 1000003) * 1000003) ^ this.f22018b) * 1000003) ^ this.f22019c;
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("Dependency{anInterface=");
        sb2.append(this.f22017a);
        sb2.append(", type=");
        int i10 = this.f22018b;
        if (i10 == 1) {
            str = "required";
        } else {
            str = i10 == 0 ? "optional" : "set";
        }
        sb2.append(str);
        sb2.append(", injection=");
        sb2.append(a(this.f22019c));
        sb2.append("}");
        return sb2.toString();
    }

    private q(D<?> d10, int i10, int i11) {
        this.f22017a = (D) C.c(d10, "Null dependency anInterface.");
        this.f22018b = i10;
        this.f22019c = i11;
    }
}
