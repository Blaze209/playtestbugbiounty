package T1;

import Z0.G;
import Z0.H;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import java.util.Map;
import p037c1.C1774a;
import p037c1.S;
import p037c1.r;

/* JADX INFO: compiled from: IcyHeaders.java */
/* JADX INFO: loaded from: classes.dex */
public final class b implements H.b {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f8484q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final String f8485u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final String f8486v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final String f8487w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f8488x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f8489y;

    /* JADX INFO: compiled from: IcyHeaders.java */
    class a implements Parcelable.Creator<b> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b[] newArray(int i10) {
            return new b[i10];
        }
    }

    public b(int i10, String str, String str2, String str3, boolean z10, int i11) {
        C1774a.a(i11 == -1 || i11 > 0);
        this.f8484q = i10;
        this.f8485u = str;
        this.f8486v = str2;
        this.f8487w = str3;
        this.f8488x = z10;
        this.f8489y = i11;
    }

    public static b a(Map<String, List<String>> map) {
        boolean z10;
        int i10;
        String str;
        String str2;
        String str3;
        boolean zEquals;
        int i11;
        List<String> list = map.get("icy-br");
        boolean z11 = true;
        int i12 = -1;
        if (list != null) {
            String str4 = list.get(0);
            try {
                i11 = Integer.parseInt(str4) * 1000;
                if (i11 > 0) {
                    z10 = true;
                } else {
                    try {
                        r.i("IcyHeaders", "Invalid bitrate: " + str4);
                        z10 = false;
                        i11 = -1;
                    } catch (NumberFormatException unused) {
                        r.i("IcyHeaders", "Invalid bitrate header: " + str4);
                        z10 = false;
                    }
                }
            } catch (NumberFormatException unused2) {
                i11 = -1;
            }
            i10 = i11;
        } else {
            z10 = false;
            i10 = -1;
        }
        List<String> list2 = map.get("icy-genre");
        if (list2 != null) {
            str = list2.get(0);
            z10 = true;
        } else {
            str = null;
        }
        List<String> list3 = map.get("icy-name");
        if (list3 != null) {
            str2 = list3.get(0);
            z10 = true;
        } else {
            str2 = null;
        }
        List<String> list4 = map.get("icy-url");
        if (list4 != null) {
            str3 = list4.get(0);
            z10 = true;
        } else {
            str3 = null;
        }
        List<String> list5 = map.get("icy-pub");
        if (list5 != null) {
            zEquals = list5.get(0).equals("1");
            z10 = true;
        } else {
            zEquals = false;
        }
        List<String> list6 = map.get("icy-metaint");
        if (list6 != null) {
            String str5 = list6.get(0);
            try {
                int i13 = Integer.parseInt(str5);
                if (i13 > 0) {
                    i12 = i13;
                } else {
                    try {
                        r.i("IcyHeaders", "Invalid metadata interval: " + str5);
                        z11 = z10;
                    } catch (NumberFormatException unused3) {
                        i12 = i13;
                        r.i("IcyHeaders", "Invalid metadata interval: " + str5);
                    }
                }
                z10 = z11;
            } catch (NumberFormatException unused4) {
            }
        }
        if (z10) {
            return new b(i10, str, str2, str3, zEquals, i12);
        }
        return null;
    }

    @Override // Z0.H.b
    public void d(G.b bVar) {
        String str = this.f8486v;
        if (str != null) {
            bVar.m0(str);
        }
        String str2 = this.f8485u;
        if (str2 != null) {
            bVar.b0(str2);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f8484q == bVar.f8484q && S.f(this.f8485u, bVar.f8485u) && S.f(this.f8486v, bVar.f8486v) && S.f(this.f8487w, bVar.f8487w) && this.f8488x == bVar.f8488x && this.f8489y == bVar.f8489y;
    }

    public int hashCode() {
        int i10 = (527 + this.f8484q) * 31;
        String str = this.f8485u;
        int iHashCode = (i10 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f8486v;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f8487w;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f8488x ? 1 : 0)) * 31) + this.f8489y;
    }

    public String toString() {
        return "IcyHeaders: name=\"" + this.f8486v + "\", genre=\"" + this.f8485u + "\", bitrate=" + this.f8484q + ", metadataInterval=" + this.f8489y;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f8484q);
        parcel.writeString(this.f8485u);
        parcel.writeString(this.f8486v);
        parcel.writeString(this.f8487w);
        S.N1(parcel, this.f8488x);
        parcel.writeInt(this.f8489y);
    }

    b(Parcel parcel) {
        this.f8484q = parcel.readInt();
        this.f8485u = parcel.readString();
        this.f8486v = parcel.readString();
        this.f8487w = parcel.readString();
        this.f8488x = S.n1(parcel);
        this.f8489y = parcel.readInt();
    }
}
