package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: renamed from: androidx.fragment.app.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BackStackState.java */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
class C1424c implements Parcelable {
    public static final Parcelable.Creator<C1424c> CREATOR = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final List<String> f16808q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final List<C1423b> f16809u;

    /* JADX INFO: renamed from: androidx.fragment.app.c$a */
    /* JADX INFO: compiled from: BackStackState.java */
    class a implements Parcelable.Creator<C1424c> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C1424c createFromParcel(Parcel parcel) {
            return new C1424c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C1424c[] newArray(int i10) {
            return new C1424c[i10];
        }
    }

    C1424c(Parcel parcel) {
        this.f16808q = parcel.createStringArrayList();
        this.f16809u = parcel.createTypedArrayList(C1423b.CREATOR);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeStringList(this.f16808q);
        parcel.writeTypedList(this.f16809u);
    }
}
