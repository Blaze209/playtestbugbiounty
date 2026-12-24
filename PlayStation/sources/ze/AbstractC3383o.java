package ze;

import kotlin.Metadata;

/* JADX INFO: renamed from: ze.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ForwardingSource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0002\u001a\u00020\u00018\u0007¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lze/o;", "Lze/L;", "delegate", "<init>", "(Lze/L;)V", "Lze/e;", "sink", "", "byteCount", "x1", "(Lze/e;J)J", "Lze/M;", "h", "()Lze/M;", "Lqc/E;", "close", "()V", "", "toString", "()Ljava/lang/String;", "q", "Lze/L;", "b", "()Lze/L;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class AbstractC3383o implements L {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final L delegate;

    public AbstractC3383o(L delegate) {
        kotlin.jvm.internal.l.g(delegate, "delegate");
        this.delegate = delegate;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final L getDelegate() {
        return this.delegate;
    }

    @Override // ze.L, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.delegate.close();
    }

    @Override // ze.L
    public M h() {
        return this.delegate.h();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.delegate + ')';
    }

    @Override // ze.L
    public long x1(C3373e sink, long byteCount) {
        kotlin.jvm.internal.l.g(sink, "sink");
        return this.delegate.x1(sink, byteCount);
    }
}
