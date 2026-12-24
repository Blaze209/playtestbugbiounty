package Y7;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class u0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = N7.b.K(parcel);
        byte[] bArrG = null;
        byte[] bArrG2 = null;
        byte[] bArrG3 = null;
        long jF = 0;
        while (parcel.dataPosition() < iK) {
            int iB = N7.b.B(parcel);
            int iV = N7.b.v(iB);
            if (iV == 1) {
                jF = N7.b.F(parcel, iB);
            } else if (iV == 2) {
                bArrG = N7.b.g(parcel, iB);
            } else if (iV == 3) {
                bArrG2 = N7.b.g(parcel, iB);
            } else if (iV != 4) {
                N7.b.J(parcel, iB);
            } else {
                bArrG3 = N7.b.g(parcel, iB);
            }
        }
        N7.b.u(parcel, iK);
        return new t0(jF, bArrG, bArrG2, bArrG3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new t0[i10];
    }
}
