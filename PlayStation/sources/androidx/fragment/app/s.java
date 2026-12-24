package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: FragmentManagerState.java */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
final class s implements Parcelable {
    public static final Parcelable.Creator<s> CREATOR = new a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    ArrayList<q.l> f17031A;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    ArrayList<String> f17032q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    ArrayList<String> f17033u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    C1423b[] f17034v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int f17035w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    String f17036x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    ArrayList<String> f17037y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    ArrayList<C1424c> f17038z;

    /* JADX INFO: compiled from: FragmentManagerState.java */
    class a implements Parcelable.Creator<s> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public s createFromParcel(Parcel parcel) {
            return new s(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public s[] newArray(int i10) {
            return new s[i10];
        }
    }

    public s() {
        this.f17036x = null;
        this.f17037y = new ArrayList<>();
        this.f17038z = new ArrayList<>();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeStringList(this.f17032q);
        parcel.writeStringList(this.f17033u);
        parcel.writeTypedArray(this.f17034v, i10);
        parcel.writeInt(this.f17035w);
        parcel.writeString(this.f17036x);
        parcel.writeStringList(this.f17037y);
        parcel.writeTypedList(this.f17038z);
        parcel.writeTypedList(this.f17031A);
    }

    public s(Parcel parcel) {
        this.f17036x = null;
        this.f17037y = new ArrayList<>();
        this.f17038z = new ArrayList<>();
        this.f17032q = parcel.createStringArrayList();
        this.f17033u = parcel.createStringArrayList();
        this.f17034v = (C1423b[]) parcel.createTypedArray(C1423b.CREATOR);
        this.f17035w = parcel.readInt();
        this.f17036x = parcel.readString();
        this.f17037y = parcel.createStringArrayList();
        this.f17038z = parcel.createTypedArrayList(C1424c.CREATOR);
        this.f17031A = parcel.createTypedArrayList(q.l.CREATOR);
    }
}
