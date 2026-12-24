package se;

import app.notifee.core.event.NotificationEvent;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import ke.A;
import ke.B;
import ke.D;
import ke.t;
import ke.z;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ze.J;
import ze.L;
import ze.M;

/* JADX INFO: compiled from: Http2ExchangeCodec.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00162\u00020\u0001:\u0001\u0011B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0013H\u0016¢\u0006\u0004\b%\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010&\u001a\u0004\b'\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010)R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010*R\u0018\u0010-\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010,R\u0014\u00100\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010/R\u0016\u00102\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u00101¨\u00063"}, d2 = {"Lse/g;", "Lqe/d;", "Lke/z;", "client", "Lpe/f;", "connection", "Lqe/g;", "chain", "Lse/f;", "http2Connection", "<init>", "(Lke/z;Lpe/f;Lqe/g;Lse/f;)V", "Lke/B;", "request", "", "contentLength", "Lze/J;", "a", "(Lke/B;J)Lze/J;", "Lqc/E;", "h", "(Lke/B;)V", "g", "()V", "b", "", "expectContinue", "Lke/D$a;", "e", "(Z)Lke/D$a;", "Lke/D;", "response", "d", "(Lke/D;)J", "Lze/L;", "c", "(Lke/D;)Lze/L;", "cancel", "Lpe/f;", "f", "()Lpe/f;", "Lqe/g;", "Lse/f;", "Lse/i;", "Lse/i;", "stream", "Lke/A;", "Lke/A;", "protocol", "Z", "canceled", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class g implements qe.d {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final List<String> f46506h = le.e.w("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final List<String> f46507i = le.e.w("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pe.f connection;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final qe.g chain;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final f http2Connection;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private volatile i stream;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final A protocol;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private volatile boolean canceled;

    /* JADX INFO: renamed from: se.g$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Http2ExchangeCodec.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0013R\u0014\u0010\u001a\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0013R\u0014\u0010\u001b\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0013R\u0014\u0010\u001c\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0013R\u0014\u0010\u001d\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0013¨\u0006\u001e"}, d2 = {"Lse/g$a;", "", "<init>", "()V", "Lke/B;", "request", "", "Lse/c;", "a", "(Lke/B;)Ljava/util/List;", "Lke/t;", "headerBlock", "Lke/A;", "protocol", "Lke/D$a;", "b", "(Lke/t;Lke/A;)Lke/D$a;", "", "CONNECTION", "Ljava/lang/String;", "ENCODING", "HOST", "HTTP_2_SKIPPED_REQUEST_HEADERS", "Ljava/util/List;", "HTTP_2_SKIPPED_RESPONSE_HEADERS", "KEEP_ALIVE", "PROXY_CONNECTION", "TE", "TRANSFER_ENCODING", "UPGRADE", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List<c> a(B request) {
            kotlin.jvm.internal.l.g(request, "request");
            t headers = request.getHeaders();
            ArrayList arrayList = new ArrayList(headers.size() + 4);
            arrayList.add(new c(c.f46395g, request.getMethod()));
            arrayList.add(new c(c.f46396h, qe.i.f45333a.c(request.getUrl())));
            String strD = request.d("Host");
            if (strD != null) {
                arrayList.add(new c(c.f46398j, strD));
            }
            arrayList.add(new c(c.f46397i, request.getUrl().getScheme()));
            int size = headers.size();
            for (int i10 = 0; i10 < size; i10++) {
                String strC = headers.c(i10);
                Locale US = Locale.US;
                kotlin.jvm.internal.l.f(US, "US");
                String lowerCase = strC.toLowerCase(US);
                kotlin.jvm.internal.l.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                if (!g.f46506h.contains(lowerCase) || (kotlin.jvm.internal.l.c(lowerCase, "te") && kotlin.jvm.internal.l.c(headers.q(i10), "trailers"))) {
                    arrayList.add(new c(lowerCase, headers.q(i10)));
                }
            }
            return arrayList;
        }

        public final D.a b(t headerBlock, A protocol) throws ProtocolException {
            kotlin.jvm.internal.l.g(headerBlock, "headerBlock");
            kotlin.jvm.internal.l.g(protocol, "protocol");
            t.a aVar = new t.a();
            int size = headerBlock.size();
            qe.k kVarA = null;
            for (int i10 = 0; i10 < size; i10++) {
                String strC = headerBlock.c(i10);
                String strQ = headerBlock.q(i10);
                if (kotlin.jvm.internal.l.c(strC, ":status")) {
                    kVarA = qe.k.INSTANCE.a("HTTP/1.1 " + strQ);
                } else if (!g.f46507i.contains(strC)) {
                    aVar.c(strC, strQ);
                }
            }
            if (kVarA != null) {
                return new D.a().p(protocol).g(kVarA.code).m(kVarA.message).k(aVar.e());
            }
            throw new ProtocolException("Expected ':status' header not present");
        }

        private Companion() {
        }
    }

    public g(z client, pe.f connection, qe.g chain, f http2Connection) {
        kotlin.jvm.internal.l.g(client, "client");
        kotlin.jvm.internal.l.g(connection, "connection");
        kotlin.jvm.internal.l.g(chain, "chain");
        kotlin.jvm.internal.l.g(http2Connection, "http2Connection");
        this.connection = connection;
        this.chain = chain;
        this.http2Connection = http2Connection;
        List<A> listG = client.G();
        A a10 = A.H2_PRIOR_KNOWLEDGE;
        this.protocol = listG.contains(a10) ? a10 : A.HTTP_2;
    }

    @Override // qe.d
    public J a(B request, long contentLength) {
        kotlin.jvm.internal.l.g(request, "request");
        i iVar = this.stream;
        kotlin.jvm.internal.l.d(iVar);
        return iVar.n();
    }

    @Override // qe.d
    public void b() {
        i iVar = this.stream;
        kotlin.jvm.internal.l.d(iVar);
        iVar.n().close();
    }

    @Override // qe.d
    public L c(D response) {
        kotlin.jvm.internal.l.g(response, "response");
        i iVar = this.stream;
        kotlin.jvm.internal.l.d(iVar);
        return iVar.getSource();
    }

    @Override // qe.d
    public void cancel() {
        this.canceled = true;
        i iVar = this.stream;
        if (iVar != null) {
            iVar.f(b.CANCEL);
        }
    }

    @Override // qe.d
    public long d(D response) {
        kotlin.jvm.internal.l.g(response, "response");
        if (qe.e.b(response)) {
            return le.e.v(response);
        }
        return 0L;
    }

    @Override // qe.d
    public D.a e(boolean expectContinue) throws IOException {
        i iVar = this.stream;
        if (iVar == null) {
            throw new IOException("stream wasn't created");
        }
        D.a aVarB = INSTANCE.b(iVar.C(), this.protocol);
        if (expectContinue && aVarB.getCode() == 100) {
            return null;
        }
        return aVarB;
    }

    @Override // qe.d
    /* JADX INFO: renamed from: f, reason: from getter */
    public pe.f getConnection() {
        return this.connection;
    }

    @Override // qe.d
    public void g() {
        this.http2Connection.flush();
    }

    @Override // qe.d
    public void h(B request) throws IOException {
        kotlin.jvm.internal.l.g(request, "request");
        if (this.stream != null) {
            return;
        }
        this.stream = this.http2Connection.Q1(INSTANCE.a(request), request.getBody() != null);
        if (this.canceled) {
            i iVar = this.stream;
            kotlin.jvm.internal.l.d(iVar);
            iVar.f(b.CANCEL);
            throw new IOException("Canceled");
        }
        i iVar2 = this.stream;
        kotlin.jvm.internal.l.d(iVar2);
        M mV = iVar2.v();
        long readTimeoutMillis = this.chain.getReadTimeoutMillis();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        mV.g(readTimeoutMillis, timeUnit);
        i iVar3 = this.stream;
        kotlin.jvm.internal.l.d(iVar3);
        iVar3.E().g(this.chain.getWriteTimeoutMillis(), timeUnit);
    }
}
