package ze;

import java.io.IOException;
import java.io.OutputStream;
import kotlin.Metadata;

/* JADX INFO: renamed from: ze.B, reason: from toString */
/* JADX INFO: compiled from: JvmOkio.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lze/B;", "Lze/J;", "Ljava/io/OutputStream;", "out", "Lze/M;", "timeout", "<init>", "(Ljava/io/OutputStream;Lze/M;)V", "Lze/e;", "source", "", "byteCount", "Lqc/E;", "F0", "(Lze/e;J)V", "flush", "()V", "close", "h", "()Lze/M;", "", "toString", "()Ljava/lang/String;", "q", "Ljava/io/OutputStream;", "u", "Lze/M;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
final class sink implements J {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final OutputStream out;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final M timeout;

    public sink(OutputStream out, M timeout) {
        kotlin.jvm.internal.l.g(out, "out");
        kotlin.jvm.internal.l.g(timeout, "timeout");
        this.out = out;
        this.timeout = timeout;
    }

    @Override // ze.J
    public void F0(C3373e source, long byteCount) throws IOException {
        kotlin.jvm.internal.l.g(source, "source");
        C3370b.b(source.getSize(), 0L, byteCount);
        while (byteCount > 0) {
            this.timeout.f();
            G g10 = source.head;
            kotlin.jvm.internal.l.d(g10);
            int iMin = (int) Math.min(byteCount, g10.limit - g10.pos);
            this.out.write(g10.data, g10.pos, iMin);
            g10.pos += iMin;
            long j10 = iMin;
            byteCount -= j10;
            source.t1(source.getSize() - j10);
            if (g10.pos == g10.limit) {
                source.head = g10.b();
                H.b(g10);
            }
        }
    }

    @Override // ze.J, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.out.close();
    }

    @Override // ze.J, java.io.Flushable
    public void flush() throws IOException {
        this.out.flush();
    }

    @Override // ze.J
    /* JADX INFO: renamed from: h, reason: from getter */
    public M getF50846q() {
        return this.timeout;
    }

    public String toString() {
        return "sink(" + this.out + ')';
    }
}
