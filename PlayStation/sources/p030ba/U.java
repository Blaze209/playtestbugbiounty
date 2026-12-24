package p030ba;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: WebSocketExtension.java */
/* JADX INFO: loaded from: classes2.dex */
public class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f22206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, String> f22207b;

    public U(String str) {
        if (!O.b(str)) {
            throw new IllegalArgumentException("'name' is not a valid token.");
        }
        this.f22206a = str;
        this.f22207b = new LinkedHashMap();
    }

    private static U a(String str) {
        return "permessage-deflate".equals(str) ? new A(str) : new U(str);
    }

    private static String b(String[] strArr) {
        if (strArr.length != 2) {
            return null;
        }
        return O.d(strArr[1]);
    }

    public static U e(String str) {
        String strB;
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.trim().split("\\s*;\\s*");
        if (strArrSplit.length == 0) {
            return null;
        }
        String str2 = strArrSplit[0];
        if (!O.b(str2)) {
            return null;
        }
        U uA = a(str2);
        for (int i10 = 1; i10 < strArrSplit.length; i10++) {
            String[] strArrSplit2 = strArrSplit[i10].split("\\s*=\\s*", 2);
            if (strArrSplit2.length != 0 && strArrSplit2[0].length() != 0) {
                String str3 = strArrSplit2[0];
                if (O.b(str3) && ((strB = b(strArrSplit2)) == null || O.b(strB))) {
                    uA.f(str3, strB);
                }
            }
        }
        return uA;
    }

    public String c() {
        return this.f22206a;
    }

    public Map<String, String> d() {
        return this.f22207b;
    }

    public U f(String str, String str2) {
        if (!O.b(str)) {
            throw new IllegalArgumentException("'key' is not a valid token.");
        }
        if (str2 != null && !O.b(str2)) {
            throw new IllegalArgumentException("'value' is not a valid token.");
        }
        this.f22207b.put(str, str2);
        return this;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(this.f22206a);
        for (Map.Entry<String, String> entry : this.f22207b.entrySet()) {
            sb2.append("; ");
            sb2.append(entry.getKey());
            String value = entry.getValue();
            if (value != null && value.length() != 0) {
                sb2.append("=");
                sb2.append(value);
            }
        }
        return sb2.toString();
    }

    void g() {
    }
}
