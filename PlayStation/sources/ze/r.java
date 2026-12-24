package ze;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import kotlin.Metadata;

/* JADX INFO: compiled from: InflaterSource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0011J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0019\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lze/r;", "Lze/L;", "Lze/g;", "source", "Ljava/util/zip/Inflater;", "inflater", "<init>", "(Lze/g;Ljava/util/zip/Inflater;)V", "(Lze/L;Ljava/util/zip/Inflater;)V", "Lqc/E;", "p", "()V", "Lze/e;", "sink", "", "byteCount", "x1", "(Lze/e;J)J", "b", "", "c", "()Z", "Lze/M;", "h", "()Lze/M;", "close", "q", "Lze/g;", "u", "Ljava/util/zip/Inflater;", "", "v", "I", "bufferBytesHeldByInflater", "w", "Z", "closed", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class r implements L {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3375g source;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final Inflater inflater;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private int bufferBytesHeldByInflater;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private boolean closed;

    public r(InterfaceC3375g source, Inflater inflater) {
        kotlin.jvm.internal.l.g(source, "source");
        kotlin.jvm.internal.l.g(inflater, "inflater");
        this.source = source;
        this.inflater = inflater;
    }

    private final void p() {
        int i10 = this.bufferBytesHeldByInflater;
        if (i10 == 0) {
            return;
        }
        int remaining = i10 - this.inflater.getRemaining();
        this.bufferBytesHeldByInflater -= remaining;
        this.source.skip(remaining);
    }

    public final long b(C3373e sink, long byteCount) throws IOException {
        kotlin.jvm.internal.l.g(sink, "sink");
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        if (byteCount == 0) {
            return 0L;
        }
        try {
            G gJ1 = sink.J1(1);
            int iMin = (int) Math.min(byteCount, 8192 - gJ1.limit);
            c();
            int iInflate = this.inflater.inflate(gJ1.data, gJ1.limit, iMin);
            p();
            if (iInflate > 0) {
                gJ1.limit += iInflate;
                long j10 = iInflate;
                sink.t1(sink.getSize() + j10);
                return j10;
            }
            if (gJ1.pos == gJ1.limit) {
                sink.head = gJ1.b();
                H.b(gJ1);
            }
            return 0L;
        } catch (DataFormatException e10) {
            throw new IOException(e10);
        }
    }

    public final boolean c() {
        if (!this.inflater.needsInput()) {
            return false;
        }
        if (this.source.X()) {
            return true;
        }
        G g10 = this.source.e().head;
        kotlin.jvm.internal.l.d(g10);
        int i10 = g10.limit;
        int i11 = g10.pos;
        int i12 = i10 - i11;
        this.bufferBytesHeldByInflater = i12;
        this.inflater.setInput(g10.data, i11, i12);
        return false;
    }

    @Override // ze.L, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.closed) {
            return;
        }
        this.inflater.end();
        this.closed = true;
        this.source.close();
    }

    @Override // ze.L
    public M h() {
        return this.source.h();
    }

    @Override // ze.L
    public long x1(C3373e sink, long byteCount) throws IOException {
        kotlin.jvm.internal.l.g(sink, "sink");
        do {
            long jB = b(sink, byteCount);
            if (jB > 0) {
                return jB;
            }
            if (this.inflater.finished() || this.inflater.needsDictionary()) {
                return -1L;
            }
        } while (!this.source.X());
        throw new EOFException("source exhausted prematurely");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public r(L source, Inflater inflater) {
        this(w.d(source), inflater);
        kotlin.jvm.internal.l.g(source, "source");
        kotlin.jvm.internal.l.g(inflater, "inflater");
    }
}
