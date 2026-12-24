package qe;

import app.notifee.core.event.NotificationEvent;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.List;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import ke.B;
import ke.C;
import ke.D;
import ke.E;
import ke.F;
import ke.u;
import ke.v;
import ke.z;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p277rc.C3181o;

/* JADX INFO: compiled from: RetryAndFollowUpInterceptor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001b2\u00020\u0001:\u0001#B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u0007\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0007\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0017\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u001d2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010%¨\u0006&"}, d2 = {"Lqe/j;", "Lke/v;", "Lke/z;", "client", "<init>", "(Lke/z;)V", "Ljava/io/IOException;", "e", "Lpe/e;", "call", "Lke/B;", "userRequest", "", "requestSendStarted", "(Ljava/io/IOException;Lpe/e;Lke/B;Z)Z", "f", "(Ljava/io/IOException;Lke/B;)Z", "d", "(Ljava/io/IOException;Z)Z", "Lke/D;", "userResponse", "Lpe/c;", "exchange", "c", "(Lke/D;Lpe/c;)Lke/B;", "", "method", "b", "(Lke/D;Ljava/lang/String;)Lke/B;", "", "defaultDelay", "g", "(Lke/D;I)I", "Lke/v$a;", "chain", "a", "(Lke/v$a;)Lke/D;", "Lke/z;", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class j implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final z client;

    public j(z client) {
        l.g(client, "client");
        this.client = client;
    }

    private final B b(D userResponse, String method) {
        String strB0;
        u uVarP;
        if (!this.client.getFollowRedirects() || (strB0 = D.b0(userResponse, "Location", null, 2, null)) == null || (uVarP = userResponse.getRequest().getUrl().p(strB0)) == null) {
            return null;
        }
        if (!l.c(uVarP.getScheme(), userResponse.getRequest().getUrl().getScheme()) && !this.client.getFollowSslRedirects()) {
            return null;
        }
        B.a aVarI = userResponse.getRequest().i();
        if (f.b(method)) {
            int code = userResponse.getCode();
            f fVar = f.f45320a;
            boolean z10 = fVar.d(method) || code == 308 || code == 307;
            if (!fVar.c(method) || code == 308 || code == 307) {
                aVarI.g(method, z10 ? userResponse.getRequest().getBody() : null);
            } else {
                aVarI.g("GET", null);
            }
            if (!z10) {
                aVarI.i("Transfer-Encoding");
                aVarI.i("Content-Length");
                aVarI.i("Content-Type");
            }
        }
        if (!le.e.j(userResponse.getRequest().getUrl(), uVarP)) {
            aVarI.i("Authorization");
        }
        return aVarI.n(uVarP).b();
    }

    private final B c(D userResponse, pe.c exchange) throws ProtocolException {
        pe.f connection;
        F route = (exchange == null || (connection = exchange.getConnection()) == null) ? null : connection.getRoute();
        int code = userResponse.getCode();
        String method = userResponse.getRequest().getMethod();
        if (code != 307 && code != 308) {
            if (code == 401) {
                return this.client.getAuthenticator().a(route, userResponse);
            }
            if (code == 421) {
                C body = userResponse.getRequest().getBody();
                if ((body != null && body.h()) || exchange == null || !exchange.l()) {
                    return null;
                }
                exchange.getConnection().y();
                return userResponse.getRequest();
            }
            if (code == 503) {
                D priorResponse = userResponse.getPriorResponse();
                if ((priorResponse == null || priorResponse.getCode() != 503) && g(userResponse, Integer.MAX_VALUE) == 0) {
                    return userResponse.getRequest();
                }
                return null;
            }
            if (code == 407) {
                l.d(route);
                if (route.getProxy().type() == Proxy.Type.HTTP) {
                    return this.client.getProxyAuthenticator().a(route, userResponse);
                }
                throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
            }
            if (code == 408) {
                if (!this.client.getRetryOnConnectionFailure()) {
                    return null;
                }
                C body2 = userResponse.getRequest().getBody();
                if (body2 != null && body2.h()) {
                    return null;
                }
                D priorResponse2 = userResponse.getPriorResponse();
                if ((priorResponse2 == null || priorResponse2.getCode() != 408) && g(userResponse, 0) <= 0) {
                    return userResponse.getRequest();
                }
                return null;
            }
            switch (code) {
                case 300:
                case 301:
                case 302:
                case 303:
                    break;
                default:
                    return null;
            }
        }
        return b(userResponse, method);
    }

    private final boolean d(IOException e10, boolean requestSendStarted) {
        if (e10 instanceof ProtocolException) {
            return false;
        }
        if (e10 instanceof InterruptedIOException) {
            return (e10 instanceof SocketTimeoutException) && !requestSendStarted;
        }
        return (((e10 instanceof SSLHandshakeException) && (e10.getCause() instanceof CertificateException)) || (e10 instanceof SSLPeerUnverifiedException)) ? false : true;
    }

    private final boolean e(IOException e10, pe.e call, B userRequest, boolean requestSendStarted) {
        if (this.client.getRetryOnConnectionFailure()) {
            return !(requestSendStarted && f(e10, userRequest)) && d(e10, requestSendStarted) && call.z();
        }
        return false;
    }

    private final boolean f(IOException e10, B userRequest) {
        C body = userRequest.getBody();
        return (body != null && body.h()) || (e10 instanceof FileNotFoundException);
    }

    private final int g(D userResponse, int defaultDelay) {
        String strB0 = D.b0(userResponse, "Retry-After", null, 2, null);
        if (strB0 == null) {
            return defaultDelay;
        }
        if (!new Zd.j("\\d+").b(strB0)) {
            return Integer.MAX_VALUE;
        }
        Integer numValueOf = Integer.valueOf(strB0);
        l.f(numValueOf, "valueOf(header)");
        return numValueOf.intValue();
    }

    @Override // ke.v
    public D a(v.a chain) {
        D dA;
        l.g(chain, "chain");
        g gVar = (g) chain;
        B request = gVar.getRequest();
        pe.e call = gVar.getCall();
        List listL = C3181o.l();
        int i10 = 0;
        D d10 = null;
        while (true) {
            boolean z10 = true;
            while (true) {
                call.j(request, z10);
                try {
                    if (call.getCanceled()) {
                        throw new IOException("Canceled");
                    }
                    try {
                        dA = gVar.a(request);
                    } catch (IOException e10) {
                        if (!e(e10, call, request, !(e10 instanceof se.a))) {
                            throw le.e.b0(e10, listL);
                        }
                        listL = C3181o.A0(listL, e10);
                        call.k(true);
                        z10 = false;
                    } catch (pe.i e11) {
                        if (!e(e11.getLastConnectException(), call, request, false)) {
                            throw le.e.b0(e11.getFirstConnectException(), listL);
                        }
                        listL = C3181o.A0(listL, e11.getFirstConnectException());
                        call.k(true);
                        z10 = false;
                    }
                    call.k(true);
                    z10 = false;
                } catch (Throwable th) {
                    call.k(true);
                    throw th;
                }
            }
            if (d10 != null) {
                dA = dA.m0().o(d10.m0().b(null).c()).c();
            }
            d10 = dA;
            pe.c interceptorScopedExchange = call.getInterceptorScopedExchange();
            B bC = c(d10, interceptorScopedExchange);
            if (bC == null) {
                if (interceptorScopedExchange != null && interceptorScopedExchange.getIsDuplex()) {
                    call.C();
                }
                call.k(false);
                return d10;
            }
            C body = bC.getBody();
            if (body != null && body.h()) {
                call.k(false);
                return d10;
            }
            E body2 = d10.getBody();
            if (body2 != null) {
                le.e.m(body2);
            }
            i10++;
            if (i10 > 20) {
                throw new ProtocolException("Too many follow-up requests: " + i10);
            }
            call.k(true);
            request = bC;
        }
    }
}
