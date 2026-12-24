package com.facebook.imagepipeline.producers;

import java.util.concurrent.Executor;
import kotlin.Metadata;

/* JADX INFO: compiled from: ExperimentalThreadHandoffProducerQueueImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/facebook/imagepipeline/producers/C;", "Lcom/facebook/imagepipeline/producers/q0;", "Ljava/util/concurrent/Executor;", "executor", "<init>", "(Ljava/util/concurrent/Executor;)V", "Ljava/lang/Runnable;", "runnable", "Lqc/E;", "b", "(Ljava/lang/Runnable;)V", "a", "Ljava/util/concurrent/Executor;", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C implements q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Executor executor;

    public C(Executor executor) {
        if (executor == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.executor = executor;
    }

    @Override // com.facebook.imagepipeline.producers.q0
    public void a(Runnable runnable) {
        kotlin.jvm.internal.l.g(runnable, "runnable");
    }

    @Override // com.facebook.imagepipeline.producers.q0
    public void b(Runnable runnable) {
        kotlin.jvm.internal.l.g(runnable, "runnable");
        this.executor.execute(runnable);
    }
}
