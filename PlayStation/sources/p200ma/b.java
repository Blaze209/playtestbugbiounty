package p200ma;

import java.net.URI;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p030ba.P;
import p030ba.Q;
import p030ba.T;
import p030ba.V;
import p030ba.W;
import p262qc.E;

/* JADX INFO: compiled from: NvWebSocket.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0012B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u000fJ\u0019\u0010\u0016\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001eR\u0014\u0010!\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010 ¨\u0006\""}, d2 = {"Lma/b;", "Lma/c;", "", "url", "", "headers", "", "timeout", "", "pkpEnabled", "<init>", "(Ljava/lang/String;Ljava/util/Map;IZ)V", "message", "Lqc/E;", "h", "(Ljava/lang/String;)V", "connect", "()V", "a", "b", "", "data", "c", "([B)V", "g", "()Z", "Lma/d;", "observer", "d", "(Lma/d;)V", "Lma/d;", "Lba/P;", "Lba/P;", "webSocket", "sie_ps-mobile-native-websocket_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private d observer;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final P webSocket;

    /* JADX INFO: compiled from: NvWebSocket.kt */
    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\nJ3\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00110\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00100\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010!\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J3\u0010'\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010#\u001a\u0004\u0018\u00010\u001f2\b\u0010$\u001a\u0004\u0018\u00010\u001f2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lma/b$a;", "Lba/Q;", "<init>", "(Lma/b;)V", "Lba/P;", "websocket", "Lba/T;", "cause", "Lqc/E;", "A", "(Lba/P;Lba/T;)V", "webSocket", "exception", "q", "", "requestLine", "", "", "headers", "j", "(Lba/P;Ljava/lang/String;Ljava/util/List;)V", "", "r", "(Lba/P;Ljava/util/Map;)V", "message", "h", "(Lba/P;Ljava/lang/String;)V", "", "binary", "l", "(Lba/P;[B)V", "Lba/W;", "frame", "v", "(Lba/P;Lba/W;)V", "serverCloseFrame", "clientCloseFrame", "", "closedByServer", "t", "(Lba/P;Lba/W;Lba/W;Z)V", "", "a", "Ljava/lang/Throwable;", "error", "sie_ps-mobile-native-websocket_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class a extends Q {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private Throwable error;

        public a() {
        }

        @Override // p030ba.Y
        public void A(P websocket, T cause) {
            l.g(websocket, "websocket");
            l.g(cause, "cause");
            b.this.h("onError, cause=" + cause);
            this.error = cause;
        }

        @Override // p030ba.Y
        public void h(P websocket, String message) {
            l.g(websocket, "websocket");
            l.g(message, "message");
            b.this.h("onTextMessage, message=" + message);
            d dVar = b.this.observer;
            if (dVar != null) {
                dVar.onMessageReceived(message);
            }
        }

        @Override // p030ba.Y
        public void j(P websocket, String requestLine, List<String[]> headers) {
            l.g(websocket, "websocket");
            l.g(requestLine, "requestLine");
            l.g(headers, "headers");
            b.this.h("onSendingHandshake, requestLine=" + requestLine);
            b bVar = b.this;
            for (String[] strArr : headers) {
                bVar.h("header.key=" + strArr[0] + ", header.value=" + strArr[1]);
            }
        }

        @Override // p030ba.Y
        public void l(P websocket, byte[] binary) {
            l.g(websocket, "websocket");
            l.g(binary, "binary");
            b.this.h("onBinaryMessage, binary=" + binary);
            d dVar = b.this.observer;
            if (dVar != null) {
                dVar.onDataReceived(binary);
            }
        }

        @Override // p030ba.Y
        public void q(P webSocket, T exception) {
            l.g(webSocket, "webSocket");
            l.g(exception, "exception");
            b.this.h("onConnectError, exception=" + exception);
            d dVar = b.this.observer;
            if (dVar != null) {
                dVar.onConnectionFailed(exception);
            }
        }

        @Override // p030ba.Y
        public void r(P websocket, Map<String, ? extends List<String>> headers) {
            l.g(websocket, "websocket");
            l.g(headers, "headers");
            b.this.h("onConnected, headers=" + headers);
            d dVar = b.this.observer;
            if (dVar != null) {
                dVar.onHttpUpgraded(headers);
            }
            d dVar2 = b.this.observer;
            if (dVar2 != null) {
                dVar2.onConnected();
            }
        }

        @Override // p030ba.Y
        public void t(P websocket, W serverCloseFrame, W clientCloseFrame, boolean closedByServer) {
            l.g(websocket, "websocket");
            b.this.h("onDisconnected, serverCloseFrame=" + serverCloseFrame + ", clientCloseFrame=" + clientCloseFrame + ", closedByServer=" + closedByServer);
            int iP = serverCloseFrame != null ? serverCloseFrame.p() : 0;
            d dVar = b.this.observer;
            if (dVar != null) {
                dVar.onDisconnected(iP, this.error);
            }
        }

        @Override // p030ba.Y
        public void v(P websocket, W frame) {
            l.g(websocket, "websocket");
            l.g(frame, "frame");
            b.this.h("onPongFrame, frame=" + frame);
            d dVar = b.this.observer;
            if (dVar != null) {
                dVar.onPongReceived();
            }
        }
    }

    public b(String url, Map<String, String> headers, int i10, boolean z10) {
        Integer numJ;
        l.g(url, "url");
        l.g(headers, "headers");
        h("NvWebSocket.init " + url + " " + headers + " " + i10);
        V vN = new V().n(i10);
        l.f(vN, "setConnectionTimeout(...)");
        if (z10) {
            String host = new URI(url).getHost();
            h("PKP_ENABLED host = " + host);
            vN.o(p344w4.a.b().d(host));
        }
        String property = System.getProperty("https.proxyHost");
        if (property != null) {
            if (Zd.l.H(property, "http://", false, 2, null) || Zd.l.H(property, "https://", false, 2, null)) {
                vN.l().m(property);
            } else {
                vN.l().m("http://" + property);
            }
        }
        String property2 = System.getProperty("https.proxyPort");
        if (property2 != null && (numJ = Zd.l.j(property2)) != null) {
            vN.l().l(numJ.intValue());
        }
        this.webSocket = vN.d(url).b(new a());
        for (Map.Entry<String, String> entry : headers.entrySet()) {
            if (Zd.l.t(entry.getKey(), "Sec-WebSocket-Protocol", true)) {
                this.webSocket.c(entry.getValue());
            } else if (Zd.l.t(entry.getKey(), "Sec-WebSocket-Version", true)) {
                E e10 = E.f45250a;
            } else {
                this.webSocket.a(entry.getKey(), entry.getValue());
            }
        }
    }

    @Override // p200ma.c
    public void a() {
        this.webSocket.h();
    }

    @Override // p200ma.c
    public void b(String message) {
        l.g(message, "message");
        this.webSocket.O(message);
    }

    @Override // p200ma.c
    public void c(byte[] data) {
        if (data == null || this.webSocket.N(data) == null) {
            this.webSocket.M();
        }
    }

    @Override // p200ma.c
    public void connect() {
        this.webSocket.g();
    }

    @Override // p200ma.c
    public void d(d observer) {
        this.observer = observer;
    }

    @Override // p200ma.c
    public boolean g() {
        return this.webSocket.B();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h(String message) {
    }
}
