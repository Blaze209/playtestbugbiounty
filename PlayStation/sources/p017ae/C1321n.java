package p017ae;

import Fc.p;
import androidx.concurrent.futures.b;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.e;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import p082ee.A;
import p082ee.C2165h;
import p082ee.y;
import p262qc.C3142e;
import p262qc.E;
import p352wc.d;
import p352wc.g;

/* JADX INFO: renamed from: ae.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CancellableContinuationImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0011\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u00032\u00060\u0004j\u0002`\u00052\u00020\u0006B\u001d\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0017\u001a\u00020\u00162\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u000fJ\u000f\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u000fJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J!\u0010#\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010\"\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00162\u0006\u0010%\u001a\u00020\tH\u0002¢\u0006\u0004\b&\u0010'J[\u0010/\u001a\u0004\u0018\u00010\u001e\"\u0004\b\u0001\u0010(2\u0006\u0010\"\u001a\u00020)2\u0006\u0010*\u001a\u00028\u00012\u0006\u0010\n\u001a\u00020\t2 \u0010-\u001a\u001c\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u0016\u0018\u00010+2\b\u0010.\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b/\u00100JK\u00102\u001a\u0004\u0018\u000101\"\u0004\b\u0001\u0010(2\u0006\u0010*\u001a\u00028\u00012\b\u0010.\u001a\u0004\u0018\u00010\u001e2 \u0010-\u001a\u001c\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u0016\u0018\u00010+H\u0002¢\u0006\u0004\b2\u00103J\u0019\u00105\u001a\u0002042\b\u0010*\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0016H\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0016H\u0016¢\u0006\u0004\b9\u00108J\u000f\u0010:\u001a\u00020\rH\u0001¢\u0006\u0004\b:\u0010\u000fJ\u0011\u0010;\u001a\u0004\u0018\u00010\u001eH\u0010¢\u0006\u0004\b;\u0010<J!\u0010>\u001a\u00020\u00162\b\u0010=\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0010¢\u0006\u0004\b>\u0010?J\u0019\u0010@\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b@\u0010\u0013J\u0017\u0010A\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\bA\u0010BJ\u001f\u0010D\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020C2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\bD\u0010EJC\u0010G\u001a\u00020\u0016\"\u0004\b\u0001\u0010(2\u001e\u0010-\u001a\u001a\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u00160+2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010F\u001a\u00028\u0001¢\u0006\u0004\bG\u0010HJ\u0017\u0010K\u001a\u00020\u00102\u0006\u0010J\u001a\u00020IH\u0016¢\u0006\u0004\bK\u0010LJ\u0011\u0010M\u001a\u0004\u0018\u00010\u001eH\u0001¢\u0006\u0004\bM\u0010<J\u000f\u0010N\u001a\u00020\u0016H\u0000¢\u0006\u0004\bN\u00108J\u001d\u0010Q\u001a\u00020\u00162\f\u0010P\u001a\b\u0012\u0004\u0012\u00028\u00000OH\u0016¢\u0006\u0004\bQ\u0010!J-\u0010S\u001a\u00020\u00162\u0006\u0010F\u001a\u00028\u00002\u0014\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0016\u0018\u00010RH\u0016¢\u0006\u0004\bS\u0010TJC\u0010U\u001a\u00020\u0016\"\b\b\u0001\u0010(*\u00028\u00002\u0006\u0010F\u001a\u00028\u00012 \u0010-\u001a\u001c\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u0016\u0018\u00010+H\u0016¢\u0006\u0004\bU\u0010VJ#\u0010X\u001a\u00020\u00162\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u00142\u0006\u0010W\u001a\u00020\tH\u0016¢\u0006\u0004\bX\u0010YJ)\u0010[\u001a\u00020\u00162\u0018\u0010\u001f\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u00160Rj\u0002`ZH\u0016¢\u0006\u0004\b[\u0010\\J\u0017\u0010]\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020CH\u0000¢\u0006\u0004\b]\u0010^JI\u0010_\u001a\u00020\u0016\"\u0004\b\u0001\u0010(2\u0006\u0010*\u001a\u00028\u00012\u0006\u0010\n\u001a\u00020\t2\"\b\u0002\u0010-\u001a\u001c\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u0016\u0018\u00010+H\u0000¢\u0006\u0004\b_\u0010`J\u000f\u0010a\u001a\u00020\u0016H\u0000¢\u0006\u0004\ba\u00108JO\u0010b\u001a\u0004\u0018\u00010\u001e\"\b\b\u0001\u0010(*\u00028\u00002\u0006\u0010F\u001a\u00028\u00012\b\u0010.\u001a\u0004\u0018\u00010\u001e2 \u0010-\u001a\u001c\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u0016\u0018\u00010+H\u0016¢\u0006\u0004\bb\u0010cJ\u0017\u0010e\u001a\u00020\u00162\u0006\u0010d\u001a\u00020\u001eH\u0016¢\u0006\u0004\be\u0010!J\u001b\u0010g\u001a\u00020\u0016*\u00020f2\u0006\u0010F\u001a\u00028\u0000H\u0016¢\u0006\u0004\bg\u0010hJ\u001f\u0010i\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00012\b\u0010\"\u001a\u0004\u0018\u00010\u001eH\u0010¢\u0006\u0004\bi\u0010jJ\u001b\u0010k\u001a\u0004\u0018\u00010\u00102\b\u0010\"\u001a\u0004\u0018\u00010\u001eH\u0010¢\u0006\u0004\bk\u0010lJ\u000f\u0010n\u001a\u00020mH\u0016¢\u0006\u0004\bn\u0010oJ\u000f\u0010p\u001a\u00020mH\u0014¢\u0006\u0004\bp\u0010oR \u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b&\u0010q\u001a\u0004\br\u0010sR\u001a\u0010w\u001a\u00020,8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bK\u0010t\u001a\u0004\bu\u0010vR\u0016\u0010y\u001a\u0004\u0018\u00010\u001b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bx\u0010\u001dR\u0014\u0010{\u001a\u00020m8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bz\u0010oR\u0016\u0010\"\u001a\u0004\u0018\u00010\u001e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b|\u0010<R\u0014\u0010~\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b}\u0010\u000fR\u0015\u0010\u0080\u0001\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u007f\u0010\u000fR\u0016\u0010\u0081\u0001\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0081\u0001\u0010\u000fR\u001f\u0010\u0084\u0001\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u00058VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R\r\u0010\u0086\u0001\u001a\u00030\u0085\u00018\u0002X\u0082\u0004R\u0015\u0010\u0088\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u0087\u00018\u0002X\u0082\u0004R\u0015\u0010\u0089\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0087\u00018\u0002X\u0082\u0004¨\u0006\u008a\u0001"}, d2 = {"Lae/n;", "T", "Lae/Z;", "Lae/l;", "Lkotlin/coroutines/jvm/internal/e;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "Lae/Y0;", "Lwc/d;", "delegate", "", "resumeMode", "<init>", "(Lwc/d;I)V", "", "K", "()Z", "", "cause", "t", "(Ljava/lang/Throwable;)Z", "Lee/y;", "segment", "Lqc/E;", "r", "(Lee/y;Ljava/lang/Throwable;)V", "X", "V", "Lae/d0;", "G", "()Lae/d0;", "", "handler", "H", "(Ljava/lang/Object;)V", "state", "L", "(Ljava/lang/Object;Ljava/lang/Object;)V", "mode", "w", "(I)V", "R", "Lae/K0;", "proposedUpdate", "Lkotlin/Function3;", "Lwc/g;", "onCancellation", "idempotent", "U", "(Lae/K0;Ljava/lang/Object;ILFc/p;Ljava/lang/Object;)Ljava/lang/Object;", "Lee/A;", "W", "(Ljava/lang/Object;Ljava/lang/Object;LFc/p;)Lee/A;", "", "n", "(Ljava/lang/Object;)Ljava/lang/Void;", "v", "()V", "F", "P", "k", "()Ljava/lang/Object;", "takenState", "b", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", "s", "N", "(Ljava/lang/Throwable;)V", "Lae/k;", "p", "(Lae/k;Ljava/lang/Throwable;)V", "value", "q", "(LFc/p;Ljava/lang/Throwable;Ljava/lang/Object;)V", "Lae/x0;", "parent", "x", "(Lae/x0;)Ljava/lang/Throwable;", "z", "O", "Lqc/o;", "result", "resumeWith", "Lkotlin/Function1;", "Q", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "d", "(Ljava/lang/Object;LFc/p;)V", "index", "a", "(Lee/y;I)V", "Lkotlinx/coroutines/CompletionHandler;", "m", "(Lkotlin/jvm/functions/Function1;)V", "I", "(Lae/k;)V", "S", "(Ljava/lang/Object;ILFc/p;)V", "u", "h", "(Ljava/lang/Object;Ljava/lang/Object;LFc/p;)Ljava/lang/Object;", "token", "o", "Lae/J;", "i", "(Lae/J;Ljava/lang/Object;)V", "g", "(Ljava/lang/Object;)Ljava/lang/Object;", "f", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "", "toString", "()Ljava/lang/String;", "M", "Lwc/d;", "e", "()Lwc/d;", "Lwc/g;", "getContext", "()Lwc/g;", "context", "y", "parentHandle", "B", "stateDebugRepresentation", "A", "c", "isActive", "J", "isCompleted", "isCancelled", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/e;", "callerFrame", "Lkotlinx/atomicfu/AtomicInt;", "_decisionAndIndex", "Lkotlinx/atomicfu/AtomicRef;", "_state", "_parentHandle", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class C1321n<T> extends Z<T> implements InterfaceC1317l<T>, e, Y0 {
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final d<T> delegate;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final g context;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f13497y = AtomicIntegerFieldUpdater.newUpdater(C1321n.class, "_decisionAndIndex$volatile");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f13498z = AtomicReferenceFieldUpdater.newUpdater(C1321n.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f13496A = AtomicReferenceFieldUpdater.newUpdater(C1321n.class, Object.class, "_parentHandle$volatile");

    /* JADX WARN: Multi-variable type inference failed */
    public C1321n(d<? super T> dVar, int i10) {
        super(i10);
        this.delegate = dVar;
        this.context = dVar.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = C1301d.f13474a;
    }

    private final String B() {
        Object objA = A();
        if (objA instanceof K0) {
            return "Active";
        }
        return objA instanceof C1327q ? "Cancelled" : "Completed";
    }

    private final InterfaceC1302d0 G() {
        InterfaceC1341x0 interfaceC1341x0 = (InterfaceC1341x0) getContext().b(InterfaceC1341x0.INSTANCE);
        if (interfaceC1341x0 == null) {
            return null;
        }
        InterfaceC1302d0 interfaceC1302d0H = B0.h(interfaceC1341x0, false, new r(this), 1, null);
        b.a(f13496A, this, null, interfaceC1302d0H);
        return interfaceC1302d0H;
    }

    private final void H(Object handler) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13498z;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof C1301d) {
                if (b.a(f13498z, this, obj, handler)) {
                    return;
                }
            } else if ((obj instanceof InterfaceC1315k) || (obj instanceof y)) {
                L(handler, obj);
            } else {
                if (obj instanceof A) {
                    A a10 = (A) obj;
                    if (!a10.c()) {
                        L(handler, obj);
                    }
                    if (obj instanceof C1327q) {
                        if (!(obj instanceof A)) {
                            a10 = null;
                        }
                        Throwable th = a10 != null ? a10.cause : null;
                        if (handler instanceof InterfaceC1315k) {
                            p((InterfaceC1315k) handler, th);
                            return;
                        } else {
                            l.e(handler, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                            r((y) handler, th);
                            return;
                        }
                    }
                    return;
                }
                if (obj instanceof CompletedContinuation) {
                    CompletedContinuation completedContinuation = (CompletedContinuation) obj;
                    if (completedContinuation.cancelHandler != null) {
                        L(handler, obj);
                    }
                    if (handler instanceof y) {
                        return;
                    }
                    l.e(handler, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    InterfaceC1315k interfaceC1315k = (InterfaceC1315k) handler;
                    if (completedContinuation.c()) {
                        p(interfaceC1315k, completedContinuation.cancelCause);
                        return;
                    } else {
                        if (b.a(f13498z, this, obj, CompletedContinuation.b(completedContinuation, null, interfaceC1315k, null, null, null, 29, null))) {
                            return;
                        }
                    }
                } else {
                    if (handler instanceof y) {
                        return;
                    }
                    l.e(handler, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    if (b.a(f13498z, this, obj, new CompletedContinuation(obj, (InterfaceC1315k) handler, null, null, null, 28, null))) {
                        return;
                    }
                }
            }
        }
    }

    private final boolean K() {
        if (C1296a0.c(this.resumeMode)) {
            d<T> dVar = this.delegate;
            l.e(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            if (((C2165h) dVar).r()) {
                return true;
            }
        }
        return false;
    }

    private final void L(Object handler, Object state) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + handler + ", already has " + state).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E R(Function1 function1, Throwable th, Object obj, g gVar) {
        function1.invoke(th);
        return E.f45250a;
    }

    public static /* synthetic */ void T(C1321n c1321n, Object obj, int i10, p pVar, int i11, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
        }
        if ((i11 & 4) != 0) {
            pVar = null;
        }
        c1321n.S(obj, i10, pVar);
    }

    private final <R> Object U(K0 state, R proposedUpdate, int resumeMode, p<? super Throwable, ? super R, ? super g, E> onCancellation, Object idempotent) {
        if (proposedUpdate instanceof A) {
            return proposedUpdate;
        }
        if (!C1296a0.b(resumeMode) && idempotent == null) {
            return proposedUpdate;
        }
        if (onCancellation == null && !(state instanceof InterfaceC1315k) && idempotent == null) {
            return proposedUpdate;
        }
        return new CompletedContinuation(proposedUpdate, state instanceof InterfaceC1315k ? (InterfaceC1315k) state : null, onCancellation, idempotent, null, 16, null);
    }

    private final boolean V() {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f13497y;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = i10 >> 29;
            if (i11 != 0) {
                if (i11 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!f13497y.compareAndSet(this, i10, 1073741824 + (536870911 & i10)));
        return true;
    }

    private final <R> A W(R proposedUpdate, Object idempotent, p<? super Throwable, ? super R, ? super g, E> onCancellation) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13498z;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof K0)) {
                if ((obj instanceof CompletedContinuation) && idempotent != null && ((CompletedContinuation) obj).idempotentResume == idempotent) {
                    return C1323o.f13502a;
                }
                return null;
            }
        } while (!b.a(f13498z, this, obj, U((K0) obj, proposedUpdate, this.resumeMode, onCancellation, idempotent)));
        v();
        return C1323o.f13502a;
    }

    private final boolean X() {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f13497y;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = i10 >> 29;
            if (i11 != 0) {
                if (i11 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!f13497y.compareAndSet(this, i10, 536870912 + (536870911 & i10)));
        return true;
    }

    private final Void n(Object proposedUpdate) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + proposedUpdate).toString());
    }

    private final void r(y<?> segment, Throwable cause) {
        int i10 = f13497y.get(this) & 536870911;
        if (i10 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            segment.r(i10, cause, getContext());
        } catch (Throwable th) {
            L.a(getContext(), new B("Exception in invokeOnCancellation handler for " + this, th));
        }
    }

    private final boolean t(Throwable cause) {
        if (!K()) {
            return false;
        }
        d<T> dVar = this.delegate;
        l.e(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((C2165h) dVar).s(cause);
    }

    private final void v() {
        if (K()) {
            return;
        }
        u();
    }

    private final void w(int mode) {
        if (V()) {
            return;
        }
        C1296a0.a(this, mode);
    }

    private final InterfaceC1302d0 y() {
        return (InterfaceC1302d0) f13496A.get(this);
    }

    public final Object A() {
        return f13498z.get(this);
    }

    public void F() {
        InterfaceC1302d0 interfaceC1302d0G = G();
        if (interfaceC1302d0G != null && J()) {
            interfaceC1302d0G.dispose();
            f13496A.set(this, J0.f13440q);
        }
    }

    public final void I(InterfaceC1315k handler) {
        H(handler);
    }

    public boolean J() {
        return !(A() instanceof K0);
    }

    protected String M() {
        return "CancellableContinuation";
    }

    public final void N(Throwable cause) {
        if (t(cause)) {
            return;
        }
        s(cause);
        v();
    }

    public final void O() {
        Throwable thU;
        d<T> dVar = this.delegate;
        C2165h c2165h = dVar instanceof C2165h ? (C2165h) dVar : null;
        if (c2165h == null || (thU = c2165h.u(this)) == null) {
            return;
        }
        u();
        s(thU);
    }

    public final boolean P() {
        Object obj = f13498z.get(this);
        if ((obj instanceof CompletedContinuation) && ((CompletedContinuation) obj).idempotentResume != null) {
            u();
            return false;
        }
        f13497y.set(this, 536870911);
        f13498z.set(this, C1301d.f13474a);
        return true;
    }

    public void Q(T value, final Function1<? super Throwable, E> onCancellation) {
        S(value, this.resumeMode, onCancellation != null ? new p() { // from class: ae.m
            @Override // Fc.p
            public final Object j(Object obj, Object obj2, Object obj3) {
                return C1321n.R(onCancellation, (Throwable) obj, obj2, (g) obj3);
            }
        } : null);
    }

    public final <R> void S(R proposedUpdate, int resumeMode, p<? super Throwable, ? super R, ? super g, E> onCancellation) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13498z;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof K0)) {
                if (obj instanceof C1327q) {
                    C1327q c1327q = (C1327q) obj;
                    if (c1327q.e()) {
                        if (onCancellation != null) {
                            q(onCancellation, c1327q.cause, proposedUpdate);
                            return;
                        }
                        return;
                    }
                }
                n(proposedUpdate);
                throw new C3142e();
            }
        } while (!b.a(f13498z, this, obj, U((K0) obj, proposedUpdate, resumeMode, onCancellation, null)));
        v();
        w(resumeMode);
    }

    @Override // p017ae.Y0
    public void a(y<?> segment, int index) {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f13497y;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            if ((i10 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, ((i10 >> 29) << 29) + index));
        H(segment);
    }

    @Override // p017ae.Z
    public void b(Object takenState, Throwable cause) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13498z;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof K0) {
                throw new IllegalStateException("Not completed");
            }
            if (obj instanceof A) {
                return;
            }
            if (obj instanceof CompletedContinuation) {
                CompletedContinuation completedContinuation = (CompletedContinuation) obj;
                if (completedContinuation.c()) {
                    throw new IllegalStateException("Must be called at most once");
                }
                if (b.a(f13498z, this, obj, CompletedContinuation.b(completedContinuation, null, null, null, null, cause, 15, null))) {
                    completedContinuation.d(this, cause);
                    return;
                }
            } else {
                if (b.a(f13498z, this, obj, new CompletedContinuation(obj, null, null, null, cause, 14, null))) {
                    return;
                }
            }
        }
    }

    @Override // p017ae.InterfaceC1317l
    public boolean c() {
        return A() instanceof K0;
    }

    @Override // p017ae.InterfaceC1317l
    public <R extends T> void d(R value, p<? super Throwable, ? super R, ? super g, E> onCancellation) {
        S(value, this.resumeMode, onCancellation);
    }

    @Override // p017ae.Z
    public final d<T> e() {
        return this.delegate;
    }

    @Override // p017ae.Z
    public Throwable f(Object state) {
        Throwable thF = super.f(state);
        if (thF != null) {
            return thF;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p017ae.Z
    public <T> T g(Object state) {
        return state instanceof CompletedContinuation ? (T) ((CompletedContinuation) state).result : state;
    }

    @Override // kotlin.coroutines.jvm.internal.e
    public e getCallerFrame() {
        d<T> dVar = this.delegate;
        if (dVar instanceof e) {
            return (e) dVar;
        }
        return null;
    }

    @Override // p352wc.d
    public g getContext() {
        return this.context;
    }

    @Override // p017ae.InterfaceC1317l
    public <R extends T> Object h(R value, Object idempotent, p<? super Throwable, ? super R, ? super g, E> onCancellation) {
        return W(value, idempotent, onCancellation);
    }

    @Override // p017ae.InterfaceC1317l
    public void i(J j10, T t10) {
        d<T> dVar = this.delegate;
        C2165h c2165h = dVar instanceof C2165h ? (C2165h) dVar : null;
        T(this, t10, (c2165h != null ? c2165h.dispatcher : null) == j10 ? 4 : this.resumeMode, null, 4, null);
    }

    @Override // p017ae.InterfaceC1317l
    public boolean isCancelled() {
        return A() instanceof C1327q;
    }

    @Override // p017ae.Z
    public Object k() {
        return A();
    }

    @Override // p017ae.InterfaceC1317l
    public void m(Function1<? super Throwable, E> handler) {
        C1325p.c(this, new InterfaceC1315k.a(handler));
    }

    @Override // p017ae.InterfaceC1317l
    public void o(Object token) {
        w(this.resumeMode);
    }

    public final void p(InterfaceC1315k handler, Throwable cause) {
        try {
            handler.a(cause);
        } catch (Throwable th) {
            L.a(getContext(), new B("Exception in invokeOnCancellation handler for " + this, th));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> void q(p<? super Throwable, ? super R, ? super g, E> onCancellation, Throwable cause, R value) {
        try {
            onCancellation.j(cause, value, getContext());
        } catch (Throwable th) {
            L.a(getContext(), new B("Exception in resume onCancellation handler for " + this, th));
        }
    }

    @Override // p352wc.d
    public void resumeWith(Object result) {
        T(this, C.c(result, this), this.resumeMode, null, 4, null);
    }

    public boolean s(Throwable cause) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13498z;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof K0)) {
                return false;
            }
        } while (!b.a(f13498z, this, obj, new C1327q(this, cause, (obj instanceof InterfaceC1315k) || (obj instanceof y))));
        K0 k10 = (K0) obj;
        if (k10 instanceof InterfaceC1315k) {
            p((InterfaceC1315k) obj, cause);
        } else if (k10 instanceof y) {
            r((y) obj, cause);
        }
        v();
        w(this.resumeMode);
        return true;
    }

    public String toString() {
        return M() + '(' + Q.c(this.delegate) + "){" + B() + "}@" + Q.b(this);
    }

    public final void u() {
        InterfaceC1302d0 interfaceC1302d0Y = y();
        if (interfaceC1302d0Y == null) {
            return;
        }
        interfaceC1302d0Y.dispose();
        f13496A.set(this, J0.f13440q);
    }

    public Throwable x(InterfaceC1341x0 parent) {
        return parent.i0();
    }

    public final Object z() {
        InterfaceC1341x0 interfaceC1341x0;
        boolean zK = K();
        if (X()) {
            if (y() == null) {
                G();
            }
            if (zK) {
                O();
            }
            return p367xc.b.e();
        }
        if (zK) {
            O();
        }
        Object objA = A();
        if (objA instanceof A) {
            throw ((A) objA).cause;
        }
        if (!C1296a0.b(this.resumeMode) || (interfaceC1341x0 = (InterfaceC1341x0) getContext().b(InterfaceC1341x0.INSTANCE)) == null || interfaceC1341x0.c()) {
            return g(objA);
        }
        CancellationException cancellationExceptionI0 = interfaceC1341x0.i0();
        b(objA, cancellationExceptionI0);
        throw cancellationExceptionI0;
    }
}
