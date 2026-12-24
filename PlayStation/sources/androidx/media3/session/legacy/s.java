package androidx.media3.session.legacy;

import android.annotation.SuppressLint;
import android.media.Rating;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import app.notifee.core.event.BlockStateEvent;
import p037c1.C1774a;

/* JADX INFO: compiled from: RatingCompat.java */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class s implements Parcelable {
    public static final Parcelable.Creator<s> CREATOR = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f19620q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final float f19621u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Object f19622v;

    /* JADX INFO: compiled from: RatingCompat.java */
    class a implements Parcelable.Creator<s> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public s createFromParcel(Parcel parcel) {
            return new s(parcel.readInt(), parcel.readFloat());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public s[] newArray(int i10) {
            return new s[i10];
        }
    }

    s(int i10, float f10) {
        this.f19620q = i10;
        this.f19621u = f10;
    }

    @SuppressLint({"WrongConstant"})
    public static s a(Object obj) {
        s sVarZ = null;
        if (obj != null) {
            Rating rating = (Rating) obj;
            int ratingStyle = rating.getRatingStyle();
            if (rating.isRated()) {
                switch (ratingStyle) {
                    case 1:
                        sVarZ = t(rating.hasHeart());
                        break;
                    case 2:
                        sVarZ = y(rating.isThumbUp());
                        break;
                    case 3:
                    case 4:
                    case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                        sVarZ = x(ratingStyle, rating.getStarRating());
                        break;
                    case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                        sVarZ = w(rating.getPercentRating());
                        break;
                    default:
                        return null;
                }
            } else {
                sVarZ = z(ratingStyle);
            }
            ((s) C1774a.f(sVarZ)).f19622v = obj;
        }
        return sVarZ;
    }

    public static s t(boolean z10) {
        return new s(1, z10 ? 1.0f : 0.0f);
    }

    public static s w(float f10) {
        if (f10 >= 0.0f && f10 <= 100.0f) {
            return new s(6, f10);
        }
        Log.e("Rating", "Invalid percentage-based rating value");
        return null;
    }

    public static s x(int i10, float f10) {
        float f11;
        if (i10 == 3) {
            f11 = 3.0f;
        } else if (i10 == 4) {
            f11 = 4.0f;
        } else {
            if (i10 != 5) {
                Log.e("Rating", "Invalid rating style (" + i10 + ") for a star rating");
                return null;
            }
            f11 = 5.0f;
        }
        if (f10 >= 0.0f && f10 <= f11) {
            return new s(i10, f10);
        }
        Log.e("Rating", "Trying to set out of range star-based rating");
        return null;
    }

    public static s y(boolean z10) {
        return new s(2, z10 ? 1.0f : 0.0f);
    }

    public static s z(int i10) {
        switch (i10) {
            case 1:
            case 2:
            case 3:
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return new s(i10, -1.0f);
            default:
                return null;
        }
    }

    public float b() {
        if (this.f19620q == 6 && r()) {
            return this.f19621u;
        }
        return -1.0f;
    }

    public Object c() {
        if (this.f19622v == null) {
            if (r()) {
                int i10 = this.f19620q;
                switch (i10) {
                    case 1:
                        this.f19622v = Rating.newHeartRating(p());
                        break;
                    case 2:
                        this.f19622v = Rating.newThumbRating(s());
                        break;
                    case 3:
                    case 4:
                    case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                        this.f19622v = Rating.newStarRating(i10, i());
                        break;
                    case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                        this.f19622v = Rating.newPercentageRating(b());
                        break;
                    default:
                        return null;
                }
            } else {
                this.f19622v = Rating.newUnratedRating(this.f19620q);
            }
        }
        return this.f19622v;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return this.f19620q;
    }

    public int g() {
        return this.f19620q;
    }

    public float i() {
        int i10 = this.f19620q;
        if ((i10 == 3 || i10 == 4 || i10 == 5) && r()) {
            return this.f19621u;
        }
        return -1.0f;
    }

    public boolean p() {
        return this.f19620q == 1 && this.f19621u == 1.0f;
    }

    public boolean r() {
        return this.f19621u >= 0.0f;
    }

    public boolean s() {
        return this.f19620q == 2 && this.f19621u == 1.0f;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Rating:style=");
        sb2.append(this.f19620q);
        sb2.append(" rating=");
        float f10 = this.f19621u;
        sb2.append(f10 < 0.0f ? "unrated" : String.valueOf(f10));
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f19620q);
        parcel.writeFloat(this.f19621u);
    }
}
