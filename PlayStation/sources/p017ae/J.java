package p017ae;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p082ee.C2165h;
import p082ee.C2167j;
import p082ee.C2168k;
import p352wc.a;
import p352wc.b;
import p352wc.d;
import p352wc.e;
import p352wc.g;

/* JADX INFO: compiled from: CoroutineDispatcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b&\u0018\u0000 \u001f2\u00020\u00012\u00020\u0002:\u0001 B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u00052\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u0011H&¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017\"\u0004\b\u0000\u0010\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u00020\u00132\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006!"}, d2 = {"Lae/J;", "Lwc/a;", "Lwc/e;", "<init>", "()V", "Lwc/g;", "context", "", "K1", "(Lwc/g;)Z", "", "parallelism", "", "name", "L1", "(ILjava/lang/String;)Lae/J;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "Lqc/E;", "J1", "(Lwc/g;Ljava/lang/Runnable;)V", "T", "Lwc/d;", "continuation", "t", "(Lwc/d;)Lwc/d;", "A", "(Lwc/d;)V", "toString", "()Ljava/lang/String;", "u", "a", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class J extends a implements e {

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: ae.J$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CoroutineDispatcher.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lae/J$a;", "Lwc/b;", "Lwc/e;", "Lae/J;", "<init>", "()V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion extends b<e, J> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final J d(g.b bVar) {
            if (bVar instanceof J) {
                return (J) bVar;
            }
            return null;
        }

        private Companion() {
            super(e.INSTANCE, new Function1() { // from class: ae.I
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return J.Companion.d((g.b) obj);
                }
            });
        }
    }

    public J() {
        super(e.INSTANCE);
    }

    public static /* synthetic */ J M1(J j10, int i10, String str, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: limitedParallelism");
        }
        if ((i11 & 2) != 0) {
            str = null;
        }
        return j10.L1(i10, str);
    }

    @Override // p352wc.e
    public final void A(d<?> continuation) {
        l.e(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        ((C2165h) continuation).t();
    }

    public abstract void J1(g context, Runnable block);

    public boolean K1(g context) {
        return true;
    }

    @Override // p352wc.a, p352wc.g
    public g L0(g.c<?> cVar) {
        return e.a.b(this, cVar);
    }

    public J L1(int parallelism, String name) {
        C2168k.a(parallelism);
        return new C2167j(this, parallelism, name);
    }

    @Override // p352wc.a, wc.g.b, p352wc.g
    public <E extends g.b> E b(g.c<E> cVar) {
        return (E) e.a.a(this, cVar);
    }

    @Override // p352wc.e
    public final <T> d<T> t(d<? super T> continuation) {
        return new C2165h(this, continuation);
    }

    /* JADX INFO: renamed from: toString */
    public String getName() {
        return Q.a(this) + '@' + Q.b(this);
    }
}
