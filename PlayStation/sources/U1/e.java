package U1;

import android.os.Parcel;
import android.os.Parcelable;
import p037c1.S;

/* JADX INFO: compiled from: CommentFrame.java */
/* JADX INFO: loaded from: classes.dex */
public final class e extends i {
    public static final Parcelable.Creator<e> CREATOR = new a();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final String f9374u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final String f9375v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final String f9376w;

    /* JADX INFO: compiled from: CommentFrame.java */
    class a implements Parcelable.Creator<e> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e createFromParcel(Parcel parcel) {
            return new e(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public e[] newArray(int i10) {
            return new e[i10];
        }
    }

    public e(String str, String str2, String str3) {
        super("COMM");
        this.f9374u = str;
        this.f9375v = str2;
        this.f9376w = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        return S.f(this.f9375v, eVar.f9375v) && S.f(this.f9374u, eVar.f9374u) && S.f(this.f9376w, eVar.f9376w);
    }

    public int hashCode() {
        String str = this.f9374u;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f9375v;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f9376w;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // U1.i
    public String toString() {
        return this.f9386q + ": language=" + this.f9374u + ", description=" + this.f9375v + ", text=" + this.f9376w;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f9386q);
        parcel.writeString(this.f9374u);
        parcel.writeString(this.f9376w);
    }

    e(Parcel parcel) {
        super("COMM");
        this.f9374u = (String) S.l(parcel.readString());
        this.f9375v = (String) S.l(parcel.readString());
        this.f9376w = (String) S.l(parcel.readString());
    }
}
