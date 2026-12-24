package A;

import android.os.SystemClock;
import p354x.C3234f0;
import p354x.C3253s;

/* JADX INFO: compiled from: CameraProviderExecutionState.java */
/* JADX INFO: loaded from: classes.dex */
public final class L implements x.u0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f39a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f40b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f41c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Throwable f42d;

    public L(long j10, int i10, Throwable th) {
        this.f41c = SystemClock.elapsedRealtime() - j10;
        this.f40b = i10;
        if (th instanceof V.b) {
            this.f39a = 2;
            this.f42d = th;
            return;
        }
        if (!(th instanceof C3234f0)) {
            this.f39a = 0;
            this.f42d = th;
            return;
        }
        Throwable cause = th.getCause();
        th = cause != null ? cause : th;
        this.f42d = th;
        if (th instanceof C3253s) {
            this.f39a = 2;
        } else if (th instanceof IllegalArgumentException) {
            this.f39a = 1;
        } else {
            this.f39a = 0;
        }
    }

    @Override // x.u0.b
    public int a() {
        return this.f39a;
    }

    @Override // x.u0.b
    public Throwable b() {
        return this.f42d;
    }

    @Override // x.u0.b
    public long c() {
        return this.f41c;
    }
}
