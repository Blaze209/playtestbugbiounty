package qe;

import app.notifee.core.event.NotificationEvent;
import com.bugsnag.android.repackaged.dslplatform.json.JsonWriter;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ke.C2915h;
import ke.D;
import ke.m;
import ke.n;
import ke.t;
import ke.u;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p277rc.I;
import ze.C3373e;
import ze.C3376h;

/* JADX INFO: compiled from: HttpHeaders.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\u000b\u001a\u00020\n*\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\bH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001b\u0010\u0012\u001a\u00020\r*\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0001*\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0001*\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0015\u001a!\u0010\u001b\u001a\u00020\n*\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0011\u0010\u001e\u001a\u00020\r*\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001f\"\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010!\"\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010!¨\u0006$"}, d2 = {"Lke/t;", "", "headerName", "", "Lke/h;", "a", "(Lke/t;Ljava/lang/String;)Ljava/util/List;", "Lze/e;", "", "result", "Lqc/E;", "c", "(Lze/e;Ljava/util/List;)V", "", "g", "(Lze/e;)Z", "", "prefix", "h", "(Lze/e;B)Z", "d", "(Lze/e;)Ljava/lang/String;", "e", "Lke/n;", "Lke/u;", "url", "headers", "f", "(Lke/n;Lke/u;Lke/t;)V", "Lke/D;", "b", "(Lke/D;)Z", "Lze/h;", "Lze/h;", "QUOTED_STRING_DELIMITERS", "TOKEN_DELIMITERS", "okhttp"}, k = 2, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final C3376h f45318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final C3376h f45319b;

    static {
        C3376h.Companion companion = C3376h.INSTANCE;
        f45318a = companion.d("\"\\");
        f45319b = companion.d("\t ,=");
    }

    public static final List<C2915h> a(t tVar, String headerName) {
        l.g(tVar, "<this>");
        l.g(headerName, "headerName");
        ArrayList arrayList = new ArrayList();
        int size = tVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (Zd.l.t(headerName, tVar.c(i10), true)) {
                try {
                    c(new C3373e().A0(tVar.q(i10)), arrayList);
                } catch (EOFException e10) {
                    ue.j.INSTANCE.g().k("Unable to parse challenge", 5, e10);
                }
            }
        }
        return arrayList;
    }

    public static final boolean b(D d10) {
        l.g(d10, "<this>");
        if (l.c(d10.getRequest().getMethod(), "HEAD")) {
            return false;
        }
        int code = d10.getCode();
        return (((code >= 100 && code < 200) || code == 204 || code == 304) && le.e.v(d10) == -1 && !Zd.l.t("chunked", D.b0(d10, "Transfer-Encoding", null, 2, null), true)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0083  */
    /* JADX WARN: Code duplicated, block: B:35:0x0096  */
    /* JADX WARN: Code duplicated, block: B:36:0x009b  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ba A[EDGE_INSN: B:59:0x00ba->B:48:0x00ba BREAK  A[LOOP:2: B:22:0x0071->B:47:0x00b8], SYNTHETIC] */
    private static final void c(C3373e c3373e, List<C2915h> list) throws EOFException {
        String strE;
        while (true) {
            String strE2 = null;
            while (true) {
                if (strE2 == null) {
                    g(c3373e);
                    strE2 = e(c3373e);
                    if (strE2 == null) {
                        return;
                    }
                }
                boolean zG = g(c3373e);
                String strE3 = e(c3373e);
                if (strE3 == null) {
                    if (c3373e.X()) {
                        list.add(new C2915h(strE2, I.h()));
                        return;
                    }
                    return;
                }
                int iL = le.e.L(c3373e, (byte) 61);
                boolean zG2 = g(c3373e);
                if (zG || !(zG2 || c3373e.X())) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    int iL2 = iL + le.e.L(c3373e, (byte) 61);
                    while (true) {
                        if (strE3 != null) {
                            if (iL2 != 0) {
                                break;
                                break;
                            }
                            if (iL2 <= 1) {
                                return;
                            }
                            if (h(c3373e, JsonWriter.QUOTE)) {
                                strE = d(c3373e);
                            } else {
                                strE = e(c3373e);
                            }
                            if (strE != null) {
                                return;
                            }
                            if (g(c3373e)) {
                            }
                            strE3 = null;
                        } else {
                            strE3 = e(c3373e);
                            if (!g(c3373e)) {
                                iL2 = le.e.L(c3373e, (byte) 61);
                                if (iL2 != 0) {
                                    break;
                                }
                                if (iL2 <= 1 || g(c3373e)) {
                                    return;
                                }
                                if (h(c3373e, JsonWriter.QUOTE)) {
                                    strE = d(c3373e);
                                } else {
                                    strE = e(c3373e);
                                }
                                if (strE != null || ((String) linkedHashMap.put(strE3, strE)) != null) {
                                    return;
                                }
                                if (g(c3373e) && !c3373e.X()) {
                                    return;
                                } else {
                                    strE3 = null;
                                }
                            } else {
                                break;
                            }
                        }
                    }
                    list.add(new C2915h(strE2, linkedHashMap));
                    strE2 = strE3;
                } else {
                    Map mapSingletonMap = Collections.singletonMap(null, strE3 + Zd.l.x("=", iL));
                    l.f(mapSingletonMap, "singletonMap<String, Str…ek + \"=\".repeat(eqCount))");
                    list.add(new C2915h(strE2, mapSingletonMap));
                }
            }
        }
    }

    private static final String d(C3373e c3373e) throws EOFException {
        if (c3373e.readByte() != 34) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        C3373e c3373e2 = new C3373e();
        while (true) {
            long jC0 = c3373e.c0(f45318a);
            if (jC0 == -1) {
                return null;
            }
            if (c3373e.m0(jC0) == 34) {
                c3373e2.F0(c3373e, jC0);
                c3373e.readByte();
                return c3373e2.n1();
            }
            if (c3373e.getSize() == jC0 + 1) {
                return null;
            }
            c3373e2.F0(c3373e, jC0);
            c3373e.readByte();
            c3373e2.F0(c3373e, 1L);
        }
    }

    private static final String e(C3373e c3373e) {
        long jC0 = c3373e.c0(f45319b);
        if (jC0 == -1) {
            jC0 = c3373e.getSize();
        }
        if (jC0 != 0) {
            return c3373e.u(jC0);
        }
        return null;
    }

    public static final void f(n nVar, u url, t headers) {
        l.g(nVar, "<this>");
        l.g(url, "url");
        l.g(headers, "headers");
        if (nVar == n.f38493b) {
            return;
        }
        List<m> listE = m.INSTANCE.e(url, headers);
        if (listE.isEmpty()) {
            return;
        }
        nVar.d(url, listE);
    }

    private static final boolean g(C3373e c3373e) throws EOFException {
        boolean z10 = false;
        while (!c3373e.X()) {
            byte bM0 = c3373e.m0(0L);
            if (bM0 == 44) {
                c3373e.readByte();
                z10 = true;
            } else {
                if (bM0 != 32 && bM0 != 9) {
                    break;
                }
                c3373e.readByte();
            }
        }
        return z10;
    }

    private static final boolean h(C3373e c3373e, byte b10) {
        return !c3373e.X() && c3373e.m0(0L) == b10;
    }
}
