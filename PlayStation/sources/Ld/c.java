package Ld;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.functions.Function1;
import p262qc.E;

/* JADX INFO: compiled from: locks.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f5668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Function1<InterruptedException, E> f5669d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public c(Lock lock, Runnable checkCancelled, Function1<? super InterruptedException, E> interruptedExceptionHandler) {
        super(lock);
        kotlin.jvm.internal.l.g(lock, "lock");
        kotlin.jvm.internal.l.g(checkCancelled, "checkCancelled");
        kotlin.jvm.internal.l.g(interruptedExceptionHandler, "interruptedExceptionHandler");
        this.f5668c = checkCancelled;
        this.f5669d = interruptedExceptionHandler;
    }

    @Override // Ld.d, Ld.k
    public void lock() {
        while (!a().tryLock(50L, TimeUnit.MILLISECONDS)) {
            try {
                this.f5668c.run();
            } catch (InterruptedException e10) {
                this.f5669d.invoke(e10);
                return;
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(Runnable checkCancelled, Function1<? super InterruptedException, E> interruptedExceptionHandler) {
        this(new ReentrantLock(), checkCancelled, interruptedExceptionHandler);
        kotlin.jvm.internal.l.g(checkCancelled, "checkCancelled");
        kotlin.jvm.internal.l.g(interruptedExceptionHandler, "interruptedExceptionHandler");
    }
}
