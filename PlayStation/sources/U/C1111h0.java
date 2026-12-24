package U;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: U.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Recording.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1111h0 implements AutoCloseable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AtomicBoolean f9234q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final U f9235u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final long f9236v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final AbstractC1126u f9237w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final boolean f9238x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final D.d f9239y;

    C1111h0(U u10, long j10, AbstractC1126u abstractC1126u, boolean z10, boolean z11) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.f9234q = atomicBoolean;
        D.d dVarB = D.d.b();
        this.f9239y = dVarB;
        this.f9235u = u10;
        this.f9236v = j10;
        this.f9237w = abstractC1126u;
        this.f9238x = z10;
        if (z11) {
            atomicBoolean.set(true);
        } else {
            dVarB.c("stop");
        }
    }

    private void S(int i10, Throwable th) {
        this.f9239y.a();
        if (this.f9234q.getAndSet(true)) {
            return;
        }
        this.f9235u.O0(this, i10, th);
    }

    static C1111h0 b(C1128w c1128w, long j10) {
        p340w0.f.h(c1128w, "The given PendingRecording cannot be null.");
        return new C1111h0(c1128w.getRecorder(), j10, c1128w.getOutputOptions(), c1128w.getIsPersistent(), true);
    }

    static C1111h0 c(C1128w c1128w, long j10) {
        p340w0.f.h(c1128w, "The given PendingRecording cannot be null.");
        return new C1111h0(c1128w.getRecorder(), j10, c1128w.getOutputOptions(), c1128w.getIsPersistent(), false);
    }

    public void A() {
        if (this.f9234q.get()) {
            throw new IllegalStateException("The recording has been stopped.");
        }
        this.f9235u.q0(this);
    }

    public void D() {
        if (this.f9234q.get()) {
            throw new IllegalStateException("The recording has been stopped.");
        }
        this.f9235u.z0(this);
    }

    public void I() {
        close();
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        S(0, null);
    }

    protected void finalize() throws Throwable {
        try {
            this.f9239y.d();
            S(10, new RuntimeException("Recording stopped due to being garbage collected."));
        } finally {
            super.finalize();
        }
    }

    AbstractC1126u p() {
        return this.f9237w;
    }

    long t() {
        return this.f9236v;
    }
}
