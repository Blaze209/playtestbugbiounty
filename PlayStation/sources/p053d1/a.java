package p053d1;

import W8.f;
import Z0.H;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p037c1.S;

/* JADX INFO: compiled from: MdtaMetadataEntry.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements H.b {
    public static final Parcelable.Creator<a> CREATOR = new C0374a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f30719q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final byte[] f30720u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f30721v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f30722w;

    /* JADX INFO: renamed from: d1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MdtaMetadataEntry.java */
    class C0374a implements Parcelable.Creator<a> {
        C0374a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i10) {
            return new a[i10];
        }
    }

    /* synthetic */ a(Parcel parcel, C0374a c0374a) {
        this(parcel);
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
        return this.f30719q.equals(aVar.f30719q) && Arrays.equals(this.f30720u, aVar.f30720u) && this.f30721v == aVar.f30721v && this.f30722w == aVar.f30722w;
    }

    public int hashCode() {
        return ((((((527 + this.f30719q.hashCode()) * 31) + Arrays.hashCode(this.f30720u)) * 31) + this.f30721v) * 31) + this.f30722w;
    }

    public String toString() {
        String strL;
        int i10 = this.f30722w;
        if (i10 == 1) {
            strL = S.L(this.f30720u);
        } else if (i10 != 23) {
            strL = i10 != 67 ? S.H1(this.f30720u) : String.valueOf(f.f(this.f30720u));
        } else {
            strL = String.valueOf(Float.intBitsToFloat(f.f(this.f30720u)));
        }
        return "mdta: key=" + this.f30719q + ", value=" + strL;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f30719q);
        parcel.writeByteArray(this.f30720u);
        parcel.writeInt(this.f30721v);
        parcel.writeInt(this.f30722w);
    }

    public a(String str, byte[] bArr, int i10, int i11) {
        this.f30719q = str;
        this.f30720u = bArr;
        this.f30721v = i10;
        this.f30722w = i11;
    }

    private a(Parcel parcel) {
        this.f30719q = (String) S.l(parcel.readString());
        this.f30720u = (byte[]) S.l(parcel.createByteArray());
        this.f30721v = parcel.readInt();
        this.f30722w = parcel.readInt();
    }
}
