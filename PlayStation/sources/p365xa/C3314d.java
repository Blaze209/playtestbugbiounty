package p365xa;

import Lc.f;
import Lc.g;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p063db.m;
import p200ma.c;
import p200ma.d;

/* JADX INFO: renamed from: xa.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NvWebSocketProxy.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001e2\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\u000e\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\n2\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0010\u0010\u0003J\u0019\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0019\u0010\bR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lxa/d;", "Ldb/m;", "<init>", "()V", "", "message", "Lqc/E;", "p", "(Ljava/lang/String;)V", "url", "", "headers", "", "timeout", "f", "(Ljava/lang/String;Ljava/util/Map;I)V", "a", "Ldb/m$a;", "p0", "b", "(Ldb/m$a;)V", "", "data", "h", "([B)V", "g", "Lma/c;", "d", "Lma/c;", "webSocket", "e", "sie_ps-mobile-rn-push-cluster_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C3314d extends m {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f49597f;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private c webSocket;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static String f49598g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static String f49599h = "";

    /* JADX INFO: renamed from: xa.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: NvWebSocketProxy.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011¨\u0006\u0015"}, d2 = {"Lxa/d$a;", "", "<init>", "()V", "", "fakePushDropRate", "I", "a", "()I", "d", "(I)V", "", "appVersion", "Ljava/lang/String;", "getAppVersion", "()Ljava/lang/String;", "c", "(Ljava/lang/String;)V", "appName", "getAppName", "b", "sie_ps-mobile-rn-push-cluster_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return C3314d.f49597f;
        }

        public final void b(String str) {
            l.g(str, "<set-?>");
            C3314d.f49599h = str;
        }

        public final void c(String str) {
            l.g(str, "<set-?>");
            C3314d.f49598g = str;
        }

        public final void d(int i10) {
            C3314d.f49597f = i10;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: xa.d$b */
    /* JADX INFO: compiled from: NvWebSocketProxy.kt */
    @Metadata(d1 = {"\u00007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\u0007\u001a\u00020\u00062\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00040\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\nJ!\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"xa/d$b", "Lma/d;", "", "", "", "headers", "Lqc/E;", "onHttpUpgraded", "(Ljava/util/Map;)V", "onConnected", "()V", "", "error", "onConnectionFailed", "(Ljava/lang/Throwable;)V", "message", "onMessageReceived", "(Ljava/lang/String;)V", "", "data", "onDataReceived", "([B)V", "onPongReceived", "", "statusCode", "onDisconnected", "(ILjava/lang/Throwable;)V", "sie_ps-mobile-rn-push-cluster_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b implements d {
        b() {
        }

        @Override // p200ma.d
        public void onConnected() {
            C3314d.this.p("onConnected in");
            C3314d.this.e().a(C3314d.this);
        }

        @Override // p200ma.d
        public void onConnectionFailed(Throwable error) {
            l.g(error, "error");
            C3314d.this.p("onConnectionFailed in");
            C3314d.this.e().f(C3314d.this, error);
        }

        @Override // p200ma.d
        public void onDataReceived(byte[] data) {
            l.g(data, "data");
            C3314d.this.p("onDataReceived in");
            C3314d.this.e().d(C3314d.this, data);
        }

        @Override // p200ma.d
        public void onDisconnected(int statusCode, Throwable error) {
            C3314d.this.p("onDisconnected in");
            C3314d.this.e().b(C3314d.this, statusCode, error);
        }

        @Override // p200ma.d
        public void onHttpUpgraded(Map<String, ? extends List<String>> headers) {
            l.g(headers, "headers");
            C3314d.this.p("onHttpUpgraded in");
            C3314d.this.e().c(C3314d.this, headers);
        }

        @Override // p200ma.d
        public void onMessageReceived(String message) {
            l.g(message, "message");
            C3314d c3314d = C3314d.this;
            Companion companion = C3314d.INSTANCE;
            c3314d.p("onMessageReceived in. fakePushDropRate=" + companion.a());
            if (companion.a() <= 0 || g.n(new f(1, 9999999), Jc.c.INSTANCE) % companion.a() != 0) {
                C3314d.this.e().e(C3314d.this, message);
                return;
            }
            C3314d.this.p("Push dropped by debug setting. message=" + message);
        }

        @Override // p200ma.d
        public void onPongReceived() {
            C3314d.this.p("onPongReceived in");
            C3314d.this.e().g(C3314d.this);
        }
    }

    @Override // p063db.m
    protected void a() {
        c cVar = this.webSocket;
        if (cVar != null) {
            cVar.connect();
        }
    }

    @Override // p063db.m
    protected void b(m.a p10) {
        c cVar = this.webSocket;
        if (cVar != null) {
            cVar.a();
        }
    }

    @Override // p063db.m
    protected void f(String url, Map<String, String> headers, int timeout) {
        l.g(url, "url");
        l.g(headers, "headers");
        p200ma.b bVar = new p200ma.b(url, headers, timeout, true);
        bVar.d(new b());
        this.webSocket = bVar;
    }

    @Override // p063db.m
    protected void g(String message) {
        c cVar;
        if (message == null || (cVar = this.webSocket) == null) {
            return;
        }
        cVar.b(message);
    }

    @Override // p063db.m
    protected void h(byte[] data) {
        c cVar = this.webSocket;
        if (cVar != null) {
            cVar.c(data);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p(String message) {
    }
}
