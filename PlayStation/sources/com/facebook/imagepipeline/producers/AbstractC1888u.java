package com.facebook.imagepipeline.producers;

import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DelegatingConsumer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\b\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/facebook/imagepipeline/producers/u;", "I", "O", "Lcom/facebook/imagepipeline/producers/c;", "Lcom/facebook/imagepipeline/producers/n;", "consumer", "<init>", "(Lcom/facebook/imagepipeline/producers/n;)V", "", "t", "Lqc/E;", "h", "(Ljava/lang/Throwable;)V", "g", "()V", "", ReactProgressBarViewManager.PROP_PROGRESS, "j", "(F)V", "b", "Lcom/facebook/imagepipeline/producers/n;", "p", "()Lcom/facebook/imagepipeline/producers/n;", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class AbstractC1888u<I, O> extends AbstractC1871c<I> {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC1882n<O> consumer;

    public AbstractC1888u(InterfaceC1882n<O> consumer) {
        kotlin.jvm.internal.l.g(consumer, "consumer");
        this.consumer = consumer;
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC1871c
    protected void g() {
        this.consumer.b();
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC1871c
    protected void h(Throwable t10) {
        kotlin.jvm.internal.l.g(t10, "t");
        this.consumer.a(t10);
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC1871c
    protected void j(float progress) {
        this.consumer.c(progress);
    }

    public final InterfaceC1882n<O> p() {
        return this.consumer;
    }
}
