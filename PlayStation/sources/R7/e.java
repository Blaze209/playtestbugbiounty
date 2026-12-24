package R7;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = N7.b.K(parcel);
        String strP = null;
        int iD = 0;
        a.C0109a c0109a = null;
        while (parcel.dataPosition() < iK) {
            int iB = N7.b.B(parcel);
            int iV = N7.b.v(iB);
            if (iV == 1) {
                iD = N7.b.D(parcel, iB);
            } else if (iV == 2) {
                strP = N7.b.p(parcel, iB);
            } else if (iV != 3) {
                N7.b.J(parcel, iB);
            } else {
                c0109a = (a.C0109a) N7.b.o(parcel, iB, a.C0109a.CREATOR);
            }
        }
        N7.b.u(parcel, iK);
        return new g(iD, strP, c0109a);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new g[i10];
    }
}
