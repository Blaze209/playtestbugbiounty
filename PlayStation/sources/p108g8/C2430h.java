package p108g8;

import N7.b;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: g8.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2430h implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = b.K(parcel);
        int iD = 0;
        String strP = null;
        String strP2 = null;
        while (parcel.dataPosition() < iK) {
            int iB = b.B(parcel);
            int iV = b.v(iB);
            if (iV == 2) {
                strP = b.p(parcel, iB);
            } else if (iV == 3) {
                strP2 = b.p(parcel, iB);
            } else if (iV != 4) {
                b.J(parcel, iB);
            } else {
                iD = b.D(parcel, iB);
            }
        }
        b.u(parcel, iK);
        return new U7(strP, strP2, iD);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new U7[i10];
    }
}
