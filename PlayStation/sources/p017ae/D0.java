package p017ae;

import Fc.o;
import com.facebook.react.modules.appstate.AppStateModule;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.h;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.C;
import kotlin.jvm.internal.l;
import p082ee.n;
import p262qc.C3138a;
import p262qc.E;
import p352wc.d;
import p352wc.g;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0006\u0090\u0001\u009d\u0001\u009e\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\t\u001a\u00020\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001b\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u000fH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\"\u0010#J\u001d\u0010$\u001a\u00020\u0014*\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b$\u0010!J\u0019\u0010&\u001a\u00020%2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020(H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020+H\u0002¢\u0006\u0004\b,\u0010-J\u001b\u0010.\u001a\u0004\u0018\u00010\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b.\u0010/J\u0019\u00100\u001a\u00020\u000f2\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b0\u00101J\u001b\u00102\u001a\u0004\u0018\u00010\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b2\u0010/J\u0019\u00103\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\t\u001a\u00020\u0017H\u0002¢\u0006\u0004\b3\u00104J\u001f\u00105\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u000fH\u0002¢\u0006\u0004\b5\u00106J%\u00107\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b7\u00108J#\u00109\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\u00172\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b9\u0010:J*\u0010=\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010<\u001a\u00020;2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0082\u0010¢\u0006\u0004\b=\u0010>J)\u0010@\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010?\u001a\u00020;2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b@\u0010AJ\u0015\u0010C\u001a\u0004\u0018\u00010;*\u00020BH\u0002¢\u0006\u0004\bC\u0010DJ\u0019\u0010F\u001a\u00020E2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\bF\u0010GJ\u0012\u0010H\u001a\u0004\u0018\u00010\nH\u0082@¢\u0006\u0004\bH\u0010IJ\u0019\u0010K\u001a\u00020\u00142\b\u0010J\u001a\u0004\u0018\u00010\u0001H\u0004¢\u0006\u0004\bK\u0010LJ\r\u0010M\u001a\u00020\u0004¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\u0014H\u0014¢\u0006\u0004\bO\u0010PJ\u0011\u0010S\u001a\u00060Qj\u0002`R¢\u0006\u0004\bS\u0010TJ#\u0010V\u001a\u00060Qj\u0002`R*\u00020\u000f2\n\b\u0002\u0010U\u001a\u0004\u0018\u00010EH\u0004¢\u0006\u0004\bV\u0010WJ7\u0010^\u001a\u00020]2\u0006\u0010X\u001a\u00020\u00042\u0006\u0010Y\u001a\u00020\u00042\u0018\u0010\\\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u00140Zj\u0002`[¢\u0006\u0004\b^\u0010_J\u001f\u0010a\u001a\u00020]2\u0006\u0010Y\u001a\u00020\u00042\u0006\u0010`\u001a\u00020+H\u0000¢\u0006\u0004\ba\u0010bJ\u0017\u0010c\u001a\u00020\u00142\u0006\u0010`\u001a\u00020+H\u0000¢\u0006\u0004\bc\u0010-J\u001f\u0010d\u001a\u00020\u00142\u000e\u0010\u001f\u001a\n\u0018\u00010Qj\u0004\u0018\u0001`RH\u0016¢\u0006\u0004\bd\u0010eJ\u000f\u0010f\u001a\u00020EH\u0014¢\u0006\u0004\bf\u0010gJ\u0017\u0010h\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u000fH\u0016¢\u0006\u0004\bh\u0010iJ\u0015\u0010k\u001a\u00020\u00142\u0006\u0010j\u001a\u00020\u0003¢\u0006\u0004\bk\u0010lJ\u0017\u0010m\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u000fH\u0016¢\u0006\u0004\bm\u0010#J\u0017\u0010n\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\bn\u0010#J\u0019\u0010o\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\bo\u0010pJ\u0013\u0010q\u001a\u00060Qj\u0002`RH\u0016¢\u0006\u0004\bq\u0010TJ\u0019\u0010r\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\br\u0010pJ\u001b\u0010s\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\bs\u0010/J\u0015\u0010u\u001a\u00020t2\u0006\u0010<\u001a\u00020\u0002¢\u0006\u0004\bu\u0010vJ\u0017\u0010x\u001a\u00020\u00142\u0006\u0010w\u001a\u00020\u000fH\u0010¢\u0006\u0004\bx\u0010iJ\u0019\u0010y\u001a\u00020\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\by\u0010iJ\u0017\u0010z\u001a\u00020\u00042\u0006\u0010w\u001a\u00020\u000fH\u0014¢\u0006\u0004\bz\u0010#J\u0019\u0010{\u001a\u00020\u00142\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b{\u0010|J\u0019\u0010}\u001a\u00020\u00142\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b}\u0010|J\u000f\u0010~\u001a\u00020EH\u0016¢\u0006\u0004\b~\u0010gJ\u000f\u0010\u007f\u001a\u00020EH\u0007¢\u0006\u0004\b\u007f\u0010gJ\u0011\u0010\u0080\u0001\u001a\u00020EH\u0010¢\u0006\u0005\b\u0080\u0001\u0010gJ\u0014\u0010\u0081\u0001\u001a\u0004\u0018\u00010\nH\u0084@¢\u0006\u0005\b\u0081\u0001\u0010IR\u001e\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u000f*\u0004\u0018\u00010\n8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0082\u0001\u00101R\u0019\u0010\u0087\u0001\u001a\u0007\u0012\u0002\b\u00030\u0084\u00018F¢\u0006\b\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R.\u0010\u008d\u0001\u001a\u0004\u0018\u00010t2\t\u0010\u0088\u0001\u001a\u0004\u0018\u00010t8@@@X\u0080\u000e¢\u0006\u0010\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001\"\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001R\u0016\u0010\u0091\u0001\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0090\u0001\u0010NR\u0013\u0010\u0093\u0001\u001a\u00020\u00048F¢\u0006\u0007\u001a\u0005\b\u0092\u0001\u0010NR\u0016\u0010\u0095\u0001\u001a\u00020\u00048PX\u0090\u0004¢\u0006\u0007\u001a\u0005\b\u0094\u0001\u0010NR\u0016\u0010\u0097\u0001\u001a\u00020\u00048TX\u0094\u0004¢\u0006\u0007\u001a\u0005\b\u0096\u0001\u0010NR\u0016\u0010\u0099\u0001\u001a\u00020\u00048PX\u0090\u0004¢\u0006\u0007\u001a\u0005\b\u0098\u0001\u0010NR\u0015\u0010\u009b\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u009a\u00018\u0002X\u0082\u0004R\u0015\u0010\u009c\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010t0\u009a\u00018\u0002X\u0082\u0004¨\u0006\u009f\u0001"}, d2 = {"Lae/D0;", "Lae/x0;", "Lae/u;", "Lae/L0;", "", AppStateModule.APP_STATE_ACTIVE, "<init>", "(Z)V", "Lae/D0$c;", "state", "", "proposedUpdate", "y", "(Lae/D0$c;Ljava/lang/Object;)Ljava/lang/Object;", "", "", "exceptions", "B", "(Lae/D0$c;Ljava/util/List;)Ljava/lang/Throwable;", "rootCause", "Lqc/E;", "f", "(Ljava/lang/Throwable;Ljava/util/List;)V", "Lae/s0;", "update", "q0", "(Lae/s0;Ljava/lang/Object;)Z", "v", "(Lae/s0;Ljava/lang/Object;)V", "Lae/I0;", "list", "cause", "X", "(Lae/I0;Ljava/lang/Throwable;)V", "r", "(Ljava/lang/Throwable;)Z", "Y", "", "k0", "(Ljava/lang/Object;)I", "Lae/f0;", "d0", "(Lae/f0;)V", "Lae/C0;", "f0", "(Lae/C0;)V", "q", "(Ljava/lang/Object;)Ljava/lang/Object;", "x", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "Q", "F", "(Lae/s0;)Lae/I0;", "r0", "(Lae/s0;Ljava/lang/Throwable;)Z", "s0", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "t0", "(Lae/s0;Ljava/lang/Object;)Ljava/lang/Object;", "Lae/t;", "child", "u0", "(Lae/D0$c;Lae/t;Ljava/lang/Object;)Z", "lastChild", "w", "(Lae/D0$c;Lae/t;Ljava/lang/Object;)V", "Lee/n;", "W", "(Lee/n;)Lae/t;", "", "l0", "(Ljava/lang/Object;)Ljava/lang/String;", "k", "(Lwc/d;)Ljava/lang/Object;", "parent", "N", "(Lae/x0;)V", "start", "()Z", "c0", "()V", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "i0", "()Ljava/util/concurrent/CancellationException;", "message", "n0", "(Ljava/lang/Throwable;Ljava/lang/String;)Ljava/util/concurrent/CancellationException;", "onCancelling", "invokeImmediately", "Lkotlin/Function1;", "Lkotlinx/coroutines/CompletionHandler;", "handler", "Lae/d0;", "e0", "(ZZLkotlin/jvm/functions/Function1;)Lae/d0;", "node", "O", "(ZLae/C0;)Lae/d0;", "g0", "w1", "(Ljava/util/concurrent/CancellationException;)V", "s", "()Ljava/lang/String;", "p", "(Ljava/lang/Throwable;)V", "parentJob", "m0", "(Lae/L0;)V", "u", "l", "n", "(Ljava/lang/Object;)Z", "n1", "R", "U", "Lae/s;", "S", "(Lae/u;)Lae/s;", "exception", "M", "Z", "L", "a0", "(Ljava/lang/Object;)V", "g", "toString", "p0", "V", "j", "z", "exceptionOrNull", "Lwc/g$c;", "getKey", "()Lwc/g$c;", "key", "value", "G", "()Lae/s;", "h0", "(Lae/s;)V", "parentHandle", "H", "()Ljava/lang/Object;", "c", "isActive", "t1", "isCompleted", "E", "onCancelComplete", "P", "isScopedCoroutine", "C", "handlesException", "Lkotlinx/atomicfu/AtomicRef;", "_state", "_parentHandle", "b", "a", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class D0 implements InterfaceC1341x0, InterfaceC1334u, L0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f13417q = AtomicReferenceFieldUpdater.newUpdater(D0.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f13418u = AtomicReferenceFieldUpdater.newUpdater(D0.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: compiled from: JobSupport.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lae/D0$a;", "T", "Lae/n;", "Lwc/d;", "delegate", "Lae/D0;", "job", "<init>", "(Lwc/d;Lae/D0;)V", "Lae/x0;", "parent", "", "x", "(Lae/x0;)Ljava/lang/Throwable;", "", "M", "()Ljava/lang/String;", "B", "Lae/D0;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class a<T> extends C1321n<T> {

        /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
        private final D0 job;

        public a(d<? super T> dVar, D0 d10) {
            super(dVar, 1);
            this.job = d10;
        }

        @Override // p017ae.C1321n
        protected String M() {
            return "AwaitContinuation";
        }

        @Override // p017ae.C1321n
        public Throwable x(InterfaceC1341x0 parent) {
            Throwable thF;
            Object objH = this.job.H();
            if (!(objH instanceof c) || (thF = ((c) objH).f()) == null) {
                return objH instanceof A ? ((A) objH).cause : parent.i0();
            }
            return thF;
        }
    }

    /* JADX INFO: compiled from: JobSupport.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lae/D0$b;", "Lae/C0;", "Lae/D0;", "parent", "Lae/D0$c;", "state", "Lae/t;", "child", "", "proposedUpdate", "<init>", "(Lae/D0;Lae/D0$c;Lae/t;Ljava/lang/Object;)V", "", "cause", "Lqc/E;", "w", "(Ljava/lang/Throwable;)V", "x", "Lae/D0;", "y", "Lae/D0$c;", "z", "Lae/t;", "A", "Ljava/lang/Object;", "", "v", "()Z", "onCancelling", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class b extends C0 {

        /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
        private final Object proposedUpdate;

        /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
        private final D0 parent;

        /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
        private final c state;

        /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
        private final C1332t child;

        public b(D0 d10, c cVar, C1332t c1332t, Object obj) {
            this.parent = d10;
            this.state = cVar;
            this.child = c1332t;
            this.proposedUpdate = obj;
        }

        @Override // p017ae.C0
        public boolean v() {
            return false;
        }

        @Override // p017ae.C0
        public void w(Throwable cause) {
            this.parent.w(this.state, this.child, this.proposedUpdate);
        }
    }

    /* JADX INFO: compiled from: JobSupport.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u0003B!\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR(\u0010#\u001a\u0004\u0018\u00010\u00012\b\u0010\u001e\u001a\u0004\u0018\u00010\u00018B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R(\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b(\u0010)\"\u0004\b*\u0010\u0016R\u0011\u0010,\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b+\u0010%R\u0011\u0010.\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b-\u0010%R\u0014\u00100\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u0010%R\u000b\u00102\u001a\u0002018\u0002X\u0082\u0004R\u0013\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b038\u0002X\u0082\u0004R\u0013\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001038\u0002X\u0082\u0004¨\u00066"}, d2 = {"Lae/D0$c;", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "Lae/s0;", "Lae/I0;", "list", "", "isCompleting", "", "rootCause", "<init>", "(Lae/I0;ZLjava/lang/Throwable;)V", "Ljava/util/ArrayList;", "d", "()Ljava/util/ArrayList;", "proposedException", "", "m", "(Ljava/lang/Throwable;)Ljava/util/List;", "exception", "Lqc/E;", "b", "(Ljava/lang/Throwable;)V", "", "toString", "()Ljava/lang/String;", "q", "Lae/I0;", "a", "()Lae/I0;", "value", "e", "()Ljava/lang/Object;", "o", "(Ljava/lang/Object;)V", "exceptionsHolder", "k", "()Z", "n", "(Z)V", "f", "()Ljava/lang/Throwable;", "p", "l", "isSealed", "j", "isCancelling", "c", "isActive", "Lkotlinx/atomicfu/AtomicBoolean;", "_isCompleting", "Lkotlinx/atomicfu/AtomicRef;", "_rootCause", "_exceptionsHolder", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class c implements InterfaceC1331s0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final /* synthetic */ AtomicIntegerFieldUpdater f13424u = AtomicIntegerFieldUpdater.newUpdater(c.class, "_isCompleting$volatile");

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private static final /* synthetic */ AtomicReferenceFieldUpdater f13425v = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_rootCause$volatile");

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private static final /* synthetic */ AtomicReferenceFieldUpdater f13426w = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_exceptionsHolder$volatile");
        private volatile /* synthetic */ Object _exceptionsHolder$volatile;
        private volatile /* synthetic */ int _isCompleting$volatile;
        private volatile /* synthetic */ Object _rootCause$volatile;

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private final I0 list;

        public c(I0 i10, boolean z10, Throwable th) {
            this.list = i10;
            this._isCompleting$volatile = z10 ? 1 : 0;
            this._rootCause$volatile = th;
        }

        private final ArrayList<Throwable> d() {
            return new ArrayList<>(4);
        }

        private final Object e() {
            return f13426w.get(this);
        }

        private final void o(Object obj) {
            f13426w.set(this, obj);
        }

        @Override // p017ae.InterfaceC1331s0
        /* JADX INFO: renamed from: a, reason: from getter */
        public I0 getList() {
            return this.list;
        }

        public final void b(Throwable exception) {
            Throwable thF = f();
            if (thF == null) {
                p(exception);
                return;
            }
            if (exception == thF) {
                return;
            }
            Object objE = e();
            if (objE == null) {
                o(exception);
                return;
            }
            if (objE instanceof Throwable) {
                if (exception == objE) {
                    return;
                }
                ArrayList<Throwable> arrayListD = d();
                arrayListD.add(objE);
                arrayListD.add(exception);
                o(arrayListD);
                return;
            }
            if (objE instanceof ArrayList) {
                ((ArrayList) objE).add(exception);
                return;
            }
            throw new IllegalStateException(("State is " + objE).toString());
        }

        @Override // p017ae.InterfaceC1331s0
        /* JADX INFO: renamed from: c */
        public boolean getIsActive() {
            return f() == null;
        }

        public final Throwable f() {
            return (Throwable) f13425v.get(this);
        }

        public final boolean j() {
            return f() != null;
        }

        public final boolean k() {
            return f13424u.get(this) != 0;
        }

        public final boolean l() {
            return e() == E0.f13432e;
        }

        public final List<Throwable> m(Throwable proposedException) {
            ArrayList<Throwable> arrayListD;
            Object objE = e();
            if (objE == null) {
                arrayListD = d();
            } else if (objE instanceof Throwable) {
                ArrayList<Throwable> arrayListD2 = d();
                arrayListD2.add(objE);
                arrayListD = arrayListD2;
            } else {
                if (!(objE instanceof ArrayList)) {
                    throw new IllegalStateException(("State is " + objE).toString());
                }
                arrayListD = (ArrayList) objE;
            }
            Throwable thF = f();
            if (thF != null) {
                arrayListD.add(0, thF);
            }
            if (proposedException != null && !l.c(proposedException, thF)) {
                arrayListD.add(proposedException);
            }
            o(E0.f13432e);
            return arrayListD;
        }

        public final void n(boolean z10) {
            f13424u.set(this, z10 ? 1 : 0);
        }

        public final void p(Throwable th) {
            f13425v.set(this, th);
        }

        public String toString() {
            return "Finishing[cancelling=" + j() + ", completing=" + k() + ", rootCause=" + f() + ", exceptions=" + e() + ", list=" + getList() + ']';
        }
    }

    public D0(boolean z10) {
        this._state$volatile = z10 ? E0.f13434g : E0.f13433f;
    }

    private final Throwable B(c state, List<? extends Throwable> exceptions) {
        Object obj = null;
        if (exceptions.isEmpty()) {
            if (state.j()) {
                return new C1343y0(s(), null, this);
            }
            return null;
        }
        for (Object obj2 : exceptions) {
            if (!(((Throwable) obj2) instanceof CancellationException)) {
                obj = obj2;
                break;
            }
        }
        Throwable th = (Throwable) obj;
        return th != null ? th : exceptions.get(0);
    }

    private final I0 F(InterfaceC1331s0 state) {
        I0 list = state.getList();
        if (list != null) {
            return list;
        }
        if (state instanceof C1306f0) {
            return new I0();
        }
        if (state instanceof C0) {
            f0((C0) state);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + state).toString());
    }

    private final Object Q(Object cause) throws Throwable {
        Throwable thX = null;
        while (true) {
            Object objH = H();
            if (objH instanceof c) {
                synchronized (objH) {
                    if (((c) objH).l()) {
                        return E0.f13431d;
                    }
                    boolean zJ = ((c) objH).j();
                    if (cause != null || !zJ) {
                        if (thX == null) {
                            thX = x(cause);
                        }
                        ((c) objH).b(thX);
                    }
                    Throwable thF = zJ ? null : ((c) objH).f();
                    if (thF != null) {
                        X(((c) objH).getList(), thF);
                    }
                    return E0.f13428a;
                }
            }
            if (!(objH instanceof InterfaceC1331s0)) {
                return E0.f13431d;
            }
            if (thX == null) {
                thX = x(cause);
            }
            InterfaceC1331s0 interfaceC1331s0 = (InterfaceC1331s0) objH;
            if (!interfaceC1331s0.getIsActive()) {
                Object objS0 = s0(objH, new A(thX, false, 2, null));
                if (objS0 == E0.f13428a) {
                    throw new IllegalStateException(("Cannot happen in " + objH).toString());
                }
                if (objS0 != E0.f13430c) {
                    return objS0;
                }
            } else if (r0(interfaceC1331s0, thX)) {
                return E0.f13428a;
            }
        }
    }

    private final C1332t W(n nVar) {
        while (nVar.q()) {
            nVar = nVar.m();
        }
        while (true) {
            nVar = nVar.l();
            if (!nVar.q()) {
                if (nVar instanceof C1332t) {
                    return (C1332t) nVar;
                }
                if (nVar instanceof I0) {
                    return null;
                }
            }
        }
    }

    private final void X(I0 list, Throwable cause) throws Throwable {
        Z(cause);
        list.g(4);
        Object objK = list.k();
        l.e(objK, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        B b10 = null;
        for (n nVarL = (n) objK; !l.c(nVarL, list); nVarL = nVarL.l()) {
            if ((nVarL instanceof C0) && ((C0) nVarL).v()) {
                try {
                    ((C0) nVarL).w(cause);
                } catch (Throwable th) {
                    if (b10 != null) {
                        C3138a.a(b10, th);
                    } else {
                        b10 = new B("Exception in completion handler " + nVarL + " for " + this, th);
                        E e10 = E.f45250a;
                    }
                }
            }
        }
        if (b10 != null) {
            M(b10);
        }
        r(cause);
    }

    private final void Y(I0 i10, Throwable th) throws Throwable {
        i10.g(1);
        Object objK = i10.k();
        l.e(objK, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        B b10 = null;
        for (n nVarL = (n) objK; !l.c(nVarL, i10); nVarL = nVarL.l()) {
            if (nVarL instanceof C0) {
                try {
                    ((C0) nVarL).w(th);
                } catch (Throwable th2) {
                    if (b10 != null) {
                        C3138a.a(b10, th2);
                    } else {
                        b10 = new B("Exception in completion handler " + nVarL + " for " + this, th2);
                        E e10 = E.f45250a;
                    }
                }
            }
        }
        if (b10 != null) {
            M(b10);
        }
    }

    private final void d0(C1306f0 state) {
        I0 i10 = new I0();
        Object c1329r0 = i10;
        if (!state.getIsActive()) {
            c1329r0 = new C1329r0(i10);
        }
        androidx.concurrent.futures.b.a(f13417q, this, state, c1329r0);
    }

    private final void f(Throwable rootCause, List<? extends Throwable> exceptions) {
        if (exceptions.size() <= 1) {
            return;
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(exceptions.size()));
        for (Throwable th : exceptions) {
            if (th != rootCause && th != rootCause && !(th instanceof CancellationException) && setNewSetFromMap.add(th)) {
                C3138a.a(rootCause, th);
            }
        }
    }

    private final void f0(C0 state) {
        state.f(new I0());
        androidx.concurrent.futures.b.a(f13417q, this, state, state.l());
    }

    private final Object k(d<Object> dVar) {
        a aVar = new a(p367xc.b.c(dVar), this);
        aVar.F();
        C1325p.a(aVar, B0.h(this, false, new M0(aVar), 1, null));
        Object objZ = aVar.z();
        if (objZ == p367xc.b.e()) {
            h.c(dVar);
        }
        return objZ;
    }

    private final int k0(Object state) {
        if (state instanceof C1306f0) {
            if (((C1306f0) state).getIsActive()) {
                return 0;
            }
            if (!androidx.concurrent.futures.b.a(f13417q, this, state, E0.f13434g)) {
                return -1;
            }
            c0();
            return 1;
        }
        if (!(state instanceof C1329r0)) {
            return 0;
        }
        if (!androidx.concurrent.futures.b.a(f13417q, this, state, ((C1329r0) state).getList())) {
            return -1;
        }
        c0();
        return 1;
    }

    private final String l0(Object state) {
        if (!(state instanceof c)) {
            if (state instanceof InterfaceC1331s0) {
                return ((InterfaceC1331s0) state).getIsActive() ? "Active" : "New";
            }
            return state instanceof A ? "Cancelled" : "Completed";
        }
        c cVar = (c) state;
        if (cVar.j()) {
            return "Cancelling";
        }
        return cVar.k() ? "Completing" : "Active";
    }

    public static /* synthetic */ CancellationException o0(D0 d10, Throwable th, String str, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
        }
        if ((i10 & 1) != 0) {
            str = null;
        }
        return d10.n0(th, str);
    }

    private final Object q(Object cause) {
        Object objS0;
        do {
            Object objH = H();
            if (!(objH instanceof InterfaceC1331s0) || ((objH instanceof c) && ((c) objH).k())) {
                return E0.f13428a;
            }
            objS0 = s0(objH, new A(x(cause), false, 2, null));
        } while (objS0 == E0.f13430c);
        return objS0;
    }

    private final boolean q0(InterfaceC1331s0 state, Object update) throws Throwable {
        if (!androidx.concurrent.futures.b.a(f13417q, this, state, E0.g(update))) {
            return false;
        }
        Z(null);
        a0(update);
        v(state, update);
        return true;
    }

    private final boolean r(Throwable cause) {
        if (P()) {
            return true;
        }
        boolean z10 = cause instanceof CancellationException;
        InterfaceC1330s interfaceC1330sG = G();
        if (interfaceC1330sG == null || interfaceC1330sG == J0.f13440q) {
            return z10;
        }
        return interfaceC1330sG.b(cause) || z10;
    }

    private final boolean r0(InterfaceC1331s0 state, Throwable rootCause) throws Throwable {
        I0 i0F = F(state);
        if (i0F == null) {
            return false;
        }
        if (!androidx.concurrent.futures.b.a(f13417q, this, state, new c(i0F, false, rootCause))) {
            return false;
        }
        X(i0F, rootCause);
        return true;
    }

    private final Object s0(Object state, Object proposedUpdate) {
        if (!(state instanceof InterfaceC1331s0)) {
            return E0.f13428a;
        }
        if ((!(state instanceof C1306f0) && !(state instanceof C0)) || (state instanceof C1332t) || (proposedUpdate instanceof A)) {
            return t0((InterfaceC1331s0) state, proposedUpdate);
        }
        return q0((InterfaceC1331s0) state, proposedUpdate) ? proposedUpdate : E0.f13430c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v2 */
    private final Object t0(InterfaceC1331s0 state, Object proposedUpdate) throws Throwable {
        I0 i0F = F(state);
        if (i0F == null) {
            return E0.f13430c;
        }
        c cVar = state instanceof c ? (c) state : null;
        if (cVar == null) {
            cVar = new c(i0F, false, null);
        }
        C c10 = new C();
        synchronized (cVar) {
            if (cVar.k()) {
                return E0.f13428a;
            }
            cVar.n(true);
            if (cVar != state && !androidx.concurrent.futures.b.a(f13417q, this, state, cVar)) {
                return E0.f13430c;
            }
            boolean zJ = cVar.j();
            A a10 = proposedUpdate instanceof A ? (A) proposedUpdate : null;
            if (a10 != null) {
                cVar.b(a10.cause);
            }
            ?? F10 = zJ ? 0 : cVar.f();
            c10.f38641q = F10;
            E e10 = E.f45250a;
            if (F10 != 0) {
                X(i0F, F10);
            }
            C1332t c1332tW = W(i0F);
            if (c1332tW != null && u0(cVar, c1332tW, proposedUpdate)) {
                return E0.f13429b;
            }
            i0F.g(2);
            C1332t c1332tW2 = W(i0F);
            return (c1332tW2 == null || !u0(cVar, c1332tW2, proposedUpdate)) ? y(cVar, proposedUpdate) : E0.f13429b;
        }
    }

    private final boolean u0(c state, C1332t child, Object proposedUpdate) {
        while (A0.g(child.childJob, false, new b(this, state, child, proposedUpdate)) == J0.f13440q) {
            child = W(child);
            if (child == null) {
                return false;
            }
        }
        return true;
    }

    private final void v(InterfaceC1331s0 state, Object update) throws Throwable {
        InterfaceC1330s interfaceC1330sG = G();
        if (interfaceC1330sG != null) {
            interfaceC1330sG.dispose();
            h0(J0.f13440q);
        }
        A a10 = update instanceof A ? (A) update : null;
        Throwable th = a10 != null ? a10.cause : null;
        if (!(state instanceof C0)) {
            I0 list = state.getList();
            if (list != null) {
                Y(list, th);
                return;
            }
            return;
        }
        try {
            ((C0) state).w(th);
        } catch (Throwable th2) {
            M(new B("Exception in completion handler " + state + " for " + this, th2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w(c state, C1332t lastChild, Object proposedUpdate) {
        C1332t c1332tW = W(lastChild);
        if (c1332tW == null || !u0(state, c1332tW, proposedUpdate)) {
            state.getList().g(2);
            C1332t c1332tW2 = W(lastChild);
            if (c1332tW2 == null || !u0(state, c1332tW2, proposedUpdate)) {
                g(y(state, proposedUpdate));
            }
        }
    }

    private final Throwable x(Object cause) {
        if (cause == null ? true : cause instanceof Throwable) {
            Throwable th = (Throwable) cause;
            return th == null ? new C1343y0(s(), null, this) : th;
        }
        l.e(cause, "null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        return ((L0) cause).n1();
    }

    private final Object y(c state, Object proposedUpdate) throws Throwable {
        boolean zJ;
        Throwable thB;
        A a10 = proposedUpdate instanceof A ? (A) proposedUpdate : null;
        Throwable th = a10 != null ? a10.cause : null;
        synchronized (state) {
            zJ = state.j();
            List<Throwable> listM = state.m(th);
            thB = B(state, listM);
            if (thB != null) {
                f(thB, listM);
            }
        }
        if (thB != null && thB != th) {
            proposedUpdate = new A(thB, false, 2, null);
        }
        if (thB != null && (r(thB) || L(thB))) {
            l.e(proposedUpdate, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            ((A) proposedUpdate).c();
        }
        if (!zJ) {
            Z(thB);
        }
        a0(proposedUpdate);
        androidx.concurrent.futures.b.a(f13417q, this, state, E0.g(proposedUpdate));
        v(state, proposedUpdate);
        return proposedUpdate;
    }

    private final Throwable z(Object obj) {
        A a10 = obj instanceof A ? (A) obj : null;
        if (a10 != null) {
            return a10.cause;
        }
        return null;
    }

    /* JADX INFO: renamed from: C */
    public boolean getHandlesException() {
        return true;
    }

    public boolean E() {
        return false;
    }

    public final InterfaceC1330s G() {
        return (InterfaceC1330s) f13418u.get(this);
    }

    public final Object H() {
        return f13417q.get(this);
    }

    @Override // p352wc.g
    public <R> R I(R r10, o<? super R, ? super g.b, ? extends R> oVar) {
        return (R) InterfaceC1341x0.a.b(this, r10, oVar);
    }

    protected boolean L(Throwable exception) {
        return false;
    }

    @Override // p352wc.g
    public g L0(g.c<?> cVar) {
        return InterfaceC1341x0.a.d(this, cVar);
    }

    protected final void N(InterfaceC1341x0 parent) {
        if (parent == null) {
            h0(J0.f13440q);
            return;
        }
        parent.start();
        InterfaceC1330s interfaceC1330sS = parent.S(this);
        h0(interfaceC1330sS);
        if (t1()) {
            interfaceC1330sS.dispose();
            h0(J0.f13440q);
        }
    }

    public final InterfaceC1302d0 O(boolean invokeImmediately, C0 node) {
        boolean z10;
        boolean zD;
        node.x(this);
        while (true) {
            Object objH = H();
            z10 = true;
            if (!(objH instanceof C1306f0)) {
                if (!(objH instanceof InterfaceC1331s0)) {
                    z10 = false;
                    break;
                }
                InterfaceC1331s0 interfaceC1331s0 = (InterfaceC1331s0) objH;
                I0 list = interfaceC1331s0.getList();
                if (list == null) {
                    l.e(objH, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    f0((C0) objH);
                } else {
                    if (node.v()) {
                        c cVar = interfaceC1331s0 instanceof c ? (c) interfaceC1331s0 : null;
                        Throwable thF = cVar != null ? cVar.f() : null;
                        if (thF != null) {
                            if (invokeImmediately) {
                                node.w(thF);
                            }
                            return J0.f13440q;
                        }
                        zD = list.d(node, 5);
                    } else {
                        zD = list.d(node, 1);
                    }
                    if (zD) {
                        break;
                    }
                }
            } else {
                C1306f0 c1306f0 = (C1306f0) objH;
                if (!c1306f0.getIsActive()) {
                    d0(c1306f0);
                } else if (androidx.concurrent.futures.b.a(f13417q, this, objH, node)) {
                    break;
                }
            }
        }
        if (z10) {
            return node;
        }
        if (invokeImmediately) {
            Object objH2 = H();
            A a10 = objH2 instanceof A ? (A) objH2 : null;
            node.w(a10 != null ? a10.cause : null);
        }
        return J0.f13440q;
    }

    protected boolean P() {
        return false;
    }

    public final boolean R(Object proposedUpdate) {
        Object objS0;
        do {
            objS0 = s0(H(), proposedUpdate);
            if (objS0 == E0.f13428a) {
                return false;
            }
            if (objS0 == E0.f13429b) {
                return true;
            }
        } while (objS0 == E0.f13430c);
        g(objS0);
        return true;
    }

    @Override // p017ae.InterfaceC1341x0
    public final InterfaceC1330s S(InterfaceC1334u child) {
        C1332t c1332t = new C1332t(child);
        c1332t.x(this);
        while (true) {
            Object objH = H();
            if (objH instanceof C1306f0) {
                C1306f0 c1306f0 = (C1306f0) objH;
                if (!c1306f0.getIsActive()) {
                    d0(c1306f0);
                } else if (androidx.concurrent.futures.b.a(f13417q, this, objH, c1332t)) {
                    break;
                }
            } else {
                Throwable thF = null;
                if (!(objH instanceof InterfaceC1331s0)) {
                    Object objH2 = H();
                    A a10 = objH2 instanceof A ? (A) objH2 : null;
                    c1332t.w(a10 != null ? a10.cause : null);
                    return J0.f13440q;
                }
                I0 list = ((InterfaceC1331s0) objH).getList();
                if (list != null) {
                    if (!list.d(c1332t, 7)) {
                        boolean zD = list.d(c1332t, 3);
                        Object objH3 = H();
                        if (objH3 instanceof c) {
                            thF = ((c) objH3).f();
                        } else {
                            A a11 = objH3 instanceof A ? (A) objH3 : null;
                            if (a11 != null) {
                                thF = a11.cause;
                            }
                        }
                        c1332t.w(thF);
                        if (zD) {
                            break;
                        }
                        return J0.f13440q;
                    }
                    break;
                }
                l.e(objH, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                f0((C0) objH);
            }
        }
        return c1332t;
    }

    public final Object U(Object proposedUpdate) {
        Object objS0;
        do {
            objS0 = s0(H(), proposedUpdate);
            if (objS0 == E0.f13428a) {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + proposedUpdate, z(proposedUpdate));
            }
        } while (objS0 == E0.f13430c);
        return objS0;
    }

    public String V() {
        return Q.a(this);
    }

    @Override // wc.g.b, p352wc.g
    public <E extends g.b> E b(g.c<E> cVar) {
        return (E) InterfaceC1341x0.a.c(this, cVar);
    }

    @Override // p017ae.InterfaceC1341x0
    public boolean c() {
        Object objH = H();
        return (objH instanceof InterfaceC1331s0) && ((InterfaceC1331s0) objH).getIsActive();
    }

    @Override // p017ae.InterfaceC1341x0
    public final InterfaceC1302d0 e0(boolean onCancelling, boolean invokeImmediately, Function1<? super Throwable, E> handler) {
        return O(invokeImmediately, onCancelling ? new C1337v0(handler) : new C1339w0(handler));
    }

    public final void g0(C0 node) {
        Object objH;
        do {
            objH = H();
            if (!(objH instanceof C0)) {
                if (!(objH instanceof InterfaceC1331s0) || ((InterfaceC1331s0) objH).getList() == null) {
                    return;
                }
                node.r();
                return;
            }
            if (objH != node) {
                return;
            }
        } while (!androidx.concurrent.futures.b.a(f13417q, this, objH, E0.f13434g));
    }

    @Override // wc.g.b
    public final g.c<?> getKey() {
        return InterfaceC1341x0.INSTANCE;
    }

    public final void h0(InterfaceC1330s interfaceC1330s) {
        f13418u.set(this, interfaceC1330s);
    }

    @Override // p017ae.InterfaceC1341x0
    public final CancellationException i0() {
        Object objH = H();
        if (!(objH instanceof c)) {
            if (objH instanceof InterfaceC1331s0) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (objH instanceof A) {
                return o0(this, ((A) objH).cause, null, 1, null);
            }
            return new C1343y0(Q.a(this) + " has completed normally", null, this);
        }
        Throwable thF = ((c) objH).f();
        if (thF != null) {
            CancellationException cancellationExceptionN0 = n0(thF, Q.a(this) + " is cancelling");
            if (cancellationExceptionN0 != null) {
                return cancellationExceptionN0;
            }
        }
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    protected final Object j(d<Object> dVar) throws Throwable {
        Object objH;
        do {
            objH = H();
            if (!(objH instanceof InterfaceC1331s0)) {
                if (objH instanceof A) {
                    throw ((A) objH).cause;
                }
                return E0.h(objH);
            }
        } while (k0(objH) < 0);
        return k(dVar);
    }

    @Override // p352wc.g
    public g j0(g gVar) {
        return InterfaceC1341x0.a.e(this, gVar);
    }

    public final boolean l(Throwable cause) {
        return n(cause);
    }

    @Override // p017ae.InterfaceC1334u
    public final void m0(L0 parentJob) throws Throwable {
        n(parentJob);
    }

    public final boolean n(Object cause) throws Throwable {
        Object objQ = E0.f13428a;
        if (E() && (objQ = q(cause)) == E0.f13429b) {
            return true;
        }
        if (objQ == E0.f13428a) {
            objQ = Q(cause);
        }
        if (objQ == E0.f13428a || objQ == E0.f13429b) {
            return true;
        }
        if (objQ == E0.f13431d) {
            return false;
        }
        g(objQ);
        return true;
    }

    protected final CancellationException n0(Throwable th, String str) {
        CancellationException c1343y0 = th instanceof CancellationException ? (CancellationException) th : null;
        if (c1343y0 == null) {
            if (str == null) {
                str = s();
            }
            c1343y0 = new C1343y0(str, th, this);
        }
        return c1343y0;
    }

    @Override // p017ae.L0
    public CancellationException n1() {
        Throwable thF;
        Object objH = H();
        if (objH instanceof c) {
            thF = ((c) objH).f();
        } else if (objH instanceof A) {
            thF = ((A) objH).cause;
        } else {
            if (objH instanceof InterfaceC1331s0) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objH).toString());
            }
            thF = null;
        }
        CancellationException cancellationException = thF instanceof CancellationException ? (CancellationException) thF : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        return new C1343y0("Parent job is " + l0(objH), thF, this);
    }

    public void p(Throwable cause) throws Throwable {
        n(cause);
    }

    public final String p0() {
        return V() + '{' + l0(H()) + '}';
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String s() {
        return "Job was cancelled";
    }

    @Override // p017ae.InterfaceC1341x0
    public final boolean start() {
        int iK0;
        do {
            iK0 = k0(H());
            if (iK0 == 0) {
                return false;
            }
        } while (iK0 != 1);
        return true;
    }

    @Override // p017ae.InterfaceC1341x0
    public final boolean t1() {
        return !(H() instanceof InterfaceC1331s0);
    }

    public String toString() {
        return p0() + '@' + Q.b(this);
    }

    public boolean u(Throwable cause) {
        if (cause instanceof CancellationException) {
            return true;
        }
        return n(cause) && getHandlesException();
    }

    @Override // p017ae.InterfaceC1341x0
    public void w1(CancellationException cause) throws Throwable {
        if (cause == null) {
            cause = new C1343y0(s(), null, this);
        }
        p(cause);
    }

    protected void c0() {
    }

    public void M(Throwable exception) throws Throwable {
        throw exception;
    }

    protected void Z(Throwable cause) {
    }

    protected void a0(Object state) {
    }

    protected void g(Object state) {
    }
}
