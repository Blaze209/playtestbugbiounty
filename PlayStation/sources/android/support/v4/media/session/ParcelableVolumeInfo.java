package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class ParcelableVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableVolumeInfo> CREATOR = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f13616q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f13617u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f13618v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f13619w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f13620x;

    class a implements Parcelable.Creator<ParcelableVolumeInfo> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ParcelableVolumeInfo createFromParcel(Parcel parcel) {
            return new ParcelableVolumeInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ParcelableVolumeInfo[] newArray(int i10) {
            return new ParcelableVolumeInfo[i10];
        }
    }

    public ParcelableVolumeInfo(int i10, int i11, int i12, int i13, int i14) {
        this.f13616q = i10;
        this.f13617u = i11;
        this.f13618v = i12;
        this.f13619w = i13;
        this.f13620x = i14;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f13616q);
        parcel.writeInt(this.f13618v);
        parcel.writeInt(this.f13619w);
        parcel.writeInt(this.f13620x);
        parcel.writeInt(this.f13617u);
    }

    public ParcelableVolumeInfo(Parcel parcel) {
        this.f13616q = parcel.readInt();
        this.f13618v = parcel.readInt();
        this.f13619w = parcel.readInt();
        this.f13620x = parcel.readInt();
        this.f13617u = parcel.readInt();
    }
}
