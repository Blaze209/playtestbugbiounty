package android.support.v4.media;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class MediaBrowserCompat$MediaItem implements Parcelable {
    public static final Parcelable.Creator<MediaBrowserCompat$MediaItem> CREATOR = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f13536q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final MediaDescriptionCompat f13537u;

    class a implements Parcelable.Creator<MediaBrowserCompat$MediaItem> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MediaBrowserCompat$MediaItem createFromParcel(Parcel parcel) {
            return new MediaBrowserCompat$MediaItem(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MediaBrowserCompat$MediaItem[] newArray(int i10) {
            return new MediaBrowserCompat$MediaItem[i10];
        }
    }

    public MediaBrowserCompat$MediaItem(MediaDescriptionCompat mediaDescriptionCompat, int i10) {
        if (mediaDescriptionCompat == null) {
            throw new IllegalArgumentException("description cannot be null");
        }
        if (TextUtils.isEmpty(mediaDescriptionCompat.r())) {
            throw new IllegalArgumentException("description must have a non-empty media id");
        }
        this.f13536q = i10;
        this.f13537u = mediaDescriptionCompat;
    }

    public MediaDescriptionCompat a() {
        return this.f13537u;
    }

    public int b() {
        return this.f13536q;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "MediaItem{mFlags=" + this.f13536q + ", mDescription=" + this.f13537u + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f13536q);
        this.f13537u.writeToParcel(parcel, i10);
    }

    MediaBrowserCompat$MediaItem(Parcel parcel) {
        this.f13536q = parcel.readInt();
        this.f13537u = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
    }
}
