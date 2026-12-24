package p017ae;

import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;

/* JADX INFO: renamed from: ae.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EventLoop.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8$X¤\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lae/i0;", "Lae/g0;", "<init>", "()V", "Lqc/E;", "b2", "", "now", "Lae/h0$b;", "delayedTask", "a2", "(JLae/h0$b;)V", "Ljava/lang/Thread;", "Z1", "()Ljava/lang/Thread;", "thread", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class AbstractC1312i0 extends AbstractC1308g0 {
    /* JADX INFO: renamed from: Z1 */
    protected abstract Thread getThread();

    protected void a2(long now, AbstractC1310h0.b delayedTask) {
        S.f13453B.o2(now, delayedTask);
    }

    protected final void b2() {
        Thread thread = getThread();
        if (Thread.currentThread() != thread) {
            C1299c.a();
            LockSupport.unpark(thread);
        }
    }
}
