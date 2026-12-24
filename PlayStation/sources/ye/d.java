package ye;

import app.notifee.core.event.NotificationEvent;
import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import ke.A;
import ke.B;
import ke.D;
import ke.H;
import ke.I;
import ke.InterfaceC2912e;
import ke.InterfaceC2913f;
import ke.r;
import ke.z;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p262qc.E;
import p277rc.C3181o;
import ze.C3376h;
import ze.InterfaceC3374f;
import ze.InterfaceC3375g;

/* JADX INFO: compiled from: RealWebSocket.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\u0018\u0000 z2\u00020\u00012\u00020\u0002:\u00054=71ABA\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ\u0015\u0010!\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J!\u0010'\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020#2\b\u0010&\u001a\u0004\u0018\u00010%H\u0000¢\u0006\u0004\b'\u0010(J\u001d\u0010-\u001a\u00020\u001b2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\u001b¢\u0006\u0004\b/\u0010\u001dJ\u0017\u00101\u001a\u00020\u001b2\u0006\u00100\u001a\u00020)H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u001b2\u0006\u00103\u001a\u00020\u0015H\u0016¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\u001b2\u0006\u00106\u001a\u00020\u0015H\u0016¢\u0006\u0004\b7\u00105J\u0017\u00108\u001a\u00020\u001b2\u0006\u00106\u001a\u00020\u0015H\u0016¢\u0006\u0004\b8\u00105J\u001f\u0010;\u001a\u00020\u001b2\u0006\u00109\u001a\u00020\u00172\u0006\u0010:\u001a\u00020)H\u0016¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\u00122\u0006\u00100\u001a\u00020)H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u00020\u00122\u0006\u00103\u001a\u00020\u0015H\u0016¢\u0006\u0004\b?\u0010@J!\u0010A\u001a\u00020\u00122\u0006\u00109\u001a\u00020\u00172\b\u0010:\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\bA\u0010BJ'\u0010D\u001a\u00020\u00122\u0006\u00109\u001a\u00020\u00172\b\u0010:\u001a\u0004\u0018\u00010)2\u0006\u0010C\u001a\u00020\u000b¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\u0012H\u0000¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\u001bH\u0000¢\u0006\u0004\bH\u0010\u001dJ#\u0010K\u001a\u00020\u001b2\n\u0010A\u001a\u00060Ij\u0002`J2\b\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\bK\u0010LR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010MR\u001a\u0010\b\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b=\u0010N\u001a\u0004\bO\u0010PR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010QR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010RR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010SR\u0016\u0010\u000f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010RR\u0014\u0010U\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010TR\u0018\u0010X\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010WR\u0018\u0010\\\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0018\u0010`\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010d\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010h\u001a\u00020e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0018\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010TR\u0018\u0010,\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010iR\u001a\u0010l\u001a\b\u0012\u0004\u0012\u00020\u00150j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010kR\u001a\u0010n\u001a\b\u0012\u0004\u0012\u00020m0j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010kR\u0016\u0010o\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010RR\u0016\u0010q\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010pR\u0016\u0010s\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010rR\u0018\u0010t\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010TR\u0016\u0010u\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010pR\u0016\u0010v\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010rR\u0016\u0010w\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010rR\u0016\u0010x\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010rR\u0016\u0010y\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010p¨\u0006{"}, d2 = {"Lye/d;", "Lke/H;", "Lye/g$a;", "Loe/e;", "taskRunner", "Lke/B;", "originalRequest", "Lke/I;", "listener", "Ljava/util/Random;", "random", "", "pingIntervalMillis", "Lye/e;", "extensions", "minimumDeflateSize", "<init>", "(Loe/e;Lke/B;Lke/I;Ljava/util/Random;JLye/e;J)V", "", "t", "(Lye/e;)Z", "Lze/h;", "data", "", "formatOpcode", "w", "(Lze/h;I)Z", "Lqc/E;", "v", "()V", "m", "Lke/z;", "client", "p", "(Lke/z;)V", "Lke/D;", "response", "Lpe/c;", "exchange", "n", "(Lke/D;Lpe/c;)V", "", "name", "Lye/d$d;", "streams", "s", "(Ljava/lang/String;Lye/d$d;)V", "u", "text", "d", "(Ljava/lang/String;)V", "bytes", "a", "(Lze/h;)V", "payload", "c", "f", "code", "reason", "h", "(ILjava/lang/String;)V", "b", "(Ljava/lang/String;)Z", "g", "(Lze/h;)Z", "e", "(ILjava/lang/String;)Z", "cancelAfterCloseMillis", "o", "(ILjava/lang/String;J)Z", "x", "()Z", "y", "Ljava/lang/Exception;", "Lkotlin/Exception;", "q", "(Ljava/lang/Exception;Lke/D;)V", "Lke/B;", "Lke/I;", "r", "()Lke/I;", "Ljava/util/Random;", "J", "Lye/e;", "Ljava/lang/String;", "key", "Lke/e;", "Lke/e;", "call", "Loe/a;", "i", "Loe/a;", "writerTask", "Lye/g;", "j", "Lye/g;", "reader", "Lye/h;", "k", "Lye/h;", "writer", "Loe/d;", "l", "Loe/d;", "taskQueue", "Lye/d$d;", "Ljava/util/ArrayDeque;", "Ljava/util/ArrayDeque;", "pongQueue", "", "messageAndCloseQueue", "queueSize", "Z", "enqueuedClose", "I", "receivedCloseCode", "receivedCloseReason", "failed", "sentPingCount", "receivedPingCount", "receivedPongCount", "awaitingPong", "z", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class d implements H, ye.g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final B originalRequest;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final I listener;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Random random;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final long pingIntervalMillis;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private WebSocketExtensions extensions;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private long minimumDeflateSize;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final String key;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private InterfaceC2912e call;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private oe.a writerTask;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private ye.g reader;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private ye.h writer;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private oe.d taskQueue;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private String name;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private AbstractC0597d streams;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final ArrayDeque<C3376h> pongQueue;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final ArrayDeque<Object> messageAndCloseQueue;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private long queueSize;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private boolean enqueuedClose;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private int receivedCloseCode;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private String receivedCloseReason;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private boolean failed;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private int sentPingCount;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private int receivedPingCount;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private int receivedPongCount;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private boolean awaitingPong;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final List<A> f50127A = C3181o.e(A.HTTP_1_1);

    /* JADX INFO: compiled from: RealWebSocket.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\n\u0010\u0012¨\u0006\u0013"}, d2 = {"Lye/d$a;", "", "", "code", "Lze/h;", "reason", "", "cancelAfterCloseMillis", "<init>", "(ILze/h;J)V", "a", "I", "b", "()I", "Lze/h;", "c", "()Lze/h;", "J", "()J", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final int code;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final C3376h reason;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final long cancelAfterCloseMillis;

        public a(int i10, C3376h c3376h, long j10) {
            this.code = i10;
            this.reason = c3376h;
            this.cancelAfterCloseMillis = j10;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getCancelAfterCloseMillis() {
            return this.cancelAfterCloseMillis;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getCode() {
            return this.code;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final C3376h getReason() {
            return this.reason;
        }
    }

    /* JADX INFO: compiled from: RealWebSocket.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, d2 = {"Lye/d$c;", "", "", "formatOpcode", "Lze/h;", "data", "<init>", "(ILze/h;)V", "a", "I", "b", "()I", "Lze/h;", "()Lze/h;", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final int formatOpcode;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final C3376h data;

        public c(int i10, C3376h data) {
            l.g(data, "data");
            this.formatOpcode = i10;
            this.data = data;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final C3376h getData() {
            return this.data;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getFormatOpcode() {
            return this.formatOpcode;
        }
    }

    /* JADX INFO: renamed from: ye.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RealWebSocket.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b&\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lye/d$d;", "Ljava/io/Closeable;", "", "client", "Lze/g;", "source", "Lze/f;", "sink", "<init>", "(ZLze/g;Lze/f;)V", "q", "Z", "b", "()Z", "u", "Lze/g;", "p", "()Lze/g;", "v", "Lze/f;", "c", "()Lze/f;", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static abstract class AbstractC0597d implements Closeable {

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private final boolean client;

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private final InterfaceC3375g source;

        /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
        private final InterfaceC3374f sink;

        public AbstractC0597d(boolean z10, InterfaceC3375g source, InterfaceC3374f sink) {
            l.g(source, "source");
            l.g(sink, "sink");
            this.client = z10;
            this.source = source;
            this.sink = sink;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getClient() {
            return this.client;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final InterfaceC3374f getSink() {
            return this.sink;
        }

        /* JADX INFO: renamed from: p, reason: from getter */
        public final InterfaceC3375g getSource() {
            return this.source;
        }
    }

    /* JADX INFO: compiled from: RealWebSocket.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lye/d$e;", "Loe/a;", "<init>", "(Lye/d;)V", "", "f", "()J", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    private final class e extends oe.a {
        public e() {
            super(d.this.name + " writer", false, 2, null);
        }

        @Override // oe.a
        public long f() {
            try {
                return d.this.x() ? 0L : -1L;
            } catch (IOException e10) {
                d.this.q(e10, null);
                return -1L;
            }
        }
    }

    /* JADX INFO: compiled from: RealWebSocket.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"ye/d$f", "Lke/f;", "Lke/e;", "call", "Lke/D;", "response", "Lqc/E;", "c", "(Lke/e;Lke/D;)V", "Ljava/io/IOException;", "e", "h", "(Lke/e;Ljava/io/IOException;)V", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class f implements InterfaceC2913f {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ B f50164u;

        f(B b10) {
            this.f50164u = b10;
        }

        @Override // ke.InterfaceC2913f
        public void c(InterfaceC2912e call, D response) {
            l.g(call, "call");
            l.g(response, "response");
            pe.c exchange = response.getExchange();
            try {
                d.this.n(response, exchange);
                l.d(exchange);
                AbstractC0597d abstractC0597dN = exchange.n();
                WebSocketExtensions eVarA = WebSocketExtensions.INSTANCE.a(response.getHeaders());
                d.this.extensions = eVarA;
                if (!d.this.t(eVarA)) {
                    d dVar = d.this;
                    synchronized (dVar) {
                        dVar.messageAndCloseQueue.clear();
                        dVar.e(1010, "unexpected Sec-WebSocket-Extensions in response header");
                    }
                }
                try {
                    d.this.s(le.e.f39779i + " WebSocket " + this.f50164u.getUrl().o(), abstractC0597dN);
                    d.this.getListener().f(d.this, response);
                    d.this.u();
                } catch (Exception e10) {
                    d.this.q(e10, null);
                }
            } catch (IOException e11) {
                d.this.q(e11, response);
                le.e.m(response);
                if (exchange != null) {
                    exchange.v();
                }
            }
        }

        @Override // ke.InterfaceC2913f
        public void h(InterfaceC2912e call, IOException e10) {
            l.g(call, "call");
            l.g(e10, "e");
            d.this.q(e10, null);
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"ye/d$g", "Loe/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class g extends oe.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ d f50165e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f50166f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, d dVar, long j10) {
            super(str, false, 2, null);
            this.f50165e = dVar;
            this.f50166f = j10;
        }

        @Override // oe.a
        public long f() {
            this.f50165e.y();
            return this.f50166f;
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"oe/c", "Loe/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class h extends oe.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ d f50167e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, boolean z10, d dVar) {
            super(str, z10);
            this.f50167e = dVar;
        }

        @Override // oe.a
        public long f() {
            this.f50167e.m();
            return -1L;
        }
    }

    public d(oe.e taskRunner, B originalRequest, I listener, Random random, long j10, WebSocketExtensions eVar, long j11) {
        l.g(taskRunner, "taskRunner");
        l.g(originalRequest, "originalRequest");
        l.g(listener, "listener");
        l.g(random, "random");
        this.originalRequest = originalRequest;
        this.listener = listener;
        this.random = random;
        this.pingIntervalMillis = j10;
        this.extensions = eVar;
        this.minimumDeflateSize = j11;
        this.taskQueue = taskRunner.i();
        this.pongQueue = new ArrayDeque<>();
        this.messageAndCloseQueue = new ArrayDeque<>();
        this.receivedCloseCode = -1;
        if (!l.c("GET", originalRequest.getMethod())) {
            throw new IllegalArgumentException(("Request must be GET: " + originalRequest.getMethod()).toString());
        }
        C3376h.Companion companion = C3376h.INSTANCE;
        byte[] bArr = new byte[16];
        random.nextBytes(bArr);
        E e10 = E.f45250a;
        this.key = C3376h.Companion.g(companion, bArr, 0, 0, 3, null).b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean t(WebSocketExtensions eVar) {
        if (!eVar.unknownValues && eVar.clientMaxWindowBits == null) {
            return eVar.serverMaxWindowBits == null || new Lc.f(8, 15).a(eVar.serverMaxWindowBits.intValue());
        }
        return false;
    }

    private final void v() {
        if (!le.e.f39778h || Thread.holdsLock(this)) {
            oe.a aVar = this.writerTask;
            if (aVar != null) {
                oe.d.j(this.taskQueue, aVar, 0L, 2, null);
                return;
            }
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
    }

    private final synchronized boolean w(C3376h data, int formatOpcode) {
        if (!this.failed && !this.enqueuedClose) {
            if (this.queueSize + ((long) data.I()) > 16777216) {
                e(1001, null);
                return false;
            }
            this.queueSize += (long) data.I();
            this.messageAndCloseQueue.add(new c(formatOpcode, data));
            v();
            return true;
        }
        return false;
    }

    @Override // ye.g.a
    public void a(C3376h bytes) {
        l.g(bytes, "bytes");
        this.listener.e(this, bytes);
    }

    @Override // ke.H
    public boolean b(String text) {
        l.g(text, "text");
        return w(C3376h.INSTANCE.d(text), 1);
    }

    @Override // ye.g.a
    public synchronized void c(C3376h payload) {
        try {
            l.g(payload, "payload");
            if (!this.failed && (!this.enqueuedClose || !this.messageAndCloseQueue.isEmpty())) {
                this.pongQueue.add(payload);
                v();
                this.receivedPingCount++;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // ye.g.a
    public void d(String text) {
        l.g(text, "text");
        this.listener.d(this, text);
    }

    @Override // ke.H
    public boolean e(int code, String reason) {
        return o(code, reason, 60000L);
    }

    @Override // ye.g.a
    public synchronized void f(C3376h payload) {
        l.g(payload, "payload");
        this.receivedPongCount++;
        this.awaitingPong = false;
    }

    @Override // ke.H
    public boolean g(C3376h bytes) {
        l.g(bytes, "bytes");
        return w(bytes, 2);
    }

    @Override // ye.g.a
    public void h(int code, String reason) {
        AbstractC0597d abstractC0597d;
        ye.g gVar;
        ye.h hVar;
        l.g(reason, "reason");
        if (code == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        synchronized (this) {
            try {
                if (this.receivedCloseCode != -1) {
                    throw new IllegalStateException("already closed");
                }
                this.receivedCloseCode = code;
                this.receivedCloseReason = reason;
                abstractC0597d = null;
                if (this.enqueuedClose && this.messageAndCloseQueue.isEmpty()) {
                    AbstractC0597d abstractC0597d2 = this.streams;
                    this.streams = null;
                    gVar = this.reader;
                    this.reader = null;
                    hVar = this.writer;
                    this.writer = null;
                    this.taskQueue.n();
                    abstractC0597d = abstractC0597d2;
                } else {
                    gVar = null;
                    hVar = null;
                }
                E e10 = E.f45250a;
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            this.listener.b(this, code, reason);
            if (abstractC0597d != null) {
                this.listener.a(this, code, reason);
            }
        } finally {
            if (abstractC0597d != null) {
                le.e.m(abstractC0597d);
            }
            if (gVar != null) {
                le.e.m(gVar);
            }
            if (hVar != null) {
                le.e.m(hVar);
            }
        }
    }

    public void m() {
        InterfaceC2912e interfaceC2912e = this.call;
        l.d(interfaceC2912e);
        interfaceC2912e.cancel();
    }

    public final void n(D response, pe.c exchange) throws ProtocolException {
        l.g(response, "response");
        if (response.getCode() != 101) {
            throw new ProtocolException("Expected HTTP 101 response but was '" + response.getCode() + ' ' + response.getMessage() + '\'');
        }
        String strB0 = D.b0(response, "Connection", null, 2, null);
        if (!Zd.l.t("Upgrade", strB0, true)) {
            throw new ProtocolException("Expected 'Connection' header value 'Upgrade' but was '" + strB0 + '\'');
        }
        String strB1 = D.b0(response, "Upgrade", null, 2, null);
        if (!Zd.l.t("websocket", strB1, true)) {
            throw new ProtocolException("Expected 'Upgrade' header value 'websocket' but was '" + strB1 + '\'');
        }
        String strB2 = D.b0(response, "Sec-WebSocket-Accept", null, 2, null);
        String strB = C3376h.INSTANCE.d(this.key + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").G().b();
        if (l.c(strB, strB2)) {
            if (exchange == null) {
                throw new ProtocolException("Web Socket exchange missing: bad interceptor?");
            }
            return;
        }
        throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + strB + "' but was '" + strB2 + '\'');
    }

    public final synchronized boolean o(int code, String reason, long cancelAfterCloseMillis) {
        C3376h c3376hD;
        try {
            ye.f.f50175a.c(code);
            if (reason != null) {
                c3376hD = C3376h.INSTANCE.d(reason);
                if (c3376hD.I() > 123) {
                    throw new IllegalArgumentException(("reason.size() > 123: " + reason).toString());
                }
            } else {
                c3376hD = null;
            }
            if (!this.failed && !this.enqueuedClose) {
                this.enqueuedClose = true;
                this.messageAndCloseQueue.add(new a(code, c3376hD, cancelAfterCloseMillis));
                v();
                return true;
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void p(z client) {
        l.g(client, "client");
        if (this.originalRequest.d("Sec-WebSocket-Extensions") != null) {
            q(new ProtocolException("Request header not permitted: 'Sec-WebSocket-Extensions'"), null);
            return;
        }
        z zVarC = client.C().i(r.f38507b).Q(f50127A).c();
        B b10 = this.originalRequest.i().e("Upgrade", "websocket").e("Connection", "Upgrade").e("Sec-WebSocket-Key", this.key).e("Sec-WebSocket-Version", "13").e("Sec-WebSocket-Extensions", "permessage-deflate").b();
        pe.e eVar = new pe.e(zVarC, b10, true);
        this.call = eVar;
        l.d(eVar);
        eVar.D(new f(b10));
    }

    public final void q(Exception e10, D response) {
        l.g(e10, "e");
        synchronized (this) {
            if (this.failed) {
                return;
            }
            this.failed = true;
            AbstractC0597d abstractC0597d = this.streams;
            this.streams = null;
            ye.g gVar = this.reader;
            this.reader = null;
            ye.h hVar = this.writer;
            this.writer = null;
            this.taskQueue.n();
            E e11 = E.f45250a;
            try {
                this.listener.c(this, e10, response);
            } finally {
                if (abstractC0597d != null) {
                    le.e.m(abstractC0597d);
                }
                if (gVar != null) {
                    le.e.m(gVar);
                }
                if (hVar != null) {
                    le.e.m(hVar);
                }
            }
        }
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final I getListener() {
        return this.listener;
    }

    public final void s(String name, AbstractC0597d streams) {
        l.g(name, "name");
        l.g(streams, "streams");
        WebSocketExtensions eVar = this.extensions;
        l.d(eVar);
        synchronized (this) {
            try {
                this.name = name;
                this.streams = streams;
                this.writer = new ye.h(streams.getClient(), streams.getSink(), this.random, eVar.perMessageDeflate, eVar.a(streams.getClient()), this.minimumDeflateSize);
                this.writerTask = new e();
                long j10 = this.pingIntervalMillis;
                if (j10 != 0) {
                    long nanos = TimeUnit.MILLISECONDS.toNanos(j10);
                    this.taskQueue.i(new g(name + " ping", this, nanos), nanos);
                }
                if (!this.messageAndCloseQueue.isEmpty()) {
                    v();
                }
                E e10 = E.f45250a;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.reader = new ye.g(streams.getClient(), streams.getSource(), this, eVar.perMessageDeflate, eVar.a(!streams.getClient()));
    }

    public final void u() {
        while (this.receivedCloseCode == -1) {
            ye.g gVar = this.reader;
            l.d(gVar);
            gVar.b();
        }
    }

    public final boolean x() {
        String str;
        ye.g gVar;
        ye.h hVar;
        int i10;
        AbstractC0597d abstractC0597d;
        synchronized (this) {
            try {
                if (this.failed) {
                    return false;
                }
                ye.h hVar2 = this.writer;
                C3376h c3376hPoll = this.pongQueue.poll();
                Object obj = null;
                if (c3376hPoll == null) {
                    Object objPoll = this.messageAndCloseQueue.poll();
                    if (objPoll instanceof a) {
                        i10 = this.receivedCloseCode;
                        str = this.receivedCloseReason;
                        if (i10 != -1) {
                            abstractC0597d = this.streams;
                            this.streams = null;
                            gVar = this.reader;
                            this.reader = null;
                            hVar = this.writer;
                            this.writer = null;
                            this.taskQueue.n();
                        } else {
                            long cancelAfterCloseMillis = ((a) objPoll).getCancelAfterCloseMillis();
                            this.taskQueue.i(new h(this.name + " cancel", true, this), TimeUnit.MILLISECONDS.toNanos(cancelAfterCloseMillis));
                            abstractC0597d = null;
                            gVar = null;
                            hVar = null;
                        }
                    } else {
                        if (objPoll == null) {
                            return false;
                        }
                        str = null;
                        gVar = null;
                        hVar = null;
                        i10 = -1;
                        abstractC0597d = null;
                    }
                    obj = objPoll;
                } else {
                    str = null;
                    gVar = null;
                    hVar = null;
                    i10 = -1;
                    abstractC0597d = null;
                }
                E e10 = E.f45250a;
                try {
                    if (c3376hPoll != null) {
                        l.d(hVar2);
                        hVar2.A(c3376hPoll);
                    } else if (obj instanceof c) {
                        c cVar = (c) obj;
                        l.d(hVar2);
                        hVar2.p(cVar.getFormatOpcode(), cVar.getData());
                        synchronized (this) {
                            this.queueSize -= (long) cVar.getData().I();
                        }
                    } else {
                        if (!(obj instanceof a)) {
                            throw new AssertionError();
                        }
                        a aVar = (a) obj;
                        l.d(hVar2);
                        hVar2.b(aVar.getCode(), aVar.getReason());
                        if (abstractC0597d != null) {
                            I i11 = this.listener;
                            l.d(str);
                            i11.a(this, i10, str);
                        }
                    }
                    if (abstractC0597d != null) {
                        le.e.m(abstractC0597d);
                    }
                    if (gVar != null) {
                        le.e.m(gVar);
                    }
                    if (hVar != null) {
                        le.e.m(hVar);
                    }
                    return true;
                } catch (Throwable th) {
                    if (abstractC0597d != null) {
                        le.e.m(abstractC0597d);
                    }
                    if (gVar != null) {
                        le.e.m(gVar);
                    }
                    if (hVar != null) {
                        le.e.m(hVar);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void y() {
        synchronized (this) {
            try {
                if (this.failed) {
                    return;
                }
                ye.h hVar = this.writer;
                if (hVar == null) {
                    return;
                }
                int i10 = this.awaitingPong ? this.sentPingCount : -1;
                this.sentPingCount++;
                this.awaitingPong = true;
                E e10 = E.f45250a;
                if (i10 == -1) {
                    try {
                        hVar.t(C3376h.f50862x);
                        return;
                    } catch (IOException e11) {
                        q(e11, null);
                        return;
                    }
                }
                q(new SocketTimeoutException("sent ping but didn't receive pong within " + this.pingIntervalMillis + "ms (after " + (i10 - 1) + " successful ping/pongs)"), null);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
