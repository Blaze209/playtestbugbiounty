package com.facebook.imagepipeline.producers;

import kotlin.Metadata;

/* JADX INFO: compiled from: RemoveImageTransformMetaDataProducer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001\u000fB\u0017\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\r\u001a\u00020\f2\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/facebook/imagepipeline/producers/k0;", "Lcom/facebook/imagepipeline/producers/e0;", "LP4/a;", "LO4/h;", "LO5/j;", "inputProducer", "<init>", "(Lcom/facebook/imagepipeline/producers/e0;)V", "Lcom/facebook/imagepipeline/producers/n;", "consumer", "Lcom/facebook/imagepipeline/producers/f0;", "context", "Lqc/E;", "b", "(Lcom/facebook/imagepipeline/producers/n;Lcom/facebook/imagepipeline/producers/f0;)V", "a", "Lcom/facebook/imagepipeline/producers/e0;", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class k0 implements e0<P4.a<O4.h>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final e0<O5.j> inputProducer;

    /* JADX INFO: compiled from: RemoveImageTransformMetaDataProducer.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0005¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/facebook/imagepipeline/producers/k0$a;", "Lcom/facebook/imagepipeline/producers/u;", "LO5/j;", "LP4/a;", "LO4/h;", "Lcom/facebook/imagepipeline/producers/n;", "consumer", "<init>", "(Lcom/facebook/imagepipeline/producers/k0;Lcom/facebook/imagepipeline/producers/n;)V", "newResult", "", "status", "Lqc/E;", "q", "(LO5/j;I)V", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private final class a extends AbstractC1888u<O5.j, P4.a<O4.h>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ k0 f24000c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(k0 k0Var, InterfaceC1882n<P4.a<O4.h>> consumer) {
            super(consumer);
            kotlin.jvm.internal.l.g(consumer, "consumer");
            this.f24000c = k0Var;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC1871c
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void i(O5.j newResult, int status) {
            P4.a<O4.h> aVarA = null;
            try {
                if (O5.j.Y0(newResult) && newResult != null) {
                    aVarA = newResult.A();
                }
                p().d(aVarA, status);
            } finally {
                P4.a.i0(aVarA);
            }
        }
    }

    public k0(e0<O5.j> inputProducer) {
        kotlin.jvm.internal.l.g(inputProducer, "inputProducer");
        this.inputProducer = inputProducer;
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public void b(InterfaceC1882n<P4.a<O4.h>> consumer, f0 context) {
        kotlin.jvm.internal.l.g(consumer, "consumer");
        kotlin.jvm.internal.l.g(context, "context");
        this.inputProducer.b(new a(this, consumer), context);
    }
}
