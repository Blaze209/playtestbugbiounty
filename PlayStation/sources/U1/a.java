package U1;

import Z0.G;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p037c1.S;

/* JADX INFO: compiled from: ApicFrame.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends i {
    public static final Parcelable.Creator<a> CREATOR = new C0132a();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final String f9358u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final String f9359v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f9360w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final byte[] f9361x;

    /* JADX INFO: renamed from: U1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ApicFrame.java */
    class C0132a implements Parcelable.Creator<a> {
        C0132a() {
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

    public a(String str, String str2, int i10, byte[] bArr) {
        super("APIC");
        this.f9358u = str;
        this.f9359v = str2;
        this.f9360w = i10;
        this.f9361x = bArr;
    }

    @Override // Z0.H.b
    public void d(G.b bVar) {
        bVar.J(this.f9361x, this.f9360w);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return this.f9360w == aVar.f9360w && S.f(this.f9358u, aVar.f9358u) && S.f(this.f9359v, aVar.f9359v) && Arrays.equals(this.f9361x, aVar.f9361x);
    }

    public int hashCode() {
        int i10 = (527 + this.f9360w) * 31;
        String str = this.f9358u;
        int iHashCode = (i10 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f9359v;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.f9361x);
    }

    @Override // U1.i
    public String toString() {
        return this.f9386q + ": mimeType=" + this.f9358u + ", description=" + this.f9359v;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f9358u);
        parcel.writeString(this.f9359v);
        parcel.writeInt(this.f9360w);
        parcel.writeByteArray(this.f9361x);
    }

    a(Parcel parcel) {
        super("APIC");
        this.f9358u = (String) S.l(parcel.readString());
        this.f9359v = parcel.readString();
        this.f9360w = parcel.readInt();
        this.f9361x = (byte[]) S.l(parcel.createByteArray());
    }
}
