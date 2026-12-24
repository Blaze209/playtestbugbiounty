package p392z7;

import p272r7.i;
import p272r7.o;

/* JADX INFO: renamed from: z7.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_PersistedEvent.java */
/* JADX INFO: loaded from: classes2.dex */
final class C3349b extends AbstractC3358k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f50731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f50732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i f50733c;

    C3349b(long j10, o oVar, i iVar) {
        this.f50731a = j10;
        if (oVar == null) {
            throw new NullPointerException("Null transportContext");
        }
        this.f50732b = oVar;
        if (iVar == null) {
            throw new NullPointerException("Null event");
        }
        this.f50733c = iVar;
    }

    @Override // p392z7.AbstractC3358k
    public i b() {
        return this.f50733c;
    }

    @Override // p392z7.AbstractC3358k
    public long c() {
        return this.f50731a;
    }

    @Override // p392z7.AbstractC3358k
    public o d() {
        return this.f50732b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC3358k)) {
            return false;
        }
        AbstractC3358k abstractC3358k = (AbstractC3358k) obj;
        return this.f50731a == abstractC3358k.c() && this.f50732b.equals(abstractC3358k.d()) && this.f50733c.equals(abstractC3358k.b());
    }

    public int hashCode() {
        long j10 = this.f50731a;
        return ((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f50732b.hashCode()) * 1000003) ^ this.f50733c.hashCode();
    }

    public String toString() {
        return "PersistedEvent{id=" + this.f50731a + ", transportContext=" + this.f50732b + ", event=" + this.f50733c + "}";
    }
}
