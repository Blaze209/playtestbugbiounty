package p017ae;

import Fc.o;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p262qc.E;
import p352wc.g;

/* JADX INFO: renamed from: ae.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Job.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\bg\u0018\u0000 \u001f2\u00020\u0001:\u0001 J\u0013\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H'¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\n2\u0010\b\u0002\u0010\t\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u0003H&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH'¢\u0006\u0004\b\u0010\u0010\u0011J=\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u00062\u0018\u0010\u0017\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0004\u0012\u00020\n0\u0014j\u0002`\u0016H'¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\bR\u0014\u0010\u001e\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\b¨\u0006!"}, d2 = {"Lae/x0;", "Lwc/g$b;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "i0", "()Ljava/util/concurrent/CancellationException;", "", "start", "()Z", "cause", "Lqc/E;", "w1", "(Ljava/util/concurrent/CancellationException;)V", "Lae/u;", "child", "Lae/s;", "S", "(Lae/u;)Lae/s;", "onCancelling", "invokeImmediately", "Lkotlin/Function1;", "", "Lkotlinx/coroutines/CompletionHandler;", "handler", "Lae/d0;", "e0", "(ZZLkotlin/jvm/functions/Function1;)Lae/d0;", "c", "isActive", "t1", "isCompleted", "f", "b", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface InterfaceC1341x0 extends g.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f13517q;

    /* JADX INFO: renamed from: ae.x0$a */
    /* JADX INFO: compiled from: Job.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        public static /* synthetic */ void a(InterfaceC1341x0 interfaceC1341x0, CancellationException cancellationException, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i10 & 1) != 0) {
                cancellationException = null;
            }
            interfaceC1341x0.w1(cancellationException);
        }

        public static <R> R b(InterfaceC1341x0 interfaceC1341x0, R r10, o<? super R, ? super g.b, ? extends R> oVar) {
            return (R) g.b.a.a(interfaceC1341x0, r10, oVar);
        }

        public static <E extends g.b> E c(InterfaceC1341x0 interfaceC1341x0, g.c<E> cVar) {
            return (E) g.b.a.b(interfaceC1341x0, cVar);
        }

        public static g d(InterfaceC1341x0 interfaceC1341x0, g.c<?> cVar) {
            return g.b.a.c(interfaceC1341x0, cVar);
        }

        public static g e(InterfaceC1341x0 interfaceC1341x0, g gVar) {
            return g.b.a.d(interfaceC1341x0, gVar);
        }
    }

    /* JADX INFO: renamed from: ae.x0$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lae/x0$b;", "Lwc/g$c;", "Lae/x0;", "<init>", "()V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion implements g.c<InterfaceC1341x0> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        static final /* synthetic */ Companion f13517q = new Companion();

        private Companion() {
        }
    }

    InterfaceC1330s S(InterfaceC1334u child);

    boolean c();

    InterfaceC1302d0 e0(boolean onCancelling, boolean invokeImmediately, Function1<? super Throwable, E> handler);

    CancellationException i0();

    boolean start();

    boolean t1();

    void w1(CancellationException cause);
}
