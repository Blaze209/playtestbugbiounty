package S1;

import S8.d;
import Z0.G;
import Z0.H;
import Z0.I;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p037c1.C;
import p037c1.S;

/* JADX INFO: compiled from: PictureFrame.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements H.b {
    public static final Parcelable.Creator<a> CREATOR = new C0112a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final byte[] f7870A;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f7871q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final String f7872u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final String f7873v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f7874w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f7875x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f7876y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f7877z;

    /* JADX INFO: renamed from: S1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PictureFrame.java */
    class C0112a implements Parcelable.Creator<a> {
        C0112a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i10) {
            return new a[i10];
        }
    }

    public a(int i10, String str, String str2, int i11, int i12, int i13, int i14, byte[] bArr) {
        this.f7871q = i10;
        this.f7872u = str;
        this.f7873v = str2;
        this.f7874w = i11;
        this.f7875x = i12;
        this.f7876y = i13;
        this.f7877z = i14;
        this.f7870A = bArr;
    }

    public static a a(C c10) {
        int iQ = c10.q();
        String strT = I.t(c10.F(c10.q(), d.f7949a));
        String strE = c10.E(c10.q());
        int iQ2 = c10.q();
        int iQ3 = c10.q();
        int iQ4 = c10.q();
        int iQ5 = c10.q();
        int iQ6 = c10.q();
        byte[] bArr = new byte[iQ6];
        c10.l(bArr, 0, iQ6);
        return new a(iQ, strT, strE, iQ2, iQ3, iQ4, iQ5, bArr);
    }

    @Override // Z0.H.b
    public void d(G.b bVar) {
        bVar.J(this.f7870A, this.f7871q);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return this.f7871q == aVar.f7871q && this.f7872u.equals(aVar.f7872u) && this.f7873v.equals(aVar.f7873v) && this.f7874w == aVar.f7874w && this.f7875x == aVar.f7875x && this.f7876y == aVar.f7876y && this.f7877z == aVar.f7877z && Arrays.equals(this.f7870A, aVar.f7870A);
    }

    public int hashCode() {
        return ((((((((((((((527 + this.f7871q) * 31) + this.f7872u.hashCode()) * 31) + this.f7873v.hashCode()) * 31) + this.f7874w) * 31) + this.f7875x) * 31) + this.f7876y) * 31) + this.f7877z) * 31) + Arrays.hashCode(this.f7870A);
    }

    public String toString() {
        return "Picture: mimeType=" + this.f7872u + ", description=" + this.f7873v;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f7871q);
        parcel.writeString(this.f7872u);
        parcel.writeString(this.f7873v);
        parcel.writeInt(this.f7874w);
        parcel.writeInt(this.f7875x);
        parcel.writeInt(this.f7876y);
        parcel.writeInt(this.f7877z);
        parcel.writeByteArray(this.f7870A);
    }

    a(Parcel parcel) {
        this.f7871q = parcel.readInt();
        this.f7872u = (String) S.l(parcel.readString());
        this.f7873v = (String) S.l(parcel.readString());
        this.f7874w = parcel.readInt();
        this.f7875x = parcel.readInt();
        this.f7876y = parcel.readInt();
        this.f7877z = parcel.readInt();
        this.f7870A = (byte[]) S.l(parcel.createByteArray());
    }
}
