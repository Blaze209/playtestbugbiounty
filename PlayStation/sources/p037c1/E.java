package p037c1;

/* JADX INFO: compiled from: Size.java */
/* JADX INFO: loaded from: classes.dex */
public final class E {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final E f22422c = new E(-1, -1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final E f22423d = new E(0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f22424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f22425b;

    public E(int i10, int i11) {
        C1774a.a((i10 == -1 || i10 >= 0) && (i11 == -1 || i11 >= 0));
        this.f22424a = i10;
        this.f22425b = i11;
    }

    public int a() {
        return this.f22425b;
    }

    public int b() {
        return this.f22424a;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof E)) {
            return false;
        }
        E e10 = (E) obj;
        return this.f22424a == e10.f22424a && this.f22425b == e10.f22425b;
    }

    public int hashCode() {
        int i10 = this.f22425b;
        int i11 = this.f22424a;
        return i10 ^ ((i11 >>> 16) | (i11 << 16));
    }

    public String toString() {
        return this.f22424a + "x" + this.f22425b;
    }
}
