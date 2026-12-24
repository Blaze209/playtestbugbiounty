package com.facebook.imagepipeline.producers;

import java.io.FileInputStream;
import java.util.concurrent.Executor;
import kotlin.Metadata;

/* JADX INFO: compiled from: LocalFileFetchProducer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/facebook/imagepipeline/producers/N;", "Lcom/facebook/imagepipeline/producers/M;", "Ljava/util/concurrent/Executor;", "executor", "LO4/i;", "pooledByteBufferFactory", "<init>", "(Ljava/util/concurrent/Executor;LO4/i;)V", "LU5/b;", "imageRequest", "LO5/j;", "d", "(LU5/b;)LO5/j;", "", "f", "()Ljava/lang/String;", "c", "a", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class N extends M {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N(Executor executor, O4.i pooledByteBufferFactory) {
        super(executor, pooledByteBufferFactory);
        kotlin.jvm.internal.l.g(executor, "executor");
        kotlin.jvm.internal.l.g(pooledByteBufferFactory, "pooledByteBufferFactory");
    }

    @Override // com.facebook.imagepipeline.producers.M
    protected O5.j d(U5.b imageRequest) {
        kotlin.jvm.internal.l.g(imageRequest, "imageRequest");
        return e(new FileInputStream(imageRequest.u().toString()), (int) imageRequest.u().length());
    }

    @Override // com.facebook.imagepipeline.producers.M
    protected String f() {
        return "LocalFileFetchProducer";
    }
}
