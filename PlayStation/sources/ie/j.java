package ie;

import Fc.o;
import Fc.p;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.internal.C2926j;
import p017ae.C1321n;
import p017ae.C1325p;
import p017ae.InterfaceC1317l;
import p017ae.Y0;
import p082ee.C2158a;
import p082ee.y;
import p082ee.z;
import p262qc.E;

/* JADX INFO: compiled from: Semaphore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0010\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u0010*\u00020\u0001H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0010¢\u0006\u0004\b\u0017\u0010\u0014J\u0010\u0010\u0018\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\u0018\u0010\tJ\u001d\u0010\u001a\u001a\u00020\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0019H\u0005¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0007¢\u0006\u0004\b\u001c\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001dR,\u0010#\u001a\u001a\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00070\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0011\u0010%\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b$\u0010\u000bR\u0011\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&8\u0002X\u0082\u0004R\u000b\u0010*\u001a\u00020)8\u0002X\u0082\u0004R\u0011\u0010+\u001a\b\u0012\u0004\u0012\u00020'0&8\u0002X\u0082\u0004R\u000b\u0010,\u001a\u00020)8\u0002X\u0082\u0004R\u000b\u0010.\u001a\u00020-8\u0002X\u0082\u0004¨\u0006/"}, d2 = {"Lie/j;", "", "", "permits", "acquiredPermits", "<init>", "(II)V", "Lqc/E;", "g", "(Lwc/d;)Ljava/lang/Object;", "j", "()I", "i", "()V", "Lae/Y0;", "waiter", "", "h", "(Lae/Y0;)Z", "t", "()Z", "s", "(Ljava/lang/Object;)Z", "r", "a", "Lae/l;", "f", "(Lae/l;)V", "release", "I", "Lkotlin/Function3;", "", "Lwc/g;", "b", "LFc/p;", "onCancellationRelease", "k", "availablePermits", "Lkotlinx/atomicfu/AtomicRef;", "Lie/m;", "head", "Lkotlinx/atomicfu/AtomicLong;", "deqIdx", "tail", "enqIdx", "Lkotlinx/atomicfu/AtomicInt;", "_availablePermits", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f37272c = AtomicReferenceFieldUpdater.newUpdater(j.class, Object.class, "head$volatile");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f37273d = AtomicLongFieldUpdater.newUpdater(j.class, "deqIdx$volatile");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f37274e = AtomicReferenceFieldUpdater.newUpdater(j.class, Object.class, "tail$volatile");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f37275f = AtomicLongFieldUpdater.newUpdater(j.class, "enqIdx$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f37276g = AtomicIntegerFieldUpdater.newUpdater(j.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int permits;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final p<Throwable, E, p352wc.g, E> onCancellationRelease;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    /* JADX INFO: compiled from: Semaphore.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class a extends C2926j implements o<Long, m, m> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f37279q = new a();

        a() {
            super(2, l.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        public final m h(long j10, m mVar) {
            return l.j(j10, mVar);
        }

        @Override // Fc.o
        public /* bridge */ /* synthetic */ m invoke(Long l10, m mVar) {
            return h(l10.longValue(), mVar);
        }
    }

    /* JADX INFO: compiled from: Semaphore.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class b extends C2926j implements o<Long, m, m> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f37280q = new b();

        b() {
            super(2, l.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        public final m h(long j10, m mVar) {
            return l.j(j10, mVar);
        }

        @Override // Fc.o
        public /* bridge */ /* synthetic */ m invoke(Long l10, m mVar) {
            return h(l10.longValue(), mVar);
        }
    }

    public j(int i10, int i11) {
        this.permits = i10;
        if (i10 <= 0) {
            throw new IllegalArgumentException(("Semaphore should have at least 1 permit, but had " + i10).toString());
        }
        if (i11 < 0 || i11 > i10) {
            throw new IllegalArgumentException(("The number of acquired permits should be in 0.." + i10).toString());
        }
        m mVar = new m(0L, null, 2);
        this.head$volatile = mVar;
        this.tail$volatile = mVar;
        this._availablePermits$volatile = i10 - i11;
        this.onCancellationRelease = new p() { // from class: ie.i
            @Override // Fc.p
            public final Object j(Object obj, Object obj2, Object obj3) {
                return j.q(this.f37271q, (Throwable) obj, (E) obj2, (p352wc.g) obj3);
            }
        };
    }

    private final Object g(p352wc.d<? super E> dVar) {
        C1321n c1321nB = C1325p.b(p367xc.b.c(dVar));
        try {
            if (!h(c1321nB)) {
                f(c1321nB);
            }
            Object objZ = c1321nB.z();
            if (objZ == p367xc.b.e()) {
                kotlin.coroutines.jvm.internal.h.c(dVar);
            }
            return objZ == p367xc.b.e() ? objZ : E.f45250a;
        } catch (Throwable th) {
            c1321nB.O();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean h(Y0 waiter) {
        Object objB;
        m mVar = (m) f37274e.get(this);
        long andIncrement = f37275f.getAndIncrement(this);
        a aVar = a.f37279q;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f37274e;
        long j10 = andIncrement / ((long) l.f37286f);
        loop0: while (true) {
            objB = C2158a.b(mVar, j10, aVar);
            if (!z.c(objB)) {
                y yVarB = z.b(objB);
                while (true) {
                    y yVar = (y) atomicReferenceFieldUpdater.get(this);
                    if (yVar.id >= yVarB.id) {
                        break loop0;
                    }
                    if (!yVarB.t()) {
                        break;
                    }
                    if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, yVar, yVarB)) {
                        if (!yVar.o()) {
                            break loop0;
                        }
                        yVar.m();
                        break loop0;
                    }
                    if (yVarB.o()) {
                        yVarB.m();
                    }
                }
            } else {
                break;
            }
        }
        m mVar2 = (m) z.b(objB);
        int i10 = (int) (andIncrement % ((long) l.f37286f));
        if (ge.l.a(mVar2.getF37287e(), i10, null, waiter)) {
            waiter.a(mVar2, i10);
            return true;
        }
        if (!ge.l.a(mVar2.getF37287e(), i10, l.f37282b, l.f37283c)) {
            return false;
        }
        if (waiter instanceof InterfaceC1317l) {
            kotlin.jvm.internal.l.e(waiter, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            ((InterfaceC1317l) waiter).d(E.f45250a, this.onCancellationRelease);
        } else {
            if (!(waiter instanceof he.a)) {
                throw new IllegalStateException(("unexpected: " + waiter).toString());
            }
            ((he.a) waiter).b(E.f45250a);
        }
        return true;
    }

    private final void i() {
        int i10;
        do {
            i10 = f37276g.get(this);
            if (i10 <= this.permits) {
                return;
            }
        } while (!f37276g.compareAndSet(this, i10, this.permits));
    }

    private final int j() {
        int andDecrement;
        do {
            andDecrement = f37276g.getAndDecrement(this);
        } while (andDecrement > this.permits);
        return andDecrement;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E q(j jVar, Throwable th, E e10, p352wc.g gVar) {
        jVar.release();
        return E.f45250a;
    }

    private final boolean s(Object obj) {
        if (!(obj instanceof InterfaceC1317l)) {
            if (obj instanceof he.a) {
                return ((he.a) obj).a(this, E.f45250a);
            }
            throw new IllegalStateException(("unexpected: " + obj).toString());
        }
        kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
        InterfaceC1317l interfaceC1317l = (InterfaceC1317l) obj;
        Object objH = interfaceC1317l.h(E.f45250a, null, this.onCancellationRelease);
        if (objH == null) {
            return false;
        }
        interfaceC1317l.o(objH);
        return true;
    }

    private final boolean t() {
        Object objB;
        m mVar = (m) f37272c.get(this);
        long andIncrement = f37273d.getAndIncrement(this);
        long j10 = andIncrement / ((long) l.f37286f);
        b bVar = b.f37280q;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f37272c;
        loop0: while (true) {
            objB = C2158a.b(mVar, j10, bVar);
            if (z.c(objB)) {
                break;
            }
            y yVarB = z.b(objB);
            while (true) {
                y yVar = (y) atomicReferenceFieldUpdater.get(this);
                if (yVar.id >= yVarB.id) {
                    break loop0;
                }
                if (!yVarB.t()) {
                    break;
                }
                if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, yVar, yVarB)) {
                    if (!yVar.o()) {
                        break loop0;
                    }
                    yVar.m();
                    break loop0;
                }
                if (yVarB.o()) {
                    yVarB.m();
                }
            }
        }
        m mVar2 = (m) z.b(objB);
        mVar2.c();
        if (mVar2.id > j10) {
            return false;
        }
        int i10 = (int) (andIncrement % ((long) l.f37286f));
        Object andSet = mVar2.getF37287e().getAndSet(i10, l.f37282b);
        if (andSet != null) {
            if (andSet == l.f37285e) {
                return false;
            }
            return s(andSet);
        }
        int i11 = l.f37281a;
        for (int i12 = 0; i12 < i11; i12++) {
            if (mVar2.getF37287e().get(i10) == l.f37283c) {
                return true;
            }
        }
        return !ge.l.a(mVar2.getF37287e(), i10, l.f37282b, l.f37284d);
    }

    public final Object a(p352wc.d<? super E> dVar) {
        if (j() > 0) {
            return E.f45250a;
        }
        Object objG = g(dVar);
        return objG == p367xc.b.e() ? objG : E.f45250a;
    }

    protected final void f(InterfaceC1317l<? super E> waiter) {
        while (j() <= 0) {
            kotlin.jvm.internal.l.e(waiter, "null cannot be cast to non-null type kotlinx.coroutines.Waiter");
            if (h((Y0) waiter)) {
                return;
            }
        }
        waiter.d(E.f45250a, this.onCancellationRelease);
    }

    public final int k() {
        return Math.max(f37276g.get(this), 0);
    }

    public final boolean r() {
        while (true) {
            int i10 = f37276g.get(this);
            if (i10 > this.permits) {
                i();
            } else {
                if (i10 <= 0) {
                    return false;
                }
                if (f37276g.compareAndSet(this, i10, i10 - 1)) {
                    return true;
                }
            }
        }
    }

    public final void release() {
        do {
            int andIncrement = f37276g.getAndIncrement(this);
            if (andIncrement >= this.permits) {
                i();
                throw new IllegalStateException(("The number of released permits cannot be greater than " + this.permits).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
        } while (!t());
    }
}
