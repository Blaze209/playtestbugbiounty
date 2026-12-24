package V1;

import Z0.H;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: SmtaMetadataEntry.java */
/* JADX INFO: loaded from: classes.dex */
public final class d implements H.b {
    public static final Parcelable.Creator<d> CREATOR = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float f9682q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f9683u;

    /* JADX INFO: compiled from: SmtaMetadataEntry.java */
    class a implements Parcelable.Creator<d> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d createFromParcel(Parcel parcel) {
            return new d(parcel, (a) null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d[] newArray(int i10) {
            return new d[i10];
        }
    }

    /* synthetic */ d(Parcel parcel, a aVar) {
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
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        return this.f9682q == dVar.f9682q && this.f9683u == dVar.f9683u;
    }

    public int hashCode() {
        return ((527 + W8.c.a(this.f9682q)) * 31) + this.f9683u;
    }

    public String toString() {
        return "smta: captureFrameRate=" + this.f9682q + ", svcTemporalLayerCount=" + this.f9683u;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeFloat(this.f9682q);
        parcel.writeInt(this.f9683u);
    }

    public d(float f10, int i10) {
        this.f9682q = f10;
        this.f9683u = i10;
    }

    private d(Parcel parcel) {
        this.f9682q = parcel.readFloat();
        this.f9683u = parcel.readInt();
    }
}
