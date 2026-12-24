package ze;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* JADX INFO: renamed from: ze.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ForwardingTimeout.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u000eJ\u0017\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u0002\u001a\u00020\u00018\u0007@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u001d\u0010\u0017\"\u0004\b\u001e\u0010\u0004¨\u0006\u001f"}, d2 = {"Lze/p;", "Lze/M;", "delegate", "<init>", "(Lze/M;)V", "j", "(Lze/M;)Lze/p;", "", "timeout", "Ljava/util/concurrent/TimeUnit;", "unit", "g", "(JLjava/util/concurrent/TimeUnit;)Lze/M;", "h", "()J", "", "e", "()Z", "c", "deadlineNanoTime", "d", "(J)Lze/M;", "b", "()Lze/M;", "a", "Lqc/E;", "f", "()V", "Lze/M;", "i", "setDelegate", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public class C3384p extends M {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private M delegate;

    public C3384p(M delegate) {
        kotlin.jvm.internal.l.g(delegate, "delegate");
        this.delegate = delegate;
    }

    @Override // ze.M
    public M a() {
        return this.delegate.a();
    }

    @Override // ze.M
    public M b() {
        return this.delegate.b();
    }

    @Override // ze.M
    public long c() {
        return this.delegate.c();
    }

    @Override // ze.M
    public M d(long deadlineNanoTime) {
        return this.delegate.d(deadlineNanoTime);
    }

    @Override // ze.M
    /* JADX INFO: renamed from: e */
    public boolean getHasDeadline() {
        return this.delegate.getHasDeadline();
    }

    @Override // ze.M
    public void f() throws InterruptedIOException {
        this.delegate.f();
    }

    @Override // ze.M
    public M g(long timeout, TimeUnit unit) {
        kotlin.jvm.internal.l.g(unit, "unit");
        return this.delegate.g(timeout, unit);
    }

    @Override // ze.M
    /* JADX INFO: renamed from: h */
    public long getTimeoutNanos() {
        return this.delegate.getTimeoutNanos();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final M getDelegate() {
        return this.delegate;
    }

    public final C3384p j(M delegate) {
        kotlin.jvm.internal.l.g(delegate, "delegate");
        this.delegate = delegate;
        return this;
    }
}
