package pe;

import app.notifee.core.event.NotificationEvent;
import java.io.IOException;
import java.net.Socket;
import java.util.List;
import ke.C2908a;
import ke.F;
import ke.r;
import ke.u;
import ke.z;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p262qc.E;
import se.n;

/* JADX INFO: compiled from: ExchangeFinder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ?\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J7\u0010\u0017\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010!\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b!\u0010\"J\u0015\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b&\u0010'J\r\u0010$\u001a\u00020\u0011¢\u0006\u0004\b$\u0010(J\u0015\u0010+\u001a\u00020\u00112\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010-R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010.\u001a\u0004\b/\u00100R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u00101R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00102R\u0018\u00105\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u00104R\u0018\u00108\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u00107R\u0016\u0010:\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u00109R\u0016\u0010;\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u00109R\u0016\u0010=\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00109R\u0018\u0010@\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006A"}, d2 = {"Lpe/d;", "", "Lpe/g;", "connectionPool", "Lke/a;", "address", "Lpe/e;", "call", "Lke/r;", "eventListener", "<init>", "(Lpe/g;Lke/a;Lpe/e;Lke/r;)V", "", "connectTimeout", "readTimeout", "writeTimeout", "pingIntervalMillis", "", "connectionRetryEnabled", "doExtensiveHealthChecks", "Lpe/f;", "c", "(IIIIZZ)Lpe/f;", "b", "(IIIIZ)Lpe/f;", "Lke/F;", "f", "()Lke/F;", "Lke/z;", "client", "Lqe/g;", "chain", "Lqe/d;", "a", "(Lke/z;Lqe/g;)Lqe/d;", "Ljava/io/IOException;", "e", "Lqc/E;", "h", "(Ljava/io/IOException;)V", "()Z", "Lke/u;", "url", "g", "(Lke/u;)Z", "Lpe/g;", "Lke/a;", "d", "()Lke/a;", "Lpe/e;", "Lke/r;", "Lpe/j$b;", "Lpe/j$b;", "routeSelection", "Lpe/j;", "Lpe/j;", "routeSelector", "I", "refusedStreamCount", "connectionShutdownCount", "i", "otherFailureCount", "j", "Lke/F;", "nextRouteToTry", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final g connectionPool;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final C2908a address;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final e call;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final r eventListener;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private j.b routeSelection;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private j routeSelector;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int refusedStreamCount;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private int connectionShutdownCount;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int otherFailureCount;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private F nextRouteToTry;

    public d(g connectionPool, C2908a address, e call, r eventListener) {
        l.g(connectionPool, "connectionPool");
        l.g(address, "address");
        l.g(call, "call");
        l.g(eventListener, "eventListener");
        this.connectionPool = connectionPool;
        this.address = address;
        this.call = call;
        this.eventListener = eventListener;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x012f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0149  */
    /* JADX WARN: Code duplicated, block: B:77:0x014a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private final f b(int connectTimeout, int readTimeout, int writeTimeout, int pingIntervalMillis, boolean connectionRetryEnabled) throws IOException {
        List<F> listA;
        f fVar;
        Socket socketY;
        if (this.call.getCanceled()) {
            throw new IOException("Canceled");
        }
        f connection = this.call.getConnection();
        if (connection != null) {
            synchronized (connection) {
                try {
                    socketY = (connection.getNoNewExchanges() || !g(connection.getRoute().getAddress().getUrl())) ? this.call.y() : null;
                    E e10 = E.f45250a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.call.getConnection() != null) {
                if (socketY == null) {
                    return connection;
                }
                throw new IllegalStateException("Check failed.");
            }
            if (socketY != null) {
                le.e.n(socketY);
            }
            this.eventListener.l(this.call, connection);
        }
        this.refusedStreamCount = 0;
        this.connectionShutdownCount = 0;
        this.otherFailureCount = 0;
        if (this.connectionPool.a(this.address, this.call, null, false)) {
            f connection2 = this.call.getConnection();
            l.d(connection2);
            this.eventListener.k(this.call, connection2);
            return connection2;
        }
        F fC = this.nextRouteToTry;
        try {
            if (fC == null) {
                j.b bVar = this.routeSelection;
                if (bVar != null) {
                    l.d(bVar);
                    if (bVar.b()) {
                        j.b bVar2 = this.routeSelection;
                        l.d(bVar2);
                        fC = bVar2.c();
                    }
                    fVar = new f(this.connectionPool, fC);
                    this.call.B(fVar);
                    fVar.f(connectTimeout, readTimeout, writeTimeout, pingIntervalMillis, connectionRetryEnabled, this.call, this.eventListener);
                    this.call.B(null);
                    this.call.getClient().getRouteDatabase().a(fVar.getRoute());
                    if (this.connectionPool.a(this.address, this.call, listA, true)) {
                        f connection3 = this.call.getConnection();
                        l.d(connection3);
                        this.nextRouteToTry = fC;
                        le.e.n(fVar.E());
                        this.eventListener.k(this.call, connection3);
                        return connection3;
                    }
                    synchronized (fVar) {
                        this.connectionPool.e(fVar);
                        this.call.e(fVar);
                        E e11 = E.f45250a;
                    }
                    this.eventListener.k(this.call, fVar);
                    return fVar;
                }
                j jVar = this.routeSelector;
                if (jVar == null) {
                    jVar = new j(this.address, this.call.getClient().getRouteDatabase(), this.call, this.eventListener);
                    this.routeSelector = jVar;
                }
                j.b bVarC = jVar.c();
                this.routeSelection = bVarC;
                listA = bVarC.a();
                if (this.call.getCanceled()) {
                    throw new IOException("Canceled");
                }
                if (this.connectionPool.a(this.address, this.call, listA, false)) {
                    f connection4 = this.call.getConnection();
                    l.d(connection4);
                    this.eventListener.k(this.call, connection4);
                    return connection4;
                }
                fC = bVarC.c();
                fVar = new f(this.connectionPool, fC);
                this.call.B(fVar);
                fVar.f(connectTimeout, readTimeout, writeTimeout, pingIntervalMillis, connectionRetryEnabled, this.call, this.eventListener);
                this.call.B(null);
                this.call.getClient().getRouteDatabase().a(fVar.getRoute());
                if (this.connectionPool.a(this.address, this.call, listA, true)) {
                    f connection5 = this.call.getConnection();
                    l.d(connection5);
                    this.nextRouteToTry = fC;
                    le.e.n(fVar.E());
                    this.eventListener.k(this.call, connection5);
                    return connection5;
                }
                synchronized (fVar) {
                    this.connectionPool.e(fVar);
                    this.call.e(fVar);
                    E e12 = E.f45250a;
                    this.eventListener.k(this.call, fVar);
                    return fVar;
                }
            }
            l.d(fC);
            this.nextRouteToTry = null;
            fVar.f(connectTimeout, readTimeout, writeTimeout, pingIntervalMillis, connectionRetryEnabled, this.call, this.eventListener);
            this.call.B(null);
            this.call.getClient().getRouteDatabase().a(fVar.getRoute());
            if (this.connectionPool.a(this.address, this.call, listA, true)) {
                f connection6 = this.call.getConnection();
                l.d(connection6);
                this.nextRouteToTry = fC;
                le.e.n(fVar.E());
                this.eventListener.k(this.call, connection6);
                return connection6;
            }
            synchronized (fVar) {
                this.connectionPool.e(fVar);
                this.call.e(fVar);
                E e13 = E.f45250a;
                this.eventListener.k(this.call, fVar);
                return fVar;
            }
        } catch (Throwable th2) {
            this.call.B(null);
            throw th2;
        }
        listA = null;
        fVar = new f(this.connectionPool, fC);
        this.call.B(fVar);
    }

    private final f c(int connectTimeout, int readTimeout, int writeTimeout, int pingIntervalMillis, boolean connectionRetryEnabled, boolean doExtensiveHealthChecks) throws IOException {
        while (true) {
            f fVarB = b(connectTimeout, readTimeout, writeTimeout, pingIntervalMillis, connectionRetryEnabled);
            if (fVarB.u(doExtensiveHealthChecks)) {
                return fVarB;
            }
            fVarB.z();
            if (this.nextRouteToTry == null) {
                j.b bVar = this.routeSelection;
                if (bVar != null ? bVar.b() : true) {
                    continue;
                } else {
                    j jVar = this.routeSelector;
                    if (!(jVar != null ? jVar.a() : true)) {
                        throw new IOException("exhausted all routes");
                    }
                }
            }
        }
    }

    private final F f() {
        f connection;
        if (this.refusedStreamCount > 1 || this.connectionShutdownCount > 1 || this.otherFailureCount > 0 || (connection = this.call.getConnection()) == null) {
            return null;
        }
        synchronized (connection) {
            if (connection.getRouteFailureCount() != 0) {
                return null;
            }
            if (le.e.j(connection.getRoute().getAddress().getUrl(), this.address.getUrl())) {
                return connection.getRoute();
            }
            return null;
        }
    }

    public final qe.d a(z client, qe.g chain) {
        l.g(client, "client");
        l.g(chain, "chain");
        try {
            return c(chain.getConnectTimeoutMillis(), chain.getReadTimeoutMillis(), chain.getWriteTimeoutMillis(), client.getPingIntervalMillis(), client.getRetryOnConnectionFailure(), !l.c(chain.getRequest().getMethod(), "GET")).w(client, chain);
        } catch (IOException e10) {
            h(e10);
            throw new i(e10);
        } catch (i e11) {
            h(e11.getLastConnectException());
            throw e11;
        }
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final C2908a getAddress() {
        return this.address;
    }

    public final boolean e() {
        j jVar;
        if (this.refusedStreamCount == 0 && this.connectionShutdownCount == 0 && this.otherFailureCount == 0) {
            return false;
        }
        if (this.nextRouteToTry != null) {
            return true;
        }
        F f10 = f();
        if (f10 != null) {
            this.nextRouteToTry = f10;
            return true;
        }
        j.b bVar = this.routeSelection;
        if ((bVar == null || !bVar.b()) && (jVar = this.routeSelector) != null) {
            return jVar.a();
        }
        return true;
    }

    public final boolean g(u url) {
        l.g(url, "url");
        u url2 = this.address.getUrl();
        return url.getPort() == url2.getPort() && l.c(url.getHost(), url2.getHost());
    }

    public final void h(IOException e10) {
        l.g(e10, "e");
        this.nextRouteToTry = null;
        if ((e10 instanceof n) && ((n) e10).errorCode == se.b.REFUSED_STREAM) {
            this.refusedStreamCount++;
        } else if (e10 instanceof se.a) {
            this.connectionShutdownCount++;
        } else {
            this.otherFailureCount++;
        }
    }
}
