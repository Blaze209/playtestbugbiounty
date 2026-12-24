package com.facebook.imagepipeline.datasource;

import L4.k;
import com.facebook.imagepipeline.producers.AbstractC1871c;
import com.facebook.imagepipeline.producers.InterfaceC1882n;
import com.facebook.imagepipeline.producers.e0;
import com.facebook.imagepipeline.producers.f0;
import com.facebook.imagepipeline.producers.m0;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p262qc.E;

/* JADX INFO: compiled from: AbstractProducerToDataSourceAdapter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0003B'\b\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u001b\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u001d2\u0006\u0010\u001a\u001a\u00020\u0019H\u0004¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lcom/facebook/imagepipeline/datasource/a;", "T", "Lcom/facebook/datasource/a;", "", "Lcom/facebook/imagepipeline/producers/e0;", "producer", "Lcom/facebook/imagepipeline/producers/m0;", "settableProducerContext", "LQ5/d;", "requestListener", "<init>", "(Lcom/facebook/imagepipeline/producers/e0;Lcom/facebook/imagepipeline/producers/m0;LQ5/d;)V", "Lcom/facebook/imagepipeline/producers/n;", "z", "()Lcom/facebook/imagepipeline/producers/n;", "", "throwable", "Lqc/E;", "D", "(Ljava/lang/Throwable;)V", "C", "()V", "result", "", "status", "Lcom/facebook/imagepipeline/producers/f0;", "producerContext", "E", "(Ljava/lang/Object;ILcom/facebook/imagepipeline/producers/f0;)V", "", "", "A", "(Lcom/facebook/imagepipeline/producers/f0;)Ljava/util/Map;", "", "close", "()Z", "h", "Lcom/facebook/imagepipeline/producers/m0;", "B", "()Lcom/facebook/imagepipeline/producers/m0;", "i", "LQ5/d;", "getRequestListener", "()LQ5/d;", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class a<T> extends com.facebook.datasource.a<T> {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final m0 settableProducerContext;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final Q5.d requestListener;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.datasource.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractProducerToDataSourceAdapter.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0006\u001a\u00020\u00052\b\u0010\u0002\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"com/facebook/imagepipeline/datasource/a$a", "Lcom/facebook/imagepipeline/producers/c;", "newResult", "", "status", "Lqc/E;", "i", "(Ljava/lang/Object;I)V", "", "throwable", "h", "(Ljava/lang/Throwable;)V", "g", "()V", "", ReactProgressBarViewManager.PROP_PROGRESS, "j", "(F)V", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class C0299a extends AbstractC1871c<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a<T> f23734b;

        C0299a(a<T> aVar) {
            this.f23734b = aVar;
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC1871c
        protected void g() {
            this.f23734b.C();
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC1871c
        protected void h(Throwable throwable) {
            l.g(throwable, "throwable");
            this.f23734b.D(throwable);
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC1871c
        protected void i(T newResult, int status) {
            a<T> aVar = this.f23734b;
            aVar.E(newResult, status, aVar.getSettableProducerContext());
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC1871c
        protected void j(float progress) {
            this.f23734b.r(progress);
        }
    }

    protected a(e0<T> producer, m0 settableProducerContext, Q5.d requestListener) {
        l.g(producer, "producer");
        l.g(settableProducerContext, "settableProducerContext");
        l.g(requestListener, "requestListener");
        this.settableProducerContext = settableProducerContext;
        this.requestListener = requestListener;
        if (!V5.b.d()) {
            n(settableProducerContext.getExtras());
            if (V5.b.d()) {
                V5.b.a("AbstractProducerToDataSourceAdapter()->onRequestStart");
                try {
                    requestListener.b(settableProducerContext);
                    E e10 = E.f45250a;
                    V5.b.b();
                } catch (Throwable th) {
                    V5.b.b();
                    throw th;
                }
            } else {
                requestListener.b(settableProducerContext);
            }
            if (!V5.b.d()) {
                producer.b(z(), settableProducerContext);
                return;
            }
            V5.b.a("AbstractProducerToDataSourceAdapter()->produceResult");
            try {
                producer.b(z(), settableProducerContext);
                E e11 = E.f45250a;
                return;
            } finally {
                V5.b.b();
            }
        }
        V5.b.a("AbstractProducerToDataSourceAdapter()");
        try {
            n(settableProducerContext.getExtras());
            if (V5.b.d()) {
                V5.b.a("AbstractProducerToDataSourceAdapter()->onRequestStart");
                try {
                    requestListener.b(settableProducerContext);
                    E e12 = E.f45250a;
                    V5.b.b();
                } catch (Throwable th2) {
                    V5.b.b();
                    throw th2;
                }
            } else {
                requestListener.b(settableProducerContext);
            }
            if (V5.b.d()) {
                V5.b.a("AbstractProducerToDataSourceAdapter()->produceResult");
                try {
                    producer.b(z(), settableProducerContext);
                    E e13 = E.f45250a;
                    V5.b.b();
                } finally {
                    V5.b.b();
                }
            } else {
                producer.b(z(), settableProducerContext);
            }
            E e14 = E.f45250a;
        } catch (Throwable th3) {
            V5.b.b();
            throw th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void C() {
        k.i(j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D(Throwable throwable) {
        if (super.p(throwable, A(this.settableProducerContext))) {
            this.requestListener.h(this.settableProducerContext, throwable);
        }
    }

    private final InterfaceC1882n<T> z() {
        return new C0299a(this);
    }

    protected final Map<String, Object> A(f0 producerContext) {
        l.g(producerContext, "producerContext");
        return producerContext.getExtras();
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final m0 getSettableProducerContext() {
        return this.settableProducerContext;
    }

    protected void E(T result, int status, f0 producerContext) {
        l.g(producerContext, "producerContext");
        boolean zE = AbstractC1871c.e(status);
        if (super.t(result, zE, A(producerContext)) && zE) {
            this.requestListener.f(this.settableProducerContext);
        }
    }

    @Override // com.facebook.datasource.a, com.facebook.datasource.c
    public boolean close() {
        if (!super.close()) {
            return false;
        }
        if (super.b()) {
            return true;
        }
        this.requestListener.i(this.settableProducerContext);
        this.settableProducerContext.g();
        return true;
    }
}
