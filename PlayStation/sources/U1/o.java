package U1;

import android.os.Parcel;
import android.os.Parcelable;
import p037c1.S;

/* JADX INFO: compiled from: UrlLinkFrame.java */
/* JADX INFO: loaded from: classes.dex */
public final class o extends i {
    public static final Parcelable.Creator<o> CREATOR = new a();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final String f9401u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final String f9402v;

    /* JADX INFO: compiled from: UrlLinkFrame.java */
    class a implements Parcelable.Creator<o> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public o createFromParcel(Parcel parcel) {
            return new o(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public o[] newArray(int i10) {
            return new o[i10];
        }
    }

    public o(String str, String str2, String str3) {
        super(str);
        this.f9401u = str2;
        this.f9402v = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o.class != obj.getClass()) {
            return false;
        }
        o oVar = (o) obj;
        return this.f9386q.equals(oVar.f9386q) && S.f(this.f9401u, oVar.f9401u) && S.f(this.f9402v, oVar.f9402v);
    }

    public int hashCode() {
        int iHashCode = (527 + this.f9386q.hashCode()) * 31;
        String str = this.f9401u;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f9402v;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // U1.i
    public String toString() {
        return this.f9386q + ": url=" + this.f9402v;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f9386q);
        parcel.writeString(this.f9401u);
        parcel.writeString(this.f9402v);
    }

    o(Parcel parcel) {
        super((String) S.l(parcel.readString()));
        this.f9401u = parcel.readString();
        this.f9402v = (String) S.l(parcel.readString());
    }
}
