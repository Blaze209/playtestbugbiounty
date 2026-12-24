package Y7;

import M7.C0858h;
import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: Y7.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public class C1212e extends N7.a {
    public static final Parcelable.Creator<C1212e> CREATOR = new h0();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C f11189q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final k0 f11190u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final C1213f f11191v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final m0 f11192w;

    C1212e(C c10, k0 k0Var, C1213f c1213f, m0 m0Var) {
        this.f11189q = c10;
        this.f11190u = k0Var;
        this.f11191v = c1213f;
        this.f11192w = m0Var;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C1212e)) {
            return false;
        }
        C1212e c1212e = (C1212e) obj;
        return C0858h.b(this.f11189q, c1212e.f11189q) && C0858h.b(this.f11190u, c1212e.f11190u) && C0858h.b(this.f11191v, c1212e.f11191v) && C0858h.b(this.f11192w, c1212e.f11192w);
    }

    public int hashCode() {
        return C0858h.c(this.f11189q, this.f11190u, this.f11191v, this.f11192w);
    }

    public C1213f i() {
        return this.f11191v;
    }

    public C p() {
        return this.f11189q;
    }

    public final JSONObject r() {
        try {
            JSONObject jSONObject = new JSONObject();
            C1213f c1213f = this.f11191v;
            if (c1213f != null) {
                jSONObject.put("credProps", c1213f.p());
            }
            C c10 = this.f11189q;
            if (c10 != null) {
                jSONObject.put("uvm", c10.p());
            }
            m0 m0Var = this.f11192w;
            if (m0Var != null) {
                jSONObject.put("prf", m0Var.i());
            }
            return jSONObject;
        } catch (JSONException e10) {
            throw new RuntimeException("Error encoding AuthenticationExtensionsClientOutputs to JSON object", e10);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.q(parcel, 1, p(), i10, false);
        N7.c.q(parcel, 2, this.f11190u, i10, false);
        N7.c.q(parcel, 3, i(), i10, false);
        N7.c.q(parcel, 4, this.f11192w, i10, false);
        N7.c.b(parcel, iA);
    }
}
