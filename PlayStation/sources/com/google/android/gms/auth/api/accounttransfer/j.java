package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
/* JADX INFO: loaded from: classes2.dex */
public final class j implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = N7.b.K(parcel);
        int iD = 0;
        boolean zW = false;
        boolean zW2 = false;
        long jF = 0;
        while (parcel.dataPosition() < iK) {
            int iB = N7.b.B(parcel);
            int iV = N7.b.v(iB);
            if (iV == 1) {
                iD = N7.b.D(parcel, iB);
            } else if (iV == 2) {
                zW = N7.b.w(parcel, iB);
            } else if (iV == 3) {
                jF = N7.b.F(parcel, iB);
            } else if (iV != 4) {
                N7.b.J(parcel, iB);
            } else {
                zW2 = N7.b.w(parcel, iB);
            }
        }
        N7.b.u(parcel, iK);
        return new a(iD, zW, jF, zW2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new a[i10];
    }
}
