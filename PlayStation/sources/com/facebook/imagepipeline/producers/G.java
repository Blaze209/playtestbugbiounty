package com.facebook.imagepipeline.producers;

import kotlin.Metadata;

/* JADX INFO: compiled from: InternalRequestListener.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ!\u0010\u0010\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\fR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/facebook/imagepipeline/producers/G;", "Lcom/facebook/imagepipeline/producers/F;", "LQ5/d;", "LQ5/e;", "requestListener", "requestListener2", "<init>", "(LQ5/e;LQ5/d;)V", "Lcom/facebook/imagepipeline/producers/f0;", "producerContext", "Lqc/E;", "b", "(Lcom/facebook/imagepipeline/producers/f0;)V", "f", "", "throwable", "h", "(Lcom/facebook/imagepipeline/producers/f0;Ljava/lang/Throwable;)V", "i", "c", "LQ5/e;", "d", "LQ5/d;", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class G extends F implements Q5.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Q5.e requestListener;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Q5.d requestListener2;

    public G(Q5.e eVar, Q5.d dVar) {
        super(eVar, dVar);
        this.requestListener = eVar;
        this.requestListener2 = dVar;
    }

    @Override // Q5.d
    public void b(f0 producerContext) {
        kotlin.jvm.internal.l.g(producerContext, "producerContext");
        Q5.e eVar = this.requestListener;
        if (eVar != null) {
            eVar.i(producerContext.p(), producerContext.c(), producerContext.getId(), producerContext.S());
        }
        Q5.d dVar = this.requestListener2;
        if (dVar != null) {
            dVar.b(producerContext);
        }
    }

    @Override // Q5.d
    public void f(f0 producerContext) {
        kotlin.jvm.internal.l.g(producerContext, "producerContext");
        Q5.e eVar = this.requestListener;
        if (eVar != null) {
            eVar.a(producerContext.p(), producerContext.getId(), producerContext.S());
        }
        Q5.d dVar = this.requestListener2;
        if (dVar != null) {
            dVar.f(producerContext);
        }
    }

    @Override // Q5.d
    public void h(f0 producerContext, Throwable throwable) {
        kotlin.jvm.internal.l.g(producerContext, "producerContext");
        Q5.e eVar = this.requestListener;
        if (eVar != null) {
            eVar.b(producerContext.p(), producerContext.getId(), throwable, producerContext.S());
        }
        Q5.d dVar = this.requestListener2;
        if (dVar != null) {
            dVar.h(producerContext, throwable);
        }
    }

    @Override // Q5.d
    public void i(f0 producerContext) {
        kotlin.jvm.internal.l.g(producerContext, "producerContext");
        Q5.e eVar = this.requestListener;
        if (eVar != null) {
            eVar.k(producerContext.getId());
        }
        Q5.d dVar = this.requestListener2;
        if (dVar != null) {
            dVar.i(producerContext);
        }
    }
}
