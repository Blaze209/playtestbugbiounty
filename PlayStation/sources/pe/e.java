package pe;

import app.notifee.core.event.NotificationEvent;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import ke.B;
import ke.C2908a;
import ke.C2914g;
import ke.D;
import ke.InterfaceC2912e;
import ke.InterfaceC2913f;
import ke.p;
import ke.r;
import ke.u;
import ke.z;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p262qc.C3138a;
import p262qc.E;
import p277rc.C3181o;
import ze.C3371c;

/* JADX INFO: compiled from: RealCall.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009f\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019*\u0001U\u0018\u00002\u00020\u0001:\u0002uvB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00028\u0000\"\n\b\u0000\u0010\u000e*\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u000e\u001a\u00028\u0000\"\n\b\u0000\u0010\u000e*\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u000e\u0010\u0011J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001f\u0010\fJ\u000f\u0010 \u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\n2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\"H\u0000¢\u0006\u0004\b)\u0010$J\u001d\u0010,\u001a\u00020\n2\u0006\u0010*\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\u0006¢\u0006\u0004\b,\u0010-J\u0017\u00101\u001a\u0002002\u0006\u0010/\u001a\u00020.H\u0000¢\u0006\u0004\b1\u00102J\u0015\u0010\u000f\u001a\u00020\n2\u0006\u00104\u001a\u000203¢\u0006\u0004\b\u000f\u00105J;\u00109\u001a\u00028\u0000\"\n\b\u0000\u0010\u000e*\u0004\u0018\u00010\r2\u0006\u00106\u001a\u0002002\u0006\u00107\u001a\u00020\u00062\u0006\u00108\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00028\u0000H\u0000¢\u0006\u0004\b9\u0010:J\u001b\u0010;\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b;\u0010\u0011J\u0011\u0010=\u001a\u0004\u0018\u00010<H\u0000¢\u0006\u0004\b=\u0010>J\r\u0010?\u001a\u00020\n¢\u0006\u0004\b?\u0010\fJ\u0017\u0010A\u001a\u00020\n2\u0006\u0010@\u001a\u00020\u0006H\u0000¢\u0006\u0004\bA\u0010BJ\r\u0010C\u001a\u00020\u0006¢\u0006\u0004\bC\u0010!J\u000f\u0010D\u001a\u00020\u0018H\u0000¢\u0006\u0004\bD\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b1\u0010I\u001a\u0004\bJ\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b9\u0010K\u001a\u0004\bL\u0010!R\u0014\u0010O\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010NR\u001a\u0010T\u001a\u00020P8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bD\u0010Q\u001a\u0004\bR\u0010SR\u0014\u0010W\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010VR\u0014\u0010Z\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010YR\u0018\u0010]\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\\R\u0018\u0010a\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R(\u00104\u001a\u0004\u0018\u0001032\b\u0010b\u001a\u0004\u0018\u0001038\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b?\u0010c\u001a\u0004\bd\u0010eR\u0016\u0010f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010KR(\u0010i\u001a\u0004\u0018\u0001002\b\u0010b\u001a\u0004\u0018\u0001008\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u000e\u0010g\u001a\u0004\bE\u0010hR\u0016\u0010j\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010KR\u0016\u0010l\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010KR\u0016\u0010n\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010KR\u0016\u0010p\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010KR\u0018\u00106\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010gR$\u0010t\u001a\u0004\u0018\u0001038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\br\u0010c\u001a\u0004\bs\u0010e\"\u0004\b_\u00105¨\u0006w"}, d2 = {"Lpe/e;", "Lke/e;", "Lke/z;", "client", "Lke/B;", "originalRequest", "", "forWebSocket", "<init>", "(Lke/z;Lke/B;Z)V", "Lqc/E;", "g", "()V", "Ljava/io/IOException;", "E", "e", "f", "(Ljava/io/IOException;)Ljava/io/IOException;", "cause", "Lke/u;", "url", "Lke/a;", "i", "(Lke/u;)Lke/a;", "", "F", "()Ljava/lang/String;", "h", "()Lpe/e;", "p", "()Lke/B;", "cancel", "A", "()Z", "Lke/D;", "c", "()Lke/D;", "Lke/f;", "responseCallback", "D", "(Lke/f;)V", "s", "request", "newExchangeFinder", "j", "(Lke/B;Z)V", "Lqe/g;", "chain", "Lpe/c;", "u", "(Lqe/g;)Lpe/c;", "Lpe/f;", "connection", "(Lpe/f;)V", "exchange", "requestDone", "responseDone", "v", "(Lpe/c;ZZLjava/io/IOException;)Ljava/io/IOException;", "w", "Ljava/net/Socket;", "y", "()Ljava/net/Socket;", "C", "closeExchange", "k", "(Z)V", "z", "x", "q", "Lke/z;", "l", "()Lke/z;", "Lke/B;", "r", "Z", "o", "Lpe/g;", "Lpe/g;", "connectionPool", "Lke/r;", "Lke/r;", "n", "()Lke/r;", "eventListener", "pe/e$c", "Lpe/e$c;", "timeout", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "executed", "", "Ljava/lang/Object;", "callStackTrace", "Lpe/d;", "B", "Lpe/d;", "exchangeFinder", "<set-?>", "Lpe/f;", "m", "()Lpe/f;", "timeoutEarlyExit", "Lpe/c;", "()Lpe/c;", "interceptorScopedExchange", "requestBodyOpen", "G", "responseBodyOpen", "H", "expectMoreExchanges", "I", "canceled", "J", "K", "getConnectionToCancel", "connectionToCancel", "a", "b", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class e implements InterfaceC2912e {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private Object callStackTrace;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private d exchangeFinder;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private f connection;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private boolean timeoutEarlyExit;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private pe.c interceptorScopedExchange;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private boolean requestBodyOpen;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    private boolean responseBodyOpen;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private boolean expectMoreExchanges;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private volatile boolean canceled;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private volatile pe.c exchange;

    /* JADX INFO: renamed from: K, reason: collision with root package name and from kotlin metadata */
    private volatile f connectionToCancel;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final z client;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final B originalRequest;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final boolean forWebSocket;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final g connectionPool;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final r eventListener;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final c timeout;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final AtomicBoolean executed;

    /* JADX INFO: compiled from: RealCall.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0080\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\n\u0010\u0007\u001a\u00060\u0000R\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R$\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u001d\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010 \u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lpe/e$a;", "Ljava/lang/Runnable;", "Lke/f;", "responseCallback", "<init>", "(Lpe/e;Lke/f;)V", "Lpe/e;", "other", "Lqc/E;", "e", "(Lpe/e$a;)V", "Ljava/util/concurrent/ExecutorService;", "executorService", "a", "(Ljava/util/concurrent/ExecutorService;)V", "run", "()V", "q", "Lke/f;", "Ljava/util/concurrent/atomic/AtomicInteger;", "<set-?>", "u", "Ljava/util/concurrent/atomic/AtomicInteger;", "c", "()Ljava/util/concurrent/atomic/AtomicInteger;", "callsPerHost", "", "d", "()Ljava/lang/String;", "host", "b", "()Lpe/e;", "call", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public final class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private final InterfaceC2913f responseCallback;

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private volatile AtomicInteger callsPerHost;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ e f43891v;

        public a(e eVar, InterfaceC2913f responseCallback) {
            l.g(responseCallback, "responseCallback");
            this.f43891v = eVar;
            this.responseCallback = responseCallback;
            this.callsPerHost = new AtomicInteger(0);
        }

        public final void a(ExecutorService executorService) {
            l.g(executorService, "executorService");
            p dispatcher = this.f43891v.getClient().getDispatcher();
            if (le.e.f39778h && Thread.holdsLock(dispatcher)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + dispatcher);
            }
            try {
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e10) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e10);
                    this.f43891v.w(interruptedIOException);
                    this.responseCallback.h(this.f43891v, interruptedIOException);
                    this.f43891v.getClient().getDispatcher().f(this);
                }
            } catch (Throwable th) {
                this.f43891v.getClient().getDispatcher().f(this);
                throw th;
            }
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final e getF43891v() {
            return this.f43891v;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final AtomicInteger getCallsPerHost() {
            return this.callsPerHost;
        }

        public final String d() {
            return this.f43891v.r().getUrl().getHost();
        }

        public final void e(a other) {
            l.g(other, "other");
            this.callsPerHost = other.callsPerHost;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z10;
            Throwable th;
            IOException e10;
            p dispatcher;
            String str = "OkHttp " + this.f43891v.x();
            e eVar = this.f43891v;
            Thread threadCurrentThread = Thread.currentThread();
            String name = threadCurrentThread.getName();
            threadCurrentThread.setName(str);
            try {
                eVar.timeout.v();
                try {
                    try {
                        z10 = true;
                        try {
                            this.responseCallback.c(eVar, eVar.s());
                            dispatcher = eVar.getClient().getDispatcher();
                        } catch (IOException e11) {
                            e10 = e11;
                            if (z10) {
                                ue.j.INSTANCE.g().k("Callback failure for " + eVar.F(), 4, e10);
                            } else {
                                this.responseCallback.h(eVar, e10);
                            }
                            dispatcher = eVar.getClient().getDispatcher();
                        } catch (Throwable th2) {
                            th = th2;
                            eVar.cancel();
                            if (!z10) {
                                IOException iOException = new IOException("canceled due to " + th);
                                C3138a.a(iOException, th);
                                this.responseCallback.h(eVar, iOException);
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        eVar.getClient().getDispatcher().f(this);
                        throw th3;
                    }
                } catch (IOException e12) {
                    z10 = false;
                    e10 = e12;
                } catch (Throwable th4) {
                    z10 = false;
                    th = th4;
                }
                dispatcher.f(this);
                threadCurrentThread.setName(name);
            } catch (Throwable th5) {
                threadCurrentThread.setName(name);
                throw th5;
            }
        }
    }

    /* JADX INFO: compiled from: RealCall.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\u000b"}, d2 = {"Lpe/e$b;", "Ljava/lang/ref/WeakReference;", "Lpe/e;", "referent", "", "callStackTrace", "<init>", "(Lpe/e;Ljava/lang/Object;)V", "a", "Ljava/lang/Object;", "()Ljava/lang/Object;", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class b extends WeakReference<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Object callStackTrace;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(e referent, Object obj) {
            super(referent);
            l.g(referent, "referent");
            this.callStackTrace = obj;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Object getCallStackTrace() {
            return this.callStackTrace;
        }
    }

    /* JADX INFO: compiled from: RealCall.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"pe/e$c", "Lze/c;", "Lqc/E;", "B", "()V", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class c extends C3371c {
        c() {
        }

        @Override // ze.C3371c
        protected void B() {
            e.this.cancel();
        }
    }

    public e(z client, B originalRequest, boolean z10) {
        l.g(client, "client");
        l.g(originalRequest, "originalRequest");
        this.client = client;
        this.originalRequest = originalRequest;
        this.forWebSocket = z10;
        this.connectionPool = client.getConnectionPool().getDelegate();
        this.eventListener = client.getEventListenerFactory().a(this);
        c cVar = new c();
        cVar.g(client.getCallTimeoutMillis(), TimeUnit.MILLISECONDS);
        this.timeout = cVar;
        this.executed = new AtomicBoolean();
        this.expectMoreExchanges = true;
    }

    private final <E extends IOException> E E(E cause) {
        if (this.timeoutEarlyExit || !this.timeout.w()) {
            return cause;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (cause != null) {
            interruptedIOException.initCause(cause);
        }
        return interruptedIOException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String F() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getCanceled() ? "canceled " : "");
        sb2.append(this.forWebSocket ? "web socket" : "call");
        sb2.append(" to ");
        sb2.append(x());
        return sb2.toString();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final <E extends IOException> E f(E e10) {
        Socket socketY;
        boolean z10 = le.e.f39778h;
        if (z10 && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        f fVar = this.connection;
        if (fVar != null) {
            if (z10 && Thread.holdsLock(fVar)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + fVar);
            }
            synchronized (fVar) {
                socketY = y();
            }
            if (this.connection == null) {
                if (socketY != null) {
                    le.e.n(socketY);
                }
                this.eventListener.l(this, fVar);
            } else if (socketY != null) {
                throw new IllegalStateException("Check failed.");
            }
        }
        E e11 = (E) E(e10);
        if (e10 != null) {
            r rVar = this.eventListener;
            l.d(e11);
            rVar.e(this, e11);
        } else {
            this.eventListener.d(this);
        }
        return e11;
    }

    private final void g() {
        this.callStackTrace = ue.j.INSTANCE.g().i("response.body().close()");
        this.eventListener.f(this);
    }

    private final C2908a i(u url) {
        SSLSocketFactory sSLSocketFactoryN;
        HostnameVerifier hostnameVerifier;
        C2914g certificatePinner;
        if (url.getIsHttps()) {
            sSLSocketFactoryN = this.client.N();
            hostnameVerifier = this.client.getHostnameVerifier();
            certificatePinner = this.client.getCertificatePinner();
        } else {
            sSLSocketFactoryN = null;
            hostnameVerifier = null;
            certificatePinner = null;
        }
        return new C2908a(url.getHost(), url.getPort(), this.client.getDns(), this.client.getSocketFactory(), sSLSocketFactoryN, hostnameVerifier, certificatePinner, this.client.getProxyAuthenticator(), this.client.getProxy(), this.client.G(), this.client.n(), this.client.getProxySelector());
    }

    @Override // ke.InterfaceC2912e
    /* JADX INFO: renamed from: A, reason: from getter */
    public boolean getCanceled() {
        return this.canceled;
    }

    public final void B(f fVar) {
        this.connectionToCancel = fVar;
    }

    public final void C() {
        if (this.timeoutEarlyExit) {
            throw new IllegalStateException("Check failed.");
        }
        this.timeoutEarlyExit = true;
        this.timeout.w();
    }

    @Override // ke.InterfaceC2912e
    public void D(InterfaceC2913f responseCallback) {
        l.g(responseCallback, "responseCallback");
        if (!this.executed.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        g();
        this.client.getDispatcher().a(new a(this, responseCallback));
    }

    @Override // ke.InterfaceC2912e
    public D c() {
        if (!this.executed.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        this.timeout.v();
        g();
        try {
            this.client.getDispatcher().b(this);
            return s();
        } finally {
            this.client.getDispatcher().g(this);
        }
    }

    @Override // ke.InterfaceC2912e
    public void cancel() {
        if (this.canceled) {
            return;
        }
        this.canceled = true;
        pe.c cVar = this.exchange;
        if (cVar != null) {
            cVar.b();
        }
        f fVar = this.connectionToCancel;
        if (fVar != null) {
            fVar.d();
        }
        this.eventListener.g(this);
    }

    public final void e(f connection) {
        l.g(connection, "connection");
        if (!le.e.f39778h || Thread.holdsLock(connection)) {
            if (this.connection != null) {
                throw new IllegalStateException("Check failed.");
            }
            this.connection = connection;
            connection.n().add(new b(this, this.callStackTrace));
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + connection);
    }

    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public e clone() {
        return new e(this.client, this.originalRequest, this.forWebSocket);
    }

    public final void j(B request, boolean newExchangeFinder) {
        l.g(request, "request");
        if (this.interceptorScopedExchange != null) {
            throw new IllegalStateException("Check failed.");
        }
        synchronized (this) {
            if (this.responseBodyOpen) {
                throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
            }
            if (this.requestBodyOpen) {
                throw new IllegalStateException("Check failed.");
            }
            E e10 = E.f45250a;
        }
        if (newExchangeFinder) {
            this.exchangeFinder = new d(this.connectionPool, i(request.getUrl()), this, this.eventListener);
        }
    }

    public final void k(boolean closeExchange) {
        pe.c cVar;
        synchronized (this) {
            if (!this.expectMoreExchanges) {
                throw new IllegalStateException("released");
            }
            E e10 = E.f45250a;
        }
        if (closeExchange && (cVar = this.exchange) != null) {
            cVar.d();
        }
        this.interceptorScopedExchange = null;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final z getClient() {
        return this.client;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final f getConnection() {
        return this.connection;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final r getEventListener() {
        return this.eventListener;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final boolean getForWebSocket() {
        return this.forWebSocket;
    }

    @Override // ke.InterfaceC2912e
    /* JADX INFO: renamed from: p, reason: from getter */
    public B getOriginalRequest() {
        return this.originalRequest;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final pe.c getInterceptorScopedExchange() {
        return this.interceptorScopedExchange;
    }

    public final B r() {
        return this.originalRequest;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x009e  */
    public final D s() throws Throwable {
        ArrayList arrayList = new ArrayList();
        C3181o.C(arrayList, this.client.y());
        arrayList.add(new qe.j(this.client));
        arrayList.add(new qe.a(this.client.getCookieJar()));
        arrayList.add(new ne.a(this.client.getCache()));
        arrayList.add(pe.a.f43838a);
        if (!this.forWebSocket) {
            C3181o.C(arrayList, this.client.B());
        }
        arrayList.add(new qe.b(this.forWebSocket));
        boolean z10 = false;
        try {
            D dA = new qe.g(this, arrayList, 0, null, this.originalRequest, this.client.getConnectTimeoutMillis(), this.client.getReadTimeoutMillis(), this.client.getWriteTimeoutMillis()).a(this.originalRequest);
            if (getCanceled()) {
                le.e.m(dA);
                throw new IOException("Canceled");
            }
            w(null);
            return dA;
        } catch (IOException e10) {
            try {
                IOException iOExceptionW = w(e10);
                l.e(iOExceptionW, "null cannot be cast to non-null type kotlin.Throwable");
                throw iOExceptionW;
            } catch (Throwable th) {
                th = th;
                z10 = true;
                if (!z10) {
                    w(null);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            if (!z10) {
                w(null);
            }
            throw th;
        }
    }

    public final pe.c u(qe.g chain) throws IOException {
        l.g(chain, "chain");
        synchronized (this) {
            if (!this.expectMoreExchanges) {
                throw new IllegalStateException("released");
            }
            if (this.responseBodyOpen) {
                throw new IllegalStateException("Check failed.");
            }
            if (this.requestBodyOpen) {
                throw new IllegalStateException("Check failed.");
            }
            E e10 = E.f45250a;
        }
        d dVar = this.exchangeFinder;
        l.d(dVar);
        pe.c cVar = new pe.c(this, this.eventListener, dVar, dVar.a(this.client, chain));
        this.interceptorScopedExchange = cVar;
        this.exchange = cVar;
        synchronized (this) {
            this.requestBodyOpen = true;
            this.responseBodyOpen = true;
        }
        if (this.canceled) {
            throw new IOException("Canceled");
        }
        return cVar;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0021 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:8:0x0012, B:17:0x0021, B:19:0x0025, B:20:0x0027, B:22:0x002c, B:27:0x0035, B:29:0x0039, B:34:0x0042, B:14:0x001b), top: B:46:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0025 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:8:0x0012, B:17:0x0021, B:19:0x0025, B:20:0x0027, B:22:0x002c, B:27:0x0035, B:29:0x0039, B:34:0x0042, B:14:0x001b), top: B:46:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0032  */
    public final <E extends IOException> E v(pe.c exchange, boolean requestDone, boolean responseDone, E e10) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        l.g(exchange, "exchange");
        if (!l.c(exchange, this.exchange)) {
            return e10;
        }
        synchronized (this) {
            z10 = false;
            if (requestDone) {
                try {
                    if (this.requestBodyOpen) {
                        if (requestDone) {
                            this.requestBodyOpen = false;
                        }
                        if (responseDone) {
                            this.responseBodyOpen = false;
                        }
                        z12 = this.requestBodyOpen;
                        if (z12) {
                            z13 = false;
                        } else {
                            z13 = false;
                        }
                        if (!z12) {
                            z10 = true;
                        }
                        z11 = z10;
                        z10 = z13;
                    } else if (responseDone || !this.responseBodyOpen) {
                        z11 = false;
                    } else {
                        if (requestDone) {
                            this.requestBodyOpen = false;
                        }
                        if (responseDone) {
                            this.responseBodyOpen = false;
                        }
                        z12 = this.requestBodyOpen;
                        if (z12 || this.responseBodyOpen) {
                            z13 = false;
                        } else {
                            z13 = true;
                        }
                        if (!z12 && !this.responseBodyOpen && !this.expectMoreExchanges) {
                            z10 = true;
                        }
                        z11 = z10;
                        z10 = z13;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                if (responseDone) {
                }
                z11 = false;
            }
            E e11 = E.f45250a;
        }
        if (z10) {
            this.exchange = null;
            f fVar = this.connection;
            if (fVar != null) {
                fVar.s();
            }
        }
        return z11 ? (E) f(e10) : e10;
    }

    public final IOException w(IOException e10) {
        boolean z10;
        synchronized (this) {
            try {
                z10 = false;
                if (this.expectMoreExchanges) {
                    this.expectMoreExchanges = false;
                    if (!this.requestBodyOpen && !this.responseBodyOpen) {
                        z10 = true;
                    }
                }
                E e11 = E.f45250a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10 ? f(e10) : e10;
    }

    public final String x() {
        return this.originalRequest.getUrl().o();
    }

    public final Socket y() {
        f fVar = this.connection;
        l.d(fVar);
        if (le.e.f39778h && !Thread.holdsLock(fVar)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + fVar);
        }
        List<Reference<e>> listN = fVar.n();
        Iterator<Reference<e>> it = listN.iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            }
            if (l.c(it.next().get(), this)) {
                break;
            }
            i10++;
        }
        if (i10 == -1) {
            throw new IllegalStateException("Check failed.");
        }
        listN.remove(i10);
        this.connection = null;
        if (listN.isEmpty()) {
            fVar.C(System.nanoTime());
            if (this.connectionPool.c(fVar)) {
                return fVar.E();
            }
        }
        return null;
    }

    public final boolean z() {
        d dVar = this.exchangeFinder;
        l.d(dVar);
        return dVar.e();
    }
}
