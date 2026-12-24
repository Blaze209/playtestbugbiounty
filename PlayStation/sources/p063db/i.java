package p063db;

/* JADX INFO: compiled from: WebSocketException.java */
/* JADX INFO: loaded from: classes2.dex */
public class i extends Exception {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private a f31148q;

    /* JADX INFO: compiled from: WebSocketException.java */
    public enum a {
        INVALID_PROXY_CLASS("Invalid Proxy Class"),
        PING_FAILED("Failed to send Ping"),
        PONG_TIMEOUT("Pong is not reached before timeout"),
        CONNECTION_CONTROL_IN_INVALID_STATE("Connection control method is called in invalid state"),
        CLOSED_BY_USER_REQUEST_DURING_CONNECTING("Socket is closed by user request during Connecting"),
        CLOSED_BY_WEBSOCKET_PROXY_EXCEPTION("Socket is closed by WebSocket proxy exception"),
        ALREADY_REQUESTED_TO_DISCONNECT("Socket is requested to connect, but it has already requested to disconnect previously."),
        NO_ACCESS_TOKEN("No access token"),
        SERVER_UNREACHABLE("Server unreachable"),
        INVALID_AUTH_CONFIG("Invalid auth configuration"),
        BAD_REQUEST("Bad request"),
        INVALID_GET_SERVER_ADDRESS_RESPONSE("Invalid GetServerAddr response");


        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private String f31162q;

        a(String str) {
            this.f31162q = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "ERROR CODE " + ordinal() + ": " + this.f31162q;
        }
    }

    i(a aVar) {
        this(aVar, null);
    }

    public a a() {
        return this.f31148q;
    }

    i(a aVar, Throwable th) {
        super(aVar.toString(), th);
        this.f31148q = aVar;
    }
}
