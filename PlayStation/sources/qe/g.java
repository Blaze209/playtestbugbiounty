package qe;

import app.notifee.core.event.NotificationEvent;
import java.util.List;
import ke.B;
import ke.D;
import ke.InterfaceC2912e;
import ke.v;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: RealInterceptorChain.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011JM\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0003\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0003\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010 R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010\f\u001a\u00020\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u0019R\u001a\u0010\r\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b$\u0010\"\u001a\u0004\b&\u0010\u0015R\u001a\u0010\u000e\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b)\u0010\"\u001a\u0004\b)\u0010\u0015R\u001a\u0010\u000f\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b(\u0010\"\u001a\u0004\b*\u0010\u0015R\u0016\u0010+\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010\"¨\u0006,"}, d2 = {"Lqe/g;", "Lke/v$a;", "Lpe/e;", "call", "", "Lke/v;", "interceptors", "", "index", "Lpe/c;", "exchange", "Lke/B;", "request", "connectTimeoutMillis", "readTimeoutMillis", "writeTimeoutMillis", "<init>", "(Lpe/e;Ljava/util/List;ILpe/c;Lke/B;III)V", "b", "(ILpe/c;Lke/B;III)Lqe/g;", "j", "()I", "Lke/e;", "()Lke/e;", "p", "()Lke/B;", "Lke/D;", "a", "(Lke/B;)Lke/D;", "Lpe/e;", "d", "()Lpe/e;", "Ljava/util/List;", "c", "I", "Lpe/c;", "f", "()Lpe/c;", "e", "Lke/B;", "h", "g", "i", "calls", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class g implements v.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pe.e call;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<v> interceptors;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int index;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final pe.c exchange;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final B request;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final int connectTimeoutMillis;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final int readTimeoutMillis;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final int writeTimeoutMillis;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int calls;

    /* JADX WARN: Multi-variable type inference failed */
    public g(pe.e call, List<? extends v> interceptors, int i10, pe.c cVar, B request, int i11, int i12, int i13) {
        l.g(call, "call");
        l.g(interceptors, "interceptors");
        l.g(request, "request");
        this.call = call;
        this.interceptors = interceptors;
        this.index = i10;
        this.exchange = cVar;
        this.request = request;
        this.connectTimeoutMillis = i11;
        this.readTimeoutMillis = i12;
        this.writeTimeoutMillis = i13;
    }

    public static /* synthetic */ g c(g gVar, int i10, pe.c cVar, B b10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = gVar.index;
        }
        if ((i14 & 2) != 0) {
            cVar = gVar.exchange;
        }
        pe.c cVar2 = cVar;
        if ((i14 & 4) != 0) {
            b10 = gVar.request;
        }
        B b11 = b10;
        if ((i14 & 8) != 0) {
            i11 = gVar.connectTimeoutMillis;
        }
        int i15 = i11;
        if ((i14 & 16) != 0) {
            i12 = gVar.readTimeoutMillis;
        }
        int i16 = i12;
        if ((i14 & 32) != 0) {
            i13 = gVar.writeTimeoutMillis;
        }
        return gVar.b(i10, cVar2, b11, i15, i16, i13);
    }

    @Override // ke.v.a
    public D a(B request) {
        l.g(request, "request");
        if (this.index >= this.interceptors.size()) {
            throw new IllegalStateException("Check failed.");
        }
        this.calls++;
        pe.c cVar = this.exchange;
        if (cVar != null) {
            if (!cVar.getFinder().g(request.getUrl())) {
                throw new IllegalStateException(("network interceptor " + this.interceptors.get(this.index - 1) + " must retain the same host and port").toString());
            }
            if (this.calls != 1) {
                throw new IllegalStateException(("network interceptor " + this.interceptors.get(this.index - 1) + " must call proceed() exactly once").toString());
            }
        }
        g gVarC = c(this, this.index + 1, null, request, 0, 0, 0, 58, null);
        v vVar = this.interceptors.get(this.index);
        D dA = vVar.a(gVarC);
        if (dA == null) {
            throw new NullPointerException("interceptor " + vVar + " returned null");
        }
        if (this.exchange != null && this.index + 1 < this.interceptors.size() && gVarC.calls != 1) {
            throw new IllegalStateException(("network interceptor " + vVar + " must call proceed() exactly once").toString());
        }
        if (dA.getBody() != null) {
            return dA;
        }
        throw new IllegalStateException(("interceptor " + vVar + " returned a response with no body").toString());
    }

    public final g b(int index, pe.c exchange, B request, int connectTimeoutMillis, int readTimeoutMillis, int writeTimeoutMillis) {
        l.g(request, "request");
        return new g(this.call, this.interceptors, index, exchange, request, connectTimeoutMillis, readTimeoutMillis, writeTimeoutMillis);
    }

    @Override // ke.v.a
    public InterfaceC2912e call() {
        return this.call;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final pe.e getCall() {
        return this.call;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getConnectTimeoutMillis() {
        return this.connectTimeoutMillis;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final pe.c getExchange() {
        return this.exchange;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getReadTimeoutMillis() {
        return this.readTimeoutMillis;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final B getRequest() {
        return this.request;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getWriteTimeoutMillis() {
        return this.writeTimeoutMillis;
    }

    public int j() {
        return this.readTimeoutMillis;
    }

    @Override // ke.v.a
    public B p() {
        return this.request;
    }
}
