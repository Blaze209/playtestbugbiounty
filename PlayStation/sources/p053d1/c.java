package p053d1;

import W8.h;
import Z0.H;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: Mp4TimestampData.java */
/* JADX INFO: loaded from: classes.dex */
public final class c implements H.b {
    public static final Parcelable.Creator<c> CREATOR = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final long f30725q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final long f30726u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final long f30727v;

    /* JADX INFO: compiled from: Mp4TimestampData.java */
    class a implements Parcelable.Creator<c> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c createFromParcel(Parcel parcel) {
            return new c(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public c[] newArray(int i10) {
            return new c[i10];
        }
    }

    /* synthetic */ c(Parcel parcel, a aVar) {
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
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f30725q == cVar.f30725q && this.f30726u == cVar.f30726u && this.f30727v == cVar.f30727v;
    }

    public int hashCode() {
        return ((((527 + h.a(this.f30725q)) * 31) + h.a(this.f30726u)) * 31) + h.a(this.f30727v);
    }

    public String toString() {
        return "Mp4Timestamp: creation time=" + this.f30725q + ", modification time=" + this.f30726u + ", timescale=" + this.f30727v;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.f30725q);
        parcel.writeLong(this.f30726u);
        parcel.writeLong(this.f30727v);
    }

    public c(long j10, long j11, long j12) {
        this.f30725q = j10;
        this.f30726u = j11;
        this.f30727v = j12;
    }

    private c(Parcel parcel) {
        this.f30725q = parcel.readLong();
        this.f30726u = parcel.readLong();
        this.f30727v = parcel.readLong();
    }
}
