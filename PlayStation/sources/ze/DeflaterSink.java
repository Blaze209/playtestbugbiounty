package ze;

import java.io.IOException;
import java.util.zip.Deflater;
import kotlin.Metadata;

/* JADX INFO: renamed from: ze.i, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: DeflaterSink.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010$\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lze/i;", "Lze/J;", "Lze/f;", "sink", "Ljava/util/zip/Deflater;", "deflater", "<init>", "(Lze/f;Ljava/util/zip/Deflater;)V", "(Lze/J;Ljava/util/zip/Deflater;)V", "", "syncFlush", "Lqc/E;", "b", "(Z)V", "Lze/e;", "source", "", "byteCount", "F0", "(Lze/e;J)V", "flush", "()V", "c", "close", "Lze/M;", "h", "()Lze/M;", "", "toString", "()Ljava/lang/String;", "q", "Lze/f;", "u", "Ljava/util/zip/Deflater;", "v", "Z", "closed", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DeflaterSink implements J {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3374f sink;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final Deflater deflater;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private boolean closed;

    public DeflaterSink(InterfaceC3374f sink, Deflater deflater) {
        kotlin.jvm.internal.l.g(sink, "sink");
        kotlin.jvm.internal.l.g(deflater, "deflater");
        this.sink = sink;
        this.deflater = deflater;
    }

    private final void b(boolean syncFlush) throws IOException {
        G gJ1;
        int iDeflate;
        C3373e bufferField = this.sink.getBufferField();
        while (true) {
            gJ1 = bufferField.J1(1);
            if (syncFlush) {
                try {
                    Deflater deflater = this.deflater;
                    byte[] bArr = gJ1.data;
                    int i10 = gJ1.limit;
                    iDeflate = deflater.deflate(bArr, i10, 8192 - i10, 2);
                } catch (NullPointerException e10) {
                    throw new IOException("Deflater already closed", e10);
                }
            } else {
                Deflater deflater2 = this.deflater;
                byte[] bArr2 = gJ1.data;
                int i11 = gJ1.limit;
                iDeflate = deflater2.deflate(bArr2, i11, 8192 - i11);
            }
            if (iDeflate > 0) {
                gJ1.limit += iDeflate;
                bufferField.t1(bufferField.getSize() + ((long) iDeflate));
                this.sink.g0();
            } else if (this.deflater.needsInput()) {
                break;
            }
        }
        if (gJ1.pos == gJ1.limit) {
            bufferField.head = gJ1.b();
            H.b(gJ1);
        }
    }

    @Override // ze.J
    public void F0(C3373e source, long byteCount) throws IOException {
        kotlin.jvm.internal.l.g(source, "source");
        C3370b.b(source.getSize(), 0L, byteCount);
        while (byteCount > 0) {
            G g10 = source.head;
            kotlin.jvm.internal.l.d(g10);
            int iMin = (int) Math.min(byteCount, g10.limit - g10.pos);
            this.deflater.setInput(g10.data, g10.pos, iMin);
            b(false);
            long j10 = iMin;
            source.t1(source.getSize() - j10);
            int i10 = g10.pos + iMin;
            g10.pos = i10;
            if (i10 == g10.limit) {
                source.head = g10.b();
                H.b(g10);
            }
            byteCount -= j10;
        }
    }

    public final void c() throws IOException {
        this.deflater.finish();
        b(false);
    }

    @Override // ze.J, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.closed) {
            return;
        }
        c();
        th = null;
        try {
            this.deflater.end();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        try {
            this.sink.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.closed = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // ze.J, java.io.Flushable
    public void flush() throws IOException {
        b(true);
        this.sink.flush();
    }

    @Override // ze.J
    /* JADX INFO: renamed from: h */
    public M getF50846q() {
        return this.sink.getF50846q();
    }

    public String toString() {
        return "DeflaterSink(" + this.sink + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DeflaterSink(J sink, Deflater deflater) {
        this(w.c(sink), deflater);
        kotlin.jvm.internal.l.g(sink, "sink");
        kotlin.jvm.internal.l.g(deflater, "deflater");
    }
}
