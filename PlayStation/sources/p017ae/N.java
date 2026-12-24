package p017ae;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import p082ee.CoroutineScope;
import p352wc.g;

/* JADX INFO: compiled from: CoroutineScope.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a#\u0010\t\u001a\u00020\b*\u00020\u00022\u0010\b\u0002\u0010\u0007\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\u000e\u001a\u00020\b*\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000f\"\u001b\u0010\u0015\u001a\u00020\u0010*\u00020\u00028F¢\u0006\f\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lwc/g;", "context", "Lae/M;", "a", "(Lwc/g;)Lae/M;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cause", "Lqc/E;", "c", "(Lae/M;Ljava/util/concurrent/CancellationException;)V", "", "message", "", "b", "(Lae/M;Ljava/lang/String;Ljava/lang/Throwable;)V", "", "f", "(Lae/M;)Z", "isActive$annotations", "(Lae/M;)V", "isActive", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class N {
    public static final M a(g gVar) {
        if (gVar.b(InterfaceC1341x0.INSTANCE) == null) {
            gVar = gVar.j0(B0.b(null, 1, null));
        }
        return new CoroutineScope(gVar);
    }

    public static final void b(M m10, String str, Throwable th) {
        c(m10, C1318l0.a(str, th));
    }

    public static final void c(M m10, CancellationException cancellationException) {
        InterfaceC1341x0 interfaceC1341x0 = (InterfaceC1341x0) m10.getCoroutineContext().b(InterfaceC1341x0.INSTANCE);
        if (interfaceC1341x0 != null) {
            interfaceC1341x0.w1(cancellationException);
            return;
        }
        throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + m10).toString());
    }

    public static /* synthetic */ void d(M m10, String str, Throwable th, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            th = null;
        }
        b(m10, str, th);
    }

    public static /* synthetic */ void e(M m10, CancellationException cancellationException, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cancellationException = null;
        }
        c(m10, cancellationException);
    }

    public static final boolean f(M m10) {
        InterfaceC1341x0 interfaceC1341x0 = (InterfaceC1341x0) m10.getCoroutineContext().b(InterfaceC1341x0.INSTANCE);
        if (interfaceC1341x0 != null) {
            return interfaceC1341x0.c();
        }
        return true;
    }
}
