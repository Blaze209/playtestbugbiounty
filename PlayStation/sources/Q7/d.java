package Q7;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends N7.a {
    public static final Parcelable.Creator<d> CREATOR = new f();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f7535q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final String f7536u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final int f7537v;

    d(int i10, String str, int i11) {
        this.f7535q = i10;
        this.f7536u = str;
        this.f7537v = i11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f7535q;
        int iA = N7.c.a(parcel);
        N7.c.k(parcel, 1, i11);
        N7.c.s(parcel, 2, this.f7536u, false);
        N7.c.k(parcel, 3, this.f7537v);
        N7.c.b(parcel, iA);
    }

    d(String str, int i10) {
        this.f7535q = 1;
        this.f7536u = str;
        this.f7537v = i10;
    }
}
