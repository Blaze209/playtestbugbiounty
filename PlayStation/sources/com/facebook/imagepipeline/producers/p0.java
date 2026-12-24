package com.facebook.imagepipeline.producers;

import android.os.Looper;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ThreadHandoffProducer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u0011*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\u000fB\u001d\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\r\u001a\u00020\f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001d\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/facebook/imagepipeline/producers/p0;", "T", "Lcom/facebook/imagepipeline/producers/e0;", "inputProducer", "Lcom/facebook/imagepipeline/producers/q0;", "threadHandoffProducerQueue", "<init>", "(Lcom/facebook/imagepipeline/producers/e0;Lcom/facebook/imagepipeline/producers/q0;)V", "Lcom/facebook/imagepipeline/producers/n;", "consumer", "Lcom/facebook/imagepipeline/producers/f0;", "context", "Lqc/E;", "b", "(Lcom/facebook/imagepipeline/producers/n;Lcom/facebook/imagepipeline/producers/f0;)V", "a", "Lcom/facebook/imagepipeline/producers/e0;", "c", "()Lcom/facebook/imagepipeline/producers/e0;", "Lcom/facebook/imagepipeline/producers/q0;", "d", "()Lcom/facebook/imagepipeline/producers/q0;", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class p0<T> implements e0<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final e0<T> inputProducer;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final q0 threadHandoffProducerQueue;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.p0$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ThreadHandoffProducer.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/facebook/imagepipeline/producers/p0$a;", "", "<init>", "()V", "Lcom/facebook/imagepipeline/producers/f0;", "context", "", "c", "(Lcom/facebook/imagepipeline/producers/f0;)Ljava/lang/String;", "", "d", "(Lcom/facebook/imagepipeline/producers/f0;)Z", "PRODUCER_NAME", "Ljava/lang/String;", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String c(f0 context) {
            if (!P5.a.b()) {
                return null;
            }
            return "ThreadHandoffProducer_produceResults_" + context.getId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean d(f0 context) {
            return context.A().getExperiments().getHandOffOnUiThreadOnly() && Looper.getMainLooper().getThread() != Thread.currentThread();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: ThreadHandoffProducer.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/facebook/imagepipeline/producers/p0$b", "Lcom/facebook/imagepipeline/producers/f;", "Lqc/E;", "a", "()V", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b extends C1874f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n0<T> f24030a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p0<T> f24031b;

        b(n0<T> n0Var, p0<T> p0Var) {
            this.f24030a = n0Var;
            this.f24031b = p0Var;
        }

        @Override // com.facebook.imagepipeline.producers.g0
        public void a() {
            this.f24030a.a();
            this.f24031b.getThreadHandoffProducerQueue().a(this.f24030a);
        }
    }

    public p0(e0<T> inputProducer, q0 threadHandoffProducerQueue) {
        kotlin.jvm.internal.l.g(inputProducer, "inputProducer");
        kotlin.jvm.internal.l.g(threadHandoffProducerQueue, "threadHandoffProducerQueue");
        this.inputProducer = inputProducer;
        this.threadHandoffProducerQueue = threadHandoffProducerQueue;
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public void b(InterfaceC1882n<T> consumer, f0 context) {
        kotlin.jvm.internal.l.g(consumer, "consumer");
        kotlin.jvm.internal.l.g(context, "context");
        if (!V5.b.d()) {
            h0 h0VarJ0 = context.j0();
            Companion companion = INSTANCE;
            if (companion.d(context)) {
                h0VarJ0.e(context, "BackgroundThreadHandoffProducer");
                h0VarJ0.j(context, "BackgroundThreadHandoffProducer", null);
                this.inputProducer.b(consumer, context);
                return;
            } else {
                c cVar = new c(consumer, h0VarJ0, context, this);
                context.t(new b(cVar, this));
                this.threadHandoffProducerQueue.b(P5.a.a(cVar, companion.c(context)));
                return;
            }
        }
        V5.b.a("ThreadHandoffProducer#produceResults");
        try {
            h0 h0VarJ1 = context.j0();
            Companion companion2 = INSTANCE;
            if (companion2.d(context)) {
                h0VarJ1.e(context, "BackgroundThreadHandoffProducer");
                h0VarJ1.j(context, "BackgroundThreadHandoffProducer", null);
                this.inputProducer.b(consumer, context);
            } else {
                c cVar2 = new c(consumer, h0VarJ1, context, this);
                context.t(new b(cVar2, this));
                this.threadHandoffProducerQueue.b(P5.a.a(cVar2, companion2.c(context)));
                p262qc.E e10 = p262qc.E.f45250a;
            }
        } finally {
            V5.b.b();
        }
    }

    public final e0<T> c() {
        return this.inputProducer;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final q0 getThreadHandoffProducerQueue() {
        return this.threadHandoffProducerQueue;
    }

    /* JADX INFO: compiled from: ThreadHandoffProducer.kt */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00018\u0000H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0006\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00018\u0000H\u0014¢\u0006\u0004\b\u0006\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00018\u0000H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/facebook/imagepipeline/producers/p0$c", "Lcom/facebook/imagepipeline/producers/n0;", "ignored", "Lqc/E;", "f", "(Ljava/lang/Object;)V", "b", "c", "()Ljava/lang/Object;", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c extends n0<T> {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        final /* synthetic */ f0 f24032A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        final /* synthetic */ p0<T> f24033B;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ InterfaceC1882n<T> f24034y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ h0 f24035z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(InterfaceC1882n<T> interfaceC1882n, h0 h0Var, f0 f0Var, p0<T> p0Var) {
            super(interfaceC1882n, h0Var, f0Var, "BackgroundThreadHandoffProducer");
            this.f24034y = interfaceC1882n;
            this.f24035z = h0Var;
            this.f24032A = f0Var;
            this.f24033B = p0Var;
        }

        @Override // J4.h
        protected T c() {
            return null;
        }

        @Override // com.facebook.imagepipeline.producers.n0, J4.h
        protected void f(T ignored) {
            this.f24035z.j(this.f24032A, "BackgroundThreadHandoffProducer", null);
            this.f24033B.c().b(this.f24034y, this.f24032A);
        }

        @Override // J4.h
        protected void b(T ignored) {
        }
    }
}
