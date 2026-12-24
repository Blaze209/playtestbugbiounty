package Y7;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class W implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = N7.b.K(parcel);
        byte[] bArrG = null;
        String strP = null;
        String strP2 = null;
        String strP3 = null;
        while (parcel.dataPosition() < iK) {
            int iB = N7.b.B(parcel);
            int iV = N7.b.v(iB);
            if (iV == 2) {
                bArrG = N7.b.g(parcel, iB);
            } else if (iV == 3) {
                strP = N7.b.p(parcel, iB);
            } else if (iV == 4) {
                strP2 = N7.b.p(parcel, iB);
            } else if (iV != 5) {
                N7.b.J(parcel, iB);
            } else {
                strP3 = N7.b.p(parcel, iB);
            }
        }
        N7.b.u(parcel, iK);
        return new C1229w(bArrG, strP, strP2, strP3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C1229w[i10];
    }
}
