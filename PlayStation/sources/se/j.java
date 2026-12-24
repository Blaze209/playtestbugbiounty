package se;

import app.notifee.core.event.NotificationEvent;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import ze.C3373e;
import ze.InterfaceC3374f;

/* JADX INFO: compiled from: Http2Writer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0012\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 R2\u00020\u0001:\u0001SB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0019\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\f¢\u0006\u0004\b\u001b\u0010\u0010J\u001d\u0010\u001e\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\b¢\u0006\u0004\b \u0010!J/\u0010%\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b%\u0010&J/\u0010)\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010'\u001a\u00020\b2\b\u0010(\u001a\u0004\u0018\u00010#2\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b)\u0010*J\u0015\u0010,\u001a\u00020\f2\u0006\u0010+\u001a\u00020\u0011¢\u0006\u0004\b,\u0010\u0014J%\u00100\u001a\u00020\f2\u0006\u0010-\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\b2\u0006\u0010/\u001a\u00020\b¢\u0006\u0004\b0\u00101J%\u00105\u001a\u00020\f2\u0006\u00102\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\u001d\u00108\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u00107\u001a\u00020\n¢\u0006\u0004\b8\u0010\u000eJ-\u0010;\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u00109\u001a\u00020\b2\u0006\u0010:\u001a\u00020\b2\u0006\u0010'\u001a\u00020\b¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\fH\u0016¢\u0006\u0004\b=\u0010\u0010J+\u0010?\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b?\u0010@R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010G\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010I\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010?R\u0016\u0010K\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010DR\u0017\u0010Q\u001a\u00020L8\u0006¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P¨\u0006T"}, d2 = {"Lse/j;", "Ljava/io/Closeable;", "Lze/f;", "sink", "", "client", "<init>", "(Lze/f;Z)V", "", "streamId", "", "byteCount", "Lqc/E;", "m0", "(IJ)V", "c", "()V", "Lse/m;", "peerSettings", "b", "(Lse/m;)V", "promisedStreamId", "", "Lse/c;", "requestHeaders", "b0", "(IILjava/util/List;)V", "flush", "Lse/b;", "errorCode", "e0", "(ILse/b;)V", "S", "()I", "outFinished", "Lze/e;", "source", "p", "(ZILze/e;I)V", "flags", "buffer", "t", "(IILze/e;I)V", "settings", "i0", "ack", "payload1", "payload2", "T", "(ZII)V", "lastGoodStreamId", "", "debugData", "D", "(ILse/b;[B)V", "windowSizeIncrement", "j0", "length", "type", "A", "(IIII)V", "close", "headerBlock", "I", "(ZILjava/util/List;)V", "q", "Lze/f;", "u", "Z", "v", "Lze/e;", "hpackBuffer", "w", "maxFrameSize", "x", "closed", "Lse/d$b;", "y", "Lse/d$b;", "getHpackWriter", "()Lse/d$b;", "hpackWriter", "z", "a", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class j implements Closeable {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3374f sink;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final boolean client;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final C3373e hpackBuffer;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private int maxFrameSize;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private boolean closed;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final d.b hpackWriter;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final Logger f46554A = Logger.getLogger(e.class.getName());

    public j(InterfaceC3374f sink, boolean z10) {
        kotlin.jvm.internal.l.g(sink, "sink");
        this.sink = sink;
        this.client = z10;
        C3373e c3373e = new C3373e();
        this.hpackBuffer = c3373e;
        this.maxFrameSize = 16384;
        this.hpackWriter = new d.b(0, false, c3373e, 3, null);
    }

    private final void m0(int streamId, long byteCount) {
        while (byteCount > 0) {
            long jMin = Math.min(this.maxFrameSize, byteCount);
            byteCount -= jMin;
            A(streamId, (int) jMin, 9, byteCount == 0 ? 4 : 0);
            this.sink.F0(this.hpackBuffer, jMin);
        }
    }

    public final void A(int streamId, int length, int type, int flags) {
        Logger logger = f46554A;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(e.f46423a.c(false, streamId, length, type, flags));
        }
        if (length > this.maxFrameSize) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.maxFrameSize + ": " + length).toString());
        }
        if ((Integer.MIN_VALUE & streamId) != 0) {
            throw new IllegalArgumentException(("reserved bit set: " + streamId).toString());
        }
        le.e.c0(this.sink, length);
        this.sink.Y(type & 255);
        this.sink.Y(flags & 255);
        this.sink.Q(streamId & Integer.MAX_VALUE);
    }

    public final synchronized void D(int lastGoodStreamId, b errorCode, byte[] debugData) {
        try {
            kotlin.jvm.internal.l.g(errorCode, "errorCode");
            kotlin.jvm.internal.l.g(debugData, "debugData");
            if (this.closed) {
                throw new IOException("closed");
            }
            if (errorCode.getHttpCode() == -1) {
                throw new IllegalArgumentException("errorCode.httpCode == -1");
            }
            A(0, debugData.length + 8, 7, 0);
            this.sink.Q(lastGoodStreamId);
            this.sink.Q(errorCode.getHttpCode());
            if (!(debugData.length == 0)) {
                this.sink.k1(debugData);
            }
            this.sink.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void I(boolean outFinished, int streamId, List<c> headerBlock) {
        kotlin.jvm.internal.l.g(headerBlock, "headerBlock");
        if (this.closed) {
            throw new IOException("closed");
        }
        this.hpackWriter.g(headerBlock);
        long size = this.hpackBuffer.getSize();
        long jMin = Math.min(this.maxFrameSize, size);
        int i10 = size == jMin ? 4 : 0;
        if (outFinished) {
            i10 |= 1;
        }
        A(streamId, (int) jMin, 1, i10);
        this.sink.F0(this.hpackBuffer, jMin);
        if (size > jMin) {
            m0(streamId, size - jMin);
        }
    }

    /* JADX INFO: renamed from: S, reason: from getter */
    public final int getMaxFrameSize() {
        return this.maxFrameSize;
    }

    public final synchronized void T(boolean ack, int payload1, int payload2) {
        if (this.closed) {
            throw new IOException("closed");
        }
        A(0, 8, 6, ack ? 1 : 0);
        this.sink.Q(payload1);
        this.sink.Q(payload2);
        this.sink.flush();
    }

    public final synchronized void b(m peerSettings) {
        try {
            kotlin.jvm.internal.l.g(peerSettings, "peerSettings");
            if (this.closed) {
                throw new IOException("closed");
            }
            this.maxFrameSize = peerSettings.e(this.maxFrameSize);
            if (peerSettings.b() != -1) {
                this.hpackWriter.e(peerSettings.b());
            }
            A(0, 0, 4, 1);
            this.sink.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b0(int streamId, int promisedStreamId, List<c> requestHeaders) {
        kotlin.jvm.internal.l.g(requestHeaders, "requestHeaders");
        if (this.closed) {
            throw new IOException("closed");
        }
        this.hpackWriter.g(requestHeaders);
        long size = this.hpackBuffer.getSize();
        int iMin = (int) Math.min(((long) this.maxFrameSize) - 4, size);
        long j10 = iMin;
        A(streamId, iMin + 4, 5, size == j10 ? 4 : 0);
        this.sink.Q(promisedStreamId & Integer.MAX_VALUE);
        this.sink.F0(this.hpackBuffer, j10);
        if (size > j10) {
            m0(streamId, size - j10);
        }
    }

    public final synchronized void c() {
        try {
            if (this.closed) {
                throw new IOException("closed");
            }
            if (this.client) {
                Logger logger = f46554A;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(le.e.t(">> CONNECTION " + e.CONNECTION_PREFACE.p(), new Object[0]));
                }
                this.sink.x(e.CONNECTION_PREFACE);
                this.sink.flush();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.closed = true;
        this.sink.close();
    }

    public final synchronized void e0(int streamId, b errorCode) {
        kotlin.jvm.internal.l.g(errorCode, "errorCode");
        if (this.closed) {
            throw new IOException("closed");
        }
        if (errorCode.getHttpCode() == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        A(streamId, 4, 3, 0);
        this.sink.Q(errorCode.getHttpCode());
        this.sink.flush();
    }

    public final synchronized void flush() {
        if (this.closed) {
            throw new IOException("closed");
        }
        this.sink.flush();
    }

    public final synchronized void i0(m settings) {
        int i10;
        try {
            kotlin.jvm.internal.l.g(settings, "settings");
            if (this.closed) {
                throw new IOException("closed");
            }
            int i11 = 0;
            A(0, settings.i() * 6, 4, 0);
            while (i11 < 10) {
                if (settings.f(i11)) {
                    if (i11 != 4) {
                        i10 = i11 != 7 ? i11 : 4;
                    } else {
                        i10 = 3;
                    }
                    this.sink.L(i10);
                    this.sink.Q(settings.a(i11));
                }
                i11++;
            }
            this.sink.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void j0(int streamId, long windowSizeIncrement) {
        if (this.closed) {
            throw new IOException("closed");
        }
        if (windowSizeIncrement == 0 || windowSizeIncrement > 2147483647L) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + windowSizeIncrement).toString());
        }
        A(streamId, 4, 8, 0);
        this.sink.Q((int) windowSizeIncrement);
        this.sink.flush();
    }

    public final synchronized void p(boolean outFinished, int streamId, C3373e source, int byteCount) {
        if (this.closed) {
            throw new IOException("closed");
        }
        t(streamId, outFinished ? 1 : 0, source, byteCount);
    }

    public final void t(int streamId, int flags, C3373e buffer, int byteCount) {
        A(streamId, byteCount, 0, flags);
        if (byteCount > 0) {
            InterfaceC3374f interfaceC3374f = this.sink;
            kotlin.jvm.internal.l.d(buffer);
            interfaceC3374f.F0(buffer, byteCount);
        }
    }
}
