package ke;

import app.notifee.core.event.NotificationEvent;
import java.net.Proxy;
import java.net.ProxySelector;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p277rc.C3181o;

/* JADX INFO: compiled from: OkHttpClient.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000ì\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000 \u0099\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0003\u000e\u009a\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\t\b\u0016¢\u0006\u0004\b\u0006\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001b\u001a\u00020\u00178G¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010!\u001a\u00020\u001c8G¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020#0\"8G¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020#0\"8G¢\u0006\f\n\u0004\b)\u0010%\u001a\u0004\b*\u0010'R\u0017\u00101\u001a\u00020,8G¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u00106\u001a\u0002028G¢\u0006\f\n\u0004\b&\u00103\u001a\u0004\b4\u00105R\u0017\u0010<\u001a\u0002078G¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0017\u0010>\u001a\u0002028G¢\u0006\f\n\u0004\b=\u00103\u001a\u0004\b\u001d\u00105R\u0017\u0010?\u001a\u0002028G¢\u0006\f\n\u0004\b*\u00103\u001a\u0004\b$\u00105R\u0017\u0010D\u001a\u00020@8G¢\u0006\f\n\u0004\b\u0015\u0010A\u001a\u0004\bB\u0010CR\u0019\u0010J\u001a\u0004\u0018\u00010E8G¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u0017\u0010O\u001a\u00020K8G¢\u0006\f\n\u0004\b\u0013\u0010L\u001a\u0004\bM\u0010NR\u0019\u0010U\u001a\u0004\u0018\u00010P8G¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR\u0017\u0010[\u001a\u00020V8G¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u0017\u0010]\u001a\u0002078G¢\u0006\f\n\u0004\bS\u00109\u001a\u0004\b\\\u0010;R\u0017\u0010b\u001a\u00020^8G¢\u0006\f\n\u0004\b\\\u0010_\u001a\u0004\b`\u0010aR\u0016\u0010e\u001a\u0004\u0018\u00010c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010dR\u0019\u0010k\u001a\u0004\u0018\u00010f8G¢\u0006\f\n\u0004\bg\u0010h\u001a\u0004\bi\u0010jR\u001d\u0010n\u001a\b\u0012\u0004\u0012\u00020l0\"8G¢\u0006\f\n\u0004\b4\u0010%\u001a\u0004\bm\u0010'R\u001d\u0010p\u001a\b\u0012\u0004\u0012\u00020o0\"8G¢\u0006\f\n\u0004\b`\u0010%\u001a\u0004\bW\u0010'R\u0017\u0010u\u001a\u00020q8G¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\b-\u0010tR\u0017\u0010z\u001a\u00020v8G¢\u0006\f\n\u0004\b\n\u0010w\u001a\u0004\bx\u0010yR\u001a\u0010\u0080\u0001\u001a\u0004\u0018\u00010{8G¢\u0006\f\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007fR\u001b\u0010\u0084\u0001\u001a\u00030\u0081\u00018G¢\u0006\u000e\n\u0004\bi\u0010\\\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001c\u0010\u0087\u0001\u001a\u00030\u0081\u00018G¢\u0006\u000f\n\u0005\b\u0085\u0001\u0010\\\u001a\u0006\b\u0086\u0001\u0010\u0083\u0001R\u001b\u0010\u0089\u0001\u001a\u00030\u0081\u00018G¢\u0006\u000e\n\u0005\b\u0088\u0001\u0010\\\u001a\u0005\bg\u0010\u0083\u0001R\u001b\u0010\u008b\u0001\u001a\u00030\u0081\u00018G¢\u0006\u000e\n\u0005\b\u008a\u0001\u0010\\\u001a\u0005\b|\u0010\u0083\u0001R\u001b\u0010\u008d\u0001\u001a\u00030\u0081\u00018G¢\u0006\u000e\n\u0005\b\u008c\u0001\u0010\\\u001a\u0005\bQ\u0010\u0083\u0001R\u001b\u0010\u0091\u0001\u001a\u00030\u008e\u00018G¢\u0006\u000e\n\u0005\b\u008f\u0001\u0010Y\u001a\u0005\b8\u0010\u0090\u0001R\u001c\u0010\u0096\u0001\u001a\u00030\u0092\u00018\u0006¢\u0006\u000f\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0005\b)\u0010\u0095\u0001R\u0013\u0010\u0098\u0001\u001a\u00020c8G¢\u0006\u0007\u001a\u0005\br\u0010\u0097\u0001¨\u0006\u009b\u0001"}, d2 = {"Lke/z;", "", "Lke/e$a;", "", "Lke/z$a;", "builder", "<init>", "(Lke/z$a;)V", "()V", "Lqc/E;", "O", "Lke/B;", "request", "Lke/e;", "a", "(Lke/B;)Lke/e;", "Lke/I;", "listener", "Lke/H;", "E", "(Lke/B;Lke/I;)Lke/H;", "C", "()Lke/z$a;", "Lke/p;", "q", "Lke/p;", "()Lke/p;", "dispatcher", "Lke/k;", "u", "Lke/k;", "m", "()Lke/k;", "connectionPool", "", "Lke/v;", "v", "Ljava/util/List;", "y", "()Ljava/util/List;", "interceptors", "w", "B", "networkInterceptors", "Lke/r$c;", "x", "Lke/r$c;", "s", "()Lke/r$c;", "eventListenerFactory", "", "Z", "L", "()Z", "retryOnConnectionFailure", "Lke/b;", "z", "Lke/b;", "g", "()Lke/b;", "authenticator", "A", "followRedirects", "followSslRedirects", "Lke/n;", "Lke/n;", "o", "()Lke/n;", "cookieJar", "Lke/c;", "D", "Lke/c;", "h", "()Lke/c;", "cache", "Lke/q;", "Lke/q;", "r", "()Lke/q;", "dns", "Ljava/net/Proxy;", "F", "Ljava/net/Proxy;", "H", "()Ljava/net/Proxy;", "proxy", "Ljava/net/ProxySelector;", "G", "Ljava/net/ProxySelector;", "J", "()Ljava/net/ProxySelector;", "proxySelector", "I", "proxyAuthenticator", "Ljavax/net/SocketFactory;", "Ljavax/net/SocketFactory;", "M", "()Ljavax/net/SocketFactory;", "socketFactory", "Ljavax/net/ssl/SSLSocketFactory;", "Ljavax/net/ssl/SSLSocketFactory;", "sslSocketFactoryOrNull", "Ljavax/net/ssl/X509TrustManager;", "K", "Ljavax/net/ssl/X509TrustManager;", "Q", "()Ljavax/net/ssl/X509TrustManager;", "x509TrustManager", "Lke/l;", "n", "connectionSpecs", "Lke/A;", "protocols", "Ljavax/net/ssl/HostnameVerifier;", "N", "Ljavax/net/ssl/HostnameVerifier;", "()Ljavax/net/ssl/HostnameVerifier;", "hostnameVerifier", "Lke/g;", "Lke/g;", "k", "()Lke/g;", "certificatePinner", "Lxe/c;", "P", "Lxe/c;", "j", "()Lxe/c;", "certificateChainCleaner", "", "i", "()I", "callTimeoutMillis", "R", "l", "connectTimeoutMillis", "S", "readTimeoutMillis", "T", "writeTimeoutMillis", "U", "pingIntervalMillis", "", "V", "()J", "minWebSocketMessageToCompress", "Lpe/h;", "W", "Lpe/h;", "()Lpe/h;", "routeDatabase", "()Ljavax/net/ssl/SSLSocketFactory;", "sslSocketFactory", "X", "b", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public class z implements Cloneable, InterfaceC2912e.a {

    /* JADX INFO: renamed from: X, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private static final List<A> f38569Y = le.e.w(A.HTTP_2, A.HTTP_1_1);

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private static final List<l> f38570Z = le.e.w(l.f38458i, l.f38460k);

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private final boolean followRedirects;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private final boolean followSslRedirects;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private final n cookieJar;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private final C2910c cache;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private final q dns;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private final Proxy proxy;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    private final ProxySelector proxySelector;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2909b proxyAuthenticator;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private final SocketFactory socketFactory;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private final SSLSocketFactory sslSocketFactoryOrNull;

    /* JADX INFO: renamed from: K, reason: collision with root package name and from kotlin metadata */
    private final X509TrustManager x509TrustManager;

    /* JADX INFO: renamed from: L, reason: collision with root package name and from kotlin metadata */
    private final List<l> connectionSpecs;

    /* JADX INFO: renamed from: M, reason: collision with root package name and from kotlin metadata */
    private final List<A> protocols;

    /* JADX INFO: renamed from: N, reason: collision with root package name and from kotlin metadata */
    private final HostnameVerifier hostnameVerifier;

    /* JADX INFO: renamed from: O, reason: collision with root package name and from kotlin metadata */
    private final C2914g certificatePinner;

    /* JADX INFO: renamed from: P, reason: collision with root package name and from kotlin metadata */
    private final xe.c certificateChainCleaner;

    /* JADX INFO: renamed from: Q, reason: collision with root package name and from kotlin metadata */
    private final int callTimeoutMillis;

    /* JADX INFO: renamed from: R, reason: collision with root package name and from kotlin metadata */
    private final int connectTimeoutMillis;

    /* JADX INFO: renamed from: S, reason: collision with root package name and from kotlin metadata */
    private final int readTimeoutMillis;

    /* JADX INFO: renamed from: T, reason: collision with root package name and from kotlin metadata */
    private final int writeTimeoutMillis;

    /* JADX INFO: renamed from: U, reason: collision with root package name and from kotlin metadata */
    private final int pingIntervalMillis;

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    private final long minWebSocketMessageToCompress;

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata */
    private final pe.h routeDatabase;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final p dispatcher;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final k connectionPool;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final List<v> interceptors;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final List<v> networkInterceptors;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final r.c eventListenerFactory;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final boolean retryOnConnectionFailure;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2909b authenticator;

    /* JADX INFO: renamed from: ke.z$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: OkHttpClient.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Lke/z$b;", "", "<init>", "()V", "", "Lke/A;", "DEFAULT_PROTOCOLS", "Ljava/util/List;", "b", "()Ljava/util/List;", "Lke/l;", "DEFAULT_CONNECTION_SPECS", "a", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List<l> a() {
            return z.f38570Z;
        }

        public final List<A> b() {
            return z.f38569Y;
        }

        private Companion() {
        }
    }

    public z(a builder) throws NoSuchAlgorithmException, KeyStoreException {
        ProxySelector proxySelector;
        kotlin.jvm.internal.l.g(builder, "builder");
        this.dispatcher = builder.getDispatcher();
        this.connectionPool = builder.getConnectionPool();
        this.interceptors = le.e.V(builder.A());
        this.networkInterceptors = le.e.V(builder.C());
        this.eventListenerFactory = builder.getEventListenerFactory();
        this.retryOnConnectionFailure = builder.getRetryOnConnectionFailure();
        this.authenticator = builder.getAuthenticator();
        this.followRedirects = builder.getFollowRedirects();
        this.followSslRedirects = builder.getFollowSslRedirects();
        this.cookieJar = builder.getCookieJar();
        this.cache = builder.getCache();
        this.dns = builder.getDns();
        this.proxy = builder.getProxy();
        if (builder.getProxy() != null) {
            proxySelector = we.a.f48416a;
        } else {
            proxySelector = builder.getProxySelector();
            proxySelector = proxySelector == null ? ProxySelector.getDefault() : proxySelector;
            if (proxySelector == null) {
                proxySelector = we.a.f48416a;
            }
        }
        this.proxySelector = proxySelector;
        this.proxyAuthenticator = builder.getProxyAuthenticator();
        this.socketFactory = builder.getSocketFactory();
        List<l> listS = builder.s();
        this.connectionSpecs = listS;
        this.protocols = builder.E();
        this.hostnameVerifier = builder.getHostnameVerifier();
        this.callTimeoutMillis = builder.getCallTimeout();
        this.connectTimeoutMillis = builder.getConnectTimeout();
        this.readTimeoutMillis = builder.getReadTimeout();
        this.writeTimeoutMillis = builder.getWriteTimeout();
        this.pingIntervalMillis = builder.getPingInterval();
        this.minWebSocketMessageToCompress = builder.getMinWebSocketMessageToCompress();
        pe.h routeDatabase = builder.getRouteDatabase();
        this.routeDatabase = routeDatabase == null ? new pe.h() : routeDatabase;
        if (listS == null || !listS.isEmpty()) {
            Iterator<T> it = listS.iterator();
            while (it.hasNext()) {
                if (((l) it.next()).getIsTls()) {
                    if (builder.getSslSocketFactoryOrNull() != null) {
                        this.sslSocketFactoryOrNull = builder.getSslSocketFactoryOrNull();
                        xe.c certificateChainCleaner = builder.getCertificateChainCleaner();
                        kotlin.jvm.internal.l.d(certificateChainCleaner);
                        this.certificateChainCleaner = certificateChainCleaner;
                        X509TrustManager x509TrustManagerOrNull = builder.getX509TrustManagerOrNull();
                        kotlin.jvm.internal.l.d(x509TrustManagerOrNull);
                        this.x509TrustManager = x509TrustManagerOrNull;
                        C2914g certificatePinner = builder.getCertificatePinner();
                        kotlin.jvm.internal.l.d(certificateChainCleaner);
                        this.certificatePinner = certificatePinner.e(certificateChainCleaner);
                    } else {
                        ue.j.Companion companion = ue.j.INSTANCE;
                        X509TrustManager x509TrustManagerP = companion.g().p();
                        this.x509TrustManager = x509TrustManagerP;
                        ue.j jVarG = companion.g();
                        kotlin.jvm.internal.l.d(x509TrustManagerP);
                        this.sslSocketFactoryOrNull = jVarG.o(x509TrustManagerP);
                        xe.c.Companion companion2 = xe.c.INSTANCE;
                        kotlin.jvm.internal.l.d(x509TrustManagerP);
                        xe.c cVarA = companion2.a(x509TrustManagerP);
                        this.certificateChainCleaner = cVarA;
                        C2914g certificatePinner2 = builder.getCertificatePinner();
                        kotlin.jvm.internal.l.d(cVarA);
                        this.certificatePinner = certificatePinner2.e(cVarA);
                    }
                }
            }
            this.sslSocketFactoryOrNull = null;
            this.certificateChainCleaner = null;
            this.x509TrustManager = null;
            this.certificatePinner = C2914g.f38318d;
        } else {
            this.sslSocketFactoryOrNull = null;
            this.certificateChainCleaner = null;
            this.x509TrustManager = null;
            this.certificatePinner = C2914g.f38318d;
        }
        O();
    }

    private final void O() {
        List<v> list = this.interceptors;
        kotlin.jvm.internal.l.e(list, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (list.contains(null)) {
            throw new IllegalStateException(("Null interceptor: " + this.interceptors).toString());
        }
        List<v> list2 = this.networkInterceptors;
        kotlin.jvm.internal.l.e(list2, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (list2.contains(null)) {
            throw new IllegalStateException(("Null network interceptor: " + this.networkInterceptors).toString());
        }
        List<l> list3 = this.connectionSpecs;
        if (list3 == null || !list3.isEmpty()) {
            Iterator<T> it = list3.iterator();
            while (it.hasNext()) {
                if (((l) it.next()).getIsTls()) {
                    if (this.sslSocketFactoryOrNull == null) {
                        throw new IllegalStateException("sslSocketFactory == null");
                    }
                    if (this.certificateChainCleaner == null) {
                        throw new IllegalStateException("certificateChainCleaner == null");
                    }
                    if (this.x509TrustManager == null) {
                        throw new IllegalStateException("x509TrustManager == null");
                    }
                    return;
                }
            }
        }
        if (this.sslSocketFactoryOrNull != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.certificateChainCleaner != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.x509TrustManager != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (!kotlin.jvm.internal.l.c(this.certificatePinner, C2914g.f38318d)) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public final List<v> B() {
        return this.networkInterceptors;
    }

    public a C() {
        return new a(this);
    }

    public H E(B request, I listener) {
        kotlin.jvm.internal.l.g(request, "request");
        kotlin.jvm.internal.l.g(listener, "listener");
        ye.d dVar = new ye.d(oe.e.f42130i, request, listener, new Random(), this.pingIntervalMillis, null, this.minWebSocketMessageToCompress);
        dVar.p(this);
        return dVar;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final int getPingIntervalMillis() {
        return this.pingIntervalMillis;
    }

    public final List<A> G() {
        return this.protocols;
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public final Proxy getProxy() {
        return this.proxy;
    }

    /* JADX INFO: renamed from: I, reason: from getter */
    public final InterfaceC2909b getProxyAuthenticator() {
        return this.proxyAuthenticator;
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public final ProxySelector getProxySelector() {
        return this.proxySelector;
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public final int getReadTimeoutMillis() {
        return this.readTimeoutMillis;
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public final boolean getRetryOnConnectionFailure() {
        return this.retryOnConnectionFailure;
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public final SocketFactory getSocketFactory() {
        return this.socketFactory;
    }

    public final SSLSocketFactory N() {
        SSLSocketFactory sSLSocketFactory = this.sslSocketFactoryOrNull;
        if (sSLSocketFactory != null) {
            return sSLSocketFactory;
        }
        throw new IllegalStateException("CLEARTEXT-only client");
    }

    /* JADX INFO: renamed from: P, reason: from getter */
    public final int getWriteTimeoutMillis() {
        return this.writeTimeoutMillis;
    }

    /* JADX INFO: renamed from: Q, reason: from getter */
    public final X509TrustManager getX509TrustManager() {
        return this.x509TrustManager;
    }

    @Override // ke.InterfaceC2912e.a
    public InterfaceC2912e a(B request) {
        kotlin.jvm.internal.l.g(request, "request");
        return new pe.e(this, request, false);
    }

    public Object clone() {
        return super.clone();
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final InterfaceC2909b getAuthenticator() {
        return this.authenticator;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final C2910c getCache() {
        return this.cache;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getCallTimeoutMillis() {
        return this.callTimeoutMillis;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final xe.c getCertificateChainCleaner() {
        return this.certificateChainCleaner;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final C2914g getCertificatePinner() {
        return this.certificatePinner;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final int getConnectTimeoutMillis() {
        return this.connectTimeoutMillis;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final k getConnectionPool() {
        return this.connectionPool;
    }

    public final List<l> n() {
        return this.connectionSpecs;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final n getCookieJar() {
        return this.cookieJar;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final p getDispatcher() {
        return this.dispatcher;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final q getDns() {
        return this.dns;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final r.c getEventListenerFactory() {
        return this.eventListenerFactory;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final boolean getFollowRedirects() {
        return this.followRedirects;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final boolean getFollowSslRedirects() {
        return this.followSslRedirects;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final pe.h getRouteDatabase() {
        return this.routeDatabase;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final HostnameVerifier getHostnameVerifier() {
        return this.hostnameVerifier;
    }

    public final List<v> y() {
        return this.interceptors;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final long getMinWebSocketMessageToCompress() {
        return this.minWebSocketMessageToCompress;
    }

    /* JADX INFO: compiled from: OkHttpClient.kt */
    @Metadata(d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u0017J\u0015\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0014¢\u0006\u0004\b\u001b\u0010\u0017J\u0015\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00002\b\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\u00002\b\u0010%\u001a\u0004\u0018\u00010$¢\u0006\u0004\b&\u0010'J\u0015\u0010*\u001a\u00020\u00002\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u001d\u00100\u001a\u00020\u00002\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101J\u001b\u00105\u001a\u00020\u00002\f\u00104\u001a\b\u0012\u0004\u0012\u00020302¢\u0006\u0004\b5\u00106J\u0015\u00109\u001a\u00020\u00002\u0006\u00108\u001a\u000207¢\u0006\u0004\b9\u0010:J\u001d\u0010?\u001a\u00020\u00002\u0006\u0010<\u001a\u00020;2\u0006\u0010>\u001a\u00020=¢\u0006\u0004\b?\u0010@J\u001d\u0010A\u001a\u00020\u00002\u0006\u0010<\u001a\u00020;2\u0006\u0010>\u001a\u00020=¢\u0006\u0004\bA\u0010@J\u001d\u0010B\u001a\u00020\u00002\u0006\u0010<\u001a\u00020;2\u0006\u0010>\u001a\u00020=¢\u0006\u0004\bB\u0010@J\u001d\u0010C\u001a\u00020\u00002\u0006\u0010<\u001a\u00020;2\u0006\u0010>\u001a\u00020=¢\u0006\u0004\bC\u0010@J\r\u0010D\u001a\u00020\u0004¢\u0006\u0004\bD\u0010ER\"\u0010L\u001a\u00020F8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\r\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010\b\u001a\u00020\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR \u0010V\u001a\b\u0012\u0004\u0012\u00020\u000b0R8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bD\u0010S\u001a\u0004\bT\u0010UR \u0010X\u001a\b\u0012\u0004\u0012\u00020\u000b0R8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\"\u0010S\u001a\u0004\bW\u0010UR\"\u0010_\u001a\u00020Y8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b?\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\"\u0010\u0015\u001a\u00020\u00148\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bA\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\"\u0010k\u001a\u00020e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\t\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\"\u0010\u0018\u001a\u00020\u00148\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010`\u001a\u0004\bl\u0010b\"\u0004\bm\u0010dR\"\u0010p\u001a\u00020\u00148\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010`\u001a\u0004\bn\u0010b\"\u0004\bo\u0010dR\"\u0010\u001d\u001a\u00020\u001c8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR$\u0010!\u001a\u0004\u0018\u00010 8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR$\u0010\u0081\u0001\u001a\u00020{8\u0000@\u0000X\u0080\u000e¢\u0006\u0013\n\u0004\bg\u0010|\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001R)\u0010%\u001a\u0004\u0018\u00010$8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\bw\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0006\b\u0085\u0001\u0010\u0086\u0001R,\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R&\u0010\u0092\u0001\u001a\u00020e8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u008f\u0001\u0010f\u001a\u0005\b\u0090\u0001\u0010h\"\u0005\b\u0091\u0001\u0010jR(\u0010)\u001a\u00020(8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001\"\u0006\b\u0097\u0001\u0010\u0098\u0001R+\u0010\u009f\u0001\u001a\u0004\u0018\u00010,8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001\"\u0006\b\u009d\u0001\u0010\u009e\u0001R*\u0010¥\u0001\u001a\u0004\u0018\u00010.8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\bN\u0010 \u0001\u001a\u0006\b¡\u0001\u0010¢\u0001\"\u0006\b£\u0001\u0010¤\u0001R.\u0010ª\u0001\u001a\t\u0012\u0005\u0012\u00030¦\u0001028\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b§\u0001\u0010S\u001a\u0005\b§\u0001\u0010U\"\u0006\b¨\u0001\u0010©\u0001R+\u00104\u001a\b\u0012\u0004\u0012\u000203028\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0004\br\u0010S\u001a\u0005\b«\u0001\u0010U\"\u0006\b¬\u0001\u0010©\u0001R'\u00108\u001a\u0002078\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\bH\u0010\u00ad\u0001\u001a\u0006\b®\u0001\u0010¯\u0001\"\u0006\b°\u0001\u0010±\u0001R)\u0010·\u0001\u001a\u00030²\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b}\u0010³\u0001\u001a\u0006\b\u0093\u0001\u0010´\u0001\"\u0006\bµ\u0001\u0010¶\u0001R+\u0010½\u0001\u001a\u0005\u0018\u00010¸\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b[\u0010¹\u0001\u001a\u0006\b\u008f\u0001\u0010º\u0001\"\u0006\b»\u0001\u0010¼\u0001R)\u0010Ã\u0001\u001a\u00030¾\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\bl\u0010¿\u0001\u001a\u0006\b\u0088\u0001\u0010À\u0001\"\u0006\bÁ\u0001\u0010Â\u0001R)\u0010Å\u0001\u001a\u00030¾\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\bn\u0010¿\u0001\u001a\u0006\b\u0099\u0001\u0010À\u0001\"\u0006\bÄ\u0001\u0010Â\u0001R*\u0010Ç\u0001\u001a\u00030¾\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b®\u0001\u0010¿\u0001\u001a\u0006\b¿\u0001\u0010À\u0001\"\u0006\bÆ\u0001\u0010Â\u0001R)\u0010Ê\u0001\u001a\u00030¾\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\bT\u0010¿\u0001\u001a\u0006\bÈ\u0001\u0010À\u0001\"\u0006\bÉ\u0001\u0010Â\u0001R*\u0010Î\u0001\u001a\u00030¾\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bË\u0001\u0010¿\u0001\u001a\u0006\bÌ\u0001\u0010À\u0001\"\u0006\bÍ\u0001\u0010Â\u0001R'\u0010Ò\u0001\u001a\u00020;8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0004\bW\u0010a\u001a\u0006\bË\u0001\u0010Ï\u0001\"\u0006\bÐ\u0001\u0010Ñ\u0001R,\u0010Ù\u0001\u001a\u0005\u0018\u00010Ó\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bÌ\u0001\u0010Ô\u0001\u001a\u0006\bÕ\u0001\u0010Ö\u0001\"\u0006\b×\u0001\u0010Ø\u0001¨\u0006Ú\u0001"}, d2 = {"Lke/z$a;", "", "<init>", "()V", "Lke/z;", "okHttpClient", "(Lke/z;)V", "Lke/k;", "connectionPool", "g", "(Lke/k;)Lke/z$a;", "Lke/v;", "interceptor", "a", "(Lke/v;)Lke/z$a;", "b", "Lke/r;", "eventListener", "i", "(Lke/r;)Lke/z$a;", "", "retryOnConnectionFailure", "T", "(Z)Lke/z$a;", "followRedirects", "j", "followProtocolRedirects", "k", "Lke/n;", "cookieJar", "h", "(Lke/n;)Lke/z$a;", "Lke/c;", "cache", "d", "(Lke/c;)Lke/z$a;", "Ljava/net/Proxy;", "proxy", "R", "(Ljava/net/Proxy;)Lke/z$a;", "Ljavax/net/SocketFactory;", "socketFactory", "U", "(Ljavax/net/SocketFactory;)Lke/z$a;", "Ljavax/net/ssl/SSLSocketFactory;", "sslSocketFactory", "Ljavax/net/ssl/X509TrustManager;", "trustManager", "V", "(Ljavax/net/ssl/SSLSocketFactory;Ljavax/net/ssl/X509TrustManager;)Lke/z$a;", "", "Lke/A;", "protocols", "Q", "(Ljava/util/List;)Lke/z$a;", "Ljavax/net/ssl/HostnameVerifier;", "hostnameVerifier", "P", "(Ljavax/net/ssl/HostnameVerifier;)Lke/z$a;", "", "timeout", "Ljava/util/concurrent/TimeUnit;", "unit", "e", "(JLjava/util/concurrent/TimeUnit;)Lke/z$a;", "f", "S", "W", "c", "()Lke/z;", "Lke/p;", "Lke/p;", "u", "()Lke/p;", "setDispatcher$okhttp", "(Lke/p;)V", "dispatcher", "Lke/k;", "r", "()Lke/k;", "setConnectionPool$okhttp", "(Lke/k;)V", "", "Ljava/util/List;", "A", "()Ljava/util/List;", "interceptors", "C", "networkInterceptors", "Lke/r$c;", "Lke/r$c;", "w", "()Lke/r$c;", "setEventListenerFactory$okhttp", "(Lke/r$c;)V", "eventListenerFactory", "Z", "J", "()Z", "setRetryOnConnectionFailure$okhttp", "(Z)V", "Lke/b;", "Lke/b;", "l", "()Lke/b;", "setAuthenticator$okhttp", "(Lke/b;)V", "authenticator", "x", "setFollowRedirects$okhttp", "y", "setFollowSslRedirects$okhttp", "followSslRedirects", "Lke/n;", "t", "()Lke/n;", "setCookieJar$okhttp", "(Lke/n;)V", "Lke/c;", "m", "()Lke/c;", "setCache$okhttp", "(Lke/c;)V", "Lke/q;", "Lke/q;", "v", "()Lke/q;", "setDns$okhttp", "(Lke/q;)V", "dns", "Ljava/net/Proxy;", "F", "()Ljava/net/Proxy;", "setProxy$okhttp", "(Ljava/net/Proxy;)V", "Ljava/net/ProxySelector;", "n", "Ljava/net/ProxySelector;", "H", "()Ljava/net/ProxySelector;", "setProxySelector$okhttp", "(Ljava/net/ProxySelector;)V", "proxySelector", "o", "G", "setProxyAuthenticator$okhttp", "proxyAuthenticator", "p", "Ljavax/net/SocketFactory;", "L", "()Ljavax/net/SocketFactory;", "setSocketFactory$okhttp", "(Ljavax/net/SocketFactory;)V", "q", "Ljavax/net/ssl/SSLSocketFactory;", "M", "()Ljavax/net/ssl/SSLSocketFactory;", "setSslSocketFactoryOrNull$okhttp", "(Ljavax/net/ssl/SSLSocketFactory;)V", "sslSocketFactoryOrNull", "Ljavax/net/ssl/X509TrustManager;", "O", "()Ljavax/net/ssl/X509TrustManager;", "setX509TrustManagerOrNull$okhttp", "(Ljavax/net/ssl/X509TrustManager;)V", "x509TrustManagerOrNull", "Lke/l;", "s", "setConnectionSpecs$okhttp", "(Ljava/util/List;)V", "connectionSpecs", "E", "setProtocols$okhttp", "Ljavax/net/ssl/HostnameVerifier;", "z", "()Ljavax/net/ssl/HostnameVerifier;", "setHostnameVerifier$okhttp", "(Ljavax/net/ssl/HostnameVerifier;)V", "Lke/g;", "Lke/g;", "()Lke/g;", "setCertificatePinner$okhttp", "(Lke/g;)V", "certificatePinner", "Lxe/c;", "Lxe/c;", "()Lxe/c;", "setCertificateChainCleaner$okhttp", "(Lxe/c;)V", "certificateChainCleaner", "", "I", "()I", "setCallTimeout$okhttp", "(I)V", "callTimeout", "setConnectTimeout$okhttp", "connectTimeout", "setReadTimeout$okhttp", "readTimeout", "N", "setWriteTimeout$okhttp", "writeTimeout", "B", "D", "setPingInterval$okhttp", "pingInterval", "()J", "setMinWebSocketMessageToCompress$okhttp", "(J)V", "minWebSocketMessageToCompress", "Lpe/h;", "Lpe/h;", "K", "()Lpe/h;", "setRouteDatabase$okhttp", "(Lpe/h;)V", "routeDatabase", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
        private int writeTimeout;

        /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
        private int pingInterval;

        /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
        private long minWebSocketMessageToCompress;

        /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
        private pe.h routeDatabase;

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private p dispatcher;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private k connectionPool;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final List<v> interceptors;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final List<v> networkInterceptors;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private r.c eventListenerFactory;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private boolean retryOnConnectionFailure;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private InterfaceC2909b authenticator;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private boolean followRedirects;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private boolean followSslRedirects;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        private n cookieJar;

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
        private C2910c cache;

        /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
        private q dns;

        /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
        private Proxy proxy;

        /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
        private ProxySelector proxySelector;

        /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
        private InterfaceC2909b proxyAuthenticator;

        /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
        private SocketFactory socketFactory;

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private SSLSocketFactory sslSocketFactoryOrNull;

        /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
        private X509TrustManager x509TrustManagerOrNull;

        /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
        private List<l> connectionSpecs;

        /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
        private List<? extends A> protocols;

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private HostnameVerifier hostnameVerifier;

        /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
        private C2914g certificatePinner;

        /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
        private xe.c certificateChainCleaner;

        /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
        private int callTimeout;

        /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
        private int connectTimeout;

        /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
        private int readTimeout;

        public a() {
            this.dispatcher = new p();
            this.connectionPool = new k();
            this.interceptors = new ArrayList();
            this.networkInterceptors = new ArrayList();
            this.eventListenerFactory = le.e.g(r.f38507b);
            this.retryOnConnectionFailure = true;
            InterfaceC2909b interfaceC2909b = InterfaceC2909b.f38258b;
            this.authenticator = interfaceC2909b;
            this.followRedirects = true;
            this.followSslRedirects = true;
            this.cookieJar = n.f38493b;
            this.dns = q.f38504b;
            this.proxyAuthenticator = interfaceC2909b;
            SocketFactory socketFactory = SocketFactory.getDefault();
            kotlin.jvm.internal.l.f(socketFactory, "getDefault()");
            this.socketFactory = socketFactory;
            Companion companion = z.INSTANCE;
            this.connectionSpecs = companion.a();
            this.protocols = companion.b();
            this.hostnameVerifier = xe.d.f49815a;
            this.certificatePinner = C2914g.f38318d;
            this.connectTimeout = 10000;
            this.readTimeout = 10000;
            this.writeTimeout = 10000;
            this.minWebSocketMessageToCompress = 1024L;
        }

        public final List<v> A() {
            return this.interceptors;
        }

        /* JADX INFO: renamed from: B, reason: from getter */
        public final long getMinWebSocketMessageToCompress() {
            return this.minWebSocketMessageToCompress;
        }

        public final List<v> C() {
            return this.networkInterceptors;
        }

        /* JADX INFO: renamed from: D, reason: from getter */
        public final int getPingInterval() {
            return this.pingInterval;
        }

        public final List<A> E() {
            return this.protocols;
        }

        /* JADX INFO: renamed from: F, reason: from getter */
        public final Proxy getProxy() {
            return this.proxy;
        }

        /* JADX INFO: renamed from: G, reason: from getter */
        public final InterfaceC2909b getProxyAuthenticator() {
            return this.proxyAuthenticator;
        }

        /* JADX INFO: renamed from: H, reason: from getter */
        public final ProxySelector getProxySelector() {
            return this.proxySelector;
        }

        /* JADX INFO: renamed from: I, reason: from getter */
        public final int getReadTimeout() {
            return this.readTimeout;
        }

        /* JADX INFO: renamed from: J, reason: from getter */
        public final boolean getRetryOnConnectionFailure() {
            return this.retryOnConnectionFailure;
        }

        /* JADX INFO: renamed from: K, reason: from getter */
        public final pe.h getRouteDatabase() {
            return this.routeDatabase;
        }

        /* JADX INFO: renamed from: L, reason: from getter */
        public final SocketFactory getSocketFactory() {
            return this.socketFactory;
        }

        /* JADX INFO: renamed from: M, reason: from getter */
        public final SSLSocketFactory getSslSocketFactoryOrNull() {
            return this.sslSocketFactoryOrNull;
        }

        /* JADX INFO: renamed from: N, reason: from getter */
        public final int getWriteTimeout() {
            return this.writeTimeout;
        }

        /* JADX INFO: renamed from: O, reason: from getter */
        public final X509TrustManager getX509TrustManagerOrNull() {
            return this.x509TrustManagerOrNull;
        }

        public final a P(HostnameVerifier hostnameVerifier) {
            kotlin.jvm.internal.l.g(hostnameVerifier, "hostnameVerifier");
            if (!kotlin.jvm.internal.l.c(hostnameVerifier, this.hostnameVerifier)) {
                this.routeDatabase = null;
            }
            this.hostnameVerifier = hostnameVerifier;
            return this;
        }

        public final a Q(List<? extends A> protocols) {
            kotlin.jvm.internal.l.g(protocols, "protocols");
            List listR0 = C3181o.R0(protocols);
            A a10 = A.H2_PRIOR_KNOWLEDGE;
            if (!listR0.contains(a10) && !listR0.contains(A.HTTP_1_1)) {
                throw new IllegalArgumentException(("protocols must contain h2_prior_knowledge or http/1.1: " + listR0).toString());
            }
            if (listR0.contains(a10) && listR0.size() > 1) {
                throw new IllegalArgumentException(("protocols containing h2_prior_knowledge cannot use other protocols: " + listR0).toString());
            }
            if (listR0.contains(A.HTTP_1_0)) {
                throw new IllegalArgumentException(("protocols must not contain http/1.0: " + listR0).toString());
            }
            kotlin.jvm.internal.l.e(listR0, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Protocol?>");
            if (listR0.contains(null)) {
                throw new IllegalArgumentException("protocols must not contain null");
            }
            listR0.remove(A.SPDY_3);
            if (!kotlin.jvm.internal.l.c(listR0, this.protocols)) {
                this.routeDatabase = null;
            }
            List<? extends A> listUnmodifiableList = Collections.unmodifiableList(listR0);
            kotlin.jvm.internal.l.f(listUnmodifiableList, "unmodifiableList(protocolsCopy)");
            this.protocols = listUnmodifiableList;
            return this;
        }

        public final a R(Proxy proxy) {
            if (!kotlin.jvm.internal.l.c(proxy, this.proxy)) {
                this.routeDatabase = null;
            }
            this.proxy = proxy;
            return this;
        }

        public final a S(long timeout, TimeUnit unit) {
            kotlin.jvm.internal.l.g(unit, "unit");
            this.readTimeout = le.e.k("timeout", timeout, unit);
            return this;
        }

        public final a T(boolean retryOnConnectionFailure) {
            this.retryOnConnectionFailure = retryOnConnectionFailure;
            return this;
        }

        public final a U(SocketFactory socketFactory) {
            kotlin.jvm.internal.l.g(socketFactory, "socketFactory");
            if (socketFactory instanceof SSLSocketFactory) {
                throw new IllegalArgumentException("socketFactory instanceof SSLSocketFactory");
            }
            if (!kotlin.jvm.internal.l.c(socketFactory, this.socketFactory)) {
                this.routeDatabase = null;
            }
            this.socketFactory = socketFactory;
            return this;
        }

        public final a V(SSLSocketFactory sslSocketFactory, X509TrustManager trustManager) {
            kotlin.jvm.internal.l.g(sslSocketFactory, "sslSocketFactory");
            kotlin.jvm.internal.l.g(trustManager, "trustManager");
            if (!kotlin.jvm.internal.l.c(sslSocketFactory, this.sslSocketFactoryOrNull) || !kotlin.jvm.internal.l.c(trustManager, this.x509TrustManagerOrNull)) {
                this.routeDatabase = null;
            }
            this.sslSocketFactoryOrNull = sslSocketFactory;
            this.certificateChainCleaner = xe.c.INSTANCE.a(trustManager);
            this.x509TrustManagerOrNull = trustManager;
            return this;
        }

        public final a W(long timeout, TimeUnit unit) {
            kotlin.jvm.internal.l.g(unit, "unit");
            this.writeTimeout = le.e.k("timeout", timeout, unit);
            return this;
        }

        public final a a(v interceptor) {
            kotlin.jvm.internal.l.g(interceptor, "interceptor");
            this.interceptors.add(interceptor);
            return this;
        }

        public final a b(v interceptor) {
            kotlin.jvm.internal.l.g(interceptor, "interceptor");
            this.networkInterceptors.add(interceptor);
            return this;
        }

        public final z c() {
            return new z(this);
        }

        public final a d(C2910c cache) {
            this.cache = cache;
            return this;
        }

        public final a e(long timeout, TimeUnit unit) {
            kotlin.jvm.internal.l.g(unit, "unit");
            this.callTimeout = le.e.k("timeout", timeout, unit);
            return this;
        }

        public final a f(long timeout, TimeUnit unit) {
            kotlin.jvm.internal.l.g(unit, "unit");
            this.connectTimeout = le.e.k("timeout", timeout, unit);
            return this;
        }

        public final a g(k connectionPool) {
            kotlin.jvm.internal.l.g(connectionPool, "connectionPool");
            this.connectionPool = connectionPool;
            return this;
        }

        public final a h(n cookieJar) {
            kotlin.jvm.internal.l.g(cookieJar, "cookieJar");
            this.cookieJar = cookieJar;
            return this;
        }

        public final a i(r eventListener) {
            kotlin.jvm.internal.l.g(eventListener, "eventListener");
            this.eventListenerFactory = le.e.g(eventListener);
            return this;
        }

        public final a j(boolean followRedirects) {
            this.followRedirects = followRedirects;
            return this;
        }

        public final a k(boolean followProtocolRedirects) {
            this.followSslRedirects = followProtocolRedirects;
            return this;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final InterfaceC2909b getAuthenticator() {
            return this.authenticator;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final C2910c getCache() {
            return this.cache;
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final int getCallTimeout() {
            return this.callTimeout;
        }

        /* JADX INFO: renamed from: o, reason: from getter */
        public final xe.c getCertificateChainCleaner() {
            return this.certificateChainCleaner;
        }

        /* JADX INFO: renamed from: p, reason: from getter */
        public final C2914g getCertificatePinner() {
            return this.certificatePinner;
        }

        /* JADX INFO: renamed from: q, reason: from getter */
        public final int getConnectTimeout() {
            return this.connectTimeout;
        }

        /* JADX INFO: renamed from: r, reason: from getter */
        public final k getConnectionPool() {
            return this.connectionPool;
        }

        public final List<l> s() {
            return this.connectionSpecs;
        }

        /* JADX INFO: renamed from: t, reason: from getter */
        public final n getCookieJar() {
            return this.cookieJar;
        }

        /* JADX INFO: renamed from: u, reason: from getter */
        public final p getDispatcher() {
            return this.dispatcher;
        }

        /* JADX INFO: renamed from: v, reason: from getter */
        public final q getDns() {
            return this.dns;
        }

        /* JADX INFO: renamed from: w, reason: from getter */
        public final r.c getEventListenerFactory() {
            return this.eventListenerFactory;
        }

        /* JADX INFO: renamed from: x, reason: from getter */
        public final boolean getFollowRedirects() {
            return this.followRedirects;
        }

        /* JADX INFO: renamed from: y, reason: from getter */
        public final boolean getFollowSslRedirects() {
            return this.followSslRedirects;
        }

        /* JADX INFO: renamed from: z, reason: from getter */
        public final HostnameVerifier getHostnameVerifier() {
            return this.hostnameVerifier;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(z okHttpClient) {
            this();
            kotlin.jvm.internal.l.g(okHttpClient, "okHttpClient");
            this.dispatcher = okHttpClient.getDispatcher();
            this.connectionPool = okHttpClient.getConnectionPool();
            C3181o.C(this.interceptors, okHttpClient.y());
            C3181o.C(this.networkInterceptors, okHttpClient.B());
            this.eventListenerFactory = okHttpClient.getEventListenerFactory();
            this.retryOnConnectionFailure = okHttpClient.getRetryOnConnectionFailure();
            this.authenticator = okHttpClient.getAuthenticator();
            this.followRedirects = okHttpClient.getFollowRedirects();
            this.followSslRedirects = okHttpClient.getFollowSslRedirects();
            this.cookieJar = okHttpClient.getCookieJar();
            this.cache = okHttpClient.getCache();
            this.dns = okHttpClient.getDns();
            this.proxy = okHttpClient.getProxy();
            this.proxySelector = okHttpClient.getProxySelector();
            this.proxyAuthenticator = okHttpClient.getProxyAuthenticator();
            this.socketFactory = okHttpClient.getSocketFactory();
            this.sslSocketFactoryOrNull = okHttpClient.sslSocketFactoryOrNull;
            this.x509TrustManagerOrNull = okHttpClient.getX509TrustManager();
            this.connectionSpecs = okHttpClient.n();
            this.protocols = okHttpClient.G();
            this.hostnameVerifier = okHttpClient.getHostnameVerifier();
            this.certificatePinner = okHttpClient.getCertificatePinner();
            this.certificateChainCleaner = okHttpClient.getCertificateChainCleaner();
            this.callTimeout = okHttpClient.getCallTimeoutMillis();
            this.connectTimeout = okHttpClient.getConnectTimeoutMillis();
            this.readTimeout = okHttpClient.getReadTimeoutMillis();
            this.writeTimeout = okHttpClient.getWriteTimeoutMillis();
            this.pingInterval = okHttpClient.getPingIntervalMillis();
            this.minWebSocketMessageToCompress = okHttpClient.getMinWebSocketMessageToCompress();
            this.routeDatabase = okHttpClient.getRouteDatabase();
        }
    }

    public z() {
        this(new a());
    }
}
