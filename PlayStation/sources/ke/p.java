package ke;

import app.notifee.core.event.NotificationEvent;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import p277rc.C3181o;

/* JADX INFO: compiled from: Dispatcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0018\u00010\u0006R\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0012\u001a\u00020\u0011\"\u0004\b\u0000\u0010\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0014\u001a\u00020\u00112\n\u0010\u0010\u001a\u00060\u0006R\u00020\u0007H\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0018\u001a\u00020\u00112\n\u0010\u0010\u001a\u00060\u0006R\u00020\u0007H\u0000¢\u0006\u0004\b\u0018\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0019\u0010\u0017J\u0013\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a¢\u0006\u0004\b\u001e\u0010\u001dJ\r\u0010 \u001a\u00020\u001f¢\u0006\u0004\b \u0010!R*\u0010\"\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u001f8F@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010#\u001a\u0004\b$\u0010!\"\u0004\b%\u0010&R*\u0010'\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020\u001f8F@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010#\u001a\u0004\b(\u0010!\"\u0004\b)\u0010&R.\u00102\u001a\u0004\u0018\u00010*2\b\u0010+\u001a\u0004\u0018\u00010*8F@FX\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u0018\u00105\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u00104R\u001e\u00108\u001a\f\u0012\b\u0012\u00060\u0006R\u00020\u0007068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u00107R\u001e\u00109\u001a\f\u0012\b\u0012\u00060\u0006R\u00020\u0007068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u00107R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u0007068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u00107R\u0011\u0010<\u001a\u0002038G¢\u0006\u0006\u001a\u0004\b,\u0010;¨\u0006="}, d2 = {"Lke/p;", "", "<init>", "()V", "", "host", "Lpe/e$a;", "Lpe/e;", "d", "(Ljava/lang/String;)Lpe/e$a;", "", "h", "()Z", "T", "Ljava/util/Deque;", "calls", "call", "Lqc/E;", "e", "(Ljava/util/Deque;Ljava/lang/Object;)V", "a", "(Lpe/e$a;)V", "b", "(Lpe/e;)V", "f", "g", "", "Lke/e;", "i", "()Ljava/util/List;", "j", "", "k", "()I", "maxRequests", "I", "getMaxRequests", "setMaxRequests", "(I)V", "maxRequestsPerHost", "getMaxRequestsPerHost", "setMaxRequestsPerHost", "Ljava/lang/Runnable;", "<set-?>", "c", "Ljava/lang/Runnable;", "getIdleCallback", "()Ljava/lang/Runnable;", "setIdleCallback", "(Ljava/lang/Runnable;)V", "idleCallback", "Ljava/util/concurrent/ExecutorService;", "Ljava/util/concurrent/ExecutorService;", "executorServiceOrNull", "Ljava/util/ArrayDeque;", "Ljava/util/ArrayDeque;", "readyAsyncCalls", "runningAsyncCalls", "runningSyncCalls", "()Ljava/util/concurrent/ExecutorService;", "executorService", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class p {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Runnable idleCallback;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private ExecutorService executorServiceOrNull;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int maxRequests = 64;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int maxRequestsPerHost = 5;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final ArrayDeque<pe.e.a> readyAsyncCalls = new ArrayDeque<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final ArrayDeque<pe.e.a> runningAsyncCalls = new ArrayDeque<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final ArrayDeque<pe.e> runningSyncCalls = new ArrayDeque<>();

    private final pe.e.a d(String host) {
        for (pe.e.a aVar : this.runningAsyncCalls) {
            if (kotlin.jvm.internal.l.c(aVar.d(), host)) {
                return aVar;
            }
        }
        for (pe.e.a aVar2 : this.readyAsyncCalls) {
            if (kotlin.jvm.internal.l.c(aVar2.d(), host)) {
                return aVar2;
            }
        }
        return null;
    }

    private final <T> void e(Deque<T> calls, T call) {
        Runnable runnable;
        synchronized (this) {
            if (!calls.remove(call)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
            runnable = this.idleCallback;
            p262qc.E e10 = p262qc.E.f45250a;
        }
        if (h() || runnable == null) {
            return;
        }
        runnable.run();
    }

    private final boolean h() {
        int i10;
        boolean z10;
        if (le.e.f39778h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator<pe.e.a> it = this.readyAsyncCalls.iterator();
                kotlin.jvm.internal.l.f(it, "readyAsyncCalls.iterator()");
                while (it.hasNext()) {
                    pe.e.a asyncCall = it.next();
                    if (this.runningAsyncCalls.size() >= this.maxRequests) {
                        break;
                    }
                    if (asyncCall.getCallsPerHost().get() < this.maxRequestsPerHost) {
                        it.remove();
                        asyncCall.getCallsPerHost().incrementAndGet();
                        kotlin.jvm.internal.l.f(asyncCall, "asyncCall");
                        arrayList.add(asyncCall);
                        this.runningAsyncCalls.add(asyncCall);
                    }
                }
                z10 = k() > 0;
                p262qc.E e10 = p262qc.E.f45250a;
            } catch (Throwable th) {
                throw th;
            }
        }
        int size = arrayList.size();
        for (i10 = 0; i10 < size; i10++) {
            ((pe.e.a) arrayList.get(i10)).a(c());
        }
        return z10;
    }

    public final void a(pe.e.a call) {
        pe.e.a aVarD;
        kotlin.jvm.internal.l.g(call, "call");
        synchronized (this) {
            try {
                this.readyAsyncCalls.add(call);
                if (!call.getF43891v().getForWebSocket() && (aVarD = d(call.d())) != null) {
                    call.e(aVarD);
                }
                p262qc.E e10 = p262qc.E.f45250a;
            } catch (Throwable th) {
                throw th;
            }
        }
        h();
    }

    public final synchronized void b(pe.e call) {
        kotlin.jvm.internal.l.g(call, "call");
        this.runningSyncCalls.add(call);
    }

    public final synchronized ExecutorService c() {
        ExecutorService executorService;
        try {
            if (this.executorServiceOrNull == null) {
                this.executorServiceOrNull = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), le.e.N(le.e.f39779i + " Dispatcher", false));
            }
            executorService = this.executorServiceOrNull;
            kotlin.jvm.internal.l.d(executorService);
        } catch (Throwable th) {
            throw th;
        }
        return executorService;
    }

    public final void f(pe.e.a call) {
        kotlin.jvm.internal.l.g(call, "call");
        call.getCallsPerHost().decrementAndGet();
        e(this.runningAsyncCalls, call);
    }

    public final void g(pe.e call) {
        kotlin.jvm.internal.l.g(call, "call");
        e(this.runningSyncCalls, call);
    }

    public final synchronized List<InterfaceC2912e> i() {
        List<InterfaceC2912e> listUnmodifiableList;
        try {
            ArrayDeque<pe.e.a> arrayDeque = this.readyAsyncCalls;
            ArrayList arrayList = new ArrayList(C3181o.w(arrayDeque, 10));
            Iterator<T> it = arrayDeque.iterator();
            while (it.hasNext()) {
                arrayList.add(((pe.e.a) it.next()).getF43891v());
            }
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
            kotlin.jvm.internal.l.f(listUnmodifiableList, "unmodifiableList(readyAsyncCalls.map { it.call })");
        } catch (Throwable th) {
            throw th;
        }
        return listUnmodifiableList;
    }

    public final synchronized List<InterfaceC2912e> j() {
        List<InterfaceC2912e> listUnmodifiableList;
        try {
            ArrayDeque<pe.e> arrayDeque = this.runningSyncCalls;
            ArrayDeque<pe.e.a> arrayDeque2 = this.runningAsyncCalls;
            ArrayList arrayList = new ArrayList(C3181o.w(arrayDeque2, 10));
            Iterator<T> it = arrayDeque2.iterator();
            while (it.hasNext()) {
                arrayList.add(((pe.e.a) it.next()).getF43891v());
            }
            listUnmodifiableList = Collections.unmodifiableList(C3181o.z0(arrayDeque, arrayList));
            kotlin.jvm.internal.l.f(listUnmodifiableList, "unmodifiableList(running…yncCalls.map { it.call })");
        } catch (Throwable th) {
            throw th;
        }
        return listUnmodifiableList;
    }

    public final synchronized int k() {
        return this.runningAsyncCalls.size() + this.runningSyncCalls.size();
    }
}
