package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class m implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = N7.b.K(parcel);
        long jF = -1;
        int iD = 0;
        String strP = null;
        while (parcel.dataPosition() < iK) {
            int iB = N7.b.B(parcel);
            int iV = N7.b.v(iB);
            if (iV == 1) {
                strP = N7.b.p(parcel, iB);
            } else if (iV == 2) {
                iD = N7.b.D(parcel, iB);
            } else if (iV != 3) {
                N7.b.J(parcel, iB);
            } else {
                jF = N7.b.F(parcel, iB);
            }
        }
        N7.b.u(parcel, iK);
        return new c(strP, iD, jF);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new c[i10];
    }
}
