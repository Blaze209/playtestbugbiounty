package p169k9;

import java.util.List;

/* JADX INFO: compiled from: AutoValue_HeartBeatResult.java */
/* JADX INFO: loaded from: classes2.dex */
final class a extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f38153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<String> f38154b;

    a(String str, List<String> list) {
        if (str == null) {
            throw new NullPointerException("Null userAgent");
        }
        this.f38153a = str;
        if (list == null) {
            throw new NullPointerException("Null usedDates");
        }
        this.f38154b = list;
    }

    @Override // p169k9.l
    public List<String> b() {
        return this.f38154b;
    }

    @Override // p169k9.l
    public String c() {
        return this.f38153a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f38153a.equals(lVar.c()) && this.f38154b.equals(lVar.b());
    }

    public int hashCode() {
        return ((this.f38153a.hashCode() ^ 1000003) * 1000003) ^ this.f38154b.hashCode();
    }

    public String toString() {
        return "HeartBeatResult{userAgent=" + this.f38153a + ", usedDates=" + this.f38154b + "}";
    }
}
