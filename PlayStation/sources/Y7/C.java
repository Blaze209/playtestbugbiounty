package Y7;

import M7.C0858h;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public class C extends N7.a {
    public static final Parcelable.Creator<C> CREATOR = new e0();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List f11147q;

    C(List list) {
        this.f11147q = list;
    }

    public boolean equals(Object obj) {
        List list;
        if (!(obj instanceof C)) {
            return false;
        }
        C c10 = (C) obj;
        List list2 = this.f11147q;
        return (list2 == null && c10.f11147q == null) || (list2 != null && (list = c10.f11147q) != null && list2.containsAll(list) && c10.f11147q.containsAll(this.f11147q));
    }

    public int hashCode() {
        return C0858h.c(new HashSet(this.f11147q));
    }

    public List<D> i() {
        return this.f11147q;
    }

    public final JSONArray p() {
        try {
            JSONArray jSONArray = new JSONArray();
            if (this.f11147q != null) {
                for (int i10 = 0; i10 < this.f11147q.size(); i10++) {
                    D d10 = (D) this.f11147q.get(i10);
                    JSONArray jSONArray2 = new JSONArray();
                    jSONArray2.put((int) d10.p());
                    jSONArray2.put((int) d10.i());
                    jSONArray2.put((int) d10.p());
                    jSONArray.put(i10, jSONArray2);
                }
            }
            return jSONArray;
        } catch (JSONException e10) {
            throw new RuntimeException("Error encoding UvmEntries to JSON object", e10);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.w(parcel, 1, i(), false);
        N7.c.b(parcel, iA);
    }
}
