package U;

/* JADX INFO: renamed from: U.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_StreamInfo.java */
/* JADX INFO: loaded from: classes.dex */
final class C1119m extends AbstractC1115j0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f9261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AbstractC1115j0.a f9262e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final x.J0.h f9263f;

    C1119m(int i10, AbstractC1115j0.a aVar, x.J0.h hVar) {
        this.f9261d = i10;
        if (aVar == null) {
            throw new NullPointerException("Null streamState");
        }
        this.f9262e = aVar;
        this.f9263f = hVar;
    }

    @Override // U.AbstractC1115j0
    public int a() {
        return this.f9261d;
    }

    @Override // U.AbstractC1115j0
    public x.J0.h b() {
        return this.f9263f;
    }

    @Override // U.AbstractC1115j0
    public AbstractC1115j0.a c() {
        return this.f9262e;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1115j0)) {
            return false;
        }
        AbstractC1115j0 abstractC1115j0 = (AbstractC1115j0) obj;
        if (this.f9261d == abstractC1115j0.a() && this.f9262e.equals(abstractC1115j0.c())) {
            x.J0.h hVar = this.f9263f;
            if (hVar == null) {
                if (abstractC1115j0.b() == null) {
                    return true;
                }
            } else if (hVar.equals(abstractC1115j0.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.f9261d ^ 1000003) * 1000003) ^ this.f9262e.hashCode()) * 1000003;
        x.J0.h hVar = this.f9263f;
        return iHashCode ^ (hVar == null ? 0 : hVar.hashCode());
    }

    public String toString() {
        return "StreamInfo{id=" + this.f9261d + ", streamState=" + this.f9262e + ", inProgressTransformationInfo=" + this.f9263f + "}";
    }
}
