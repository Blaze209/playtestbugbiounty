package W9;

import com.google.common.util.concurrent.q;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import p017ae.A0;
import p017ae.C1300c0;
import p017ae.C1326p0;
import p262qc.o;
import p262qc.p;

/* JADX INFO: compiled from: ListenableFuture+await.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a,\u0010\u0004\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0086@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"V", "Lcom/google/common/util/concurrent/q;", "Ljava/util/concurrent/Executor;", "executor", "a", "(Lcom/google/common/util/concurrent/q;Ljava/util/concurrent/Executor;Lwc/d;)Ljava/lang/Object;", "react-native-vision-camera_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class f {

    /* JADX INFO: compiled from: ListenableFuture+await.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ q<V> f10322q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ p352wc.d<V> f10323u;

        /* JADX WARN: Multi-variable type inference failed */
        a(q<V> qVar, p352wc.d<? super V> dVar) {
            this.f10322q = qVar;
            this.f10323u = dVar;
        }

        @Override // java.lang.Runnable
        public final void run() throws ExecutionException {
            if (this.f10322q.isCancelled() || !A0.i(this.f10323u.getContext())) {
                throw new CancellationException("ListenableFuture<V> has been canceled!");
            }
            try {
                p352wc.d<V> dVar = this.f10323u;
                o.Companion companion = o.INSTANCE;
                dVar.resumeWith(o.b(this.f10322q.get()));
            } catch (ExecutionException e10) {
                Throwable cause = e10.getCause();
                if (cause == null) {
                    throw e10;
                }
                p352wc.d<V> dVar2 = this.f10323u;
                o.Companion companion2 = o.INSTANCE;
                dVar2.resumeWith(o.b(p.a(cause)));
            }
        }
    }

    public static final <V> Object a(q<V> qVar, Executor executor, p352wc.d<? super V> dVar) throws Throwable {
        if (qVar.isCancelled()) {
            throw new CancellationException("ListenableFuture<V> has been canceled!");
        }
        if (qVar.isDone()) {
            return qVar.get();
        }
        p352wc.i iVar = new p352wc.i(p367xc.b.c(dVar));
        a aVar = new a(qVar, iVar);
        if (executor == null) {
            executor = C1326p0.a(C1300c0.c());
        }
        qVar.d(aVar, executor);
        Object objA = iVar.a();
        if (objA == p367xc.b.e()) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return objA;
    }
}
