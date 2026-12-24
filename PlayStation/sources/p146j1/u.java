package p146j1;

/* JADX INFO: compiled from: RendererConfiguration.java */
/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u f37513c = new u(0, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f37514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f37515b;

    public u(int i10, boolean z10) {
        this.f37514a = i10;
        this.f37515b = z10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || u.class != obj.getClass()) {
            return false;
        }
        u uVar = (u) obj;
        return this.f37514a == uVar.f37514a && this.f37515b == uVar.f37515b;
    }

    public int hashCode() {
        return (this.f37514a << 1) + (this.f37515b ? 1 : 0);
    }
}
