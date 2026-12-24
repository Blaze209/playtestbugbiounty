package p221o1;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p037c1.S;
import p037c1.r;

/* JADX INFO: renamed from: o1.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ClearKeyUtil.java */
/* JADX INFO: loaded from: classes.dex */
final class C3040a {
    public static byte[] a(byte[] bArr) {
        return S.f22447a >= 27 ? bArr : S.C0(c(S.L(bArr)));
    }

    public static byte[] b(byte[] bArr) {
        if (S.f22447a >= 27) {
            return bArr;
        }
        try {
            JSONObject jSONObject = new JSONObject(S.L(bArr));
            StringBuilder sb2 = new StringBuilder("{\"keys\":[");
            JSONArray jSONArray = jSONObject.getJSONArray("keys");
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                if (i10 != 0) {
                    sb2.append(",");
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                sb2.append("{\"k\":\"");
                sb2.append(d(jSONObject2.getString("k")));
                sb2.append("\",\"kid\":\"");
                sb2.append(d(jSONObject2.getString("kid")));
                sb2.append("\",\"kty\":\"");
                sb2.append(jSONObject2.getString("kty"));
                sb2.append("\"}");
            }
            sb2.append("]}");
            return S.C0(sb2.toString());
        } catch (JSONException e10) {
            r.e("ClearKeyUtil", "Failed to adjust response data: " + S.L(bArr), e10);
            return bArr;
        }
    }

    private static String c(String str) {
        return str.replace('+', '-').replace('/', '_');
    }

    private static String d(String str) {
        return str.replace('-', '+').replace('_', '/');
    }
}
