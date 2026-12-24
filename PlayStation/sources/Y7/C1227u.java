package Y7;

import M7.C0858h;
import M7.C0860j;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: Y7.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public class C1227u extends N7.a {
    public static final Parcelable.Creator<C1227u> CREATOR = new U();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f11283q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f11284u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final String f11285v;

    public C1227u(String str, String str2, String str3) {
        this.f11283q = (String) C0860j.l(str);
        this.f11284u = (String) C0860j.l(str2);
        this.f11285v = str3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C1227u)) {
            return false;
        }
        C1227u c1227u = (C1227u) obj;
        return C0858h.b(this.f11283q, c1227u.f11283q) && C0858h.b(this.f11284u, c1227u.f11284u) && C0858h.b(this.f11285v, c1227u.f11285v);
    }

    public int hashCode() {
        return C0858h.c(this.f11283q, this.f11284u, this.f11285v);
    }

    public String i() {
        return this.f11285v;
    }

    public String p() {
        return this.f11283q;
    }

    public String r() {
        return this.f11284u;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.s(parcel, 2, p(), false);
        N7.c.s(parcel, 3, r(), false);
        N7.c.s(parcel, 4, i(), false);
        N7.c.b(parcel, iA);
    }
}
