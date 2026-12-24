package p017ae;

import kotlin.Metadata;
import p082ee.C2168k;
import p277rc.C3174h;

/* JADX INFO: renamed from: ae.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EventLoop.common.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\fJ\u0019\u0010\u0011\u001a\u00020\u00102\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00102\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0014J\u001f\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001c\u0010\u0003R\u0016\u0010\u001f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\"\u0010&\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020\u00068TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\nR\u0011\u0010*\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b)\u0010\fR\u0011\u0010,\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b+\u0010\f¨\u0006-"}, d2 = {"Lae/g0;", "Lae/J;", "<init>", "()V", "", "unconfined", "", "P1", "(Z)J", "W1", "()J", "X1", "()Z", "Y1", "Lae/Z;", "task", "Lqc/E;", "Q1", "(Lae/Z;)V", "S1", "(Z)V", "N1", "", "parallelism", "", "name", "L1", "(ILjava/lang/String;)Lae/J;", "shutdown", "v", "J", "useCount", "w", "Z", "shared", "Lrc/h;", "x", "Lrc/h;", "unconfinedQueue", "R1", "nextTime", "U1", "isUnconfinedLoopActive", "V1", "isUnconfinedQueueEmpty", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class AbstractC1308g0 extends J {

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private long useCount;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private boolean shared;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private C3174h<Z<?>> unconfinedQueue;

    public static /* synthetic */ void O1(AbstractC1308g0 abstractC1308g0, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrementUseCount");
        }
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        abstractC1308g0.N1(z10);
    }

    private final long P1(boolean unconfined) {
        return unconfined ? 4294967296L : 1L;
    }

    public static /* synthetic */ void T1(AbstractC1308g0 abstractC1308g0, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
        }
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        abstractC1308g0.S1(z10);
    }

    @Override // p017ae.J
    public final J L1(int parallelism, String name) {
        C2168k.a(parallelism);
        return C2168k.b(this, name);
    }

    public final void N1(boolean unconfined) {
        long jP1 = this.useCount - P1(unconfined);
        this.useCount = jP1;
        if (jP1 <= 0 && this.shared) {
            shutdown();
        }
    }

    public final void Q1(Z<?> task) {
        C3174h<Z<?>> c3174h = this.unconfinedQueue;
        if (c3174h == null) {
            c3174h = new C3174h<>();
            this.unconfinedQueue = c3174h;
        }
        c3174h.addLast(task);
    }

    protected long R1() {
        C3174h<Z<?>> c3174h = this.unconfinedQueue;
        return (c3174h == null || c3174h.isEmpty()) ? Long.MAX_VALUE : 0L;
    }

    public final void S1(boolean unconfined) {
        this.useCount += P1(unconfined);
        if (unconfined) {
            return;
        }
        this.shared = true;
    }

    public final boolean U1() {
        return this.useCount >= P1(true);
    }

    public final boolean V1() {
        C3174h<Z<?>> c3174h = this.unconfinedQueue;
        if (c3174h != null) {
            return c3174h.isEmpty();
        }
        return true;
    }

    public long W1() {
        return !X1() ? Long.MAX_VALUE : 0L;
    }

    public final boolean X1() {
        Z<?> zV;
        C3174h<Z<?>> c3174h = this.unconfinedQueue;
        if (c3174h == null || (zV = c3174h.v()) == null) {
            return false;
        }
        zV.run();
        return true;
    }

    public boolean Y1() {
        return false;
    }

    public void shutdown() {
    }
}
