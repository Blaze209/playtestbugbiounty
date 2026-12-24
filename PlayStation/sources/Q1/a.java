package Q1;

import Z0.H;
import android.os.Parcel;
import android.os.Parcelable;
import p037c1.C1774a;

/* JADX INFO: compiled from: AppInfoTable.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements H.b {
    public static final Parcelable.Creator<a> CREATOR = new C0102a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f7487q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final String f7488u;

    /* JADX INFO: renamed from: Q1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AppInfoTable.java */
    class C0102a implements Parcelable.Creator<a> {
        C0102a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel.readInt(), (String) C1774a.f(parcel.readString()));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i10) {
            return new a[i10];
        }
    }

    public a(int i10, String str) {
        this.f7487q = i10;
        this.f7488u = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "Ait(controlCode=" + this.f7487q + ",url=" + this.f7488u + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f7488u);
        parcel.writeInt(this.f7487q);
    }
}
