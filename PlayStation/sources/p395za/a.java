package p395za;

import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: CookieHelpers.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {
    public static List<String> a(String str) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (str == null || str.trim().isEmpty()) {
            return new ArrayList(linkedHashSet);
        }
        linkedHashSet.add(str);
        linkedHashSet.add("." + str);
        String[] strArrSplit = str.split("\\.");
        for (int i10 = 1; i10 < strArrSplit.length - 1; i10++) {
            StringBuilder sb2 = new StringBuilder();
            for (int i11 = i10; i11 < strArrSplit.length; i11++) {
                if (i11 > i10) {
                    sb2.append(".");
                }
                sb2.append(strArrSplit[i11]);
            }
            String string = sb2.toString();
            linkedHashSet.add(string);
            linkedHashSet.add("." + string);
        }
        return new ArrayList(linkedHashSet);
    }

    public static List<String> b(String str) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add("/");
        if (str == null || str.trim().isEmpty() || str.equals("/")) {
            return new ArrayList(linkedHashSet);
        }
        String[] strArrSplit = str.split("/");
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 1; i10 < strArrSplit.length; i10++) {
            if (!strArrSplit[i10].isEmpty()) {
                sb2.append("/");
                sb2.append(strArrSplit[i10]);
                linkedHashSet.add(sb2.toString());
            }
        }
        return new ArrayList(linkedHashSet);
    }

    public static String c(String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append("=; ");
        sb2.append("Max-Age=0; ");
        sb2.append("Expires=Thu, 01 Jan 1970 00:00:00 GMT; ");
        sb2.append("Path=");
        sb2.append(str3);
        sb2.append("; ");
        if (str2 != null) {
            sb2.append("Domain=");
            sb2.append(str2);
            sb2.append("; ");
        }
        return sb2.toString().trim();
    }

    public static List<Map<String, String>> d(String str) {
        ArrayList arrayList = new ArrayList();
        if (str != null && !str.trim().isEmpty()) {
            for (String str2 : str.split(";")) {
                String strTrim = str2.trim();
                int iIndexOf = strTrim.indexOf("=");
                if (iIndexOf > 0 && iIndexOf != strTrim.length() - 1) {
                    String strTrim2 = strTrim.substring(0, iIndexOf).trim();
                    String strTrim3 = strTrim.substring(iIndexOf + 1).trim();
                    HashMap map = new HashMap();
                    map.put("name", strTrim2);
                    map.put("value", strTrim3);
                    arrayList.add(map);
                }
            }
        }
        return arrayList;
    }

    public static Map<String, String> e(String str) {
        String host;
        String path;
        HashMap map = new HashMap();
        String str2 = "/";
        try {
            URI uri = new URI(str);
            host = uri.getHost();
            try {
                path = uri.getPath();
            } catch (Exception unused) {
                path = "/";
            }
        } catch (Exception unused2) {
            host = "";
        }
        String str3 = host != null ? host : "";
        if (path != null && !path.isEmpty()) {
            str2 = path;
        }
        map.put("domain", str3);
        map.put("path", str2);
        return map;
    }
}
