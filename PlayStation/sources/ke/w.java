package ke;

import java.io.IOException;
import java.net.CookieHandler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import p277rc.C3181o;

/* JADX INFO: compiled from: JavaNetCookieJar.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lke/w;", "Lke/n;", "Ljava/net/CookieHandler;", "cookieHandler", "<init>", "(Ljava/net/CookieHandler;)V", "Lke/u;", "url", "", "header", "", "Lke/m;", "e", "(Lke/u;Ljava/lang/String;)Ljava/util/List;", "cookies", "Lqc/E;", "d", "(Lke/u;Ljava/util/List;)V", "a", "(Lke/u;)Ljava/util/List;", "c", "Ljava/net/CookieHandler;", "okhttp-urlconnection"}, k = 1, mv = {1, 4, 0})
public final class w implements n {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final CookieHandler cookieHandler;

    public w(CookieHandler cookieHandler) {
        kotlin.jvm.internal.l.g(cookieHandler, "cookieHandler");
        this.cookieHandler = cookieHandler;
    }

    private final List<m> e(u url, String header) {
        ArrayList arrayList = new ArrayList();
        int length = header.length();
        int i10 = 0;
        while (i10 < length) {
            int iQ = le.e.q(header, ";,", i10, length);
            int iP = le.e.p(header, '=', i10, iQ);
            String strZ = le.e.Z(header, i10, iP);
            if (!Zd.l.H(strZ, "$", false, 2, null)) {
                String strZ2 = iP < iQ ? le.e.Z(header, iP + 1, iQ) : "";
                if (Zd.l.H(strZ2, "\"", false, 2, null) && Zd.l.s(strZ2, "\"", false, 2, null)) {
                    strZ2 = strZ2.substring(1, strZ2.length() - 1);
                    kotlin.jvm.internal.l.f(strZ2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                }
                arrayList.add(new m.a().d(strZ).e(strZ2).b(url.getHost()).a());
            }
            i10 = iQ + 1;
        }
        return arrayList;
    }

    @Override // ke.n
    public List<m> a(u url) {
        kotlin.jvm.internal.l.g(url, "url");
        try {
            Map<String, List<String>> cookieHeaders = this.cookieHandler.get(url.r(), p277rc.I.h());
            kotlin.jvm.internal.l.f(cookieHeaders, "cookieHeaders");
            ArrayList arrayList = null;
            for (Map.Entry<String, List<String>> entry : cookieHeaders.entrySet()) {
                String key = entry.getKey();
                List<String> value = entry.getValue();
                if (Zd.l.t("Cookie", key, true) || Zd.l.t("Cookie2", key, true)) {
                    kotlin.jvm.internal.l.f(value, "value");
                    if (!value.isEmpty()) {
                        for (String header : value) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            kotlin.jvm.internal.l.f(header, "header");
                            arrayList.addAll(e(url, header));
                        }
                    }
                }
            }
            if (arrayList == null) {
                return C3181o.l();
            }
            List<m> listUnmodifiableList = Collections.unmodifiableList(arrayList);
            kotlin.jvm.internal.l.f(listUnmodifiableList, "Collections.unmodifiableList(cookies)");
            return listUnmodifiableList;
        } catch (IOException e10) {
            ue.j jVarG = ue.j.INSTANCE.g();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Loading cookies failed for ");
            u uVarP = url.p("/...");
            kotlin.jvm.internal.l.d(uVarP);
            sb2.append(uVarP);
            jVarG.k(sb2.toString(), 5, e10);
            return C3181o.l();
        }
    }

    @Override // ke.n
    public void d(u url, List<m> cookies) {
        kotlin.jvm.internal.l.g(url, "url");
        kotlin.jvm.internal.l.g(cookies, "cookies");
        ArrayList arrayList = new ArrayList();
        Iterator<m> it = cookies.iterator();
        while (it.hasNext()) {
            arrayList.add(le.b.a(it.next(), true));
        }
        try {
            this.cookieHandler.put(url.r(), p277rc.I.e(p262qc.t.a("Set-Cookie", arrayList)));
        } catch (IOException e10) {
            ue.j jVarG = ue.j.INSTANCE.g();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Saving cookies failed for ");
            u uVarP = url.p("/...");
            kotlin.jvm.internal.l.d(uVarP);
            sb2.append(uVarP);
            jVarG.k(sb2.toString(), 5, e10);
        }
    }
}
