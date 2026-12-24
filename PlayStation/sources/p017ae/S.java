package p017ae;

import Lc.g;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: DefaultExecutor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0005J\u001b\u0010\u0010\u001a\u00020\u00062\n\u0010\u000f\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001e\u0010 \u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b \u0010!\u0012\u0004\b\"\u0010\u0005R\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010'\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b&\u0010\rR\u0014\u0010)\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\rR\u0014\u0010+\u001a\u00020\b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b*\u0010\n¨\u0006,"}, d2 = {"Lae/S;", "Lae/h0;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "<init>", "()V", "Lqc/E;", "x2", "Ljava/lang/Thread;", "t2", "()Ljava/lang/Thread;", "", "w2", "()Z", "s2", "task", "f2", "(Ljava/lang/Runnable;)V", "", "now", "Lae/h0$b;", "delayedTask", "a2", "(JLae/h0$b;)V", "shutdown", "run", "", "toString", "()Ljava/lang/String;", "C", "J", "KEEP_ALIVE_NANOS", "_thread", "Ljava/lang/Thread;", "get_thread$annotations", "", "debugStatus", "I", "u2", "isShutDown", "v2", "isShutdownRequested", "Z1", "thread", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class S extends AbstractC1310h0 implements Runnable {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final S f13453B;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private static final long KEEP_ALIVE_NANOS;
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    static {
        Long l10;
        S s10 = new S();
        f13453B = s10;
        AbstractC1308g0.T1(s10, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l10 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l10 = 1000L;
        }
        KEEP_ALIVE_NANOS = timeUnit.toNanos(l10.longValue());
    }

    private S() {
    }

    private final synchronized void s2() {
        if (v2()) {
            debugStatus = 3;
            n2();
            l.e(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    private final synchronized Thread t2() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
            _thread = thread;
            thread.setContextClassLoader(f13453B.getClass().getClassLoader());
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    private final boolean u2() {
        return debugStatus == 4;
    }

    private final boolean v2() {
        int i10 = debugStatus;
        return i10 == 2 || i10 == 3;
    }

    private final synchronized boolean w2() {
        if (v2()) {
            return false;
        }
        debugStatus = 1;
        l.e(this, "null cannot be cast to non-null type java.lang.Object");
        notifyAll();
        return true;
    }

    private final void x2() {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // p017ae.AbstractC1312i0
    /* JADX INFO: renamed from: Z1 */
    protected Thread getThread() {
        Thread thread = _thread;
        return thread == null ? t2() : thread;
    }

    @Override // p017ae.AbstractC1312i0
    protected void a2(long now, AbstractC1310h0.b delayedTask) {
        x2();
    }

    @Override // p017ae.AbstractC1310h0
    public void f2(Runnable task) {
        if (u2()) {
            x2();
        }
        super.f2(task);
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zL2;
        T0.f13457a.d(this);
        C1299c.a();
        try {
            if (!w2()) {
                if (zL2) {
                    return;
                } else {
                    return;
                }
            }
            long j10 = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long jW1 = W1();
                if (jW1 == Long.MAX_VALUE) {
                    C1299c.a();
                    long jNanoTime = System.nanoTime();
                    if (j10 == Long.MAX_VALUE) {
                        j10 = KEEP_ALIVE_NANOS + jNanoTime;
                    }
                    long j11 = j10 - jNanoTime;
                    if (j11 <= 0) {
                        if (zL2) {
                            return;
                        } else {
                            return;
                        }
                    }
                    jW1 = g.i(jW1, j11);
                } else {
                    j10 = Long.MAX_VALUE;
                }
                if (jW1 > 0) {
                    if (v2()) {
                        if (zL2) {
                            return;
                        } else {
                            return;
                        }
                    } else {
                        C1299c.a();
                        LockSupport.parkNanos(this, jW1);
                    }
                }
            }
        } finally {
            _thread = null;
            s2();
            C1299c.a();
            if (!l2()) {
                getThread();
            }
        }
    }

    @Override // p017ae.AbstractC1310h0, p017ae.AbstractC1308g0
    public void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // p017ae.J
    /* JADX INFO: renamed from: toString */
    public String getName() {
        return "DefaultExecutor";
    }
}
