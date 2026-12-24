package se;

import app.notifee.core.event.NotificationEvent;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import ke.t;
import kotlin.Metadata;
import p262qc.E;
import ze.C3371c;
import ze.C3373e;
import ze.InterfaceC3375g;
import ze.J;
import ze.L;
import ze.M;

/* JADX INFO: compiled from: Http2Stream.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u0000 T2\u00020\u0001:\u0004.*0\u001eB3\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0017J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\u001d2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b \u0010!J\u001d\u0010%\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u0002¢\u0006\u0004\b%\u0010&J\u001d\u0010'\u001a\u00020\u001d2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b'\u0010(J\u0015\u0010)\u001a\u00020\u001d2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b)\u0010!J\u000f\u0010*\u001a\u00020\u001dH\u0000¢\u0006\u0004\b*\u0010+J\u0015\u0010.\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u001dH\u0000¢\u0006\u0004\b0\u0010+J\u000f\u00101\u001a\u00020\u001dH\u0000¢\u0006\u0004\b1\u0010+R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u00102\u001a\u0004\b3\u00104R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b*\u00105\u001a\u0004\b6\u00107R*\u0010=\u001a\u00020,2\u0006\u00108\u001a\u00020,8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010/R*\u0010@\u001a\u00020,2\u0006\u00108\u001a\u00020,8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u00109\u001a\u0004\b>\u0010;\"\u0004\b?\u0010/R*\u0010C\u001a\u00020,2\u0006\u00108\u001a\u00020,8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u00109\u001a\u0004\bA\u0010;\"\u0004\bB\u0010/R*\u0010F\u001a\u00020,2\u0006\u00108\u001a\u00020,8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b \u00109\u001a\u0004\bD\u0010;\"\u0004\bE\u0010/R\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020\t0G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010HR\u0016\u0010L\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u001e\u0010#\u001a\u00060MR\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\u001e\u0010V\u001a\u00060RR\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b3\u0010S\u001a\u0004\bT\u0010UR\u001e\u0010[\u001a\u00060WR\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b>\u0010X\u001a\u0004\bY\u0010ZR\u001e\u0010]\u001a\u00060WR\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b:\u0010X\u001a\u0004\b\\\u0010ZR$\u0010\u000e\u001a\u0004\u0018\u00010\r8@@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bY\u0010^\u001a\u0004\bJ\u0010_\"\u0004\b`\u0010!R$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010a\u001a\u0004\bN\u0010b\"\u0004\bc\u0010dR\u0011\u0010g\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\be\u0010fR\u0011\u0010i\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\bh\u0010f¨\u0006j"}, d2 = {"Lse/i;", "", "", "id", "Lse/f;", "connection", "", "outFinished", "inFinished", "Lke/t;", "headers", "<init>", "(ILse/f;ZZLke/t;)V", "Lse/b;", "errorCode", "Ljava/io/IOException;", "errorException", "e", "(Lse/b;Ljava/io/IOException;)Z", "C", "()Lke/t;", "Lze/M;", "v", "()Lze/M;", "E", "Lze/J;", "n", "()Lze/J;", "rstStatusCode", "Lqc/E;", "d", "(Lse/b;Ljava/io/IOException;)V", "f", "(Lse/b;)V", "Lze/g;", "source", "length", "w", "(Lze/g;I)V", "x", "(Lke/t;Z)V", "y", "b", "()V", "", "delta", "a", "(J)V", "c", "D", "I", "j", "()I", "Lse/f;", "g", "()Lse/f;", "<set-?>", "J", "l", "()J", "A", "readBytesTotal", "k", "z", "readBytesAcknowledged", "r", "B", "writeBytesTotal", "q", "setWriteBytesMaximum$okhttp", "writeBytesMaximum", "Ljava/util/ArrayDeque;", "Ljava/util/ArrayDeque;", "headersQueue", "h", "Z", "hasResponseHeaders", "Lse/i$c;", "i", "Lse/i$c;", "p", "()Lse/i$c;", "Lse/i$b;", "Lse/i$b;", "o", "()Lse/i$b;", "sink", "Lse/i$d;", "Lse/i$d;", "m", "()Lse/i$d;", "readTimeout", "s", "writeTimeout", "Lse/b;", "()Lse/b;", "setErrorCode$okhttp", "Ljava/io/IOException;", "()Ljava/io/IOException;", "setErrorException$okhttp", "(Ljava/io/IOException;)V", "u", "()Z", "isOpen", "t", "isLocallyInitiated", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int id;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final f connection;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private long readBytesTotal;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private long readBytesAcknowledged;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private long writeBytesTotal;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private long writeBytesMaximum;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final ArrayDeque<t> headersQueue;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private boolean hasResponseHeaders;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final c source;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final b sink;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final d readTimeout;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final d writeTimeout;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private se.b errorCode;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private IOException errorException;

    /* JADX INFO: compiled from: Http2Stream.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\tR\u0014\u0010\u001d\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR$\u0010%\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010)\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\u0017\u001a\u0004\b'\u0010\u0019\"\u0004\b(\u0010\t¨\u0006*"}, d2 = {"Lse/i$b;", "Lze/J;", "", "finished", "<init>", "(Lse/i;Z)V", "outFinishedOnLastFrame", "Lqc/E;", "b", "(Z)V", "Lze/e;", "source", "", "byteCount", "F0", "(Lze/e;J)V", "flush", "()V", "Lze/M;", "h", "()Lze/M;", "close", "q", "Z", "p", "()Z", "setFinished", "u", "Lze/e;", "sendBuffer", "Lke/t;", "v", "Lke/t;", "getTrailers", "()Lke/t;", "setTrailers", "(Lke/t;)V", "trailers", "w", "c", "setClosed", "closed", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public final class b implements J {

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private boolean finished;

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private final C3373e sendBuffer = new C3373e();

        /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
        private t trailers;

        /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
        private boolean closed;

        public b(boolean z10) {
            this.finished = z10;
        }

        private final void b(boolean outFinishedOnLastFrame) throws IOException {
            long jMin;
            boolean z10;
            i iVar = i.this;
            synchronized (iVar) {
                try {
                    iVar.getWriteTimeout().v();
                    while (iVar.getWriteBytesTotal() >= iVar.getWriteBytesMaximum() && !this.finished && !this.closed && iVar.h() == null) {
                        try {
                            iVar.D();
                        } catch (Throwable th) {
                            iVar.getWriteTimeout().C();
                            throw th;
                        }
                    }
                    iVar.getWriteTimeout().C();
                    iVar.c();
                    jMin = Math.min(iVar.getWriteBytesMaximum() - iVar.getWriteBytesTotal(), this.sendBuffer.getSize());
                    iVar.B(iVar.getWriteBytesTotal() + jMin);
                    z10 = outFinishedOnLastFrame && jMin == this.sendBuffer.getSize();
                    E e10 = E.f45250a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            i.this.getWriteTimeout().v();
            try {
                i.this.getConnection().e2(i.this.getId(), z10, this.sendBuffer, jMin);
            } finally {
                i.this.getWriteTimeout().C();
            }
        }

        @Override // ze.J
        public void F0(C3373e source, long byteCount) throws IOException {
            kotlin.jvm.internal.l.g(source, "source");
            i iVar = i.this;
            if (!le.e.f39778h || !Thread.holdsLock(iVar)) {
                this.sendBuffer.F0(source, byteCount);
                while (this.sendBuffer.getSize() >= 16384) {
                    b(false);
                }
            } else {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + iVar);
            }
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getClosed() {
            return this.closed;
        }

        @Override // ze.J, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            i iVar = i.this;
            if (le.e.f39778h && Thread.holdsLock(iVar)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + iVar);
            }
            i iVar2 = i.this;
            synchronized (iVar2) {
                if (this.closed) {
                    return;
                }
                boolean z10 = iVar2.h() == null;
                E e10 = E.f45250a;
                if (!i.this.getSink().finished) {
                    boolean z11 = this.sendBuffer.getSize() > 0;
                    if (this.trailers != null) {
                        while (this.sendBuffer.getSize() > 0) {
                            b(false);
                        }
                        f connection = i.this.getConnection();
                        int id2 = i.this.getId();
                        t tVar = this.trailers;
                        kotlin.jvm.internal.l.d(tVar);
                        connection.f2(id2, z10, le.e.P(tVar));
                    } else if (z11) {
                        while (this.sendBuffer.getSize() > 0) {
                            b(true);
                        }
                    } else if (z10) {
                        i.this.getConnection().e2(i.this.getId(), true, null, 0L);
                    }
                }
                synchronized (i.this) {
                    this.closed = true;
                    E e11 = E.f45250a;
                }
                i.this.getConnection().flush();
                i.this.b();
            }
        }

        @Override // ze.J, java.io.Flushable
        public void flush() throws IOException {
            i iVar = i.this;
            if (le.e.f39778h && Thread.holdsLock(iVar)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + iVar);
            }
            i iVar2 = i.this;
            synchronized (iVar2) {
                iVar2.c();
                E e10 = E.f45250a;
            }
            while (this.sendBuffer.getSize() > 0) {
                b(false);
                i.this.getConnection().flush();
            }
        }

        @Override // ze.J
        /* JADX INFO: renamed from: h */
        public M getF50846q() {
            return i.this.getWriteTimeout();
        }

        /* JADX INFO: renamed from: p, reason: from getter */
        public final boolean getFinished() {
            return this.finished;
        }
    }

    /* JADX INFO: compiled from: Http2Stream.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\"\u0010\u0005\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0017\u0010&\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010)\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b'\u0010#\u001a\u0004\b(\u0010%R$\u00101\u001a\u0004\u0018\u00010*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00105\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b2\u0010\u001d\u001a\u0004\b3\u0010\u001f\"\u0004\b4\u0010!¨\u00066"}, d2 = {"Lse/i$c;", "Lze/L;", "", "maxByteCount", "", "finished", "<init>", "(Lse/i;JZ)V", "read", "Lqc/E;", "D", "(J)V", "Lze/e;", "sink", "byteCount", "x1", "(Lze/e;J)J", "Lze/g;", "source", "p", "(Lze/g;J)V", "Lze/M;", "h", "()Lze/M;", "close", "()V", "q", "J", "u", "Z", "c", "()Z", "t", "(Z)V", "v", "Lze/e;", "getReceiveBuffer", "()Lze/e;", "receiveBuffer", "w", "getReadBuffer", "readBuffer", "Lke/t;", "x", "Lke/t;", "getTrailers", "()Lke/t;", "A", "(Lke/t;)V", "trailers", "y", "b", "setClosed$okhttp", "closed", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public final class c implements L {

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private final long maxByteCount;

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private boolean finished;

        /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
        private final C3373e receiveBuffer = new C3373e();

        /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
        private final C3373e readBuffer = new C3373e();

        /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
        private t trailers;

        /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
        private boolean closed;

        public c(long j10, boolean z10) {
            this.maxByteCount = j10;
            this.finished = z10;
        }

        private final void D(long read) {
            i iVar = i.this;
            if (!le.e.f39778h || !Thread.holdsLock(iVar)) {
                i.this.getConnection().d2(read);
                return;
            }
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + iVar);
        }

        public final void A(t tVar) {
            this.trailers = tVar;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getClosed() {
            return this.closed;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getFinished() {
            return this.finished;
        }

        @Override // ze.L, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            long size;
            i iVar = i.this;
            synchronized (iVar) {
                this.closed = true;
                size = this.readBuffer.getSize();
                this.readBuffer.I();
                kotlin.jvm.internal.l.e(iVar, "null cannot be cast to non-null type java.lang.Object");
                iVar.notifyAll();
                E e10 = E.f45250a;
            }
            if (size > 0) {
                D(size);
            }
            i.this.b();
        }

        @Override // ze.L
        /* JADX INFO: renamed from: h */
        public M getTimeout() {
            return i.this.getReadTimeout();
        }

        public final void p(InterfaceC3375g source, long byteCount) throws EOFException {
            boolean z10;
            boolean z11;
            kotlin.jvm.internal.l.g(source, "source");
            i iVar = i.this;
            if (le.e.f39778h && Thread.holdsLock(iVar)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + iVar);
            }
            long j10 = byteCount;
            while (j10 > 0) {
                synchronized (i.this) {
                    z10 = this.finished;
                    z11 = this.readBuffer.getSize() + j10 > this.maxByteCount;
                    E e10 = E.f45250a;
                }
                if (z11) {
                    source.skip(j10);
                    i.this.f(se.b.FLOW_CONTROL_ERROR);
                    return;
                }
                if (z10) {
                    source.skip(j10);
                    return;
                }
                long jX1 = source.x1(this.receiveBuffer, j10);
                if (jX1 == -1) {
                    throw new EOFException();
                }
                j10 -= jX1;
                i iVar2 = i.this;
                synchronized (iVar2) {
                    try {
                        if (this.closed) {
                            this.receiveBuffer.I();
                        } else {
                            boolean z12 = this.readBuffer.getSize() == 0;
                            this.readBuffer.v1(this.receiveBuffer);
                            if (z12) {
                                kotlin.jvm.internal.l.e(iVar2, "null cannot be cast to non-null type java.lang.Object");
                                iVar2.notifyAll();
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            D(byteCount);
        }

        public final void t(boolean z10) {
            this.finished = z10;
        }

        @Override // ze.L
        public long x1(C3373e sink, long byteCount) throws IOException {
            IOException errorException;
            boolean z10;
            long jX1;
            kotlin.jvm.internal.l.g(sink, "sink");
            long j10 = 0;
            if (byteCount < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
            }
            while (true) {
                i iVar = i.this;
                synchronized (iVar) {
                    iVar.getReadTimeout().v();
                    try {
                        if (iVar.h() == null || this.finished) {
                            errorException = null;
                        } else {
                            errorException = iVar.getErrorException();
                            if (errorException == null) {
                                se.b bVarH = iVar.h();
                                kotlin.jvm.internal.l.d(bVarH);
                                errorException = new n(bVarH);
                            }
                        }
                        if (this.closed) {
                            throw new IOException("stream closed");
                        }
                        z10 = false;
                        if (this.readBuffer.getSize() > j10) {
                            C3373e c3373e = this.readBuffer;
                            jX1 = c3373e.x1(sink, Math.min(byteCount, c3373e.getSize()));
                            iVar.A(iVar.getReadBytesTotal() + jX1);
                            long readBytesTotal = iVar.getReadBytesTotal() - iVar.getReadBytesAcknowledged();
                            if (errorException == null && readBytesTotal >= iVar.getConnection().getOkHttpSettings().c() / 2) {
                                iVar.getConnection().j2(iVar.getId(), readBytesTotal);
                                iVar.z(iVar.getReadBytesTotal());
                            }
                        } else {
                            if (!this.finished && errorException == null) {
                                iVar.D();
                                z10 = true;
                            }
                            jX1 = -1;
                        }
                        iVar.getReadTimeout().C();
                        E e10 = E.f45250a;
                    } catch (Throwable th) {
                        iVar.getReadTimeout().C();
                        throw th;
                    }
                    throw th;
                }
                if (!z10) {
                    if (jX1 != -1) {
                        return jX1;
                    }
                    if (errorException == null) {
                        return -1L;
                    }
                    throw errorException;
                }
                j10 = 0;
            }
        }
    }

    /* JADX INFO: compiled from: Http2Stream.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0006¨\u0006\f"}, d2 = {"Lse/i$d;", "Lze/c;", "<init>", "(Lse/i;)V", "Lqc/E;", "B", "()V", "Ljava/io/IOException;", "cause", "x", "(Ljava/io/IOException;)Ljava/io/IOException;", "C", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public final class d extends C3371c {
        public d() {
        }

        @Override // ze.C3371c
        protected void B() {
            i.this.f(se.b.CANCEL);
            i.this.getConnection().X1();
        }

        public final void C() throws IOException {
            if (w()) {
                throw x(null);
            }
        }

        @Override // ze.C3371c
        protected IOException x(IOException cause) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (cause != null) {
                socketTimeoutException.initCause(cause);
            }
            return socketTimeoutException;
        }
    }

    public i(int i10, f connection, boolean z10, boolean z11, t tVar) {
        kotlin.jvm.internal.l.g(connection, "connection");
        this.id = i10;
        this.connection = connection;
        this.writeBytesMaximum = connection.getPeerSettings().c();
        ArrayDeque<t> arrayDeque = new ArrayDeque<>();
        this.headersQueue = arrayDeque;
        this.source = new c(connection.getOkHttpSettings().c(), z11);
        this.sink = new b(z10);
        this.readTimeout = new d();
        this.writeTimeout = new d();
        if (tVar == null) {
            if (!t()) {
                throw new IllegalStateException("remotely-initiated streams should have headers");
            }
        } else {
            if (t()) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
            }
            arrayDeque.add(tVar);
        }
    }

    private final boolean e(se.b errorCode, IOException errorException) {
        if (le.e.f39778h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            if (this.errorCode != null) {
                return false;
            }
            this.errorCode = errorCode;
            this.errorException = errorException;
            kotlin.jvm.internal.l.e(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
            if (this.source.getFinished() && this.sink.getFinished()) {
                return false;
            }
            E e10 = E.f45250a;
            this.connection.W1(this.id);
            return true;
        }
    }

    public final void A(long j10) {
        this.readBytesTotal = j10;
    }

    public final void B(long j10) {
        this.writeBytesTotal = j10;
    }

    public final synchronized t C() {
        t tVarRemoveFirst;
        this.readTimeout.v();
        while (this.headersQueue.isEmpty() && this.errorCode == null) {
            try {
                D();
            } catch (Throwable th) {
                this.readTimeout.C();
                throw th;
            }
        }
        this.readTimeout.C();
        if (this.headersQueue.isEmpty()) {
            IOException iOException = this.errorException;
            if (iOException != null) {
                throw iOException;
            }
            se.b bVar = this.errorCode;
            kotlin.jvm.internal.l.d(bVar);
            throw new n(bVar);
        }
        tVarRemoveFirst = this.headersQueue.removeFirst();
        kotlin.jvm.internal.l.f(tVarRemoveFirst, "headersQueue.removeFirst()");
        return tVarRemoveFirst;
    }

    public final void D() throws InterruptedIOException {
        try {
            kotlin.jvm.internal.l.e(this, "null cannot be cast to non-null type java.lang.Object");
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    public final M E() {
        return this.writeTimeout;
    }

    public final void a(long delta) {
        this.writeBytesMaximum += delta;
        if (delta > 0) {
            kotlin.jvm.internal.l.e(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    public final void b() {
        boolean z10;
        boolean zU;
        if (le.e.f39778h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            try {
                z10 = !this.source.getFinished() && this.source.getClosed() && (this.sink.getFinished() || this.sink.getClosed());
                zU = u();
                E e10 = E.f45250a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            d(se.b.CANCEL, null);
        } else {
            if (zU) {
                return;
            }
            this.connection.W1(this.id);
        }
    }

    public final void c() throws IOException {
        if (this.sink.getClosed()) {
            throw new IOException("stream closed");
        }
        if (this.sink.getFinished()) {
            throw new IOException("stream finished");
        }
        if (this.errorCode != null) {
            IOException iOException = this.errorException;
            if (iOException != null) {
                throw iOException;
            }
            se.b bVar = this.errorCode;
            kotlin.jvm.internal.l.d(bVar);
            throw new n(bVar);
        }
    }

    public final void d(se.b rstStatusCode, IOException errorException) {
        kotlin.jvm.internal.l.g(rstStatusCode, "rstStatusCode");
        if (e(rstStatusCode, errorException)) {
            this.connection.h2(this.id, rstStatusCode);
        }
    }

    public final void f(se.b errorCode) {
        kotlin.jvm.internal.l.g(errorCode, "errorCode");
        if (e(errorCode, null)) {
            this.connection.i2(this.id, errorCode);
        }
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final f getConnection() {
        return this.connection;
    }

    public final synchronized se.b h() {
        return this.errorCode;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final IOException getErrorException() {
        return this.errorException;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final long getReadBytesAcknowledged() {
        return this.readBytesAcknowledged;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final long getReadBytesTotal() {
        return this.readBytesTotal;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final d getReadTimeout() {
        return this.readTimeout;
    }

    public final J n() {
        synchronized (this) {
            try {
                if (!this.hasResponseHeaders && !t()) {
                    throw new IllegalStateException("reply before requesting the sink");
                }
                E e10 = E.f45250a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.sink;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final b getSink() {
        return this.sink;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final c getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final long getWriteBytesMaximum() {
        return this.writeBytesMaximum;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final long getWriteBytesTotal() {
        return this.writeBytesTotal;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final d getWriteTimeout() {
        return this.writeTimeout;
    }

    public final boolean t() {
        return this.connection.getClient() == ((this.id & 1) == 1);
    }

    public final synchronized boolean u() {
        try {
            if (this.errorCode != null) {
                return false;
            }
            if (this.source.getFinished() || this.source.getClosed()) {
                if ((this.sink.getFinished() || this.sink.getClosed()) && this.hasResponseHeaders) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final M v() {
        return this.readTimeout;
    }

    public final void w(InterfaceC3375g source, int length) {
        kotlin.jvm.internal.l.g(source, "source");
        if (!le.e.f39778h || !Thread.holdsLock(this)) {
            this.source.p(source, length);
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
    }

    public final void x(t headers, boolean inFinished) {
        boolean zU;
        kotlin.jvm.internal.l.g(headers, "headers");
        if (le.e.f39778h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            try {
                if (this.hasResponseHeaders && inFinished) {
                    this.source.A(headers);
                } else {
                    this.hasResponseHeaders = true;
                    this.headersQueue.add(headers);
                }
                if (inFinished) {
                    this.source.t(true);
                }
                zU = u();
                kotlin.jvm.internal.l.e(this, "null cannot be cast to non-null type java.lang.Object");
                notifyAll();
                E e10 = E.f45250a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zU) {
            return;
        }
        this.connection.W1(this.id);
    }

    public final synchronized void y(se.b errorCode) {
        kotlin.jvm.internal.l.g(errorCode, "errorCode");
        if (this.errorCode == null) {
            this.errorCode = errorCode;
            kotlin.jvm.internal.l.e(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    public final void z(long j10) {
        this.readBytesAcknowledged = j10;
    }
}
