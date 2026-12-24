package qe;

import app.notifee.core.event.NotificationEvent;
import java.io.IOException;
import java.net.ProtocolException;
import ke.B;
import ke.C;
import ke.D;
import ke.E;
import ke.v;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p262qc.C3138a;
import ze.InterfaceC3374f;
import ze.w;

/* JADX INFO: compiled from: CallServerInterceptor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000f¨\u0006\u0010"}, d2 = {"Lqe/b;", "Lke/v;", "", "forWebSocket", "<init>", "(Z)V", "", "code", "b", "(I)Z", "Lke/v$a;", "chain", "Lke/D;", "a", "(Lke/v$a;)Lke/D;", "Z", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class b implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final boolean forWebSocket;

    public b(boolean z10) {
        this.forWebSocket = z10;
    }

    private final boolean b(int code) {
        if (code == 100) {
            return true;
        }
        return 102 <= code && code < 200;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0099 A[Catch: IOException -> 0x006a, TRY_LEAVE, TryCatch #0 {IOException -> 0x006a, blocks: (B:17:0x0055, B:19:0x005b, B:30:0x0093, B:32:0x0099, B:22:0x006c, B:23:0x007b, B:25:0x0088), top: B:83:0x002c }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.Object, ke.D$a] */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v4, types: [ke.D$a] */
    @Override // ke.v
    public D a(v.a chain) throws IOException {
        boolean z10;
        ?? r10;
        ?? R10;
        D.a aVar;
        l.g(chain, "chain");
        g gVar = (g) chain;
        pe.c exchange = gVar.getExchange();
        l.d(exchange);
        B request = gVar.getRequest();
        C body = request.getBody();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            exchange.w(request);
            ?? B10 = f.b(request.getMethod());
            try {
                if (B10 == 0 || body == null) {
                    exchange.p();
                    z10 = true;
                    B10 = 0;
                } else {
                    if (Zd.l.t("100-continue", request.d("Expect"), true)) {
                        exchange.f();
                        D.a aVarR = exchange.r(true);
                        try {
                            exchange.t();
                            z10 = false;
                            aVar = aVarR;
                        } catch (IOException e10) {
                            e = e10;
                            z10 = true;
                            r10 = aVarR;
                            if (e instanceof se.a) {
                                throw e;
                            }
                            if (!exchange.getHasFailure()) {
                                R10 = r10;
                                throw e;
                            }
                        }
                    } else {
                        z10 = true;
                        aVar = null;
                    }
                    if (aVar != null) {
                        exchange.p();
                        if (!exchange.getConnection().v()) {
                            B10 = aVar;
                            exchange.o();
                            B10 = aVar;
                        }
                    } else if (body.g()) {
                        exchange.f();
                        body.i(w.c(exchange.c(request, true)));
                    } else {
                        InterfaceC3374f interfaceC3374fC = w.c(exchange.c(request, false));
                        body.i(interfaceC3374fC);
                        interfaceC3374fC.close();
                    }
                }
                if (body != null) {
                    B10 = aVar;
                    if (!body.g()) {
                        B10 = aVar;
                        B10 = aVar;
                        B10 = aVar;
                        exchange.e();
                    }
                } else {
                    B10 = aVar;
                    B10 = aVar;
                    B10 = aVar;
                    exchange.e();
                }
                B10 = aVar;
                e = null;
                R10 = B10;
            } catch (IOException e11) {
                e = e11;
                r10 = B10;
            }
        } catch (IOException e12) {
            e = e12;
            z10 = true;
            r10 = 0;
        }
        if (R10 == 0) {
            try {
                R10 = exchange.r(false);
                l.d(R10);
                if (z10) {
                    exchange.t();
                    z10 = false;
                }
            } catch (IOException e13) {
                if (e == null) {
                    throw e13;
                }
                C3138a.a(e, e13);
                throw e;
            }
        }
        D dC = R10.r(request).i(exchange.getConnection().getHandshake()).s(jCurrentTimeMillis).q(System.currentTimeMillis()).c();
        int code = dC.getCode();
        if (b(code)) {
            D.a aVarR2 = exchange.r(false);
            l.d(aVarR2);
            if (z10) {
                exchange.t();
            }
            dC = aVarR2.r(request).i(exchange.getConnection().getHandshake()).s(jCurrentTimeMillis).q(System.currentTimeMillis()).c();
            code = dC.getCode();
        }
        exchange.s(dC);
        D dC2 = (this.forWebSocket && code == 101) ? dC.m0().b(le.e.f39773c).c() : dC.m0().b(exchange.q(dC)).c();
        if (Zd.l.t("close", dC2.getRequest().d("Connection"), true) || Zd.l.t("close", D.b0(dC2, "Connection", null, 2, null), true)) {
            exchange.o();
        }
        if (code == 204 || code == 205) {
            E body2 = dC2.getBody();
            if ((body2 != null ? body2.getContentLength() : -1L) > 0) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("HTTP ");
                sb2.append(code);
                sb2.append(" had non-zero Content-Length: ");
                E body3 = dC2.getBody();
                sb2.append(body3 != null ? Long.valueOf(body3.getContentLength()) : null);
                throw new ProtocolException(sb2.toString());
            }
        }
        return dC2;
    }
}
