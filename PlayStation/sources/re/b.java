package re;

import app.notifee.core.event.NotificationEvent;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;
import ke.B;
import ke.D;
import ke.n;
import ke.t;
import ke.u;
import ke.z;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import qe.d;
import qe.i;
import qe.k;
import ze.C3373e;
import ze.C3384p;
import ze.InterfaceC3374f;
import ze.InterfaceC3375g;
import ze.J;
import ze.L;
import ze.M;

/* JADX INFO: compiled from: Http1ExchangeCodec.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 '2\u00020\u0001:\u0007#0-+:@/B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010#\u001a\u00020\f2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u0010H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u001dH\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\u00102\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00122\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u001dH\u0016¢\u0006\u0004\b/\u0010&J\u000f\u00100\u001a\u00020\u001dH\u0016¢\u0006\u0004\b0\u0010&J\u001d\u00105\u001a\u00020\u001d2\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\u0019\u0010:\u001a\u0004\u0018\u0001092\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b:\u0010;J\u0015\u0010<\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b<\u0010=R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010>R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u0010?\u001a\u0004\b@\u0010AR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010BR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010CR\u0016\u0010F\u001a\u00020D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010ER\u0014\u0010I\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010HR\u0018\u0010K\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010JR\u0018\u0010N\u001a\u000207*\u00020)8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bL\u0010MR\u0018\u0010N\u001a\u000207*\u00020 8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bO\u0010P¨\u0006Q"}, d2 = {"Lre/b;", "Lqe/d;", "Lke/z;", "client", "Lpe/f;", "connection", "Lze/g;", "source", "Lze/f;", "sink", "<init>", "(Lke/z;Lpe/f;Lze/g;Lze/f;)V", "Lze/J;", "u", "()Lze/J;", "x", "", "length", "Lze/L;", "w", "(J)Lze/L;", "Lke/u;", "url", "v", "(Lke/u;)Lze/L;", "y", "()Lze/L;", "Lze/p;", "timeout", "Lqc/E;", "r", "(Lze/p;)V", "Lke/B;", "request", "contentLength", "a", "(Lke/B;J)Lze/J;", "cancel", "()V", "h", "(Lke/B;)V", "Lke/D;", "response", "d", "(Lke/D;)J", "c", "(Lke/D;)Lze/L;", "g", "b", "Lke/t;", "headers", "", "requestLine", "A", "(Lke/t;Ljava/lang/String;)V", "", "expectContinue", "Lke/D$a;", "e", "(Z)Lke/D$a;", "z", "(Lke/D;)V", "Lke/z;", "Lpe/f;", "f", "()Lpe/f;", "Lze/g;", "Lze/f;", "", "I", "state", "Lre/a;", "Lre/a;", "headersReader", "Lke/t;", "trailers", "t", "(Lke/D;)Z", "isChunked", "s", "(Lke/B;)Z", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final z client;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pe.f connection;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3375g source;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3374f sink;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int state;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final re.a headersReader;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private t trailers;

    /* JADX INFO: compiled from: Http1ExchangeCodec.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b¢\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0015\u001a\u00020\u00108\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\"\u0010\u001d\u001a\u00020\u00168\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lre/b$a;", "Lze/L;", "<init>", "(Lre/b;)V", "Lze/M;", "h", "()Lze/M;", "Lze/e;", "sink", "", "byteCount", "x1", "(Lze/e;J)J", "Lqc/E;", "c", "()V", "Lze/p;", "q", "Lze/p;", "getTimeout", "()Lze/p;", "timeout", "", "u", "Z", "b", "()Z", "p", "(Z)V", "closed", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    private abstract class a implements L {

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private final C3384p timeout;

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private boolean closed;

        public a() {
            this.timeout = new C3384p(b.this.source.getTimeout());
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        protected final boolean getClosed() {
            return this.closed;
        }

        public final void c() {
            if (b.this.state == 6) {
                return;
            }
            if (b.this.state == 5) {
                b.this.r(this.timeout);
                b.this.state = 6;
            } else {
                throw new IllegalStateException("state: " + b.this.state);
            }
        }

        @Override // ze.L
        /* JADX INFO: renamed from: h */
        public M getTimeout() {
            return this.timeout;
        }

        protected final void p(boolean z10) {
            this.closed = z10;
        }

        @Override // ze.L
        public long x1(C3373e sink, long byteCount) throws IOException {
            l.g(sink, "sink");
            try {
                return b.this.source.x1(sink, byteCount);
            } catch (IOException e10) {
                b.this.getConnection().z();
                c();
                throw e10;
            }
        }
    }

    /* JADX INFO: renamed from: re.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Http1ExchangeCodec.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lre/b$b;", "Lze/J;", "<init>", "(Lre/b;)V", "Lze/M;", "h", "()Lze/M;", "Lze/e;", "source", "", "byteCount", "Lqc/E;", "F0", "(Lze/e;J)V", "flush", "()V", "close", "Lze/p;", "q", "Lze/p;", "timeout", "", "u", "Z", "closed", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    private final class C0514b implements J {

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private final C3384p timeout;

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private boolean closed;

        public C0514b() {
            this.timeout = new C3384p(b.this.sink.getF50846q());
        }

        @Override // ze.J
        public void F0(C3373e source, long byteCount) {
            l.g(source, "source");
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            if (byteCount == 0) {
                return;
            }
            b.this.sink.M0(byteCount);
            b.this.sink.A0("\r\n");
            b.this.sink.F0(source, byteCount);
            b.this.sink.A0("\r\n");
        }

        @Override // ze.J, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() {
            if (this.closed) {
                return;
            }
            this.closed = true;
            b.this.sink.A0("0\r\n\r\n");
            b.this.r(this.timeout);
            b.this.state = 3;
        }

        @Override // ze.J, java.io.Flushable
        public synchronized void flush() {
            if (this.closed) {
                return;
            }
            b.this.sink.flush();
        }

        @Override // ze.J
        /* JADX INFO: renamed from: h */
        public M getF50846q() {
            return this.timeout;
        }
    }

    /* JADX INFO: compiled from: Http1ExchangeCodec.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\tR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lre/b$c;", "Lre/b$a;", "Lre/b;", "Lke/u;", "url", "<init>", "(Lre/b;Lke/u;)V", "Lqc/E;", "t", "()V", "Lze/e;", "sink", "", "byteCount", "x1", "(Lze/e;J)J", "close", "w", "Lke/u;", "x", "J", "bytesRemainingInChunk", "", "y", "Z", "hasMoreChunks", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    private final class c extends a {

        /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
        private final u url;

        /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
        private long bytesRemainingInChunk;

        /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
        private boolean hasMoreChunks;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ b f45882z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(b bVar, u url) {
            super();
            l.g(url, "url");
            this.f45882z = bVar;
            this.url = url;
            this.bytesRemainingInChunk = -1L;
            this.hasMoreChunks = true;
        }

        private final void t() throws ProtocolException {
            if (this.bytesRemainingInChunk != -1) {
                this.f45882z.source.a1();
            }
            try {
                this.bytesRemainingInChunk = this.f45882z.source.F1();
                String string = Zd.l.a1(this.f45882z.source.a1()).toString();
                if (this.bytesRemainingInChunk < 0 || (string.length() > 0 && !Zd.l.H(string, ";", false, 2, null))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.bytesRemainingInChunk + string + '\"');
                }
                if (this.bytesRemainingInChunk == 0) {
                    this.hasMoreChunks = false;
                    b bVar = this.f45882z;
                    bVar.trailers = bVar.headersReader.a();
                    z zVar = this.f45882z.client;
                    l.d(zVar);
                    n cookieJar = zVar.getCookieJar();
                    u uVar = this.url;
                    t tVar = this.f45882z.trailers;
                    l.d(tVar);
                    qe.e.f(cookieJar, uVar, tVar);
                    c();
                }
            } catch (NumberFormatException e10) {
                throw new ProtocolException(e10.getMessage());
            }
        }

        @Override // ze.L, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (getClosed()) {
                return;
            }
            if (this.hasMoreChunks && !le.e.s(this, 100, TimeUnit.MILLISECONDS)) {
                this.f45882z.getConnection().z();
                c();
            }
            p(true);
        }

        @Override // re.b.a, ze.L
        public long x1(C3373e sink, long byteCount) throws IOException {
            l.g(sink, "sink");
            if (byteCount < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
            }
            if (getClosed()) {
                throw new IllegalStateException("closed");
            }
            if (!this.hasMoreChunks) {
                return -1L;
            }
            long j10 = this.bytesRemainingInChunk;
            if (j10 == 0 || j10 == -1) {
                t();
                if (!this.hasMoreChunks) {
                    return -1L;
                }
            }
            long jX1 = super.x1(sink, Math.min(byteCount, this.bytesRemainingInChunk));
            if (jX1 != -1) {
                this.bytesRemainingInChunk -= jX1;
                return jX1;
            }
            this.f45882z.getConnection().z();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            c();
            throw protocolException;
        }
    }

    /* JADX INFO: compiled from: Http1ExchangeCodec.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lre/b$e;", "Lre/b$a;", "Lre/b;", "", "bytesRemaining", "<init>", "(Lre/b;J)V", "Lze/e;", "sink", "byteCount", "x1", "(Lze/e;J)J", "Lqc/E;", "close", "()V", "w", "J", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    private final class e extends a {

        /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
        private long bytesRemaining;

        public e(long j10) {
            super();
            this.bytesRemaining = j10;
            if (j10 == 0) {
                c();
            }
        }

        @Override // ze.L, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (getClosed()) {
                return;
            }
            if (this.bytesRemaining != 0 && !le.e.s(this, 100, TimeUnit.MILLISECONDS)) {
                b.this.getConnection().z();
                c();
            }
            p(true);
        }

        @Override // re.b.a, ze.L
        public long x1(C3373e sink, long byteCount) throws IOException {
            l.g(sink, "sink");
            if (byteCount < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
            }
            if (getClosed()) {
                throw new IllegalStateException("closed");
            }
            long j10 = this.bytesRemaining;
            if (j10 == 0) {
                return -1L;
            }
            long jX1 = super.x1(sink, Math.min(j10, byteCount));
            if (jX1 == -1) {
                b.this.getConnection().z();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                c();
                throw protocolException;
            }
            long j11 = this.bytesRemaining - jX1;
            this.bytesRemaining = j11;
            if (j11 == 0) {
                c();
            }
            return jX1;
        }
    }

    /* JADX INFO: compiled from: Http1ExchangeCodec.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lre/b$f;", "Lze/J;", "<init>", "(Lre/b;)V", "Lze/M;", "h", "()Lze/M;", "Lze/e;", "source", "", "byteCount", "Lqc/E;", "F0", "(Lze/e;J)V", "flush", "()V", "close", "Lze/p;", "q", "Lze/p;", "timeout", "", "u", "Z", "closed", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    private final class f implements J {

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private final C3384p timeout;

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private boolean closed;

        public f() {
            this.timeout = new C3384p(b.this.sink.getF50846q());
        }

        @Override // ze.J
        public void F0(C3373e source, long byteCount) {
            l.g(source, "source");
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            le.e.l(source.getSize(), 0L, byteCount);
            b.this.sink.F0(source, byteCount);
        }

        @Override // ze.J, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.closed) {
                return;
            }
            this.closed = true;
            b.this.r(this.timeout);
            b.this.state = 3;
        }

        @Override // ze.J, java.io.Flushable
        public void flush() {
            if (this.closed) {
                return;
            }
            b.this.sink.flush();
        }

        @Override // ze.J
        /* JADX INFO: renamed from: h */
        public M getF50846q() {
            return this.timeout;
        }
    }

    /* JADX INFO: compiled from: Http1ExchangeCodec.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lre/b$g;", "Lre/b$a;", "Lre/b;", "<init>", "(Lre/b;)V", "Lze/e;", "sink", "", "byteCount", "x1", "(Lze/e;J)J", "Lqc/E;", "close", "()V", "", "w", "Z", "inputExhausted", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    private final class g extends a {

        /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
        private boolean inputExhausted;

        public g() {
            super();
        }

        @Override // ze.L, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (getClosed()) {
                return;
            }
            if (!this.inputExhausted) {
                c();
            }
            p(true);
        }

        @Override // re.b.a, ze.L
        public long x1(C3373e sink, long byteCount) throws IOException {
            l.g(sink, "sink");
            if (byteCount < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
            }
            if (getClosed()) {
                throw new IllegalStateException("closed");
            }
            if (this.inputExhausted) {
                return -1L;
            }
            long jX1 = super.x1(sink, byteCount);
            if (jX1 != -1) {
                return jX1;
            }
            this.inputExhausted = true;
            c();
            return -1L;
        }
    }

    public b(z zVar, pe.f connection, InterfaceC3375g source, InterfaceC3374f sink) {
        l.g(connection, "connection");
        l.g(source, "source");
        l.g(sink, "sink");
        this.client = zVar;
        this.connection = connection;
        this.source = source;
        this.sink = sink;
        this.headersReader = new re.a(source);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r(C3384p timeout) {
        M delegate = timeout.getDelegate();
        timeout.j(M.f50823e);
        delegate.a();
        delegate.b();
    }

    private final boolean s(B b10) {
        return Zd.l.t("chunked", b10.d("Transfer-Encoding"), true);
    }

    private final boolean t(D d10) {
        return Zd.l.t("chunked", D.b0(d10, "Transfer-Encoding", null, 2, null), true);
    }

    private final J u() {
        if (this.state == 1) {
            this.state = 2;
            return new C0514b();
        }
        throw new IllegalStateException(("state: " + this.state).toString());
    }

    private final L v(u url) {
        if (this.state == 4) {
            this.state = 5;
            return new c(this, url);
        }
        throw new IllegalStateException(("state: " + this.state).toString());
    }

    private final L w(long length) {
        if (this.state == 4) {
            this.state = 5;
            return new e(length);
        }
        throw new IllegalStateException(("state: " + this.state).toString());
    }

    private final J x() {
        if (this.state == 1) {
            this.state = 2;
            return new f();
        }
        throw new IllegalStateException(("state: " + this.state).toString());
    }

    private final L y() {
        if (this.state == 4) {
            this.state = 5;
            getConnection().z();
            return new g();
        }
        throw new IllegalStateException(("state: " + this.state).toString());
    }

    public final void A(t headers, String requestLine) {
        l.g(headers, "headers");
        l.g(requestLine, "requestLine");
        if (this.state != 0) {
            throw new IllegalStateException(("state: " + this.state).toString());
        }
        this.sink.A0(requestLine).A0("\r\n");
        int size = headers.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.sink.A0(headers.c(i10)).A0(": ").A0(headers.q(i10)).A0("\r\n");
        }
        this.sink.A0("\r\n");
        this.state = 1;
    }

    @Override // qe.d
    public J a(B request, long contentLength) throws ProtocolException {
        l.g(request, "request");
        if (request.getBody() != null && request.getBody().g()) {
            throw new ProtocolException("Duplex connections are not supported for HTTP/1");
        }
        if (s(request)) {
            return u();
        }
        if (contentLength != -1) {
            return x();
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    @Override // qe.d
    public void b() {
        this.sink.flush();
    }

    @Override // qe.d
    public L c(D response) {
        l.g(response, "response");
        if (!qe.e.b(response)) {
            return w(0L);
        }
        if (t(response)) {
            return v(response.getRequest().getUrl());
        }
        long jV = le.e.v(response);
        return jV != -1 ? w(jV) : y();
    }

    @Override // qe.d
    public void cancel() {
        getConnection().d();
    }

    @Override // qe.d
    public long d(D response) {
        l.g(response, "response");
        if (!qe.e.b(response)) {
            return 0L;
        }
        if (t(response)) {
            return -1L;
        }
        return le.e.v(response);
    }

    @Override // qe.d
    public D.a e(boolean expectContinue) {
        int i10 = this.state;
        if (i10 != 1 && i10 != 2 && i10 != 3) {
            throw new IllegalStateException(("state: " + this.state).toString());
        }
        try {
            k kVarA = k.INSTANCE.a(this.headersReader.b());
            D.a aVarK = new D.a().p(kVarA.protocol).g(kVarA.code).m(kVarA.message).k(this.headersReader.a());
            if (expectContinue && kVarA.code == 100) {
                return null;
            }
            int i11 = kVarA.code;
            if (i11 == 100) {
                this.state = 3;
                return aVarK;
            }
            if (102 > i11 || i11 >= 200) {
                this.state = 4;
                return aVarK;
            }
            this.state = 3;
            return aVarK;
        } catch (EOFException e10) {
            throw new IOException("unexpected end of stream on " + getConnection().getRoute().getAddress().getUrl().o(), e10);
        }
    }

    @Override // qe.d
    /* JADX INFO: renamed from: f, reason: from getter */
    public pe.f getConnection() {
        return this.connection;
    }

    @Override // qe.d
    public void g() {
        this.sink.flush();
    }

    @Override // qe.d
    public void h(B request) {
        l.g(request, "request");
        i iVar = i.f45333a;
        Proxy.Type type = getConnection().getRoute().getProxy().type();
        l.f(type, "connection.route().proxy.type()");
        A(request.getHeaders(), iVar.a(request, type));
    }

    public final void z(D response) {
        l.g(response, "response");
        long jV = le.e.v(response);
        if (jV == -1) {
            return;
        }
        L lW = w(jV);
        le.e.M(lW, Integer.MAX_VALUE, TimeUnit.MILLISECONDS);
        lW.close();
    }
}
