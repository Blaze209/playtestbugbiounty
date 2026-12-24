package p030ba;

import java.io.IOException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: ba.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: HandshakeReader.java */
/* JADX INFO: loaded from: classes2.dex */
class C1756p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final P f22270a;

    public C1756p(P p10) {
        this.f22270a = p10;
    }

    private int a(Map<String, List<String>> map) {
        try {
            return Integer.parseInt(map.get("Content-Length").get(0));
        } catch (Exception unused) {
            return -1;
        }
    }

    private void b(Map<String, List<String>> map, String str) {
        String[] strArrSplit = str.split(":", 2);
        if (strArrSplit.length < 2) {
            return;
        }
        String strTrim = strArrSplit[0].trim();
        String strTrim2 = strArrSplit[1].trim();
        List<String> arrayList = map.get(strTrim);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            map.put(strTrim, arrayList);
        }
        arrayList.add(strTrim2);
    }

    private byte[] c(Map<String, List<String>> map, X x10) {
        int iA = a(map);
        if (iA <= 0) {
            return null;
        }
        try {
            byte[] bArr = new byte[iA];
            x10.b(bArr, iA);
            return bArr;
        } catch (Throwable unused) {
            return null;
        }
    }

    private Map<String, List<String>> e(X x10) throws T {
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        StringBuilder sb2 = null;
        while (true) {
            try {
                String strP = x10.p();
                if (strP == null || strP.length() == 0) {
                    break;
                }
                char cCharAt = strP.charAt(0);
                if (cCharAt != ' ' && cCharAt != '\t') {
                    if (sb2 != null) {
                        b(treeMap, sb2.toString());
                    }
                    sb2 = new StringBuilder(strP);
                } else if (sb2 != null) {
                    sb2.append(strP.replaceAll("^[ \t]+", " "));
                }
            } catch (IOException e10) {
                throw new T(S.HTTP_HEADER_FAILURE, "An error occurred while HTTP header section was being read: " + e10.getMessage(), e10);
            }
        }
        if (sb2 != null) {
            b(treeMap, sb2.toString());
        }
        return treeMap;
    }

    private M f(X x10) throws T {
        try {
            String strP = x10.p();
            if (strP == null || strP.length() == 0) {
                throw new T(S.STATUS_LINE_EMPTY, "The status line of the opening handshake response is empty.");
            }
            try {
                return new M(strP);
            } catch (Exception unused) {
                throw new T(S.STATUS_LINE_BAD_FORMAT, "The status line of the opening handshake response is badly formatted. The status line is: " + strP);
            }
        } catch (IOException e10) {
            throw new T(S.OPENING_HANDSHAKE_RESPONSE_FAILURE, "Failed to read an opening handshake response from the server: " + e10.getMessage(), e10);
        }
    }

    private void g(M m10, Map<String, List<String>> map, String str) throws C1763x {
        List<String> list = map.get("Sec-WebSocket-Accept");
        if (list == null) {
            throw new C1763x(S.NO_SEC_WEBSOCKET_ACCEPT_HEADER, "The opening handshake response does not contain 'Sec-WebSocket-Accept' header.", m10, map);
        }
        try {
            if (!C1742b.b(MessageDigest.getInstance("SHA-1").digest(C1760u.d(str + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11"))).equals(list.get(0))) {
                throw new C1763x(S.UNEXPECTED_SEC_WEBSOCKET_ACCEPT_HEADER, "The value of 'Sec-WebSocket-Accept' header is different from the expected one.", m10, map);
            }
        } catch (Exception unused) {
        }
    }

    private void h(M m10, Map<String, List<String>> map) throws C1763x {
        List<String> list = map.get("Connection");
        if (list == null || list.size() == 0) {
            throw new C1763x(S.NO_CONNECTION_HEADER, "The opening handshake response does not contain 'Connection' header.", m10, map);
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            for (String str : it.next().split("\\s*,\\s*")) {
                if ("Upgrade".equalsIgnoreCase(str)) {
                    return;
                }
            }
        }
        throw new C1763x(S.NO_UPGRADE_IN_CONNECTION_HEADER, "'Upgrade' was not found in 'Connection' header.", m10, map);
    }

    private void i(M m10, Map<String, List<String>> map, List<U> list) throws C1763x {
        U u10 = null;
        for (U u11 : list) {
            if (u11 instanceof AbstractC1765z) {
                if (u10 != null) {
                    throw new C1763x(S.EXTENSIONS_CONFLICT, String.format("'%s' extension and '%s' extension conflict with each other.", u10.c(), u11.c()), m10, map);
                }
                u10 = u11;
            }
        }
    }

    private void j(M m10, Map<String, List<String>> map) throws C1763x {
        List<String> list = map.get("Sec-WebSocket-Extensions");
        if (list == null || list.size() == 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            for (String str : it.next().split("\\s*,\\s*")) {
                U uE = U.e(str);
                if (uE == null) {
                    throw new C1763x(S.EXTENSION_PARSE_ERROR, "The value in 'Sec-WebSocket-Extensions' failed to be parsed: " + str, m10, map);
                }
                String strC = uE.c();
                if (!this.f22270a.p().f(strC)) {
                    throw new C1763x(S.UNSUPPORTED_EXTENSION, "The extension contained in the Sec-WebSocket-Extensions header is not supported: " + strC, m10, map);
                }
                uE.g();
                arrayList.add(uE);
            }
        }
        i(m10, map, arrayList);
        this.f22270a.P(arrayList);
    }

    private void k(M m10, Map<String, List<String>> map) throws C1763x {
        String str;
        List<String> list = map.get("Sec-WebSocket-Protocol");
        if (list == null || (str = list.get(0)) == null || str.length() == 0) {
            return;
        }
        if (this.f22270a.p().g(str)) {
            this.f22270a.Q(str);
            return;
        }
        throw new C1763x(S.UNSUPPORTED_PROTOCOL, "The protocol contained in the Sec-WebSocket-Protocol header is not supported: " + str, m10, map);
    }

    private void l(M m10, Map<String, List<String>> map, X x10) throws C1763x {
        if (m10.a() == 101) {
            return;
        }
        byte[] bArrC = c(map, x10);
        throw new C1763x(S.NOT_SWITCHING_PROTOCOLS, "The status code of the opening handshake response is not '101 Switching Protocols'. The status line is: " + m10, m10, map, bArrC);
    }

    private void m(M m10, Map<String, List<String>> map) throws C1763x {
        List<String> list = map.get("Upgrade");
        if (list == null || list.size() == 0) {
            throw new C1763x(S.NO_UPGRADE_HEADER, "The opening handshake response does not contain 'Upgrade' header.", m10, map);
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            for (String str : it.next().split("\\s*,\\s*")) {
                if ("websocket".equalsIgnoreCase(str)) {
                    return;
                }
            }
        }
        throw new C1763x(S.NO_WEBSOCKET_IN_UPGRADE_HEADER, "'websocket' was not found in 'Upgrade' header.", m10, map);
    }

    public Map<String, List<String>> d(X x10, String str) throws T {
        M mF = f(x10);
        Map<String, List<String>> mapE = e(x10);
        l(mF, mapE, x10);
        m(mF, mapE);
        h(mF, mapE);
        g(mF, mapE, str);
        j(mF, mapE);
        k(mF, mapE);
        return mapE;
    }
}
