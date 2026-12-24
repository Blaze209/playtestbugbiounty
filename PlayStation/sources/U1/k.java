package U1;

import android.os.Parcel;
import android.os.Parcelable;
import p037c1.S;

/* JADX INFO: compiled from: InternalFrame.java */
/* JADX INFO: loaded from: classes.dex */
public final class k extends i {
    public static final Parcelable.Creator<k> CREATOR = new a();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final String f9388u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final String f9389v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final String f9390w;

    /* JADX INFO: compiled from: InternalFrame.java */
    class a implements Parcelable.Creator<k> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public k createFromParcel(Parcel parcel) {
            return new k(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public k[] newArray(int i10) {
            return new k[i10];
        }
    }

    public k(String str, String str2, String str3) {
        super("----");
        this.f9388u = str;
        this.f9389v = str2;
        this.f9390w = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k.class != obj.getClass()) {
            return false;
        }
        k kVar = (k) obj;
        return S.f(this.f9389v, kVar.f9389v) && S.f(this.f9388u, kVar.f9388u) && S.f(this.f9390w, kVar.f9390w);
    }

    public int hashCode() {
        String str = this.f9388u;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f9389v;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f9390w;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // U1.i
    public String toString() {
        return this.f9386q + ": domain=" + this.f9388u + ", description=" + this.f9389v;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f9386q);
        parcel.writeString(this.f9388u);
        parcel.writeString(this.f9390w);
    }

    k(Parcel parcel) {
        super("----");
        this.f9388u = (String) S.l(parcel.readString());
        this.f9389v = (String) S.l(parcel.readString());
        this.f9390w = (String) S.l(parcel.readString());
    }
}
