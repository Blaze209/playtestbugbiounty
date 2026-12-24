package Z0;

/* JADX INFO: renamed from: Z0.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AuxEffectInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1262f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f12202b;

    public C1262f(int i10, float f10) {
        this.f12201a = i10;
        this.f12202b = f10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1262f.class != obj.getClass()) {
            return false;
        }
        C1262f c1262f = (C1262f) obj;
        return this.f12201a == c1262f.f12201a && Float.compare(c1262f.f12202b, this.f12202b) == 0;
    }

    public int hashCode() {
        return ((527 + this.f12201a) * 31) + Float.floatToIntBits(this.f12202b);
    }
}
