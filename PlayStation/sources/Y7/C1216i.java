package Y7;

import M7.C0858h;
import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONException;
import org.json.JSONObject;
import p044c8.C1820n;
import p044c8.C1822o;

/* JADX INFO: renamed from: Y7.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public class C1216i extends AbstractC1217j {
    public static final Parcelable.Creator<C1216i> CREATOR = new q0();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final EnumC1221n f11203q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f11204u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f11205v;

    C1216i(int i10, String str, int i11) {
        try {
            this.f11203q = EnumC1221n.p(i10);
            this.f11204u = str;
            this.f11205v = i11;
        } catch (EnumC1221n.a e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C1216i)) {
            return false;
        }
        C1216i c1216i = (C1216i) obj;
        return C0858h.b(this.f11203q, c1216i.f11203q) && C0858h.b(this.f11204u, c1216i.f11204u) && C0858h.b(Integer.valueOf(this.f11205v), Integer.valueOf(c1216i.f11205v));
    }

    public int hashCode() {
        return C0858h.c(this.f11203q, this.f11204u, Integer.valueOf(this.f11205v));
    }

    public EnumC1221n i() {
        return this.f11203q;
    }

    public int p() {
        return this.f11203q.b();
    }

    public String r() {
        return this.f11204u;
    }

    public final JSONObject s() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", this.f11203q.b());
            String str = this.f11204u;
            if (str != null) {
                jSONObject.put("message", str);
            }
            return jSONObject;
        } catch (JSONException e10) {
            throw new RuntimeException("Error encoding AuthenticatorErrorResponse to JSON object", e10);
        }
    }

    public String toString() {
        C1820n c1820nA = C1822o.a(this);
        c1820nA.a("errorCode", this.f11203q.b());
        String str = this.f11204u;
        if (str != null) {
            c1820nA.b("errorMessage", str);
        }
        return c1820nA.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.k(parcel, 2, p());
        N7.c.s(parcel, 3, r(), false);
        N7.c.k(parcel, 4, this.f11205v);
        N7.c.b(parcel, iA);
    }
}
