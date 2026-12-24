package Z3;

import java.security.MessageDigest;

/* JADX INFO: compiled from: DataCacheKey.java */
/* JADX INFO: loaded from: classes.dex */
final class d implements X3.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final X3.f f12507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final X3.f f12508c;

    d(X3.f fVar, X3.f fVar2) {
        this.f12507b = fVar;
        this.f12508c = fVar2;
    }

    @Override // X3.f
    public void a(MessageDigest messageDigest) {
        this.f12507b.a(messageDigest);
        this.f12508c.a(messageDigest);
    }

    @Override // X3.f
    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f12507b.equals(dVar.f12507b) && this.f12508c.equals(dVar.f12508c);
    }

    @Override // X3.f
    public int hashCode() {
        return (this.f12507b.hashCode() * 31) + this.f12508c.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.f12507b + ", signature=" + this.f12508c + '}';
    }
}
