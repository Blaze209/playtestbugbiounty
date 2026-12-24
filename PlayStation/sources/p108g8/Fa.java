package p108g8;

import N7.b;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class Fa implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = b.K(parcel);
        long jF = 0;
        int iD = 0;
        int iD2 = 0;
        int iD3 = 0;
        int iD4 = 0;
        while (parcel.dataPosition() < iK) {
            int iB = b.B(parcel);
            int iV = b.v(iB);
            if (iV == 1) {
                iD = b.D(parcel, iB);
            } else if (iV == 2) {
                iD2 = b.D(parcel, iB);
            } else if (iV == 3) {
                iD3 = b.D(parcel, iB);
            } else if (iV == 4) {
                iD4 = b.D(parcel, iB);
            } else if (iV != 5) {
                b.J(parcel, iB);
            } else {
                jF = b.F(parcel, iB);
            }
        }
        b.u(parcel, iK);
        return new Ea(iD, iD2, iD3, iD4, jF);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new Ea[i10];
    }
}
