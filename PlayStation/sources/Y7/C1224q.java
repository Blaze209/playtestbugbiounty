package Y7;

import M7.C0858h;
import M7.C0860j;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: Y7.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public class C1224q extends N7.a {
    public static final Parcelable.Creator<C1224q> CREATOR = new Q();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final String f11243A;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f11244q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f11245u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final byte[] f11246v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final C1215h f11247w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final C1214g f11248x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final C1216i f11249y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final C1212e f11250z;

    C1224q(String str, String str2, byte[] bArr, C1215h c1215h, C1214g c1214g, C1216i c1216i, C1212e c1212e, String str3) {
        boolean z10 = true;
        if ((c1215h == null || c1214g != null || c1216i != null) && ((c1215h != null || c1214g == null || c1216i != null) && (c1215h != null || c1214g != null || c1216i == null))) {
            z10 = false;
        }
        C0860j.a(z10);
        this.f11244q = str;
        this.f11245u = str2;
        this.f11246v = bArr;
        this.f11247w = c1215h;
        this.f11248x = c1214g;
        this.f11249y = c1216i;
        this.f11250z = c1212e;
        this.f11243A = str3;
    }

    public static C1224q i(byte[] bArr) {
        return (C1224q) N7.e.a(bArr, CREATOR);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C1224q)) {
            return false;
        }
        C1224q c1224q = (C1224q) obj;
        return C0858h.b(this.f11244q, c1224q.f11244q) && C0858h.b(this.f11245u, c1224q.f11245u) && Arrays.equals(this.f11246v, c1224q.f11246v) && C0858h.b(this.f11247w, c1224q.f11247w) && C0858h.b(this.f11248x, c1224q.f11248x) && C0858h.b(this.f11249y, c1224q.f11249y) && C0858h.b(this.f11250z, c1224q.f11250z) && C0858h.b(this.f11243A, c1224q.f11243A);
    }

    public int hashCode() {
        return C0858h.c(this.f11244q, this.f11245u, this.f11246v, this.f11248x, this.f11247w, this.f11249y, this.f11250z, this.f11243A);
    }

    public String p() {
        return this.f11243A;
    }

    public C1212e r() {
        return this.f11250z;
    }

    public String s() {
        return this.f11244q;
    }

    public byte[] t() {
        return this.f11246v;
    }

    public AbstractC1217j w() {
        C1215h c1215h = this.f11247w;
        if (c1215h != null) {
            return c1215h;
        }
        C1214g c1214g = this.f11248x;
        if (c1214g != null) {
            return c1214g;
        }
        C1216i c1216i = this.f11249y;
        if (c1216i != null) {
            return c1216i;
        }
        throw new IllegalStateException("No response set.");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.s(parcel, 1, s(), false);
        N7.c.s(parcel, 2, x(), false);
        N7.c.f(parcel, 3, t(), false);
        N7.c.q(parcel, 4, this.f11247w, i10, false);
        N7.c.q(parcel, 5, this.f11248x, i10, false);
        N7.c.q(parcel, 6, this.f11249y, i10, false);
        N7.c.q(parcel, 7, r(), i10, false);
        N7.c.s(parcel, 8, p(), false);
        N7.c.b(parcel, iA);
    }

    public String x() {
        return this.f11245u;
    }

    public String y() {
        JSONObject jSONObjectS;
        try {
            JSONObject jSONObject = new JSONObject();
            byte[] bArr = this.f11246v;
            if (bArr != null && bArr.length > 0) {
                jSONObject.put("rawId", T7.c.c(bArr));
            }
            String str = this.f11243A;
            if (str != null) {
                jSONObject.put("authenticatorAttachment", str);
            }
            String str2 = this.f11245u;
            if (str2 != null && this.f11249y == null) {
                jSONObject.put("type", str2);
            }
            String str3 = this.f11244q;
            if (str3 != null) {
                jSONObject.put("id", str3);
            }
            String str4 = "response";
            C1214g c1214g = this.f11248x;
            boolean z10 = true;
            if (c1214g != null) {
                jSONObjectS = c1214g.w();
            } else {
                C1215h c1215h = this.f11247w;
                if (c1215h != null) {
                    jSONObjectS = c1215h.t();
                } else {
                    C1216i c1216i = this.f11249y;
                    z10 = false;
                    if (c1216i != null) {
                        jSONObjectS = c1216i.s();
                        str4 = "error";
                    } else {
                        jSONObjectS = null;
                    }
                }
            }
            if (jSONObjectS != null) {
                jSONObject.put(str4, jSONObjectS);
            }
            C1212e c1212e = this.f11250z;
            if (c1212e != null) {
                jSONObject.put("clientExtensionResults", c1212e.r());
            } else if (z10) {
                jSONObject.put("clientExtensionResults", new JSONObject());
            }
            return jSONObject.toString();
        } catch (JSONException e10) {
            throw new RuntimeException("Error encoding PublicKeyCredential to JSON object", e10);
        }
    }
}
