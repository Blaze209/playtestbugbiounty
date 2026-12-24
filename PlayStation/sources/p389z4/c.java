package p389z4;

import android.text.format.DateFormat;
import java.io.Serializable;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p359x4.d;

/* JADX INFO: compiled from: PinningFailureReport.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements Serializable {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final boolean f50626A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final boolean f50627B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final List<String> f50628C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final List<String> f50629D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final Date f50630E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final Set<d> f50631F;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f50632q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f50633u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final String f50634v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final p374y4.d f50635w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final String f50636x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final int f50637y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final String f50638z;

    c(String str, String str2, String str3, String str4, int i10, String str5, boolean z10, boolean z11, List<String> list, List<String> list2, Date date, Set<d> set, p374y4.d dVar) {
        this.f50632q = str;
        this.f50633u = str2;
        this.f50634v = str3;
        this.f50636x = str4;
        this.f50637y = i10;
        this.f50638z = str5;
        this.f50626A = z10;
        this.f50627B = z11;
        this.f50628C = list;
        this.f50629D = list2;
        this.f50630E = date;
        this.f50631F = set;
        this.f50635w = dVar;
    }

    public String a() {
        return this.f50638z;
    }

    public String b() {
        return this.f50636x;
    }

    int c() {
        return this.f50637y;
    }

    List<String> d() {
        return this.f50629D;
    }

    public p374y4.d e() {
        return this.f50635w;
    }

    JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("app-bundle-id", this.f50632q);
            jSONObject.put("app-version", String.valueOf(this.f50633u));
            jSONObject.put("app-vendor-id", this.f50634v);
            jSONObject.put("app-platform", "ANDROID");
            jSONObject.put("trustkit-version", "1.1.3");
            jSONObject.put("hostname", this.f50636x);
            jSONObject.put("port", this.f50637y);
            jSONObject.put("noted-hostname", this.f50638z);
            jSONObject.put("include-subdomains", this.f50626A);
            jSONObject.put("enforce-pinning", this.f50627B);
            jSONObject.put("validation-result", this.f50635w.ordinal());
            jSONObject.put("date-time", DateFormat.format("yyyy-MM-dd'T'HH:mm:ssZ", this.f50630E));
            JSONArray jSONArray = new JSONArray();
            Iterator<String> it = this.f50629D.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
            jSONObject.put("validated-certificate-chain", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            Iterator<String> it2 = this.f50628C.iterator();
            while (it2.hasNext()) {
                jSONArray2.put(it2.next());
            }
            jSONObject.put("served-certificate-chain", jSONArray2);
            JSONArray jSONArray3 = new JSONArray();
            Iterator<d> it3 = this.f50631F.iterator();
            while (it3.hasNext()) {
                jSONArray3.put("pin-sha256=\"" + it3.next().toString() + "\"");
            }
            jSONObject.put("known-pins", jSONArray3);
            return jSONObject;
        } catch (JSONException unused) {
            throw new IllegalStateException("JSON error for report: " + toString());
        }
    }

    public String toString() {
        try {
            return f().toString(2);
        } catch (JSONException unused) {
            return f().toString();
        }
    }
}
