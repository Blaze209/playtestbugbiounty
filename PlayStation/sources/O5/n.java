package O5;

/* JADX INFO: compiled from: ImmutableQualityInfo.java */
/* JADX INFO: loaded from: classes2.dex */
public class n implements o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final o f6611d = d(Integer.MAX_VALUE, true, true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f6612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f6613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f6614c;

    private n(int i10, boolean z10, boolean z11) {
        this.f6612a = i10;
        this.f6613b = z10;
        this.f6614c = z11;
    }

    public static o d(int i10, boolean z10, boolean z11) {
        return new n(i10, z10, z11);
    }

    @Override // O5.o
    public boolean a() {
        return this.f6614c;
    }

    @Override // O5.o
    public boolean b() {
        return this.f6613b;
    }

    @Override // O5.o
    public int c() {
        return this.f6612a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f6612a == nVar.f6612a && this.f6613b == nVar.f6613b && this.f6614c == nVar.f6614c;
    }

    public int hashCode() {
        return (this.f6612a ^ (this.f6613b ? 4194304 : 0)) ^ (this.f6614c ? 8388608 : 0);
    }
}
