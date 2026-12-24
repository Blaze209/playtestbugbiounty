package p377y7;

import B7.a;
import java.util.Map;
import p242p7.e;

/* JADX INFO: compiled from: AutoValue_SchedulerConfig.java */
/* JADX INFO: loaded from: classes2.dex */
final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f49900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<e, f.b> f49901b;

    b(a aVar, Map<e, f.b> map) {
        if (aVar == null) {
            throw new NullPointerException("Null clock");
        }
        this.f49900a = aVar;
        if (map == null) {
            throw new NullPointerException("Null values");
        }
        this.f49901b = map;
    }

    @Override // p377y7.f
    a e() {
        return this.f49900a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f49900a.equals(fVar.e()) && this.f49901b.equals(fVar.h());
    }

    @Override // p377y7.f
    Map<e, f.b> h() {
        return this.f49901b;
    }

    public int hashCode() {
        return ((this.f49900a.hashCode() ^ 1000003) * 1000003) ^ this.f49901b.hashCode();
    }

    public String toString() {
        return "SchedulerConfig{clock=" + this.f49900a + ", values=" + this.f49901b + "}";
    }
}
