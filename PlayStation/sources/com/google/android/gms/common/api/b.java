package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = N7.b.K(parcel);
        String strP = null;
        com.google.android.gms.common.a aVar = null;
        int iD = 0;
        PendingIntent pendingIntent = null;
        while (parcel.dataPosition() < iK) {
            int iB = N7.b.B(parcel);
            int iV = N7.b.v(iB);
            if (iV == 1) {
                iD = N7.b.D(parcel, iB);
            } else if (iV == 2) {
                strP = N7.b.p(parcel, iB);
            } else if (iV == 3) {
                pendingIntent = (PendingIntent) N7.b.o(parcel, iB, PendingIntent.CREATOR);
            } else if (iV != 4) {
                N7.b.J(parcel, iB);
            } else {
                aVar = (com.google.android.gms.common.a) N7.b.o(parcel, iB, com.google.android.gms.common.a.CREATOR);
            }
        }
        N7.b.u(parcel, iK);
        return new Status(iD, strP, pendingIntent, aVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new Status[i10];
    }
}
