package p108g8;

import N7.b;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: g8.aa, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2357aa implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = b.K(parcel);
        String[] strArrQ = null;
        int iD = 0;
        while (parcel.dataPosition() < iK) {
            int iB = b.B(parcel);
            int iV = b.v(iB);
            if (iV == 1) {
                iD = b.D(parcel, iB);
            } else if (iV != 2) {
                b.J(parcel, iB);
            } else {
                strArrQ = b.q(parcel, iB);
            }
        }
        b.u(parcel, iK);
        return new C2369ba(iD, strArrQ);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C2369ba[i10];
    }
}
