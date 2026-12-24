package p187lc;

import android.annotation.SuppressLint;
import java.util.Collection;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: lc.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BranchLinkData.java */
/* JADX INFO: loaded from: classes2.dex */
class C2960i extends JSONObject {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Collection<String> f39451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f39452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f39453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f39454d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f39455e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f39456f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f39457g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private JSONObject f39458h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f39459i;

    public String a() {
        return this.f39452b;
    }

    public String b() {
        return this.f39457g;
    }

    public String c() {
        return this.f39454d;
    }

    public int d() {
        return this.f39459i;
    }

    public String e() {
        return this.f39455e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C2960i c2960i = (C2960i) obj;
        String str = this.f39452b;
        if (str == null) {
            if (c2960i.f39452b != null) {
                return false;
            }
        } else if (!str.equals(c2960i.f39452b)) {
            return false;
        }
        String str2 = this.f39454d;
        if (str2 == null) {
            if (c2960i.f39454d != null) {
                return false;
            }
        } else if (!str2.equals(c2960i.f39454d)) {
            return false;
        }
        String str3 = this.f39455e;
        if (str3 == null) {
            if (c2960i.f39455e != null) {
                return false;
            }
        } else if (!str3.equals(c2960i.f39455e)) {
            return false;
        }
        String str4 = this.f39456f;
        if (str4 == null) {
            if (c2960i.f39456f != null) {
                return false;
            }
        } else if (!str4.equals(c2960i.f39456f)) {
            return false;
        }
        String str5 = this.f39457g;
        if (str5 == null) {
            if (c2960i.f39457g != null) {
                return false;
            }
        } else if (!str5.equals(c2960i.f39457g)) {
            return false;
        }
        if (this.f39453c != c2960i.f39453c || this.f39459i != c2960i.f39459i) {
            return false;
        }
        Collection<String> collection = this.f39451a;
        if (collection != null) {
            String string = collection.toString();
            Collection<String> collection2 = c2960i.f39451a;
            if (!string.equals(collection2 != null ? collection2.toString() : null)) {
                return false;
            }
        } else if (c2960i.f39451a != null) {
            return false;
        }
        JSONObject jSONObject = this.f39458h;
        if (jSONObject != null) {
            String string2 = jSONObject.toString();
            JSONObject jSONObject2 = c2960i.f39458h;
            if (!string2.equals(jSONObject2 != null ? jSONObject2.toString() : null)) {
                return false;
            }
        } else if (c2960i.f39458h != null) {
            return false;
        }
        return true;
    }

    public JSONObject f() {
        return this.f39458h;
    }

    public String g() {
        return this.f39456f;
    }

    public Collection<String> h() {
        return this.f39451a;
    }

    @SuppressLint({"DefaultLocale"})
    public int hashCode() {
        int i10 = (this.f39453c + 19) * 19;
        String str = this.f39452b;
        int iHashCode = (i10 + (str == null ? 0 : str.toLowerCase().hashCode())) * 19;
        String str2 = this.f39454d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.toLowerCase().hashCode())) * 19;
        String str3 = this.f39455e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.toLowerCase().hashCode())) * 19;
        String str4 = this.f39456f;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.toLowerCase().hashCode())) * 19;
        String str5 = this.f39457g;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.toLowerCase().hashCode())) * 19;
        JSONObject jSONObject = this.f39458h;
        int iHashCode6 = ((iHashCode5 + (jSONObject != null ? jSONObject.toString().toLowerCase().hashCode() : 0)) * 19) + this.f39459i;
        Collection<String> collection = this.f39451a;
        if (collection != null) {
            Iterator<String> it = collection.iterator();
            while (it.hasNext()) {
                iHashCode6 = (iHashCode6 * 19) + it.next().toLowerCase().hashCode();
            }
        }
        return iHashCode6;
    }

    public int i() {
        return this.f39453c;
    }

    public void j(String str) throws JSONException {
        if (str != null) {
            this.f39452b = str;
            put(w.Alias.d(), str);
        }
    }

    public void k(String str) throws JSONException {
        if (str != null) {
            this.f39457g = str;
            put(w.Campaign.d(), str);
        }
    }

    public void l(String str) throws JSONException {
        if (str != null) {
            this.f39454d = str;
            put(w.Channel.d(), str);
        }
    }

    public void m(int i10) throws JSONException {
        if (i10 > 0) {
            this.f39459i = i10;
            put(w.Duration.d(), i10);
        }
    }

    public void n(String str) throws JSONException {
        if (str != null) {
            this.f39455e = str;
            put(w.Feature.d(), str);
        }
    }

    public void o(JSONObject jSONObject) throws JSONException {
        this.f39458h = jSONObject;
        put(w.Data.d(), jSONObject);
    }

    public void p() throws JSONException {
        put("source", v.URLSource.d());
    }

    public void q(String str) throws JSONException {
        if (str != null) {
            this.f39456f = str;
            put(w.Stage.d(), str);
        }
    }

    public void r(Collection<String> collection) throws JSONException {
        if (collection != null) {
            this.f39451a = collection;
            JSONArray jSONArray = new JSONArray();
            Iterator<String> it = collection.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
            put(w.Tags.d(), jSONArray);
        }
    }

    public void s(int i10) throws JSONException {
        if (i10 != 0) {
            this.f39453c = i10;
            put(w.Type.d(), i10);
        }
    }
}
