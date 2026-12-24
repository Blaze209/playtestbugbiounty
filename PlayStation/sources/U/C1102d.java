package U;

/* JADX INFO: renamed from: U.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_AudioStats.java */
/* JADX INFO: loaded from: classes.dex */
final class C1102d extends AbstractC1098b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f9207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Throwable f9208d;

    C1102d(int i10, double d10, Throwable th) {
        this.f9206b = i10;
        this.f9207c = d10;
        this.f9208d = th;
    }

    @Override // U.AbstractC1098b
    double a() {
        return this.f9207c;
    }

    @Override // U.AbstractC1098b
    public int b() {
        return this.f9206b;
    }

    @Override // U.AbstractC1098b
    public Throwable c() {
        return this.f9208d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1098b)) {
            return false;
        }
        AbstractC1098b abstractC1098b = (AbstractC1098b) obj;
        if (this.f9206b == abstractC1098b.b() && Double.doubleToLongBits(this.f9207c) == Double.doubleToLongBits(abstractC1098b.a())) {
            Throwable th = this.f9208d;
            if (th == null) {
                if (abstractC1098b.c() == null) {
                    return true;
                }
            } else if (th.equals(abstractC1098b.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iDoubleToLongBits = (((this.f9206b ^ 1000003) * 1000003) ^ ((int) ((Double.doubleToLongBits(this.f9207c) >>> 32) ^ Double.doubleToLongBits(this.f9207c)))) * 1000003;
        Throwable th = this.f9208d;
        return iDoubleToLongBits ^ (th == null ? 0 : th.hashCode());
    }

    public String toString() {
        return "AudioStats{audioState=" + this.f9206b + ", audioAmplitudeInternal=" + this.f9207c + ", errorCause=" + this.f9208d + "}";
    }
}
