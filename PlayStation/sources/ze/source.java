package ze;

import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;

/* JADX INFO: renamed from: ze.s, reason: from toString */
/* JADX INFO: compiled from: JvmOkio.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0012\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lze/s;", "Lze/L;", "Ljava/io/InputStream;", "input", "Lze/M;", "timeout", "<init>", "(Ljava/io/InputStream;Lze/M;)V", "Lze/e;", "sink", "", "byteCount", "x1", "(Lze/e;J)J", "Lqc/E;", "close", "()V", "h", "()Lze/M;", "", "toString", "()Ljava/lang/String;", "q", "Ljava/io/InputStream;", "u", "Lze/M;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
class source implements L {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final InputStream input;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final M timeout;

    public source(InputStream input, M timeout) {
        kotlin.jvm.internal.l.g(input, "input");
        kotlin.jvm.internal.l.g(timeout, "timeout");
        this.input = input;
        this.timeout = timeout;
    }

    @Override // ze.L, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.input.close();
    }

    @Override // ze.L
    /* JADX INFO: renamed from: h, reason: from getter */
    public M getTimeout() {
        return this.timeout;
    }

    public String toString() {
        return "source(" + this.input + ')';
    }

    @Override // ze.L
    public long x1(C3373e sink, long byteCount) throws IOException {
        kotlin.jvm.internal.l.g(sink, "sink");
        if (byteCount == 0) {
            return 0L;
        }
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        try {
            this.timeout.f();
            G gJ1 = sink.J1(1);
            int i10 = this.input.read(gJ1.data, gJ1.limit, (int) Math.min(byteCount, 8192 - gJ1.limit));
            if (i10 != -1) {
                gJ1.limit += i10;
                long j10 = i10;
                sink.t1(sink.getSize() + j10);
                return j10;
            }
            if (gJ1.pos != gJ1.limit) {
                return -1L;
            }
            sink.head = gJ1.b();
            H.b(gJ1);
            return -1L;
        } catch (AssertionError e10) {
            if (w.e(e10)) {
                throw new IOException(e10);
            }
            throw e10;
        }
    }
}
