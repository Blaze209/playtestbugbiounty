package M7;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class K implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = N7.b.K(parcel);
        int iD = 0;
        boolean zW = false;
        boolean zW2 = false;
        int iD2 = 0;
        int iD3 = 0;
        while (parcel.dataPosition() < iK) {
            int iB = N7.b.B(parcel);
            int iV = N7.b.v(iB);
            if (iV == 1) {
                iD = N7.b.D(parcel, iB);
            } else if (iV == 2) {
                zW = N7.b.w(parcel, iB);
            } else if (iV == 3) {
                zW2 = N7.b.w(parcel, iB);
            } else if (iV == 4) {
                iD2 = N7.b.D(parcel, iB);
            } else if (iV != 5) {
                N7.b.J(parcel, iB);
            } else {
                iD3 = N7.b.D(parcel, iB);
            }
        }
        N7.b.u(parcel, iK);
        return new C0862l(iD, zW, zW2, iD2, iD3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C0862l[i10];
    }
}
