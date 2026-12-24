package qe;

import app.notifee.core.event.NotificationEvent;
import java.util.List;
import ke.B;
import ke.C;
import ke.D;
import ke.E;
import ke.m;
import ke.n;
import ke.v;
import ke.x;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p277rc.C3181o;
import ze.q;
import ze.w;

/* JADX INFO: compiled from: BridgeInterceptor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lqe/a;", "Lke/v;", "Lke/n;", "cookieJar", "<init>", "(Lke/n;)V", "", "Lke/m;", "cookies", "", "b", "(Ljava/util/List;)Ljava/lang/String;", "Lke/v$a;", "chain", "Lke/D;", "a", "(Lke/v$a;)Lke/D;", "Lke/n;", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class a implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final n cookieJar;

    public a(n cookieJar) {
        l.g(cookieJar, "cookieJar");
        this.cookieJar = cookieJar;
    }

    private final String b(List<m> cookies) {
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        for (Object obj : cookies) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C3181o.v();
            }
            m mVar = (m) obj;
            if (i10 > 0) {
                sb2.append("; ");
            }
            sb2.append(mVar.getName());
            sb2.append('=');
            sb2.append(mVar.getValue());
            i10 = i11;
        }
        String string = sb2.toString();
        l.f(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    @Override // ke.v
    public D a(v.a chain) {
        E body;
        l.g(chain, "chain");
        B bP = chain.p();
        B.a aVarI = bP.i();
        C body2 = bP.getBody();
        if (body2 != null) {
            x f38200b = body2.getContentType();
            if (f38200b != null) {
                aVarI.e("Content-Type", f38200b.getMediaType());
            }
            long jA = body2.a();
            if (jA != -1) {
                aVarI.e("Content-Length", String.valueOf(jA));
                aVarI.i("Transfer-Encoding");
            } else {
                aVarI.e("Transfer-Encoding", "chunked");
                aVarI.i("Content-Length");
            }
        }
        boolean z10 = false;
        if (bP.d("Host") == null) {
            aVarI.e("Host", le.e.U(bP.getUrl(), false, 1, null));
        }
        if (bP.d("Connection") == null) {
            aVarI.e("Connection", "Keep-Alive");
        }
        if (bP.d("Accept-Encoding") == null && bP.d("Range") == null) {
            aVarI.e("Accept-Encoding", "gzip");
            z10 = true;
        }
        List<m> listA = this.cookieJar.a(bP.getUrl());
        if (!listA.isEmpty()) {
            aVarI.e("Cookie", b(listA));
        }
        if (bP.d("User-Agent") == null) {
            aVarI.e("User-Agent", "okhttp/4.12.0");
        }
        D dA = chain.a(aVarI.b());
        e.f(this.cookieJar, bP.getUrl(), dA.getHeaders());
        D.a aVarR = dA.m0().r(bP);
        if (z10 && Zd.l.t("gzip", D.b0(dA, "Content-Encoding", null, 2, null), true) && e.b(dA) && (body = dA.getBody()) != null) {
            q qVar = new q(body.getBodySource());
            aVarR.k(dA.getHeaders().n().h("Content-Encoding").h("Content-Length").e());
            aVarR.b(new h(D.b0(dA, "Content-Type", null, 2, null), -1L, w.d(qVar)));
        }
        return aVarR.c();
    }
}
