package G7;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class t implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = N7.b.K(parcel);
        byte[] bArrG = null;
        boolean zW = false;
        String strP = null;
        while (parcel.dataPosition() < iK) {
            int iB = N7.b.B(parcel);
            int iV = N7.b.v(iB);
            if (iV == 1) {
                zW = N7.b.w(parcel, iB);
            } else if (iV == 2) {
                bArrG = N7.b.g(parcel, iB);
            } else if (iV != 3) {
                N7.b.J(parcel, iB);
            } else {
                strP = N7.b.p(parcel, iB);
            }
        }
        N7.b.u(parcel, iK);
        return new b.d(zW, bArrG, strP);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new b.d[i10];
    }
}
