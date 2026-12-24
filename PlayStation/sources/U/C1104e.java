package U;

/* JADX INFO: renamed from: U.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_FallbackStrategy_RuleStrategy.java */
/* JADX INFO: loaded from: classes.dex */
final class C1104e extends C1122p.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C1129x f9209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f9210c;

    C1104e(C1129x c1129x, int i10) {
        if (c1129x == null) {
            throw new NullPointerException("Null fallbackQuality");
        }
        this.f9209b = c1129x;
        this.f9210c = i10;
    }

    @Override // U.C1122p.b
    C1129x b() {
        return this.f9209b;
    }

    @Override // U.C1122p.b
    int c() {
        return this.f9210c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1122p.b)) {
            return false;
        }
        C1122p.b bVar = (C1122p.b) obj;
        return this.f9209b.equals(bVar.b()) && this.f9210c == bVar.c();
    }

    public int hashCode() {
        return ((this.f9209b.hashCode() ^ 1000003) * 1000003) ^ this.f9210c;
    }

    public String toString() {
        return "RuleStrategy{fallbackQuality=" + this.f9209b + ", fallbackRule=" + this.f9210c + "}";
    }
}
