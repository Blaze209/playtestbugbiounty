package p030ba;

/* JADX INFO: renamed from: ba.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Address.java */
/* JADX INFO: loaded from: classes2.dex */
class C1741a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f22223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f22224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient String f22225c;

    C1741a(String str, int i10) {
        this.f22223a = str;
        this.f22224b = i10;
    }

    String a() {
        return this.f22223a;
    }

    int b() {
        return this.f22224b;
    }

    public String toString() {
        if (this.f22225c == null) {
            this.f22225c = String.format("%s:%d", this.f22223a, Integer.valueOf(this.f22224b));
        }
        return this.f22225c;
    }
}
