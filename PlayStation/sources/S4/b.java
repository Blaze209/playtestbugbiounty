package S4;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: MonotonicClock.java */
/* JADX INFO: loaded from: classes.dex */
public interface b {
    @L4.d
    default long now() {
        return TimeUnit.NANOSECONDS.toMillis(nowNanos());
    }

    @L4.d
    long nowNanos();
}
