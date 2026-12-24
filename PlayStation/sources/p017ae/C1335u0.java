package p017ae;

import Fc.o;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import p262qc.E;
import p262qc.p;
import p352wc.d;
import p352wc.g;
import p352wc.h;
import p367xc.b;

/* JADX INFO: renamed from: ae.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Interruptible.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a.\u0010\u0005\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0007\u001a\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"T", "Lwc/g;", "context", "Lkotlin/Function0;", "block", "b", "(Lwc/g;LFc/a;Lwc/d;)Ljava/lang/Object;", "coroutineContext", "d", "(Lwc/g;LFc/a;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class C1335u0 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: ae.u0$a */
    /* JADX INFO: compiled from: Interruptible.kt */
    @f(c = "kotlinx.coroutines.InterruptibleKt$runInterruptible$2", f = "Interruptible.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lae/M;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    static final class a<T> extends l implements o<M, d<? super T>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f13510q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private /* synthetic */ Object f13511u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Fc.a<T> f13512v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Fc.a<? extends T> aVar, d<? super a> dVar) {
            super(2, dVar);
            this.f13512v = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final d<E> create(Object obj, d<?> dVar) {
            a aVar = new a(this.f13512v, dVar);
            aVar.f13511u = obj;
            return aVar;
        }

        @Override // Fc.o
        public final Object invoke(M m10, d<? super T> dVar) {
            return ((a) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.e();
            if (this.f13510q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p.b(obj);
            return C1335u0.d(((M) this.f13511u).getCoroutineContext(), this.f13512v);
        }
    }

    public static final <T> Object b(g gVar, Fc.a<? extends T> aVar, d<? super T> dVar) {
        return C1307g.f(gVar, new a(aVar, null), dVar);
    }

    public static /* synthetic */ Object c(g gVar, Fc.a aVar, d dVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            gVar = h.f48253q;
        }
        return b(gVar, aVar, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> T d(g gVar, Fc.a<? extends T> aVar) throws Throwable {
        try {
            U0 u10 = new U0();
            u10.B(A0.f(gVar));
            try {
                return aVar.invoke();
            } finally {
                u10.y();
            }
        } catch (InterruptedException e10) {
            throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e10);
        }
    }
}
