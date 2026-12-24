package Y7;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class q0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = N7.b.K(parcel);
        int iD = 0;
        String strP = null;
        int iD2 = 0;
        while (parcel.dataPosition() < iK) {
            int iB = N7.b.B(parcel);
            int iV = N7.b.v(iB);
            if (iV == 2) {
                iD = N7.b.D(parcel, iB);
            } else if (iV == 3) {
                strP = N7.b.p(parcel, iB);
            } else if (iV != 4) {
                N7.b.J(parcel, iB);
            } else {
                iD2 = N7.b.D(parcel, iB);
            }
        }
        N7.b.u(parcel, iK);
        return new C1216i(iD, strP, iD2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C1216i[i10];
    }
}
