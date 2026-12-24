package Y7;

import M7.C0858h;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class m0 extends N7.a {
    public static final Parcelable.Creator<m0> CREATOR = new n0();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f11225q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final byte[] f11226u;

    public m0(boolean z10, byte[] bArr) {
        this.f11225q = z10;
        this.f11226u = bArr;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        return this.f11225q == m0Var.f11225q && Arrays.equals(this.f11226u, m0Var.f11226u);
    }

    public final int hashCode() {
        return C0858h.c(Boolean.valueOf(this.f11225q), this.f11226u);
    }

    public final JSONObject i() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enabled", this.f11225q);
            JSONObject jSONObject2 = new JSONObject();
            byte[] bArr = this.f11226u;
            if (bArr != null) {
                jSONObject2.put("first", Base64.encodeToString(Arrays.copyOfRange(bArr, 0, 31), 11));
                byte[] bArr2 = this.f11226u;
                if (bArr2.length == 64) {
                    jSONObject2.put("second", Base64.encodeToString(Arrays.copyOfRange(bArr2, 32, 64), 11));
                }
            }
            jSONObject.put("results", jSONObject2);
            return jSONObject;
        } catch (JSONException e10) {
            throw new RuntimeException("Error encoding AuthenticationExtensionsPrfOutputs to JSON object", e10);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.c(parcel, 1, this.f11225q);
        N7.c.f(parcel, 2, this.f11226u, false);
        N7.c.b(parcel, iA);
    }
}
