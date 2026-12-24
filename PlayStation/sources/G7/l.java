package G7;

import M7.C0858h;
import M7.C0860j;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class l extends N7.a {
    public static final Parcelable.Creator<l> CREATOR = new A();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f3305q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f3306u;

    public l(String str, String str2) {
        this.f3305q = C0860j.g(((String) C0860j.m(str, "Account identifier cannot be null")).trim(), "Account identifier cannot be empty");
        this.f3306u = C0860j.f(str2);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return C0858h.b(this.f3305q, lVar.f3305q) && C0858h.b(this.f3306u, lVar.f3306u);
    }

    public int hashCode() {
        return C0858h.c(this.f3305q, this.f3306u);
    }

    public String i() {
        return this.f3305q;
    }

    public String p() {
        return this.f3306u;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.s(parcel, 1, i(), false);
        N7.c.s(parcel, 2, p(), false);
        N7.c.b(parcel, iA);
    }
}
