package p082ee;

import androidx.concurrent.futures.b;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p082ee.AbstractC2159b;

/* JADX INFO: renamed from: ee.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConcurrentLinkedList.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u00020\u0002B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\fR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0013\u001a\u0004\u0018\u00018\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00028\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\u0017\u001a\u0004\u0018\u00018\u00008F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\u001a\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0003\u001a\u0004\u0018\u00018\u00008F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0012R\u0014\u0010\u001d\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0019R\u0013\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u001e8\u0002X\u0082\u0004R\u0013\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u001e8\u0002X\u0082\u0004¨\u0006!"}, d2 = {"Lee/b;", "N", "", "prev", "<init>", "(Lee/b;)V", "value", "", "n", "(Lee/b;)Z", "Lqc/E;", "c", "()V", "m", "g", "()Ljava/lang/Object;", "nextOrClosed", "d", "()Lee/b;", "aliveSegmentLeft", "e", "aliveSegmentRight", "f", "next", "l", "()Z", "isTail", "h", "k", "isRemoved", "Lkotlinx/atomicfu/AtomicRef;", "_next", "_prev", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class AbstractC2159b<N extends AbstractC2159b<N>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f32288a = AtomicReferenceFieldUpdater.newUpdater(AbstractC2159b.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f32289b = AtomicReferenceFieldUpdater.newUpdater(AbstractC2159b.class, Object.class, "_prev$volatile");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    public AbstractC2159b(N n10) {
        this._prev$volatile = n10;
    }

    private final N d() {
        N n10 = (N) h();
        while (n10 != null && n10.k()) {
            n10 = (N) f32289b.get(n10);
        }
        return n10;
    }

    private final N e() {
        AbstractC2159b abstractC2159bF;
        N n10 = (N) f();
        l.d(n10);
        while (n10.k() && (abstractC2159bF = n10.f()) != null) {
            n10 = (N) abstractC2159bF;
        }
        return n10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object g() {
        return f32288a.get(this);
    }

    public final void c() {
        f32289b.set(this, null);
    }

    public final N f() {
        Object objG = g();
        if (objG == C2158a.f32287a) {
            return null;
        }
        return (N) objG;
    }

    public final N h() {
        return (N) f32289b.get(this);
    }

    public abstract boolean k();

    public final boolean l() {
        return f() == null;
    }

    public final void m() {
        Object obj;
        if (l()) {
            return;
        }
        while (true) {
            AbstractC2159b abstractC2159bD = d();
            AbstractC2159b abstractC2159bE = e();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f32289b;
            do {
                obj = atomicReferenceFieldUpdater.get(abstractC2159bE);
            } while (!b.a(atomicReferenceFieldUpdater, abstractC2159bE, obj, ((AbstractC2159b) obj) == null ? null : abstractC2159bD));
            if (abstractC2159bD != null) {
                f32288a.set(abstractC2159bD, abstractC2159bE);
            }
            if (!abstractC2159bE.k() || abstractC2159bE.l()) {
                if (abstractC2159bD == null || !abstractC2159bD.k()) {
                    return;
                }
            }
        }
    }

    public final boolean n(N value) {
        return b.a(f32288a, this, null, value);
    }
}
