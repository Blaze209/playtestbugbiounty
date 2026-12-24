package com.facebook.imagepipeline.producers;

import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BitmapMemoryCacheGetProducer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B7\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\t0\b¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\t0\r2\u0012\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\t0\r2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0017\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/facebook/imagepipeline/producers/g;", "Lcom/facebook/imagepipeline/producers/i;", "LI5/x;", "LF4/d;", "LO5/e;", "memoryCache", "LI5/k;", "cacheKeyFactory", "Lcom/facebook/imagepipeline/producers/e0;", "LP4/a;", "inputProducer", "<init>", "(LI5/x;LI5/k;Lcom/facebook/imagepipeline/producers/e0;)V", "Lcom/facebook/imagepipeline/producers/n;", "consumer", "cacheKey", "", "isMemoryCacheEnabled", "g", "(Lcom/facebook/imagepipeline/producers/n;LF4/d;Z)Lcom/facebook/imagepipeline/producers/n;", "", "e", "()Ljava/lang/String;", "d", "a", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C1875g extends C1877i {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1875g(I5.x<F4.d, O5.e> memoryCache, I5.k cacheKeyFactory, e0<P4.a<O5.e>> inputProducer) {
        super(memoryCache, cacheKeyFactory, inputProducer);
        kotlin.jvm.internal.l.g(memoryCache, "memoryCache");
        kotlin.jvm.internal.l.g(cacheKeyFactory, "cacheKeyFactory");
        kotlin.jvm.internal.l.g(inputProducer, "inputProducer");
    }

    @Override // com.facebook.imagepipeline.producers.C1877i
    protected String d() {
        return "pipe_ui";
    }

    @Override // com.facebook.imagepipeline.producers.C1877i
    protected String e() {
        return "BitmapMemoryCacheGetProducer";
    }

    @Override // com.facebook.imagepipeline.producers.C1877i
    protected InterfaceC1882n<P4.a<O5.e>> g(InterfaceC1882n<P4.a<O5.e>> consumer, F4.d cacheKey, boolean isMemoryCacheEnabled) {
        kotlin.jvm.internal.l.g(consumer, "consumer");
        kotlin.jvm.internal.l.g(cacheKey, "cacheKey");
        return consumer;
    }
}
