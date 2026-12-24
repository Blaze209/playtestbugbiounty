package p017ae;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p082ee.J;
import p082ee.K;
import p082ee.p;
import p262qc.E;
import p352wc.g;

/* JADX INFO: renamed from: ae.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EventLoop.common.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b \u0018\u00002\u00020\u00012\u00020\u0002:\u0003=>?B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\t\u001a\u00020\b2\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001a\u0010\u0004J%\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u00132\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0013H\u0016¢\u0006\u0004\b \u0010!J!\u0010%\u001a\u00020\r2\u0006\u0010#\u001a\u00020\"2\n\u0010$\u001a\u00060\u0005j\u0002`\u0006¢\u0006\u0004\b%\u0010&J\u001b\u0010'\u001a\u00020\r2\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006H\u0016¢\u0006\u0004\b'\u0010(J\u001d\u0010)\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\rH\u0004¢\u0006\u0004\b+\u0010\u0004R$\u00101\u001a\u00020\b2\u0006\u0010,\u001a\u00020\b8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0014\u00103\u001a\u00020\b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b2\u0010.R\u0014\u00105\u001a\u00020\u00138TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b4\u0010!R\u0013\u00108\u001a\n\u0012\u0006\u0012\u0004\u0018\u000107068\u0002X\u0082\u0004R\u0013\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u000109068\u0002X\u0082\u0004R\u000b\u0010<\u001a\u00020;8\u0002X\u0082\u0004¨\u0006@"}, d2 = {"Lae/h0;", "Lae/i0;", "Lae/W;", "<init>", "()V", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "task", "", "h2", "(Ljava/lang/Runnable;)Z", "e2", "()Ljava/lang/Runnable;", "Lqc/E;", "g2", "d2", "Lae/h0$b;", "r2", "(Lae/h0$b;)Z", "", "now", "delayedTask", "", "p2", "(JLae/h0$b;)I", "m2", "shutdown", "timeMillis", "Lae/l;", "continuation", "v0", "(JLae/l;)V", "W1", "()J", "Lwc/g;", "context", "block", "J1", "(Lwc/g;Ljava/lang/Runnable;)V", "f2", "(Ljava/lang/Runnable;)V", "o2", "(JLae/h0$b;)V", "n2", "value", "t1", "()Z", "q2", "(Z)V", "isCompleted", "l2", "isEmpty", "R1", "nextTime", "Lkotlinx/atomicfu/AtomicRef;", "", "_queue", "Lae/h0$c;", "_delayed", "Lkotlinx/atomicfu/AtomicBoolean;", "_isCompleted", "b", "a", "c", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class AbstractC1310h0 extends AbstractC1312i0 implements W {
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f13484y = AtomicReferenceFieldUpdater.newUpdater(AbstractC1310h0.class, Object.class, "_queue$volatile");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f13485z = AtomicReferenceFieldUpdater.newUpdater(AbstractC1310h0.class, Object.class, "_delayed$volatile");

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f13483A = AtomicIntegerFieldUpdater.newUpdater(AbstractC1310h0.class, "_isCompleted$volatile");

    /* JADX INFO: renamed from: ae.h0$a */
    /* JADX INFO: compiled from: EventLoop.common.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lae/h0$a;", "Lae/h0$b;", "", "nanoTime", "Lae/l;", "Lqc/E;", "cont", "<init>", "(Lae/h0;JLae/l;)V", "run", "()V", "", "toString", "()Ljava/lang/String;", "v", "Lae/l;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private final class a extends b {

        /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
        private final InterfaceC1317l<E> cont;

        /* JADX WARN: Multi-variable type inference failed */
        public a(long j10, InterfaceC1317l<? super E> interfaceC1317l) {
            super(j10);
            this.cont = interfaceC1317l;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.cont.i(AbstractC1310h0.this, E.f45250a);
        }

        @Override // p017ae.AbstractC1310h0.b
        public String toString() {
            return super.toString() + this.cont;
        }
    }

    /* JADX INFO: renamed from: ae.h0$b */
    /* JADX INFO: compiled from: EventLoop.common.kt */
    @Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\b \u0018\u00002\u00060\u0001j\u0002`\u00022\b\u0012\u0004\u0012\u00020\u00000\u00032\u00020\u00042\u00020\u00052\u00060\u0006j\u0002`\u0007B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0016\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010\"\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\"\u0010*\u001a\u00020\r8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R0\u00101\u001a\b\u0012\u0002\b\u0003\u0018\u00010+2\f\u0010,\u001a\b\u0012\u0002\b\u0003\u0018\u00010+8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u00062"}, d2 = {"Lae/h0$b;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "", "Lae/d0;", "Lee/K;", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "", "nanoTime", "<init>", "(J)V", "other", "", "h", "(Lae/h0$b;)I", "now", "", "k", "(J)Z", "Lae/h0$c;", "delayed", "Lae/h0;", "eventLoop", "j", "(JLae/h0$c;Lae/h0;)I", "Lqc/E;", "dispose", "()V", "", "toString", "()Ljava/lang/String;", "q", "J", "_heap", "Ljava/lang/Object;", "u", "I", "getIndex", "()I", "e", "(I)V", "index", "Lee/J;", "value", "d", "()Lee/J;", "f", "(Lee/J;)V", "heap", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class b implements Runnable, Comparable<b>, InterfaceC1302d0, K {
        private volatile Object _heap;

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        public long nanoTime;

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private int index = -1;

        public b(long j10) {
            this.nanoTime = j10;
        }

        @Override // p082ee.K
        public J<?> d() {
            Object obj = this._heap;
            if (obj instanceof J) {
                return (J) obj;
            }
            return null;
        }

        @Override // p017ae.InterfaceC1302d0
        public final void dispose() {
            synchronized (this) {
                try {
                    Object obj = this._heap;
                    if (obj == C1316k0.f13493a) {
                        return;
                    }
                    c cVar = obj instanceof c ? (c) obj : null;
                    if (cVar != null) {
                        cVar.h(this);
                    }
                    this._heap = C1316k0.f13493a;
                    E e10 = E.f45250a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // p082ee.K
        public void e(int i10) {
            this.index = i10;
        }

        @Override // p082ee.K
        public void f(J<?> j10) {
            if (this._heap == C1316k0.f13493a) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            this._heap = j10;
        }

        @Override // p082ee.K
        public int getIndex() {
            return this.index;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public int compareTo(b other) {
            long j10 = this.nanoTime - other.nanoTime;
            if (j10 > 0) {
                return 1;
            }
            return j10 < 0 ? -1 : 0;
        }

        public final int j(long now, c delayed, AbstractC1310h0 eventLoop) {
            synchronized (this) {
                if (this._heap == C1316k0.f13493a) {
                    return 2;
                }
                synchronized (delayed) {
                    try {
                        b bVarB = delayed.b();
                        if (eventLoop.t1()) {
                            return 1;
                        }
                        if (bVarB == null) {
                            delayed.timeNow = now;
                        } else {
                            long j10 = bVarB.nanoTime;
                            if (j10 - now < 0) {
                                now = j10;
                            }
                            if (now - delayed.timeNow > 0) {
                                delayed.timeNow = now;
                            }
                        }
                        long j11 = this.nanoTime;
                        long j12 = delayed.timeNow;
                        if (j11 - j12 < 0) {
                            this.nanoTime = j12;
                        }
                        delayed.a(this);
                        return 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public final boolean k(long now) {
            return now - this.nanoTime >= 0;
        }

        public String toString() {
            return "Delayed[nanos=" + this.nanoTime + ']';
        }
    }

    /* JADX INFO: renamed from: ae.h0$c */
    /* JADX INFO: compiled from: EventLoop.common.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lae/h0$c;", "Lee/J;", "Lae/h0$b;", "", "timeNow", "<init>", "(J)V", "c", "J", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c extends J<b> {

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        public long timeNow;

        public c(long j10) {
            this.timeNow = j10;
        }
    }

    private final void d2() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13484y;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                if (androidx.concurrent.futures.b.a(f13484y, this, null, C1316k0.f13494b)) {
                    return;
                }
            } else if (obj instanceof p) {
                ((p) obj).d();
                return;
            } else {
                if (obj == C1316k0.f13494b) {
                    return;
                }
                p pVar = new p(8, true);
                l.e(obj, "null cannot be cast to non-null type java.lang.Runnable");
                pVar.a((Runnable) obj);
                if (androidx.concurrent.futures.b.a(f13484y, this, obj, pVar)) {
                    return;
                }
            }
        }
    }

    private final Runnable e2() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13484y;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                return null;
            }
            if (obj instanceof p) {
                l.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable>");
                p pVar = (p) obj;
                Object objM = pVar.m();
                if (objM != p.f32317h) {
                    return (Runnable) objM;
                }
                androidx.concurrent.futures.b.a(f13484y, this, obj, pVar.l());
            } else {
                if (obj == C1316k0.f13494b) {
                    return null;
                }
                if (androidx.concurrent.futures.b.a(f13484y, this, obj, null)) {
                    l.e(obj, "null cannot be cast to non-null type java.lang.Runnable");
                    return (Runnable) obj;
                }
            }
        }
    }

    private final void g2() {
        b bVarI;
        c cVar = (c) f13485z.get(this);
        if (cVar == null || cVar.e()) {
            return;
        }
        C1299c.a();
        long jNanoTime = System.nanoTime();
        do {
            synchronized (cVar) {
                try {
                    b bVarB = cVar.b();
                    bVarI = null;
                    if (bVarB != null) {
                        b bVar = bVarB;
                        bVarI = bVar.k(jNanoTime) ? h2(bVar) : false ? cVar.i(0) : null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (bVarI != null);
    }

    private final boolean h2(Runnable task) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13484y;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (t1()) {
                return false;
            }
            if (obj == null) {
                if (androidx.concurrent.futures.b.a(f13484y, this, null, task)) {
                    return true;
                }
            } else if (obj instanceof p) {
                l.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable>");
                p pVar = (p) obj;
                int iA = pVar.a(task);
                if (iA == 0) {
                    return true;
                }
                if (iA == 1) {
                    androidx.concurrent.futures.b.a(f13484y, this, obj, pVar.l());
                } else if (iA == 2) {
                    return false;
                }
            } else {
                if (obj == C1316k0.f13494b) {
                    return false;
                }
                p pVar2 = new p(8, true);
                l.e(obj, "null cannot be cast to non-null type java.lang.Runnable");
                pVar2.a((Runnable) obj);
                pVar2.a(task);
                if (androidx.concurrent.futures.b.a(f13484y, this, obj, pVar2)) {
                    return true;
                }
            }
        }
    }

    private final void m2() {
        b bVarJ;
        C1299c.a();
        long jNanoTime = System.nanoTime();
        while (true) {
            c cVar = (c) f13485z.get(this);
            if (cVar == null || (bVarJ = cVar.j()) == null) {
                return;
            } else {
                a2(jNanoTime, bVarJ);
            }
        }
    }

    private final int p2(long now, b delayedTask) {
        if (t1()) {
            return 1;
        }
        c cVar = (c) f13485z.get(this);
        if (cVar == null) {
            androidx.concurrent.futures.b.a(f13485z, this, null, new c(now));
            Object obj = f13485z.get(this);
            l.d(obj);
            cVar = (c) obj;
        }
        return delayedTask.j(now, cVar, this);
    }

    private final void q2(boolean z10) {
        f13483A.set(this, z10 ? 1 : 0);
    }

    private final boolean r2(b task) {
        c cVar = (c) f13485z.get(this);
        return (cVar != null ? cVar.f() : null) == task;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean t1() {
        return f13483A.get(this) != 0;
    }

    @Override // p017ae.J
    public final void J1(g context, Runnable block) {
        f2(block);
    }

    @Override // p017ae.AbstractC1308g0
    protected long R1() {
        b bVarF;
        if (super.R1() == 0) {
            return 0L;
        }
        Object obj = f13484y.get(this);
        if (obj != null) {
            if (!(obj instanceof p)) {
                return obj == C1316k0.f13494b ? Long.MAX_VALUE : 0L;
            }
            if (!((p) obj).j()) {
                return 0L;
            }
        }
        c cVar = (c) f13485z.get(this);
        if (cVar == null || (bVarF = cVar.f()) == null) {
            return Long.MAX_VALUE;
        }
        long j10 = bVarF.nanoTime;
        C1299c.a();
        return Lc.g.e(j10 - System.nanoTime(), 0L);
    }

    @Override // p017ae.AbstractC1308g0
    public long W1() {
        if (X1()) {
            return 0L;
        }
        g2();
        Runnable runnableE2 = e2();
        if (runnableE2 == null) {
            return R1();
        }
        runnableE2.run();
        return 0L;
    }

    public void f2(Runnable task) {
        g2();
        if (h2(task)) {
            b2();
        } else {
            S.f13453B.f2(task);
        }
    }

    protected boolean l2() {
        if (!V1()) {
            return false;
        }
        c cVar = (c) f13485z.get(this);
        if (cVar != null && !cVar.e()) {
            return false;
        }
        Object obj = f13484y.get(this);
        if (obj != null) {
            if (obj instanceof p) {
                return ((p) obj).j();
            }
            if (obj != C1316k0.f13494b) {
                return false;
            }
        }
        return true;
    }

    protected final void n2() {
        f13484y.set(this, null);
        f13485z.set(this, null);
    }

    public final void o2(long now, b delayedTask) {
        int iP2 = p2(now, delayedTask);
        if (iP2 == 0) {
            if (r2(delayedTask)) {
                b2();
            }
        } else if (iP2 == 1) {
            a2(now, delayedTask);
        } else if (iP2 != 2) {
            throw new IllegalStateException("unexpected result");
        }
    }

    @Override // p017ae.AbstractC1308g0
    public void shutdown() {
        T0.f13457a.c();
        q2(true);
        d2();
        while (W1() <= 0) {
        }
        m2();
    }

    @Override // p017ae.W
    public void v0(long timeMillis, InterfaceC1317l<? super E> continuation) {
        long jC = C1316k0.c(timeMillis);
        if (jC < 4611686018427387903L) {
            C1299c.a();
            long jNanoTime = System.nanoTime();
            a aVar = new a(jC + jNanoTime, continuation);
            o2(jNanoTime, aVar);
            C1325p.a(continuation, aVar);
        }
    }
}
