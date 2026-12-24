package ne;

import Zd.l;
import app.notifee.core.event.NotificationEvent;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import ke.A;
import ke.B;
import ke.C2910c;
import ke.D;
import ke.E;
import ke.InterfaceC2912e;
import ke.r;
import ke.t;
import ke.v;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import qe.f;
import qe.h;
import ze.C3373e;
import ze.InterfaceC3374f;
import ze.InterfaceC3375g;
import ze.J;
import ze.L;
import ze.M;
import ze.w;

/* JADX INFO: compiled from: CacheInterceptor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\u000eB\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lne/a;", "Lke/v;", "Lke/c;", "cache", "<init>", "(Lke/c;)V", "Lne/b;", "cacheRequest", "Lke/D;", "response", "b", "(Lne/b;Lke/D;)Lke/D;", "Lke/v$a;", "chain", "a", "(Lke/v$a;)Lke/D;", "Lke/c;", "getCache$okhttp", "()Lke/c;", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class a implements v {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C2910c cache;

    /* JADX INFO: renamed from: ne.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: CacheInterceptor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lne/a$a;", "", "<init>", "()V", "Lke/D;", "response", "f", "(Lke/D;)Lke/D;", "Lke/t;", "cachedHeaders", "networkHeaders", "c", "(Lke/t;Lke/t;)Lke/t;", "", "fieldName", "", "e", "(Ljava/lang/String;)Z", "d", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final t c(t cachedHeaders, t networkHeaders) {
            t.a aVar = new t.a();
            int size = cachedHeaders.size();
            for (int i10 = 0; i10 < size; i10++) {
                String strC = cachedHeaders.c(i10);
                String strQ = cachedHeaders.q(i10);
                if ((!l.t("Warning", strC, true) || !l.H(strQ, "1", false, 2, null)) && (d(strC) || !e(strC) || networkHeaders.b(strC) == null)) {
                    aVar.c(strC, strQ);
                }
            }
            int size2 = networkHeaders.size();
            for (int i11 = 0; i11 < size2; i11++) {
                String strC2 = networkHeaders.c(i11);
                if (!d(strC2) && e(strC2)) {
                    aVar.c(strC2, networkHeaders.q(i11));
                }
            }
            return aVar.e();
        }

        private final boolean d(String fieldName) {
            return l.t("Content-Length", fieldName, true) || l.t("Content-Encoding", fieldName, true) || l.t("Content-Type", fieldName, true);
        }

        private final boolean e(String fieldName) {
            return (l.t("Connection", fieldName, true) || l.t("Keep-Alive", fieldName, true) || l.t("Proxy-Authenticate", fieldName, true) || l.t("Proxy-Authorization", fieldName, true) || l.t("TE", fieldName, true) || l.t("Trailers", fieldName, true) || l.t("Transfer-Encoding", fieldName, true) || l.t("Upgrade", fieldName, true)) ? false : true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final D f(D response) {
            return (response != null ? response.getBody() : null) != null ? response.m0().b(null).c() : response;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: CacheInterceptor.kt */
    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"ne/a$b", "Lze/L;", "Lze/e;", "sink", "", "byteCount", "x1", "(Lze/e;J)J", "Lze/M;", "h", "()Lze/M;", "Lqc/E;", "close", "()V", "", "q", "Z", "cacheRequestClosed", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class b implements L {

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private boolean cacheRequestClosed;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ InterfaceC3375g f41040u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ ne.b f41041v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ InterfaceC3374f f41042w;

        b(InterfaceC3375g interfaceC3375g, ne.b bVar, InterfaceC3374f interfaceC3374f) {
            this.f41040u = interfaceC3375g;
            this.f41041v = bVar;
            this.f41042w = interfaceC3374f;
        }

        @Override // ze.L, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!this.cacheRequestClosed && !le.e.s(this, 100, TimeUnit.MILLISECONDS)) {
                this.cacheRequestClosed = true;
                this.f41041v.a();
            }
            this.f41040u.close();
        }

        @Override // ze.L
        /* JADX INFO: renamed from: h */
        public M getTimeout() {
            return this.f41040u.getTimeout();
        }

        @Override // ze.L
        public long x1(C3373e sink, long byteCount) throws IOException {
            kotlin.jvm.internal.l.g(sink, "sink");
            try {
                long jX1 = this.f41040u.x1(sink, byteCount);
                if (jX1 != -1) {
                    sink.e0(this.f41042w.getBufferField(), sink.getSize() - jX1, jX1);
                    this.f41042w.g0();
                    return jX1;
                }
                if (!this.cacheRequestClosed) {
                    this.cacheRequestClosed = true;
                    this.f41042w.close();
                }
                return -1L;
            } catch (IOException e10) {
                if (!this.cacheRequestClosed) {
                    this.cacheRequestClosed = true;
                    this.f41041v.a();
                }
                throw e10;
            }
        }
    }

    public a(C2910c c2910c) {
        this.cache = c2910c;
    }

    private final D b(ne.b cacheRequest, D response) {
        if (cacheRequest == null) {
            return response;
        }
        J body = cacheRequest.getBody();
        E body2 = response.getBody();
        kotlin.jvm.internal.l.d(body2);
        b bVar = new b(body2.getBodySource(), cacheRequest, w.c(body));
        return response.m0().b(new h(D.b0(response, "Content-Type", null, 2, null), response.getBody().getContentLength(), w.d(bVar))).c();
    }

    @Override // ke.v
    public D a(v.a chain) {
        r eventListener;
        E body;
        E body2;
        E body3;
        kotlin.jvm.internal.l.g(chain, "chain");
        InterfaceC2912e interfaceC2912eCall = chain.call();
        C2910c c2910c = this.cache;
        D dC = c2910c != null ? c2910c.c(chain.p()) : null;
        c cVarB = new c.b(System.currentTimeMillis(), chain.p(), dC).b();
        B networkRequest = cVarB.getNetworkRequest();
        D cacheResponse = cVarB.getCacheResponse();
        C2910c c2910c2 = this.cache;
        if (c2910c2 != null) {
            c2910c2.b0(cVarB);
        }
        pe.e eVar = interfaceC2912eCall instanceof pe.e ? (pe.e) interfaceC2912eCall : null;
        if (eVar == null || (eventListener = eVar.getEventListener()) == null) {
            eventListener = r.f38507b;
        }
        if (dC != null && cacheResponse == null && (body3 = dC.getBody()) != null) {
            le.e.m(body3);
        }
        if (networkRequest == null && cacheResponse == null) {
            D dC2 = new D.a().r(chain.p()).p(A.HTTP_1_1).g(504).m("Unsatisfiable Request (only-if-cached)").b(le.e.f39773c).s(-1L).q(System.currentTimeMillis()).c();
            eventListener.A(interfaceC2912eCall, dC2);
            return dC2;
        }
        if (networkRequest == null) {
            kotlin.jvm.internal.l.d(cacheResponse);
            D dC3 = cacheResponse.m0().d(INSTANCE.f(cacheResponse)).c();
            eventListener.b(interfaceC2912eCall, dC3);
            return dC3;
        }
        if (cacheResponse != null) {
            eventListener.a(interfaceC2912eCall, cacheResponse);
        } else if (this.cache != null) {
            eventListener.c(interfaceC2912eCall);
        }
        try {
            D dA = chain.a(networkRequest);
            if (dA == null && dC != null && (body2 = dC.getBody()) != null) {
                le.e.m(body2);
            }
            if (cacheResponse != null) {
                if (dA != null && dA.getCode() == 304) {
                    D.a aVarM0 = cacheResponse.m0();
                    Companion companion = INSTANCE;
                    D dC4 = aVarM0.k(companion.c(cacheResponse.getHeaders(), dA.getHeaders())).s(dA.getSentRequestAtMillis()).q(dA.getReceivedResponseAtMillis()).d(companion.f(cacheResponse)).n(companion.f(dA)).c();
                    E body4 = dA.getBody();
                    kotlin.jvm.internal.l.d(body4);
                    body4.close();
                    C2910c c2910c3 = this.cache;
                    kotlin.jvm.internal.l.d(c2910c3);
                    c2910c3.T();
                    this.cache.e0(cacheResponse, dC4);
                    eventListener.b(interfaceC2912eCall, dC4);
                    return dC4;
                }
                E body5 = cacheResponse.getBody();
                if (body5 != null) {
                    le.e.m(body5);
                }
            }
            kotlin.jvm.internal.l.d(dA);
            D.a aVarM1 = dA.m0();
            Companion companion2 = INSTANCE;
            D dC5 = aVarM1.d(companion2.f(cacheResponse)).n(companion2.f(dA)).c();
            if (this.cache != null) {
                if (qe.e.b(dC5) && c.INSTANCE.a(dC5, networkRequest)) {
                    D dB = b(this.cache.A(dC5), dC5);
                    if (cacheResponse != null) {
                        eventListener.c(interfaceC2912eCall);
                    }
                    return dB;
                }
                if (f.f45320a.a(networkRequest.getMethod())) {
                    try {
                        this.cache.D(networkRequest);
                    } catch (IOException unused) {
                    }
                }
            }
            return dC5;
        } catch (Throwable th) {
            if (dC != null && (body = dC.getBody()) != null) {
                le.e.m(body);
            }
            throw th;
        }
    }
}
