package U;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: U.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_Recorder_RecordingRecord.java */
/* JADX INFO: loaded from: classes.dex */
final class C1116k extends U.j {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final AbstractC1126u f9251A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final Executor f9252B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final p340w0.a<J0> f9253C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final boolean f9254D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final boolean f9255E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final long f9256F;

    C1116k(AbstractC1126u abstractC1126u, Executor executor, p340w0.a<J0> aVar, boolean z10, boolean z11, long j10) {
        if (abstractC1126u == null) {
            throw new NullPointerException("Null getOutputOptions");
        }
        this.f9251A = abstractC1126u;
        this.f9252B = executor;
        this.f9253C = aVar;
        this.f9254D = z10;
        this.f9255E = z11;
        this.f9256F = j10;
    }

    @Override // U.U.j
    boolean B0() {
        return this.f9254D;
    }

    @Override // U.U.j
    boolean V0() {
        return this.f9255E;
    }

    @Override // U.U.j
    Executor e0() {
        return this.f9252B;
    }

    public boolean equals(Object obj) {
        Executor executor;
        p340w0.a<J0> aVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof U.j)) {
            return false;
        }
        U.j jVar = (U.j) obj;
        return this.f9251A.equals(jVar.j0()) && ((executor = this.f9252B) != null ? executor.equals(jVar.e0()) : jVar.e0() == null) && ((aVar = this.f9253C) != null ? aVar.equals(jVar.i0()) : jVar.i0() == null) && this.f9254D == jVar.B0() && this.f9255E == jVar.V0() && this.f9256F == jVar.m0();
    }

    public int hashCode() {
        int iHashCode = (this.f9251A.hashCode() ^ 1000003) * 1000003;
        Executor executor = this.f9252B;
        int iHashCode2 = (iHashCode ^ (executor == null ? 0 : executor.hashCode())) * 1000003;
        p340w0.a<J0> aVar = this.f9253C;
        int iHashCode3 = (((iHashCode2 ^ (aVar != null ? aVar.hashCode() : 0)) * 1000003) ^ (this.f9254D ? 1231 : 1237)) * 1000003;
        int i10 = this.f9255E ? 1231 : 1237;
        long j10 = this.f9256F;
        return ((iHashCode3 ^ i10) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    @Override // U.U.j
    p340w0.a<J0> i0() {
        return this.f9253C;
    }

    @Override // U.U.j
    AbstractC1126u j0() {
        return this.f9251A;
    }

    @Override // U.U.j
    long m0() {
        return this.f9256F;
    }

    public String toString() {
        return "RecordingRecord{getOutputOptions=" + this.f9251A + ", getCallbackExecutor=" + this.f9252B + ", getEventListener=" + this.f9253C + ", hasAudioEnabled=" + this.f9254D + ", isPersistent=" + this.f9255E + ", getRecordingId=" + this.f9256F + "}";
    }
}
