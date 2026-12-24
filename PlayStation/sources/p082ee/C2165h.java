package p082ee;

import androidx.concurrent.futures.b;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.e;
import kotlin.jvm.internal.l;
import p017ae.AbstractC1308g0;
import p017ae.C;
import p017ae.C1321n;
import p017ae.InterfaceC1317l;
import p017ae.J;
import p017ae.Q;
import p017ae.T0;
import p017ae.Z;
import p262qc.E;
import p352wc.d;
import p352wc.g;

/* JADX INFO: renamed from: ee.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DispatchedContinuation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0003j\u0002`\u00042\b\u0012\u0004\u0012\u00028\u00000\u0005B\u001d\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0013\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0012H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0015H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0010¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010!\u001a\u00020\u000e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001e\u0010-\u001a\u0004\u0018\u00010\u001c8\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b*\u0010+\u0012\u0004\b,\u0010\u0010R\u0014\u0010/\u001a\u00020\u001c8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b.\u0010+R\u001a\u00101\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\u0014R\u001c\u00104\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u00103R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b5\u00106R\u0013\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c088\u0002X\u0082\u0004R\u000b\u0010;\u001a\u00020:8\u0016X\u0096\u0005¨\u0006<"}, d2 = {"Lee/h;", "T", "Lae/Z;", "Lkotlin/coroutines/jvm/internal/e;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "Lwc/d;", "Lae/J;", "dispatcher", "continuation", "<init>", "(Lae/J;Lwc/d;)V", "", "r", "()Z", "Lqc/E;", "l", "()V", "t", "Lae/n;", "n", "()Lae/n;", "Lae/l;", "", "u", "(Lae/l;)Ljava/lang/Throwable;", "cause", "s", "(Ljava/lang/Throwable;)Z", "", "k", "()Ljava/lang/Object;", "Lqc/o;", "result", "resumeWith", "(Ljava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "w", "Lae/J;", "x", "Lwc/d;", "y", "Ljava/lang/Object;", "get_state$kotlinx_coroutines_core$annotations", "_state", "z", "countOrElement", "p", "reusableCancellableContinuation", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/e;", "callerFrame", "e", "()Lwc/d;", "delegate", "Lkotlinx/atomicfu/AtomicRef;", "_reusableCancellableContinuation", "Lwc/g;", "context", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C2165h<T> extends Z<T> implements e, d<T> {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f32293A = AtomicReferenceFieldUpdater.newUpdater(C2165h.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    public final J dispatcher;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    public final d<T> continuation;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    public Object _state;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    public final Object countOrElement;

    /* JADX WARN: Multi-variable type inference failed */
    public C2165h(J j10, d<? super T> dVar) {
        super(-1);
        this.dispatcher = j10;
        this.continuation = dVar;
        this._state = C2166i.f32298a;
        this.countOrElement = H.g(getContext());
    }

    private final C1321n<?> p() {
        Object obj = f32293A.get(this);
        if (obj instanceof C1321n) {
            return (C1321n) obj;
        }
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.e
    public e getCallerFrame() {
        d<T> dVar = this.continuation;
        if (dVar instanceof e) {
            return (e) dVar;
        }
        return null;
    }

    @Override // p352wc.d
    public g getContext() {
        return this.continuation.getContext();
    }

    @Override // p017ae.Z
    public Object k() {
        Object obj = this._state;
        this._state = C2166i.f32298a;
        return obj;
    }

    public final void l() {
        while (f32293A.get(this) == C2166i.f32299b) {
        }
    }

    public final C1321n<T> n() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f32293A;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                f32293A.set(this, C2166i.f32299b);
                return null;
            }
            if (obj instanceof C1321n) {
                if (b.a(f32293A, this, obj, C2166i.f32299b)) {
                    return (C1321n) obj;
                }
            } else if (obj != C2166i.f32299b && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
    }

    public final boolean r() {
        return f32293A.get(this) != null;
    }

    @Override // p352wc.d
    public void resumeWith(Object result) {
        Object objB = C.b(result);
        if (this.dispatcher.K1(getContext())) {
            this._state = objB;
            this.resumeMode = 0;
            this.dispatcher.J1(getContext(), this);
            return;
        }
        AbstractC1308g0 abstractC1308g0B = T0.f13457a.b();
        if (abstractC1308g0B.U1()) {
            this._state = objB;
            this.resumeMode = 0;
            abstractC1308g0B.Q1(this);
            return;
        }
        abstractC1308g0B.S1(true);
        try {
            g context = getContext();
            Object objI = H.i(context, this.countOrElement);
            try {
                this.continuation.resumeWith(result);
                E e10 = E.f45250a;
                H.f(context, objI);
                while (abstractC1308g0B.X1()) {
                }
            } catch (Throwable th) {
                H.f(context, objI);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                j(th2);
            } finally {
                abstractC1308g0B.N1(true);
            }
        }
    }

    public final boolean s(Throwable cause) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f32293A;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            A a10 = C2166i.f32299b;
            if (l.c(obj, a10)) {
                if (b.a(f32293A, this, a10, cause)) {
                    return true;
                }
            } else {
                if (obj instanceof Throwable) {
                    return true;
                }
                if (b.a(f32293A, this, obj, null)) {
                    return false;
                }
            }
        }
    }

    public final void t() {
        l();
        C1321n<?> c1321nP = p();
        if (c1321nP != null) {
            c1321nP.u();
        }
    }

    public String toString() {
        return "DispatchedContinuation[" + this.dispatcher + ", " + Q.c(this.continuation) + ']';
    }

    public final Throwable u(InterfaceC1317l<?> continuation) {
        A a10;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f32293A;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            a10 = C2166i.f32299b;
            if (obj != a10) {
                if (obj instanceof Throwable) {
                    if (b.a(f32293A, this, obj, null)) {
                        return (Throwable) obj;
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        } while (!b.a(f32293A, this, a10, continuation));
        return null;
    }

    @Override // p017ae.Z
    public d<T> e() {
        return this;
    }
}
