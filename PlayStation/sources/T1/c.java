package T1;

import Z0.G;
import Z0.H;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p037c1.C1774a;

/* JADX INFO: compiled from: IcyInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class c implements H.b {
    public static final Parcelable.Creator<c> CREATOR = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final byte[] f8490q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final String f8491u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final String f8492v;

    /* JADX INFO: compiled from: IcyInfo.java */
    class a implements Parcelable.Creator<c> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c createFromParcel(Parcel parcel) {
            return new c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public c[] newArray(int i10) {
            return new c[i10];
        }
    }

    public c(byte[] bArr, String str, String str2) {
        this.f8490q = bArr;
        this.f8491u = str;
        this.f8492v = str2;
    }

    @Override // Z0.H.b
    public void d(G.b bVar) {
        String str = this.f8491u;
        if (str != null) {
            bVar.o0(str);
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
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f8490q, ((c) obj).f8490q);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f8490q);
    }

    public String toString() {
        return String.format("ICY: title=\"%s\", url=\"%s\", rawMetadata.length=\"%s\"", this.f8491u, this.f8492v, Integer.valueOf(this.f8490q.length));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeByteArray(this.f8490q);
        parcel.writeString(this.f8491u);
        parcel.writeString(this.f8492v);
    }

    c(Parcel parcel) {
        this.f8490q = (byte[]) C1774a.f(parcel.createByteArray());
        this.f8491u = parcel.readString();
        this.f8492v = parcel.readString();
    }
}
