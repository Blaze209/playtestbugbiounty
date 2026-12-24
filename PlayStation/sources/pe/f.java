package pe;

import app.notifee.core.event.NotificationEvent;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.UnknownServiceException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import ke.A;
import ke.B;
import ke.C2908a;
import ke.C2914g;
import ke.D;
import ke.F;
import ke.InterfaceC2912e;
import ke.r;
import ke.s;
import ke.u;
import ke.z;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.n;
import p277rc.C3181o;
import se.m;
import ze.InterfaceC3374f;
import ze.InterfaceC3375g;
import ze.M;
import ze.w;

/* JADX INFO: compiled from: RealConnection.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\u0018\u0000 <2\u00020\u00012\u00020\u0002:\u0001[B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ7\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0014\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ1\u0010#\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u001fH\u0002¢\u0006\u0004\b%\u0010&J\u001d\u0010*\u001a\u00020)2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050'H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020)2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020)2\u0006\u0010\"\u001a\u00020!2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0011H\u0000¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0011H\u0000¢\u0006\u0004\b4\u00103J\u000f\u00105\u001a\u00020\u0011H\u0000¢\u0006\u0004\b5\u00103JE\u00107\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\t2\u0006\u00106\u001a\u00020)2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b7\u00108J'\u0010<\u001a\u00020)2\u0006\u0010:\u001a\u0002092\u000e\u0010;\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010'H\u0000¢\u0006\u0004\b<\u0010=J\u001f\u0010C\u001a\u00020B2\u0006\u0010?\u001a\u00020>2\u0006\u0010A\u001a\u00020@H\u0000¢\u0006\u0004\bC\u0010DJ\u0017\u0010H\u001a\u00020G2\u0006\u0010F\u001a\u00020EH\u0000¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\u0005H\u0016¢\u0006\u0004\bJ\u0010KJ\r\u0010L\u001a\u00020\u0011¢\u0006\u0004\bL\u00103J\u000f\u0010N\u001a\u00020MH\u0016¢\u0006\u0004\bN\u0010OJ\u0015\u0010Q\u001a\u00020)2\u0006\u0010P\u001a\u00020)¢\u0006\u0004\bQ\u0010RJ\u0017\u0010U\u001a\u00020\u00112\u0006\u0010T\u001a\u00020SH\u0016¢\u0006\u0004\bU\u0010VJ\u001f\u0010[\u001a\u00020\u00112\u0006\u0010X\u001a\u00020W2\u0006\u0010Z\u001a\u00020YH\u0016¢\u0006\u0004\b[\u0010\\J\u0011\u0010]\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b]\u0010^J'\u0010b\u001a\u00020\u00112\u0006\u0010?\u001a\u00020>2\u0006\u0010_\u001a\u00020\u00052\u0006\u0010a\u001a\u00020`H\u0000¢\u0006\u0004\bb\u0010cJ!\u0010e\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020d2\b\u00100\u001a\u0004\u0018\u00010`H\u0000¢\u0006\u0004\be\u0010fJ\u000f\u0010h\u001a\u00020gH\u0016¢\u0006\u0004\bh\u0010iR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bl\u0010mR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010nR\u0018\u0010p\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010oR\u0018\u0010q\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010oR\u0018\u0010/\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010rR\u0018\u0010u\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010tR\u0018\u0010w\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010vR\u0018\u0010z\u001a\u0004\u0018\u00010x8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010yR\u0018\u0010}\u001a\u0004\u0018\u00010{8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010|R&\u0010\u0083\u0001\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0004\b%\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0017\u0010\u0084\u0001\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010~R(\u0010\u008a\u0001\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0005\b\u0089\u0001\u0010\u001cR\u0019\u0010\u008c\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u0086\u0001R\u0018\u0010\u008d\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0086\u0001R\u0019\u0010\u008e\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0086\u0001R)\u0010\u0093\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020d0\u0090\u00010\u008f\u00018\u0006¢\u0006\u000f\n\u0005\b]\u0010\u0091\u0001\u001a\u0006\b\u0085\u0001\u0010\u0092\u0001R)\u0010\u0099\u0001\u001a\u00030\u0094\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b5\u0010\u0095\u0001\u001a\u0006\b\u008b\u0001\u0010\u0096\u0001\"\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0017\u0010\u009b\u0001\u001a\u00020)8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u009a\u0001\u0010\u0080\u0001¨\u0006\u009c\u0001"}, d2 = {"Lpe/f;", "Lse/f$c;", "Lke/j;", "Lpe/g;", "connectionPool", "Lke/F;", "route", "<init>", "(Lpe/g;Lke/F;)V", "", "connectTimeout", "readTimeout", "writeTimeout", "Lke/e;", "call", "Lke/r;", "eventListener", "Lqc/E;", "j", "(IIILke/e;Lke/r;)V", "h", "(IILke/e;Lke/r;)V", "Lpe/b;", "connectionSpecSelector", "pingIntervalMillis", "m", "(Lpe/b;ILke/e;Lke/r;)V", "F", "(I)V", "i", "(Lpe/b;)V", "Lke/B;", "tunnelRequest", "Lke/u;", "url", "k", "(IILke/B;Lke/u;)Lke/B;", "l", "()Lke/B;", "", "candidates", "", "B", "(Ljava/util/List;)Z", "G", "(Lke/u;)Z", "Lke/s;", "handshake", "e", "(Lke/u;Lke/s;)Z", "z", "()V", "y", "s", "connectionRetryEnabled", "f", "(IIIIZLke/e;Lke/r;)V", "Lke/a;", "address", "routes", "t", "(Lke/a;Ljava/util/List;)Z", "Lke/z;", "client", "Lqe/g;", "chain", "Lqe/d;", "w", "(Lke/z;Lqe/g;)Lqe/d;", "Lpe/c;", "exchange", "Lye/d$d;", "x", "(Lpe/c;)Lye/d$d;", "A", "()Lke/F;", "d", "Ljava/net/Socket;", "E", "()Ljava/net/Socket;", "doExtensiveChecks", "u", "(Z)Z", "Lse/i;", "stream", "b", "(Lse/i;)V", "Lse/f;", "connection", "Lse/m;", "settings", "a", "(Lse/f;Lse/m;)V", "r", "()Lke/s;", "failedRoute", "Ljava/io/IOException;", "failure", "g", "(Lke/z;Lke/F;Ljava/io/IOException;)V", "Lpe/e;", "H", "(Lpe/e;Ljava/io/IOException;)V", "", "toString", "()Ljava/lang/String;", "c", "Lpe/g;", "getConnectionPool", "()Lpe/g;", "Lke/F;", "Ljava/net/Socket;", "rawSocket", "socket", "Lke/s;", "Lke/A;", "Lke/A;", "protocol", "Lse/f;", "http2Connection", "Lze/g;", "Lze/g;", "source", "Lze/f;", "Lze/f;", "sink", "Z", "p", "()Z", "D", "(Z)V", "noNewExchanges", "noCoalescedConnections", "n", "I", "q", "()I", "setRouteFailureCount$okhttp", "routeFailureCount", "o", "successCount", "refusedStreamCount", "allocationLimit", "", "Ljava/lang/ref/Reference;", "Ljava/util/List;", "()Ljava/util/List;", "calls", "", "J", "()J", "C", "(J)V", "idleAtNs", "v", "isMultiplexed", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class f extends se.f.c implements ke.j {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final g connectionPool;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final F route;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private Socket rawSocket;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private Socket socket;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private s handshake;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private A protocol;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private se.f http2Connection;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private InterfaceC3375g source;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private InterfaceC3374f sink;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private boolean noNewExchanges;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private boolean noCoalescedConnections;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private int routeFailureCount;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private int successCount;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private int refusedStreamCount;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private int allocationLimit;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final List<Reference<pe.e>> calls;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private long idleAtNs;

    /* JADX INFO: compiled from: RealConnection.kt */
    @Metadata(k = 3, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43912a;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            try {
                iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Proxy.Type.HTTP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f43912a = iArr;
        }
    }

    /* JADX INFO: compiled from: RealConnection.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "Ljava/security/cert/Certificate;", "a", "()Ljava/util/List;"}, k = 3, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0})
    static final class c extends n implements Fc.a<List<? extends Certificate>> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ C2914g f43913q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ s f43914u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ C2908a f43915v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(C2914g c2914g, s sVar, C2908a c2908a) {
            super(0);
            this.f43913q = c2914g;
            this.f43914u = sVar;
            this.f43915v = c2908a;
        }

        @Override // Fc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<Certificate> invoke() {
            xe.c cVarD = this.f43913q.getCertificateChainCleaner();
            l.d(cVarD);
            return cVarD.a(this.f43914u.d(), this.f43915v.getUrl().getHost());
        }
    }

    /* JADX INFO: compiled from: RealConnection.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "Ljava/security/cert/X509Certificate;", "a", "()Ljava/util/List;"}, k = 3, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0})
    static final class d extends n implements Fc.a<List<? extends X509Certificate>> {
        d() {
            super(0);
        }

        @Override // Fc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<X509Certificate> invoke() {
            s sVar = f.this.handshake;
            l.d(sVar);
            List<Certificate> listD = sVar.d();
            ArrayList arrayList = new ArrayList(C3181o.w(listD, 10));
            for (Certificate certificate : listD) {
                l.e(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                arrayList.add((X509Certificate) certificate);
            }
            return arrayList;
        }
    }

    /* JADX INFO: compiled from: RealConnection.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"pe/f$e", "Lye/d$d;", "Lqc/E;", "close", "()V", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class e extends ye.d.AbstractC0597d {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ pe.c f43917w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(InterfaceC3375g interfaceC3375g, InterfaceC3374f interfaceC3374f, pe.c cVar) {
            super(true, interfaceC3375g, interfaceC3374f);
            this.f43917w = cVar;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f43917w.a(-1L, true, true, null);
        }
    }

    public f(g connectionPool, F route) {
        l.g(connectionPool, "connectionPool");
        l.g(route, "route");
        this.connectionPool = connectionPool;
        this.route = route;
        this.allocationLimit = 1;
        this.calls = new ArrayList();
        this.idleAtNs = Long.MAX_VALUE;
    }

    private final boolean B(List<F> candidates) {
        if (candidates != null && candidates.isEmpty()) {
            return false;
        }
        for (F f10 : candidates) {
            Proxy.Type type = f10.getProxy().type();
            Proxy.Type type2 = Proxy.Type.DIRECT;
            if (type == type2 && this.route.getProxy().type() == type2 && l.c(this.route.getSocketAddress(), f10.getSocketAddress())) {
                return true;
            }
        }
        return false;
    }

    private final void F(int pingIntervalMillis) throws SocketException {
        Socket socket = this.socket;
        l.d(socket);
        InterfaceC3375g interfaceC3375g = this.source;
        l.d(interfaceC3375g);
        InterfaceC3374f interfaceC3374f = this.sink;
        l.d(interfaceC3374f);
        socket.setSoTimeout(0);
        se.f fVarA = new se.f.a(true, oe.e.f42130i).q(socket, this.route.getAddress().getUrl().getHost(), interfaceC3375g, interfaceC3374f).k(this).l(pingIntervalMillis).a();
        this.http2Connection = fVarA;
        this.allocationLimit = se.f.INSTANCE.a().d();
        se.f.c2(fVarA, false, null, 3, null);
    }

    private final boolean G(u url) {
        s sVar;
        if (le.e.f39778h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        u url2 = this.route.getAddress().getUrl();
        if (url.getPort() != url2.getPort()) {
            return false;
        }
        if (l.c(url.getHost(), url2.getHost())) {
            return true;
        }
        if (this.noCoalescedConnections || (sVar = this.handshake) == null) {
            return false;
        }
        l.d(sVar);
        return e(url, sVar);
    }

    private final boolean e(u url, s handshake) {
        List<Certificate> listD = handshake.d();
        if (listD.isEmpty()) {
            return false;
        }
        xe.d dVar = xe.d.f49815a;
        String host = url.getHost();
        Certificate certificate = listD.get(0);
        l.e(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
        return dVar.e(host, (X509Certificate) certificate);
    }

    private final void h(int connectTimeout, int readTimeout, InterfaceC2912e call, r eventListener) throws IOException {
        Socket socketCreateSocket;
        Proxy proxy = this.route.getProxy();
        C2908a address = this.route.getAddress();
        Proxy.Type type = proxy.type();
        int i10 = type == null ? -1 : b.f43912a[type.ordinal()];
        if (i10 == 1 || i10 == 2) {
            socketCreateSocket = address.getSocketFactory().createSocket();
            l.d(socketCreateSocket);
        } else {
            socketCreateSocket = new Socket(proxy);
        }
        this.rawSocket = socketCreateSocket;
        eventListener.j(call, this.route.getSocketAddress(), proxy);
        socketCreateSocket.setSoTimeout(readTimeout);
        try {
            ue.j.INSTANCE.g().f(socketCreateSocket, this.route.getSocketAddress(), connectTimeout);
            try {
                this.source = w.d(w.m(socketCreateSocket));
                this.sink = w.c(w.i(socketCreateSocket));
            } catch (NullPointerException e10) {
                if (l.c(e10.getMessage(), "throw with null exception")) {
                    throw new IOException(e10);
                }
            }
        } catch (ConnectException e11) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.route.getSocketAddress());
            connectException.initCause(e11);
            throw connectException;
        }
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
    private final void i(pe.b connectionSpecSelector) throws Throwable {
        C2908a address = this.route.getAddress();
        SSLSocketFactory sslSocketFactory = address.getSslSocketFactory();
        SSLSocket sSLSocket = null;
        try {
            l.d(sslSocketFactory);
            Socket socketCreateSocket = sslSocketFactory.createSocket(this.rawSocket, address.getUrl().getHost(), address.getUrl().getPort(), true);
            l.e(socketCreateSocket, "null cannot be cast to non-null type javax.net.ssl.SSLSocket");
            SSLSocket sSLSocket2 = (SSLSocket) socketCreateSocket;
            try {
                ke.l lVarA = connectionSpecSelector.a(sSLSocket2);
                if (lVarA.getSupportsTlsExtensions()) {
                    ue.j.INSTANCE.g().e(sSLSocket2, address.getUrl().getHost(), address.f());
                }
                sSLSocket2.startHandshake();
                SSLSession sslSocketSession = sSLSocket2.getSession();
                s.Companion companion = s.INSTANCE;
                l.f(sslSocketSession, "sslSocketSession");
                s sVarA = companion.a(sslSocketSession);
                HostnameVerifier hostnameVerifier = address.getHostnameVerifier();
                l.d(hostnameVerifier);
                if (hostnameVerifier.verify(address.getUrl().getHost(), sslSocketSession)) {
                    C2914g certificatePinner = address.getCertificatePinner();
                    l.d(certificatePinner);
                    this.handshake = new s(sVarA.getTlsVersion(), sVarA.getCipherSuite(), sVarA.c(), new c(certificatePinner, sVarA, address));
                    certificatePinner.b(address.getUrl().getHost(), new d());
                    String strH = lVarA.getSupportsTlsExtensions() ? ue.j.INSTANCE.g().h(sSLSocket2) : null;
                    this.socket = sSLSocket2;
                    this.source = w.d(w.m(sSLSocket2));
                    this.sink = w.c(w.i(sSLSocket2));
                    this.protocol = strH != null ? A.INSTANCE.a(strH) : A.HTTP_1_1;
                    ue.j.INSTANCE.g().b(sSLSocket2);
                    return;
                }
                List<Certificate> listD = sVarA.d();
                if (listD.isEmpty()) {
                    throw new SSLPeerUnverifiedException("Hostname " + address.getUrl().getHost() + " not verified (no certificates)");
                }
                Certificate certificate = listD.get(0);
                l.e(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                X509Certificate x509Certificate = (X509Certificate) certificate;
                throw new SSLPeerUnverifiedException(Zd.l.h("\n              |Hostname " + address.getUrl().getHost() + " not verified:\n              |    certificate: " + C2914g.INSTANCE.a(x509Certificate) + "\n              |    DN: " + x509Certificate.getSubjectDN().getName() + "\n              |    subjectAltNames: " + xe.d.f49815a.a(x509Certificate) + "\n              ", null, 1, null));
            } catch (Throwable th) {
                th = th;
                sSLSocket = sSLSocket2;
                if (sSLSocket != null) {
                    ue.j.INSTANCE.g().b(sSLSocket);
                }
                if (sSLSocket != null) {
                    le.e.n(sSLSocket);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private final void j(int connectTimeout, int readTimeout, int writeTimeout, InterfaceC2912e call, r eventListener) throws IOException {
        B bL = l();
        u url = bL.getUrl();
        for (int i10 = 0; i10 < 21; i10++) {
            h(connectTimeout, readTimeout, call, eventListener);
            bL = k(readTimeout, writeTimeout, bL, url);
            if (bL == null) {
                return;
            }
            Socket socket = this.rawSocket;
            if (socket != null) {
                le.e.n(socket);
            }
            this.rawSocket = null;
            this.sink = null;
            this.source = null;
            eventListener.h(call, this.route.getSocketAddress(), this.route.getProxy(), null);
        }
    }

    private final B k(int readTimeout, int writeTimeout, B tunnelRequest, u url) throws IOException {
        String str = "CONNECT " + le.e.T(url, true) + " HTTP/1.1";
        while (true) {
            InterfaceC3375g interfaceC3375g = this.source;
            l.d(interfaceC3375g);
            InterfaceC3374f interfaceC3374f = this.sink;
            l.d(interfaceC3374f);
            re.b bVar = new re.b(null, this, interfaceC3375g, interfaceC3374f);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            interfaceC3375g.getTimeout().g(readTimeout, timeUnit);
            interfaceC3374f.getF50846q().g(writeTimeout, timeUnit);
            bVar.A(tunnelRequest.getHeaders(), str);
            bVar.b();
            D.a aVarE = bVar.e(false);
            l.d(aVarE);
            D dC = aVarE.r(tunnelRequest).c();
            bVar.z(dC);
            int code = dC.getCode();
            if (code == 200) {
                if (interfaceC3375g.e().X() && interfaceC3374f.getBufferField().X()) {
                    return null;
                }
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
            if (code != 407) {
                throw new IOException("Unexpected response code for CONNECT: " + dC.getCode());
            }
            B bA = this.route.getAddress().getProxyAuthenticator().a(this.route, dC);
            if (bA == null) {
                throw new IOException("Failed to authenticate with proxy");
            }
            if (Zd.l.t("close", D.b0(dC, "Connection", null, 2, null), true)) {
                return bA;
            }
            tunnelRequest = bA;
        }
    }

    private final B l() {
        B b10 = new B.a().n(this.route.getAddress().getUrl()).g("CONNECT", null).e("Host", le.e.T(this.route.getAddress().getUrl(), true)).e("Proxy-Connection", "Keep-Alive").e("User-Agent", "okhttp/4.12.0").b();
        B bA = this.route.getAddress().getProxyAuthenticator().a(this.route, new D.a().r(b10).p(A.HTTP_1_1).g(407).m("Preemptive Authenticate").b(le.e.f39773c).s(-1L).q(-1L).j("Proxy-Authenticate", "OkHttp-Preemptive").c());
        return bA == null ? b10 : bA;
    }

    private final void m(pe.b connectionSpecSelector, int pingIntervalMillis, InterfaceC2912e call, r eventListener) throws Throwable {
        if (this.route.getAddress().getSslSocketFactory() != null) {
            eventListener.C(call);
            i(connectionSpecSelector);
            eventListener.B(call, this.handshake);
            if (this.protocol == A.HTTP_2) {
                F(pingIntervalMillis);
                return;
            }
            return;
        }
        List<A> listF = this.route.getAddress().f();
        A a10 = A.H2_PRIOR_KNOWLEDGE;
        if (!listF.contains(a10)) {
            this.socket = this.rawSocket;
            this.protocol = A.HTTP_1_1;
        } else {
            this.socket = this.rawSocket;
            this.protocol = a10;
            F(pingIntervalMillis);
        }
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public F getRoute() {
        return this.route;
    }

    public final void C(long j10) {
        this.idleAtNs = j10;
    }

    public final void D(boolean z10) {
        this.noNewExchanges = z10;
    }

    public Socket E() {
        Socket socket = this.socket;
        l.d(socket);
        return socket;
    }

    public final synchronized void H(pe.e call, IOException e10) {
        try {
            l.g(call, "call");
            if (e10 instanceof se.n) {
                if (((se.n) e10).errorCode == se.b.REFUSED_STREAM) {
                    int i10 = this.refusedStreamCount + 1;
                    this.refusedStreamCount = i10;
                    if (i10 > 1) {
                        this.noNewExchanges = true;
                        this.routeFailureCount++;
                    }
                } else if (((se.n) e10).errorCode != se.b.CANCEL || !call.getCanceled()) {
                    this.noNewExchanges = true;
                    this.routeFailureCount++;
                }
            } else if (!v() || (e10 instanceof se.a)) {
                this.noNewExchanges = true;
                if (this.successCount == 0) {
                    if (e10 != null) {
                        g(call.getClient(), this.route, e10);
                    }
                    this.routeFailureCount++;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // se.f.c
    public synchronized void a(se.f connection, m settings) {
        l.g(connection, "connection");
        l.g(settings, "settings");
        this.allocationLimit = settings.d();
    }

    @Override // se.f.c
    public void b(se.i stream) {
        l.g(stream, "stream");
        stream.d(se.b.REFUSED_STREAM, null);
    }

    public final void d() {
        Socket socket = this.rawSocket;
        if (socket != null) {
            le.e.n(socket);
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0104  */
    /* JADX WARN: Code duplicated, block: B:50:0x010b  */
    /* JADX WARN: Code duplicated, block: B:53:0x0136  */
    /* JADX WARN: Code duplicated, block: B:54:0x013c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0141  */
    /* JADX WARN: Code duplicated, block: B:72:0x0149 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0149 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:? A[LOOP:0: B:64:0x0094->B:74:?, LOOP_END, SYNTHETIC] */
    public final void f(int connectTimeout, int readTimeout, int writeTimeout, int pingIntervalMillis, boolean connectionRetryEnabled, InterfaceC2912e call, r eventListener) throws Throwable {
        Socket socket;
        Socket socket2;
        l.g(call, "call");
        l.g(eventListener, "eventListener");
        if (this.protocol != null) {
            throw new IllegalStateException("already connected");
        }
        List<ke.l> listB = this.route.getAddress().b();
        pe.b bVar = new pe.b(listB);
        if (this.route.getAddress().getSslSocketFactory() == null) {
            if (!listB.contains(ke.l.f38460k)) {
                throw new i(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String host = this.route.getAddress().getUrl().getHost();
            if (!ue.j.INSTANCE.g().j(host)) {
                throw new i(new UnknownServiceException("CLEARTEXT communication to " + host + " not permitted by network security policy"));
            }
        } else if (this.route.getAddress().f().contains(A.H2_PRIOR_KNOWLEDGE)) {
            throw new i(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        i iVar = null;
        while (true) {
            try {
                if (this.route.c()) {
                    j(connectTimeout, readTimeout, writeTimeout, call, eventListener);
                    if (this.rawSocket == null) {
                        break;
                    }
                } else {
                    try {
                        h(connectTimeout, readTimeout, call, eventListener);
                    } catch (IOException e10) {
                        e = e10;
                        socket = this.socket;
                        if (socket != null) {
                            le.e.n(socket);
                        }
                        socket2 = this.rawSocket;
                        if (socket2 != null) {
                            le.e.n(socket2);
                        }
                        this.socket = null;
                        this.rawSocket = null;
                        this.source = null;
                        this.sink = null;
                        this.handshake = null;
                        this.protocol = null;
                        this.http2Connection = null;
                        this.allocationLimit = 1;
                        eventListener.i(call, this.route.getSocketAddress(), this.route.getProxy(), null, e);
                        if (iVar == null) {
                            iVar = new i(e);
                        } else {
                            iVar.a(e);
                        }
                        if (connectionRetryEnabled) {
                            throw iVar;
                        }
                        if (bVar.b(e)) {
                            throw iVar;
                        }
                    }
                }
                try {
                    m(bVar, pingIntervalMillis, call, eventListener);
                    eventListener.h(call, this.route.getSocketAddress(), this.route.getProxy(), this.protocol);
                    break;
                } catch (IOException e11) {
                    e = e11;
                    socket = this.socket;
                    if (socket != null) {
                        le.e.n(socket);
                    }
                    socket2 = this.rawSocket;
                    if (socket2 != null) {
                        le.e.n(socket2);
                    }
                    this.socket = null;
                    this.rawSocket = null;
                    this.source = null;
                    this.sink = null;
                    this.handshake = null;
                    this.protocol = null;
                    this.http2Connection = null;
                    this.allocationLimit = 1;
                    eventListener.i(call, this.route.getSocketAddress(), this.route.getProxy(), null, e);
                    if (iVar == null) {
                        iVar = new i(e);
                    } else {
                        iVar.a(e);
                    }
                    if (connectionRetryEnabled) {
                        throw iVar;
                    }
                    if (bVar.b(e)) {
                        throw iVar;
                    }
                }
            } catch (IOException e12) {
                e = e12;
            }
        }
        if (this.route.c() && this.rawSocket == null) {
            throw new i(new ProtocolException("Too many tunnel connections attempted: 21"));
        }
        this.idleAtNs = System.nanoTime();
    }

    public final void g(z client, F failedRoute, IOException failure) {
        l.g(client, "client");
        l.g(failedRoute, "failedRoute");
        l.g(failure, "failure");
        if (failedRoute.getProxy().type() != Proxy.Type.DIRECT) {
            C2908a address = failedRoute.getAddress();
            address.getProxySelector().connectFailed(address.getUrl().r(), failedRoute.getProxy().address(), failure);
        }
        client.getRouteDatabase().b(failedRoute);
    }

    public final List<Reference<pe.e>> n() {
        return this.calls;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final long getIdleAtNs() {
        return this.idleAtNs;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final boolean getNoNewExchanges() {
        return this.noNewExchanges;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final int getRouteFailureCount() {
        return this.routeFailureCount;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public s getHandshake() {
        return this.handshake;
    }

    public final synchronized void s() {
        this.successCount++;
    }

    public final boolean t(C2908a address, List<F> routes) {
        l.g(address, "address");
        if (le.e.f39778h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        if (this.calls.size() >= this.allocationLimit || this.noNewExchanges || !this.route.getAddress().d(address)) {
            return false;
        }
        if (l.c(address.getUrl().getHost(), getRoute().getAddress().getUrl().getHost())) {
            return true;
        }
        if (this.http2Connection == null || routes == null || !B(routes) || address.getHostnameVerifier() != xe.d.f49815a || !G(address.getUrl())) {
            return false;
        }
        try {
            C2914g certificatePinner = address.getCertificatePinner();
            l.d(certificatePinner);
            String host = address.getUrl().getHost();
            s handshake = getHandshake();
            l.d(handshake);
            certificatePinner.a(host, handshake.d());
            return true;
        } catch (SSLPeerUnverifiedException unused) {
            return false;
        }
    }

    public String toString() {
        Object cipherSuite;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Connection{");
        sb2.append(this.route.getAddress().getUrl().getHost());
        sb2.append(':');
        sb2.append(this.route.getAddress().getUrl().getPort());
        sb2.append(", proxy=");
        sb2.append(this.route.getProxy());
        sb2.append(" hostAddress=");
        sb2.append(this.route.getSocketAddress());
        sb2.append(" cipherSuite=");
        s sVar = this.handshake;
        if (sVar == null || (cipherSuite = sVar.getCipherSuite()) == null) {
            cipherSuite = "none";
        }
        sb2.append(cipherSuite);
        sb2.append(" protocol=");
        sb2.append(this.protocol);
        sb2.append('}');
        return sb2.toString();
    }

    public final boolean u(boolean doExtensiveChecks) {
        long j10;
        if (le.e.f39778h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        long jNanoTime = System.nanoTime();
        Socket socket = this.rawSocket;
        l.d(socket);
        Socket socket2 = this.socket;
        l.d(socket2);
        InterfaceC3375g interfaceC3375g = this.source;
        l.d(interfaceC3375g);
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        se.f fVar = this.http2Connection;
        if (fVar != null) {
            return fVar.O1(jNanoTime);
        }
        synchronized (this) {
            j10 = jNanoTime - this.idleAtNs;
        }
        if (j10 < 10000000000L || !doExtensiveChecks) {
            return true;
        }
        return le.e.G(socket2, interfaceC3375g);
    }

    public final boolean v() {
        return this.http2Connection != null;
    }

    public final qe.d w(z client, qe.g chain) throws SocketException {
        l.g(client, "client");
        l.g(chain, "chain");
        Socket socket = this.socket;
        l.d(socket);
        InterfaceC3375g interfaceC3375g = this.source;
        l.d(interfaceC3375g);
        InterfaceC3374f interfaceC3374f = this.sink;
        l.d(interfaceC3374f);
        se.f fVar = this.http2Connection;
        if (fVar != null) {
            return new se.g(client, this, chain, fVar);
        }
        socket.setSoTimeout(chain.j());
        M mH = interfaceC3375g.getTimeout();
        long jG = chain.getReadTimeoutMillis();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        mH.g(jG, timeUnit);
        interfaceC3374f.getF50846q().g(chain.getWriteTimeoutMillis(), timeUnit);
        return new re.b(client, this, interfaceC3375g, interfaceC3374f);
    }

    public final ye.d.AbstractC0597d x(pe.c exchange) throws SocketException {
        l.g(exchange, "exchange");
        Socket socket = this.socket;
        l.d(socket);
        InterfaceC3375g interfaceC3375g = this.source;
        l.d(interfaceC3375g);
        InterfaceC3374f interfaceC3374f = this.sink;
        l.d(interfaceC3374f);
        socket.setSoTimeout(0);
        z();
        return new e(interfaceC3375g, interfaceC3374f, exchange);
    }

    public final synchronized void y() {
        this.noCoalescedConnections = true;
    }

    public final synchronized void z() {
        this.noNewExchanges = true;
    }
}
