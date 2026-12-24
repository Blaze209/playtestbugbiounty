package p017ae;

import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p352wc.g;

/* JADX INFO: renamed from: ae.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Builders.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00028\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lae/e;", "T", "Lae/a;", "Lwc/g;", "parentContext", "Ljava/lang/Thread;", "blockedThread", "Lae/g0;", "eventLoop", "<init>", "(Lwc/g;Ljava/lang/Thread;Lae/g0;)V", "", "state", "Lqc/E;", "g", "(Ljava/lang/Object;)V", "z0", "()Ljava/lang/Object;", "w", "Ljava/lang/Thread;", "x", "Lae/g0;", "", "P", "()Z", "isScopedCoroutine", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class C1303e<T> extends AbstractC1295a<T> {

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final Thread blockedThread;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final AbstractC1308g0 eventLoop;

    public C1303e(g gVar, Thread thread, AbstractC1308g0 abstractC1308g0) {
        super(gVar, true, true);
        this.blockedThread = thread;
        this.eventLoop = abstractC1308g0;
    }

    @Override // p017ae.D0
    protected boolean P() {
        return true;
    }

    @Override // p017ae.D0
    protected void g(Object state) {
        if (l.c(Thread.currentThread(), this.blockedThread)) {
            return;
        }
        Thread thread = this.blockedThread;
        C1299c.a();
        LockSupport.unpark(thread);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final T z0() throws Throwable {
        C1299c.a();
        try {
            AbstractC1308g0 abstractC1308g0 = this.eventLoop;
            if (abstractC1308g0 != null) {
                AbstractC1308g0.T1(abstractC1308g0, false, 1, null);
            }
            while (!Thread.interrupted()) {
                try {
                    AbstractC1308g0 abstractC1308g1 = this.eventLoop;
                    long jW1 = abstractC1308g1 != null ? abstractC1308g1.W1() : Long.MAX_VALUE;
                    if (t1()) {
                        AbstractC1308g0 abstractC1308g2 = this.eventLoop;
                        if (abstractC1308g2 != null) {
                            AbstractC1308g0.O1(abstractC1308g2, false, 1, null);
                        }
                        C1299c.a();
                        T t10 = (T) E0.h(H());
                        A a10 = t10 instanceof A ? (A) t10 : null;
                        if (a10 == null) {
                            return t10;
                        }
                        throw a10.cause;
                    }
                    C1299c.a();
                    LockSupport.parkNanos(this, jW1);
                } catch (Throwable th) {
                    AbstractC1308g0 abstractC1308g3 = this.eventLoop;
                    if (abstractC1308g3 != null) {
                        AbstractC1308g0.O1(abstractC1308g3, false, 1, null);
                    }
                    throw th;
                }
            }
            InterruptedException interruptedException = new InterruptedException();
            l(interruptedException);
            throw interruptedException;
        } catch (Throwable th2) {
            C1299c.a();
            throw th2;
        }
    }
}
