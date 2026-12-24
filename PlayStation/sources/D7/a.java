package D7;

import M7.C0858h;
import M7.C0860j;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
/* JADX INFO: loaded from: classes2.dex */
public class a extends N7.a {
    public static final Parcelable.Creator<a> CREATOR = new c();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f1611q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final long f1612u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final String f1613v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final int f1614w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final int f1615x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final String f1616y;

    a(int i10, long j10, String str, int i11, int i12, String str2) {
        this.f1611q = i10;
        this.f1612u = j10;
        this.f1613v = (String) C0860j.l(str);
        this.f1614w = i11;
        this.f1615x = i12;
        this.f1616y = str2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        a aVar = (a) obj;
        return this.f1611q == aVar.f1611q && this.f1612u == aVar.f1612u && C0858h.b(this.f1613v, aVar.f1613v) && this.f1614w == aVar.f1614w && this.f1615x == aVar.f1615x && C0858h.b(this.f1616y, aVar.f1616y);
    }

    public int hashCode() {
        return C0858h.c(Integer.valueOf(this.f1611q), Long.valueOf(this.f1612u), this.f1613v, Integer.valueOf(this.f1614w), Integer.valueOf(this.f1615x), this.f1616y);
    }

    public String toString() {
        String str;
        int i10 = this.f1614w;
        if (i10 == 1) {
            str = "ADDED";
        } else if (i10 == 2) {
            str = "REMOVED";
        } else if (i10 != 3) {
            str = i10 != 4 ? "UNKNOWN" : "RENAMED_TO";
        } else {
            str = "RENAMED_FROM";
        }
        return "AccountChangeEvent {accountName = " + this.f1613v + ", changeType = " + str + ", changeData = " + this.f1616y + ", eventIndex = " + this.f1615x + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.k(parcel, 1, this.f1611q);
        N7.c.n(parcel, 2, this.f1612u);
        N7.c.s(parcel, 3, this.f1613v, false);
        N7.c.k(parcel, 4, this.f1614w);
        N7.c.k(parcel, 5, this.f1615x);
        N7.c.s(parcel, 6, this.f1616y, false);
        N7.c.b(parcel, iA);
    }
}
