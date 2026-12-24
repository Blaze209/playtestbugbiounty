package R7;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class k implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = N7.b.K(parcel);
        Parcel parcelM = null;
        int iD = 0;
        h hVar = null;
        while (parcel.dataPosition() < iK) {
            int iB = N7.b.B(parcel);
            int iV = N7.b.v(iB);
            if (iV == 1) {
                iD = N7.b.D(parcel, iB);
            } else if (iV == 2) {
                parcelM = N7.b.m(parcel, iB);
            } else if (iV != 3) {
                N7.b.J(parcel, iB);
            } else {
                hVar = (h) N7.b.o(parcel, iB, h.CREATOR);
            }
        }
        N7.b.u(parcel, iK);
        return new c(iD, parcelM, hVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new c[i10];
    }
}
