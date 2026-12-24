package S4;

/* JADX INFO: compiled from: MonotonicNanoClock.java */
/* JADX INFO: loaded from: classes.dex */
public interface c extends b {
    @Override // S4.b
    @L4.d
    /* bridge */ /* synthetic */ default long now() {
        return super.now();
    }

    @Override // S4.b
    @L4.d
    /* synthetic */ long nowNanos();
}
