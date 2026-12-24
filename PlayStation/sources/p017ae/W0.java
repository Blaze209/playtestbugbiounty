package p017ae;

import kotlin.Metadata;
import p082ee.H;
import p082ee.x;
import p262qc.E;
import p262qc.n;
import p262qc.t;
import p352wc.d;
import p352wc.e;
import p352wc.g;

/* JADX INFO: compiled from: CoroutineContext.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u0012\u0010\u0013R(\u0010\u0018\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0019\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lae/W0;", "T", "Lee/x;", "Lwc/g;", "context", "Lwc/d;", "uCont", "<init>", "(Lwc/g;Lwc/d;)V", "", "oldValue", "Lqc/E;", "A0", "(Lwc/g;Ljava/lang/Object;)V", "", "z0", "()Z", "state", "v0", "(Ljava/lang/Object;)V", "Ljava/lang/ThreadLocal;", "Lqc/n;", "x", "Ljava/lang/ThreadLocal;", "threadStateToRecover", "threadLocalIsSet", "Z", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class W0<T> extends x<T> {
    private volatile boolean threadLocalIsSet;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final ThreadLocal<n<g, Object>> threadStateToRecover;

    /* JADX WARN: Illegal instructions before constructor call */
    public W0(g gVar, d<? super T> dVar) {
        X0 x10 = X0.f13464q;
        super(gVar.b(x10) == null ? gVar.j0(x10) : gVar, dVar);
        this.threadStateToRecover = new ThreadLocal<>();
        if (dVar.getContext().b(e.INSTANCE) instanceof J) {
            return;
        }
        Object objI = H.i(gVar, null);
        H.f(gVar, objI);
        A0(gVar, objI);
    }

    public final void A0(g context, Object oldValue) {
        this.threadLocalIsSet = true;
        this.threadStateToRecover.set(t.a(context, oldValue));
    }

    @Override // p082ee.x, p017ae.AbstractC1295a
    protected void v0(Object state) {
        if (this.threadLocalIsSet) {
            n<g, Object> nVar = this.threadStateToRecover.get();
            if (nVar != null) {
                H.f(nVar.a(), nVar.b());
            }
            this.threadStateToRecover.remove();
        }
        Object objA = C.a(state, this.uCont);
        d<T> dVar = this.uCont;
        g context = dVar.getContext();
        Object objI = H.i(context, null);
        W0<?> w0M = objI != H.f32277a ? H.m(dVar, context, objI) : null;
        try {
            this.uCont.resumeWith(objA);
            E e10 = E.f45250a;
        } finally {
            if (w0M == null || w0M.z0()) {
                H.f(context, objI);
            }
        }
    }

    public final boolean z0() {
        boolean z10 = this.threadLocalIsSet && this.threadStateToRecover.get() == null;
        this.threadStateToRecover.remove();
        return !z10;
    }
}
