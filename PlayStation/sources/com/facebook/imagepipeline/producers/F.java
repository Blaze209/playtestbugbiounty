package com.facebook.imagepipeline.producers;

import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: InternalProducerListener.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\b\u0016\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ+\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J;\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0018\u0010\u0012\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014JE\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0018\u0010\u0012\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J;\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0018\u0010\u0012\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u0014J)\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/facebook/imagepipeline/producers/F;", "Lcom/facebook/imagepipeline/producers/h0;", "Lcom/facebook/imagepipeline/producers/i0;", "producerListener", "producerListener2", "<init>", "(Lcom/facebook/imagepipeline/producers/i0;Lcom/facebook/imagepipeline/producers/h0;)V", "Lcom/facebook/imagepipeline/producers/f0;", "context", "", "producerName", "Lqc/E;", "e", "(Lcom/facebook/imagepipeline/producers/f0;Ljava/lang/String;)V", "eventName", "a", "(Lcom/facebook/imagepipeline/producers/f0;Ljava/lang/String;Ljava/lang/String;)V", "", "extraMap", "j", "(Lcom/facebook/imagepipeline/producers/f0;Ljava/lang/String;Ljava/util/Map;)V", "", "t", "k", "(Lcom/facebook/imagepipeline/producers/f0;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/Map;)V", "d", "", "successful", "c", "(Lcom/facebook/imagepipeline/producers/f0;Ljava/lang/String;Z)V", "g", "(Lcom/facebook/imagepipeline/producers/f0;Ljava/lang/String;)Z", "Lcom/facebook/imagepipeline/producers/i0;", "getProducerListener", "()Lcom/facebook/imagepipeline/producers/i0;", "b", "Lcom/facebook/imagepipeline/producers/h0;", "getProducerListener2", "()Lcom/facebook/imagepipeline/producers/h0;", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class F implements h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final i0 producerListener;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final h0 producerListener2;

    public F(i0 i0Var, h0 h0Var) {
        this.producerListener = i0Var;
        this.producerListener2 = h0Var;
    }

    @Override // com.facebook.imagepipeline.producers.h0
    public void a(f0 context, String producerName, String eventName) {
        kotlin.jvm.internal.l.g(context, "context");
        i0 i0Var = this.producerListener;
        if (i0Var != null) {
            i0Var.g(context.getId(), producerName, eventName);
        }
        h0 h0Var = this.producerListener2;
        if (h0Var != null) {
            h0Var.a(context, producerName, eventName);
        }
    }

    @Override // com.facebook.imagepipeline.producers.h0
    public void c(f0 context, String producerName, boolean successful) {
        kotlin.jvm.internal.l.g(context, "context");
        i0 i0Var = this.producerListener;
        if (i0Var != null) {
            i0Var.e(context.getId(), producerName, successful);
        }
        h0 h0Var = this.producerListener2;
        if (h0Var != null) {
            h0Var.c(context, producerName, successful);
        }
    }

    @Override // com.facebook.imagepipeline.producers.h0
    public void d(f0 context, String producerName, Map<String, String> extraMap) {
        kotlin.jvm.internal.l.g(context, "context");
        i0 i0Var = this.producerListener;
        if (i0Var != null) {
            i0Var.d(context.getId(), producerName, extraMap);
        }
        h0 h0Var = this.producerListener2;
        if (h0Var != null) {
            h0Var.d(context, producerName, extraMap);
        }
    }

    @Override // com.facebook.imagepipeline.producers.h0
    public void e(f0 context, String producerName) {
        kotlin.jvm.internal.l.g(context, "context");
        i0 i0Var = this.producerListener;
        if (i0Var != null) {
            i0Var.c(context.getId(), producerName);
        }
        h0 h0Var = this.producerListener2;
        if (h0Var != null) {
            h0Var.e(context, producerName);
        }
    }

    @Override // com.facebook.imagepipeline.producers.h0
    public boolean g(f0 context, String producerName) {
        kotlin.jvm.internal.l.g(context, "context");
        i0 i0Var = this.producerListener;
        Boolean boolValueOf = i0Var != null ? Boolean.valueOf(i0Var.f(context.getId())) : null;
        if (!kotlin.jvm.internal.l.c(boolValueOf, Boolean.TRUE)) {
            h0 h0Var = this.producerListener2;
            boolValueOf = h0Var != null ? Boolean.valueOf(h0Var.g(context, producerName)) : null;
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    @Override // com.facebook.imagepipeline.producers.h0
    public void j(f0 context, String producerName, Map<String, String> extraMap) {
        kotlin.jvm.internal.l.g(context, "context");
        i0 i0Var = this.producerListener;
        if (i0Var != null) {
            i0Var.h(context.getId(), producerName, extraMap);
        }
        h0 h0Var = this.producerListener2;
        if (h0Var != null) {
            h0Var.j(context, producerName, extraMap);
        }
    }

    @Override // com.facebook.imagepipeline.producers.h0
    public void k(f0 context, String producerName, Throwable t10, Map<String, String> extraMap) {
        kotlin.jvm.internal.l.g(context, "context");
        i0 i0Var = this.producerListener;
        if (i0Var != null) {
            i0Var.j(context.getId(), producerName, t10, extraMap);
        }
        h0 h0Var = this.producerListener2;
        if (h0Var != null) {
            h0Var.k(context, producerName, t10, extraMap);
        }
    }
}
