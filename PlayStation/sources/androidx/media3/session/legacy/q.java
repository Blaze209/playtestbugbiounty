package androidx.media3.session.legacy;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: ParcelableVolumeInfo.java */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class q implements Parcelable {
    public static final Parcelable.Creator<q> CREATOR = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f19583q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f19584u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f19585v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f19586w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f19587x;

    /* JADX INFO: compiled from: ParcelableVolumeInfo.java */
    class a implements Parcelable.Creator<q> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public q createFromParcel(Parcel parcel) {
            return new q(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public q[] newArray(int i10) {
            return new q[i10];
        }
    }

    public q(int i10, int i11, int i12, int i13, int i14) {
        this.f19583q = i10;
        this.f19584u = i11;
        this.f19585v = i12;
        this.f19586w = i13;
        this.f19587x = i14;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f19583q);
        parcel.writeInt(this.f19585v);
        parcel.writeInt(this.f19586w);
        parcel.writeInt(this.f19587x);
        parcel.writeInt(this.f19584u);
    }

    public q(Parcel parcel) {
        this.f19583q = parcel.readInt();
        this.f19585v = parcel.readInt();
        this.f19586w = parcel.readInt();
        this.f19587x = parcel.readInt();
        this.f19584u = parcel.readInt();
    }
}
