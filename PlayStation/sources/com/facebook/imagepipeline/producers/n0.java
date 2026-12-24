package com.facebook.imagepipeline.producers;

import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: StatefulProducerRunnable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0011\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B-\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00018\u0000H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u0017\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u00162\b\u0010\r\u001a\u0004\u0018\u00018\u0000H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\"\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\u00168TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lcom/facebook/imagepipeline/producers/n0;", "T", "LJ4/h;", "Lcom/facebook/imagepipeline/producers/n;", "consumer", "Lcom/facebook/imagepipeline/producers/h0;", "producerListener", "Lcom/facebook/imagepipeline/producers/f0;", "producerContext", "", "producerName", "<init>", "(Lcom/facebook/imagepipeline/producers/n;Lcom/facebook/imagepipeline/producers/h0;Lcom/facebook/imagepipeline/producers/f0;Ljava/lang/String;)V", "result", "Lqc/E;", "f", "(Ljava/lang/Object;)V", "Ljava/lang/Exception;", "e", "(Ljava/lang/Exception;)V", "d", "()V", "", "i", "(Ljava/lang/Object;)Ljava/util/Map;", "exception", "h", "(Ljava/lang/Exception;)Ljava/util/Map;", "u", "Lcom/facebook/imagepipeline/producers/n;", "v", "Lcom/facebook/imagepipeline/producers/h0;", "w", "Lcom/facebook/imagepipeline/producers/f0;", "x", "Ljava/lang/String;", "g", "()Ljava/util/Map;", "extraMapOnCancellation", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class n0<T> extends J4.h<T> {

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC1882n<T> consumer;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final h0 producerListener;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final f0 producerContext;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final String producerName;

    public n0(InterfaceC1882n<T> consumer, h0 producerListener, f0 producerContext, String producerName) {
        kotlin.jvm.internal.l.g(consumer, "consumer");
        kotlin.jvm.internal.l.g(producerListener, "producerListener");
        kotlin.jvm.internal.l.g(producerContext, "producerContext");
        kotlin.jvm.internal.l.g(producerName, "producerName");
        this.consumer = consumer;
        this.producerListener = producerListener;
        this.producerContext = producerContext;
        this.producerName = producerName;
        producerListener.e(producerContext, producerName);
    }

    @Override // J4.h
    protected void d() {
        h0 h0Var = this.producerListener;
        f0 f0Var = this.producerContext;
        String str = this.producerName;
        h0Var.d(f0Var, str, h0Var.g(f0Var, str) ? g() : null);
        this.consumer.b();
    }

    @Override // J4.h
    protected void e(Exception e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        h0 h0Var = this.producerListener;
        f0 f0Var = this.producerContext;
        String str = this.producerName;
        h0Var.k(f0Var, str, e10, h0Var.g(f0Var, str) ? h(e10) : null);
        this.consumer.a(e10);
    }

    @Override // J4.h
    protected void f(T result) {
        h0 h0Var = this.producerListener;
        f0 f0Var = this.producerContext;
        String str = this.producerName;
        h0Var.j(f0Var, str, h0Var.g(f0Var, str) ? i(result) : null);
        this.consumer.d(result, 1);
    }

    protected Map<String, String> g() {
        return null;
    }

    protected Map<String, String> h(Exception exception) {
        return null;
    }

    protected Map<String, String> i(T result) {
        return null;
    }
}
