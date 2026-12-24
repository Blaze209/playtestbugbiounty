package p017ae;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;

/* JADX INFO: renamed from: ae.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Executors.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\b\u001a\u00020\u0004*\u00020\u0005¢\u0006\u0004\b\b\u0010\t*\f\b\u0007\u0010\n\"\u00020\u00012\u00020\u0001¨\u0006\u000b"}, d2 = {"Ljava/util/concurrent/ExecutorService;", "Lae/n0;", "c", "(Ljava/util/concurrent/ExecutorService;)Lae/n0;", "Ljava/util/concurrent/Executor;", "Lae/J;", "b", "(Ljava/util/concurrent/Executor;)Lae/J;", "a", "(Lae/J;)Ljava/util/concurrent/Executor;", "CloseableCoroutineDispatcher", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class C1326p0 {
    public static final Executor a(J j10) {
        Executor executorN1;
        AbstractC1322n0 abstractC1322n0 = j10 instanceof AbstractC1322n0 ? (AbstractC1322n0) j10 : null;
        return (abstractC1322n0 == null || (executorN1 = abstractC1322n0.getExecutor()) == null) ? new ExecutorC1298b0(j10) : executorN1;
    }

    public static final J b(Executor executor) {
        J j10;
        ExecutorC1298b0 executorC1298b0 = executor instanceof ExecutorC1298b0 ? (ExecutorC1298b0) executor : null;
        return (executorC1298b0 == null || (j10 = executorC1298b0.dispatcher) == null) ? new C1324o0(executor) : j10;
    }

    public static final AbstractC1322n0 c(ExecutorService executorService) {
        return new C1324o0(executorService);
    }
}
