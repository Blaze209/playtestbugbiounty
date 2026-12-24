package Y7;

import M7.C0858h;
import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: Y7.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public class C1213f extends N7.a {
    public static final Parcelable.Creator<C1213f> CREATOR = new j0();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f11193q;

    public C1213f(boolean z10) {
        this.f11193q = z10;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C1213f) && this.f11193q == ((C1213f) obj).f11193q;
    }

    public int hashCode() {
        return C0858h.c(Boolean.valueOf(this.f11193q));
    }

    public boolean i() {
        return this.f11193q;
    }

    public final JSONObject p() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("rk", this.f11193q);
            return jSONObject;
        } catch (JSONException e10) {
            throw new RuntimeException("Error encoding AuthenticationExtensionsCredPropsOutputs to JSON object", e10);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.c(parcel, 1, i());
        N7.c.b(parcel, iA);
    }
}
