package p082ee;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import p017ae.InterfaceC1317l;
import p017ae.J;
import p017ae.L;
import p017ae.T;
import p017ae.W;
import p262qc.E;
import p352wc.g;
import p352wc.h;

/* JADX INFO: renamed from: ee.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LimitedDispatcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u00015B!\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\n\u0018\u00010\rj\u0004\u0018\u0001`\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J&\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0096\u0001¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001a2\n\u0010\u001c\u001a\u00060\rj\u0002`\u000eH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010\"\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u0011H\u0097A¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001e\u0010-\u001a\f\u0012\b\u0012\u00060\rj\u0002`\u000e0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00102\u001a\u00060.j\u0002`/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u000b\u00104\u001a\u0002038\u0002X\u0082\u0004¨\u00066"}, d2 = {"Lee/j;", "Lae/J;", "Lae/W;", "dispatcher", "", "parallelism", "", "name", "<init>", "(Lae/J;ILjava/lang/String;)V", "", "R1", "()Z", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "Q1", "()Ljava/lang/Runnable;", "", "timeMillis", "Lae/l;", "Lqc/E;", "continuation", "v0", "(JLae/l;)V", "L1", "(ILjava/lang/String;)Lae/J;", "Lwc/g;", "context", "block", "J1", "(Lwc/g;Ljava/lang/Runnable;)V", "toString", "()Ljava/lang/String;", "time", "delay", "(J)V", "w", "Lae/J;", "x", "I", "y", "Ljava/lang/String;", "Lee/o;", "z", "Lee/o;", "queue", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "A", "Ljava/lang/Object;", "workerAllocationLock", "Lkotlinx/atomicfu/AtomicInt;", "runningWorkers", "a", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C2167j extends J implements W {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f32300B = AtomicIntegerFieldUpdater.newUpdater(C2167j.class, "runningWorkers$volatile");

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private final Object workerAllocationLock;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final /* synthetic */ W f32302v;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final J dispatcher;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final int parallelism;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final String name;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final o<Runnable> queue;

    /* JADX INFO: renamed from: ee.j$a */
    /* JADX INFO: compiled from: LimitedDispatcher.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0013\u0012\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u00060\u0001j\u0002`\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lee/j$a;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "currentTask", "<init>", "(Lee/j;Ljava/lang/Runnable;)V", "Lqc/E;", "run", "()V", "q", "Ljava/lang/Runnable;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private final class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private Runnable currentTask;

        public a(Runnable runnable) {
            this.currentTask = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10 = 0;
            while (true) {
                try {
                    this.currentTask.run();
                } catch (Throwable th) {
                    L.a(h.f48253q, th);
                }
                Runnable runnableQ1 = C2167j.this.Q1();
                if (runnableQ1 == null) {
                    return;
                }
                this.currentTask = runnableQ1;
                i10++;
                if (i10 >= 16 && C2167j.this.dispatcher.K1(C2167j.this)) {
                    C2167j.this.dispatcher.J1(C2167j.this, this);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2167j(J j10, int i10, String str) {
        W w10 = j10 instanceof W ? (W) j10 : null;
        this.f32302v = w10 == null ? T.a() : w10;
        this.dispatcher = j10;
        this.parallelism = i10;
        this.name = str;
        this.queue = new o<>(false);
        this.workerAllocationLock = new Object();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Runnable Q1() {
        while (true) {
            Runnable runnableE = this.queue.e();
            if (runnableE != null) {
                return runnableE;
            }
            synchronized (this.workerAllocationLock) {
                f32300B.decrementAndGet(this);
                if (this.queue.c() == 0) {
                    return null;
                }
                f32300B.incrementAndGet(this);
            }
        }
    }

    private final boolean R1() {
        synchronized (this.workerAllocationLock) {
            if (f32300B.get(this) >= this.parallelism) {
                return false;
            }
            f32300B.incrementAndGet(this);
            return true;
        }
    }

    @Override // p017ae.J
    public void J1(g context, Runnable block) {
        Runnable runnableQ1;
        this.queue.a(block);
        if (f32300B.get(this) >= this.parallelism || !R1() || (runnableQ1 = Q1()) == null) {
            return;
        }
        this.dispatcher.J1(this, new a(runnableQ1));
    }

    @Override // p017ae.J
    public J L1(int parallelism, String name) {
        C2168k.a(parallelism);
        return parallelism >= this.parallelism ? C2168k.b(this, name) : super.L1(parallelism, name);
    }

    @Override // p017ae.J
    /* JADX INFO: renamed from: toString */
    public String getName() {
        String str = this.name;
        if (str != null) {
            return str;
        }
        return this.dispatcher + ".limitedParallelism(" + this.parallelism + ')';
    }

    @Override // p017ae.W
    public void v0(long timeMillis, InterfaceC1317l<? super E> continuation) {
        this.f32302v.v0(timeMillis, continuation);
    }
}
