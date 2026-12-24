package com.facebook.imagepipeline.producers;

import K5.InterfaceC0794v;
import kotlin.Metadata;

/* JADX INFO: compiled from: ProducerContext.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\n\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R\u0014\u0010\u001a\u001a\u00020\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8&X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0014\u0010*\u001a\u00020'8&X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0014\u0010,\u001a\u00020#8&X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010%R\u0014\u00100\u001a\u00020-8&X¦\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/¨\u00061"}, d2 = {"Lcom/facebook/imagepipeline/producers/f0;", "Lv5/a;", "Lcom/facebook/imagepipeline/producers/g0;", "callbacks", "Lqc/E;", "t", "(Lcom/facebook/imagepipeline/producers/g0;)V", "", "origin", "subcategory", "D", "(Ljava/lang/String;Ljava/lang/String;)V", "i0", "(Ljava/lang/String;)V", "LU5/b;", "p", "()LU5/b;", "imageRequest", "getId", "()Ljava/lang/String;", "id", "b0", "uiComponentId", "Lcom/facebook/imagepipeline/producers/h0;", "j0", "()Lcom/facebook/imagepipeline/producers/h0;", "producerListener", "", "c", "()Ljava/lang/Object;", "callerContext", "LU5/b$c;", "v0", "()LU5/b$c;", "lowestPermittedRequestLevel", "", "S", "()Z", "isPrefetch", "LJ5/e;", "b", "()LJ5/e;", "priority", "m0", "isIntermediateResultExpected", "LK5/v;", "A", "()LK5/v;", "imagePipelineConfig", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface f0 extends p330v5.a {
    InterfaceC0794v A();

    void D(String origin, String subcategory);

    boolean S();

    J5.e b();

    String b0();

    Object c();

    String getId();

    void i0(String origin);

    h0 j0();

    boolean m0();

    U5.b p();

    void t(g0 callbacks);

    U5.b.c v0();
}
