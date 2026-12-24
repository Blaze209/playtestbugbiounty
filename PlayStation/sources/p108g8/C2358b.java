package p108g8;

import N7.b;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: g8.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2358b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = b.K(parcel);
        String strP = null;
        String strP2 = null;
        int iD = 0;
        String strP3 = null;
        while (parcel.dataPosition() < iK) {
            int iB = b.B(parcel);
            int iV = b.v(iB);
            if (iV == 2) {
                iD = b.D(parcel, iB);
            } else if (iV == 3) {
                strP = b.p(parcel, iB);
            } else if (iV == 4) {
                strP3 = b.p(parcel, iB);
            } else if (iV != 5) {
                b.J(parcel, iB);
            } else {
                strP2 = b.p(parcel, iB);
            }
        }
        b.u(parcel, iK);
        return new O4(iD, strP, strP3, strP2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new O4[i10];
    }
}
