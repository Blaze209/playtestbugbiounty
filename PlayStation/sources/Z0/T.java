package Z0;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: StreamKey.java */
/* JADX INFO: loaded from: classes.dex */
public final class T implements Comparable<T>, Parcelable {
    public static final Parcelable.Creator<T> CREATOR = new a();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f11977w = p037c1.S.L0(0);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f11978x = p037c1.S.L0(1);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f11979y = p037c1.S.L0(2);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f11980q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f11981u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f11982v;

    /* JADX INFO: compiled from: StreamKey.java */
    class a implements Parcelable.Creator<T> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public T createFromParcel(Parcel parcel) {
            return new T(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public T[] newArray(int i10) {
            return new T[i10];
        }
    }

    public T(int i10, int i11, int i12) {
        this.f11980q = i10;
        this.f11981u = i11;
        this.f11982v = i12;
    }

    public static T p(Bundle bundle) {
        return new T(bundle.getInt(f11977w, 0), bundle.getInt(f11978x, 0), bundle.getInt(f11979y, 0));
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(T t10) {
        int i10 = this.f11980q - t10.f11980q;
        if (i10 != 0) {
            return i10;
        }
        int i11 = this.f11981u - t10.f11981u;
        return i11 == 0 ? this.f11982v - t10.f11982v : i11;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || T.class != obj.getClass()) {
            return false;
        }
        T t10 = (T) obj;
        return this.f11980q == t10.f11980q && this.f11981u == t10.f11981u && this.f11982v == t10.f11982v;
    }

    public int hashCode() {
        return (((this.f11980q * 31) + this.f11981u) * 31) + this.f11982v;
    }

    public Bundle t() {
        Bundle bundle = new Bundle();
        int i10 = this.f11980q;
        if (i10 != 0) {
            bundle.putInt(f11977w, i10);
        }
        int i11 = this.f11981u;
        if (i11 != 0) {
            bundle.putInt(f11978x, i11);
        }
        int i12 = this.f11982v;
        if (i12 != 0) {
            bundle.putInt(f11979y, i12);
        }
        return bundle;
    }

    public String toString() {
        return this.f11980q + "." + this.f11981u + "." + this.f11982v;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f11980q);
        parcel.writeInt(this.f11981u);
        parcel.writeInt(this.f11982v);
    }

    T(Parcel parcel) {
        this.f11980q = parcel.readInt();
        this.f11981u = parcel.readInt();
        this.f11982v = parcel.readInt();
    }
}
