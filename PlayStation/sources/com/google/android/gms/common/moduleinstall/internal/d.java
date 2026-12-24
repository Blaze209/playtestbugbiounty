package com.google.android.gms.common.moduleinstall.internal;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = N7.b.K(parcel);
        ArrayList arrayListT = null;
        String strP = null;
        boolean zW = false;
        String strP2 = null;
        while (parcel.dataPosition() < iK) {
            int iB = N7.b.B(parcel);
            int iV = N7.b.v(iB);
            if (iV == 1) {
                arrayListT = N7.b.t(parcel, iB, com.google.android.gms.common.c.CREATOR);
            } else if (iV == 2) {
                zW = N7.b.w(parcel, iB);
            } else if (iV == 3) {
                strP2 = N7.b.p(parcel, iB);
            } else if (iV != 4) {
                N7.b.J(parcel, iB);
            } else {
                strP = N7.b.p(parcel, iB);
            }
        }
        N7.b.u(parcel, iK);
        return new a(arrayListT, zW, strP2, strP);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new a[i10];
    }
}
