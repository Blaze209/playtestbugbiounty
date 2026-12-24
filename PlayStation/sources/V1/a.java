package V1;

import W8.h;
import Z0.H;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: MotionPhotoMetadata.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements H.b {
    public static final Parcelable.Creator<a> CREATOR = new C0137a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final long f9672q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final long f9673u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final long f9674v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final long f9675w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final long f9676x;

    /* JADX INFO: renamed from: V1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MotionPhotoMetadata.java */
    class C0137a implements Parcelable.Creator<a> {
        C0137a() {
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

    /* synthetic */ a(Parcel parcel, C0137a c0137a) {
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
        return this.f9672q == aVar.f9672q && this.f9673u == aVar.f9673u && this.f9674v == aVar.f9674v && this.f9675w == aVar.f9675w && this.f9676x == aVar.f9676x;
    }

    public int hashCode() {
        return ((((((((527 + h.a(this.f9672q)) * 31) + h.a(this.f9673u)) * 31) + h.a(this.f9674v)) * 31) + h.a(this.f9675w)) * 31) + h.a(this.f9676x);
    }

    public String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.f9672q + ", photoSize=" + this.f9673u + ", photoPresentationTimestampUs=" + this.f9674v + ", videoStartPosition=" + this.f9675w + ", videoSize=" + this.f9676x;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.f9672q);
        parcel.writeLong(this.f9673u);
        parcel.writeLong(this.f9674v);
        parcel.writeLong(this.f9675w);
        parcel.writeLong(this.f9676x);
    }

    public a(long j10, long j11, long j12, long j13, long j14) {
        this.f9672q = j10;
        this.f9673u = j11;
        this.f9674v = j12;
        this.f9675w = j13;
        this.f9676x = j14;
    }

    private a(Parcel parcel) {
        this.f9672q = parcel.readLong();
        this.f9673u = parcel.readLong();
        this.f9674v = parcel.readLong();
        this.f9675w = parcel.readLong();
        this.f9676x = parcel.readLong();
    }
}
