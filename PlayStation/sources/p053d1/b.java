package p053d1;

import W8.c;
import Z0.H;
import android.os.Parcel;
import android.os.Parcelable;
import p037c1.C1774a;

/* JADX INFO: compiled from: Mp4LocationData.java */
/* JADX INFO: loaded from: classes.dex */
public final class b implements H.b {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float f30723q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final float f30724u;

    /* JADX INFO: compiled from: Mp4LocationData.java */
    class a implements Parcelable.Creator<b> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b createFromParcel(Parcel parcel) {
            return new b(parcel, (a) null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b[] newArray(int i10) {
            return new b[i10];
        }
    }

    /* synthetic */ b(Parcel parcel, a aVar) {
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
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f30723q == bVar.f30723q && this.f30724u == bVar.f30724u;
    }

    public int hashCode() {
        return ((527 + c.a(this.f30723q)) * 31) + c.a(this.f30724u);
    }

    public String toString() {
        return "xyz: latitude=" + this.f30723q + ", longitude=" + this.f30724u;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeFloat(this.f30723q);
        parcel.writeFloat(this.f30724u);
    }

    public b(float f10, float f11) {
        C1774a.b(f10 >= -90.0f && f10 <= 90.0f && f11 >= -180.0f && f11 <= 180.0f, "Invalid latitude or longitude");
        this.f30723q = f10;
        this.f30724u = f11;
    }

    private b(Parcel parcel) {
        this.f30723q = parcel.readFloat();
        this.f30724u = parcel.readFloat();
    }
}
