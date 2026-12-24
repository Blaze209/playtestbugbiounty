package ze;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: ze.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AsyncTimeout.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\r\b\u0016\u0018\u0000 %2\u00020\u0001:\u0002&'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\u0003J\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0014¢\u0006\u0004\b\r\u0010\u0003J\u0015\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014¢\u0006\u0004\b\u001a\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006("}, d2 = {"Lze/c;", "Lze/M;", "<init>", "()V", "", "now", "y", "(J)J", "Lqc/E;", "v", "", "w", "()Z", "B", "Lze/J;", "sink", "z", "(Lze/J;)Lze/J;", "Lze/L;", "source", "A", "(Lze/L;)Lze/L;", "Ljava/io/IOException;", "cause", "p", "(Ljava/io/IOException;)Ljava/io/IOException;", "x", "", "f", "I", "state", "g", "Lze/c;", "next", "h", "J", "timeoutAt", "i", "a", "b", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public class C3371c extends M {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final a f50837i = new a(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final ReentrantLock f50838j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Condition f50839k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f50840l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f50841m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static C3371c f50842n;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int state;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private C3371c next;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private long timeoutAt;

    /* JADX INFO: renamed from: ze.c$a */
    /* JADX INFO: compiled from: AsyncTimeout.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\t\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010 R\u0014\u0010\"\u001a\u00020\u001e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010 R\u0014\u0010#\u001a\u00020\u001e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010 R\u0014\u0010$\u001a\u00020\u001e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lze/c$a;", "", "<init>", "()V", "Lze/c;", "node", "", "timeoutNanos", "", "hasDeadline", "Lqc/E;", "f", "(Lze/c;JZ)V", "g", "(Lze/c;)V", "c", "()Lze/c;", "Ljava/util/concurrent/locks/ReentrantLock;", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "e", "()Ljava/util/concurrent/locks/ReentrantLock;", "Ljava/util/concurrent/locks/Condition;", "condition", "Ljava/util/concurrent/locks/Condition;", "d", "()Ljava/util/concurrent/locks/Condition;", "IDLE_TIMEOUT_MILLIS", "J", "IDLE_TIMEOUT_NANOS", "", "STATE_CANCELED", "I", "STATE_IDLE", "STATE_IN_QUEUE", "STATE_TIMED_OUT", "TIMEOUT_WRITE_SIZE", "head", "Lze/c;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void f(C3371c node, long timeoutNanos, boolean hasDeadline) {
            if (C3371c.f50842n == null) {
                C3371c.f50842n = new C3371c();
                new b().start();
            }
            long jNanoTime = System.nanoTime();
            if (timeoutNanos != 0 && hasDeadline) {
                node.timeoutAt = Math.min(timeoutNanos, node.c() - jNanoTime) + jNanoTime;
            } else if (timeoutNanos != 0) {
                node.timeoutAt = timeoutNanos + jNanoTime;
            } else {
                if (!hasDeadline) {
                    throw new AssertionError();
                }
                node.timeoutAt = node.c();
            }
            long jY = node.y(jNanoTime);
            C3371c c3371c = C3371c.f50842n;
            kotlin.jvm.internal.l.d(c3371c);
            while (c3371c.next != null) {
                C3371c c3371c2 = c3371c.next;
                kotlin.jvm.internal.l.d(c3371c2);
                if (jY < c3371c2.y(jNanoTime)) {
                    break;
                }
                c3371c = c3371c.next;
                kotlin.jvm.internal.l.d(c3371c);
            }
            node.next = c3371c.next;
            c3371c.next = node;
            if (c3371c == C3371c.f50842n) {
                d().signal();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void g(C3371c node) {
            for (C3371c c3371c = C3371c.f50842n; c3371c != null; c3371c = c3371c.next) {
                if (c3371c.next == node) {
                    c3371c.next = node.next;
                    node.next = null;
                    return;
                }
            }
            throw new IllegalStateException("node was not found in the queue");
        }

        public final C3371c c() throws InterruptedException {
            C3371c c3371c = C3371c.f50842n;
            kotlin.jvm.internal.l.d(c3371c);
            C3371c c3371c2 = c3371c.next;
            if (c3371c2 == null) {
                long jNanoTime = System.nanoTime();
                d().await(C3371c.f50840l, TimeUnit.MILLISECONDS);
                C3371c c3371c3 = C3371c.f50842n;
                kotlin.jvm.internal.l.d(c3371c3);
                if (c3371c3.next != null || System.nanoTime() - jNanoTime < C3371c.f50841m) {
                    return null;
                }
                return C3371c.f50842n;
            }
            long jY = c3371c2.y(System.nanoTime());
            if (jY > 0) {
                d().await(jY, TimeUnit.NANOSECONDS);
                return null;
            }
            C3371c c3371c4 = C3371c.f50842n;
            kotlin.jvm.internal.l.d(c3371c4);
            c3371c4.next = c3371c2.next;
            c3371c2.next = null;
            c3371c2.state = 2;
            return c3371c2;
        }

        public final Condition d() {
            return C3371c.f50839k;
        }

        public final ReentrantLock e() {
            return C3371c.f50838j;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: ze.c$b */
    /* JADX INFO: compiled from: AsyncTimeout.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003¨\u0006\u0006"}, d2 = {"Lze/c$b;", "Ljava/lang/Thread;", "<init>", "()V", "Lqc/E;", "run", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private static final class b extends Thread {
        public b() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                try {
                    ReentrantLock reentrantLockE = C3371c.f50837i.e();
                    reentrantLockE.lock();
                    try {
                        C3371c c3371cC = C3371c.f50837i.c();
                        if (c3371cC == C3371c.f50842n) {
                            a unused = C3371c.f50837i;
                            C3371c.f50842n = null;
                            reentrantLockE.unlock();
                            return;
                        } else {
                            p262qc.E e10 = p262qc.E.f45250a;
                            reentrantLockE.unlock();
                            if (c3371cC != null) {
                                c3371cC.B();
                            }
                        }
                    } catch (Throwable th) {
                        reentrantLockE.unlock();
                        throw th;
                    }
                } catch (InterruptedException unused2) {
                    continue;
                }
            }
        }
    }

    /* JADX INFO: renamed from: ze.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AsyncTimeout.kt */
    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"ze/c$c", "Lze/J;", "Lze/e;", "source", "", "byteCount", "Lqc/E;", "F0", "(Lze/e;J)V", "flush", "()V", "close", "Lze/c;", "b", "()Lze/c;", "", "toString", "()Ljava/lang/String;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class C0602c implements J {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ J f50847u;

        C0602c(J j10) {
            this.f50847u = j10;
        }

        @Override // ze.J
        public void F0(C3373e source, long byteCount) throws IOException {
            kotlin.jvm.internal.l.g(source, "source");
            C3370b.b(source.getSize(), 0L, byteCount);
            while (true) {
                long j10 = 0;
                if (byteCount <= 0) {
                    return;
                }
                G g10 = source.head;
                kotlin.jvm.internal.l.d(g10);
                while (j10 < 65536) {
                    j10 += (long) (g10.limit - g10.pos);
                    if (j10 >= byteCount) {
                        j10 = byteCount;
                        break;
                    } else {
                        g10 = g10.next;
                        kotlin.jvm.internal.l.d(g10);
                    }
                }
                C3371c c3371c = C3371c.this;
                J j11 = this.f50847u;
                c3371c.v();
                try {
                    try {
                        j11.F0(source, j10);
                        p262qc.E e10 = p262qc.E.f45250a;
                        if (c3371c.w()) {
                            throw c3371c.p(null);
                        }
                        byteCount -= j10;
                    } catch (IOException e11) {
                        if (!c3371c.w()) {
                            throw e11;
                        }
                        throw c3371c.p(e11);
                    }
                } catch (Throwable th) {
                    c3371c.w();
                    throw th;
                }
            }
        }

        @Override // ze.J
        /* JADX INFO: renamed from: b, reason: from getter and merged with bridge method [inline-methods] */
        public C3371c h() {
            return C3371c.this;
        }

        @Override // ze.J, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            C3371c c3371c = C3371c.this;
            J j10 = this.f50847u;
            c3371c.v();
            try {
                try {
                    j10.close();
                    p262qc.E e10 = p262qc.E.f45250a;
                    if (c3371c.w()) {
                        throw c3371c.p(null);
                    }
                } catch (IOException e11) {
                    if (!c3371c.w()) {
                        throw e11;
                    }
                    throw c3371c.p(e11);
                }
            } catch (Throwable th) {
                c3371c.w();
                throw th;
            }
        }

        @Override // ze.J, java.io.Flushable
        public void flush() throws IOException {
            C3371c c3371c = C3371c.this;
            J j10 = this.f50847u;
            c3371c.v();
            try {
                try {
                    j10.flush();
                    p262qc.E e10 = p262qc.E.f45250a;
                    if (c3371c.w()) {
                        throw c3371c.p(null);
                    }
                } catch (IOException e11) {
                    if (!c3371c.w()) {
                        throw e11;
                    }
                    throw c3371c.p(e11);
                }
            } catch (Throwable th) {
                c3371c.w();
                throw th;
            }
        }

        public String toString() {
            return "AsyncTimeout.sink(" + this.f50847u + ')';
        }
    }

    /* JADX INFO: renamed from: ze.c$d */
    /* JADX INFO: compiled from: AsyncTimeout.kt */
    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"ze/c$d", "Lze/L;", "Lze/e;", "sink", "", "byteCount", "x1", "(Lze/e;J)J", "Lqc/E;", "close", "()V", "Lze/c;", "b", "()Lze/c;", "", "toString", "()Ljava/lang/String;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class d implements L {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ L f50849u;

        d(L l10) {
            this.f50849u = l10;
        }

        @Override // ze.L
        /* JADX INFO: renamed from: b, reason: from getter and merged with bridge method [inline-methods] */
        public C3371c h() {
            return C3371c.this;
        }

        @Override // ze.L, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            C3371c c3371c = C3371c.this;
            L l10 = this.f50849u;
            c3371c.v();
            try {
                try {
                    l10.close();
                    p262qc.E e10 = p262qc.E.f45250a;
                    if (c3371c.w()) {
                        throw c3371c.p(null);
                    }
                } catch (IOException e11) {
                    if (!c3371c.w()) {
                        throw e11;
                    }
                    throw c3371c.p(e11);
                }
            } catch (Throwable th) {
                c3371c.w();
                throw th;
            }
        }

        public String toString() {
            return "AsyncTimeout.source(" + this.f50849u + ')';
        }

        @Override // ze.L
        public long x1(C3373e sink, long byteCount) throws IOException {
            kotlin.jvm.internal.l.g(sink, "sink");
            C3371c c3371c = C3371c.this;
            L l10 = this.f50849u;
            c3371c.v();
            try {
                try {
                    long jX1 = l10.x1(sink, byteCount);
                    if (c3371c.w()) {
                        throw c3371c.p(null);
                    }
                    return jX1;
                } catch (IOException e10) {
                    if (c3371c.w()) {
                        throw c3371c.p(e10);
                    }
                    throw e10;
                }
            } catch (Throwable th) {
                c3371c.w();
                throw th;
            }
        }
    }

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        f50838j = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        kotlin.jvm.internal.l.f(conditionNewCondition, "newCondition(...)");
        f50839k = conditionNewCondition;
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f50840l = millis;
        f50841m = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long y(long now) {
        return this.timeoutAt - now;
    }

    public final L A(L source) {
        kotlin.jvm.internal.l.g(source, "source");
        return new d(source);
    }

    public final IOException p(IOException cause) {
        return x(cause);
    }

    public final void v() {
        long timeoutNanos = getTimeoutNanos();
        boolean hasDeadline = getHasDeadline();
        if (timeoutNanos != 0 || hasDeadline) {
            ReentrantLock reentrantLock = f50838j;
            reentrantLock.lock();
            try {
                if (this.state != 0) {
                    throw new IllegalStateException("Unbalanced enter/exit");
                }
                this.state = 1;
                f50837i.f(this, timeoutNanos, hasDeadline);
                p262qc.E e10 = p262qc.E.f45250a;
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
    }

    public final boolean w() {
        ReentrantLock reentrantLock = f50838j;
        reentrantLock.lock();
        try {
            int i10 = this.state;
            this.state = 0;
            if (i10 != 1) {
                return i10 == 2;
            }
            f50837i.g(this);
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    protected IOException x(IOException cause) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (cause != null) {
            interruptedIOException.initCause(cause);
        }
        return interruptedIOException;
    }

    public final J z(J sink) {
        kotlin.jvm.internal.l.g(sink, "sink");
        return new C0602c(sink);
    }

    protected void B() {
    }
}
