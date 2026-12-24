package U;

/* JADX INFO: renamed from: U.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_QualityRatioToResolutionsTable_QualityRatio.java */
/* JADX INFO: loaded from: classes.dex */
final class C1112i extends C1131z.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1129x f9240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9241b;

    C1112i(C1129x c1129x, int i10) {
        if (c1129x == null) {
            throw new NullPointerException("Null quality");
        }
        this.f9240a = c1129x;
        this.f9241b = i10;
    }

    @Override // U.C1131z.a
    int a() {
        return this.f9241b;
    }

    @Override // U.C1131z.a
    C1129x b() {
        return this.f9240a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1131z.a)) {
            return false;
        }
        C1131z.a aVar = (C1131z.a) obj;
        return this.f9240a.equals(aVar.b()) && this.f9241b == aVar.a();
    }

    public int hashCode() {
        return ((this.f9240a.hashCode() ^ 1000003) * 1000003) ^ this.f9241b;
    }

    public String toString() {
        return "QualityRatio{quality=" + this.f9240a + ", aspectRatio=" + this.f9241b + "}";
    }
}
