package U;

/* JADX INFO: renamed from: U.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RecordingStats.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1113i0 {
    AbstractC1113i0() {
    }

    static AbstractC1113i0 d(long j10, long j11, AbstractC1098b abstractC1098b) {
        p340w0.f.b(j10 >= 0, "duration must be positive value.");
        p340w0.f.b(j11 >= 0, "bytes must be positive value.");
        return new C1118l(j10, j11, abstractC1098b);
    }

    public abstract AbstractC1098b a();

    public abstract long b();

    public abstract long c();
}
