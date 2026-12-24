package p017ae;

import ge.h;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p082ee.C2165h;
import p082ee.H;
import p262qc.E;
import p262qc.o;
import p262qc.p;
import p352wc.d;
import p352wc.g;

/* JADX INFO: compiled from: DispatchedTask.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00060\u0002j\u0002`\u0003B\u0011\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH ¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\fH\u0010¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00012\b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0014\u001a\u0004\u0018\u00010\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0010¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001d8 X \u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lae/Z;", "T", "Lge/h;", "Lkotlinx/coroutines/SchedulerTask;", "", "resumeMode", "<init>", "(I)V", "", "k", "()Ljava/lang/Object;", "takenState", "", "cause", "Lqc/E;", "b", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", "state", "g", "(Ljava/lang/Object;)Ljava/lang/Object;", "f", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "run", "()V", "exception", "j", "(Ljava/lang/Throwable;)V", "v", "I", "Lwc/d;", "e", "()Lwc/d;", "delegate", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class Z<T> extends h {

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    public int resumeMode;

    public Z(int i10) {
        this.resumeMode = i10;
    }

    public abstract d<T> e();

    public Throwable f(Object state) {
        A a10 = state instanceof A ? (A) state : null;
        if (a10 != null) {
            return a10.cause;
        }
        return null;
    }

    public final void j(Throwable exception) {
        L.a(e().getContext(), new P("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", exception));
    }

    public abstract Object k();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            d<T> dVarE = e();
            l.e(dVarE, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            C2165h c2165h = (C2165h) dVarE;
            d<T> dVar = c2165h.continuation;
            Object obj = c2165h.countOrElement;
            g context = dVar.getContext();
            Object objI = H.i(context, obj);
            InterfaceC1341x0 interfaceC1341x0 = null;
            W0<?> w0M = objI != H.f32277a ? H.m(dVar, context, objI) : null;
            try {
                g context2 = dVar.getContext();
                Object objK = k();
                Throwable thF = f(objK);
                if (thF == null && C1296a0.b(this.resumeMode)) {
                    interfaceC1341x0 = (InterfaceC1341x0) context2.b(InterfaceC1341x0.INSTANCE);
                }
                if (interfaceC1341x0 != null && !interfaceC1341x0.c()) {
                    CancellationException cancellationExceptionI0 = interfaceC1341x0.i0();
                    b(objK, cancellationExceptionI0);
                    o.Companion companion = o.INSTANCE;
                    dVar.resumeWith(o.b(p.a(cancellationExceptionI0)));
                } else if (thF != null) {
                    o.Companion companion2 = o.INSTANCE;
                    dVar.resumeWith(o.b(p.a(thF)));
                } else {
                    o.Companion companion3 = o.INSTANCE;
                    dVar.resumeWith(o.b(g(objK)));
                }
                E e10 = E.f45250a;
            } finally {
                if (w0M == null || w0M.z0()) {
                    H.f(context, objI);
                }
            }
        } catch (Throwable th) {
            j(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T g(Object state) {
        return state;
    }

    public void b(Object takenState, Throwable cause) {
    }
}
