package com.facebook.imagepipeline.datasource;

import com.facebook.imagepipeline.producers.e0;
import com.facebook.imagepipeline.producers.m0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: ProducerToDataSourceAdapter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000b*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\fB'\b\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/facebook/imagepipeline/datasource/d;", "T", "Lcom/facebook/imagepipeline/datasource/a;", "Lcom/facebook/imagepipeline/producers/e0;", "producer", "Lcom/facebook/imagepipeline/producers/m0;", "settableProducerContext", "LQ5/d;", "listener", "<init>", "(Lcom/facebook/imagepipeline/producers/e0;Lcom/facebook/imagepipeline/producers/m0;LQ5/d;)V", "j", "a", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class d<T> extends a<T> {

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.facebook.imagepipeline.datasource.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ProducerToDataSourceAdapter.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000b\"\u0004\b\u0001\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/facebook/imagepipeline/datasource/d$a;", "", "<init>", "()V", "T", "Lcom/facebook/imagepipeline/producers/e0;", "producer", "Lcom/facebook/imagepipeline/producers/m0;", "settableProducerContext", "LQ5/d;", "listener", "Lcom/facebook/datasource/c;", "a", "(Lcom/facebook/imagepipeline/producers/e0;Lcom/facebook/imagepipeline/producers/m0;LQ5/d;)Lcom/facebook/datasource/c;", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final <T> com.facebook.datasource.c<T> a(e0<T> producer, m0 settableProducerContext, Q5.d listener) {
            l.g(producer, "producer");
            l.g(settableProducerContext, "settableProducerContext");
            l.g(listener, "listener");
            return new d(producer, settableProducerContext, listener, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ d(e0 e0Var, m0 m0Var, Q5.d dVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(e0Var, m0Var, dVar);
    }

    private d(e0<T> e0Var, m0 m0Var, Q5.d dVar) {
        super(e0Var, m0Var, dVar);
    }
}
