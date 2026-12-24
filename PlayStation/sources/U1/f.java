package U1;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p037c1.S;

/* JADX INFO: compiled from: GeobFrame.java */
/* JADX INFO: loaded from: classes.dex */
public final class f extends i {
    public static final Parcelable.Creator<f> CREATOR = new a();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final String f9377u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final String f9378v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final String f9379w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final byte[] f9380x;

    /* JADX INFO: compiled from: GeobFrame.java */
    class a implements Parcelable.Creator<f> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public f createFromParcel(Parcel parcel) {
            return new f(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public f[] newArray(int i10) {
            return new f[i10];
        }
    }

    public f(String str, String str2, String str3, byte[] bArr) {
        super("GEOB");
        this.f9377u = str;
        this.f9378v = str2;
        this.f9379w = str3;
        this.f9380x = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        return S.f(this.f9377u, fVar.f9377u) && S.f(this.f9378v, fVar.f9378v) && S.f(this.f9379w, fVar.f9379w) && Arrays.equals(this.f9380x, fVar.f9380x);
    }

    public int hashCode() {
        String str = this.f9377u;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f9378v;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f9379w;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + Arrays.hashCode(this.f9380x);
    }

    @Override // U1.i
    public String toString() {
        return this.f9386q + ": mimeType=" + this.f9377u + ", filename=" + this.f9378v + ", description=" + this.f9379w;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f9377u);
        parcel.writeString(this.f9378v);
        parcel.writeString(this.f9379w);
        parcel.writeByteArray(this.f9380x);
    }

    f(Parcel parcel) {
        super("GEOB");
        this.f9377u = (String) S.l(parcel.readString());
        this.f9378v = (String) S.l(parcel.readString());
        this.f9379w = (String) S.l(parcel.readString());
        this.f9380x = (byte[]) S.l(parcel.createByteArray());
    }
}
