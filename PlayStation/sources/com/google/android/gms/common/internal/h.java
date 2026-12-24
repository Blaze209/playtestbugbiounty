package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class h implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = N7.b.K(parcel);
        int iD = 0;
        boolean zW = false;
        boolean zW2 = false;
        IBinder iBinderC = null;
        com.google.android.gms.common.a aVar = null;
        while (parcel.dataPosition() < iK) {
            int iB = N7.b.B(parcel);
            int iV = N7.b.v(iB);
            if (iV == 1) {
                iD = N7.b.D(parcel, iB);
            } else if (iV == 2) {
                iBinderC = N7.b.C(parcel, iB);
            } else if (iV == 3) {
                aVar = (com.google.android.gms.common.a) N7.b.o(parcel, iB, com.google.android.gms.common.a.CREATOR);
            } else if (iV == 4) {
                zW = N7.b.w(parcel, iB);
            } else if (iV != 5) {
                N7.b.J(parcel, iB);
            } else {
                zW2 = N7.b.w(parcel, iB);
            }
        }
        N7.b.u(parcel, iK);
        return new g(iD, iBinderC, aVar, zW, zW2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new g[i10];
    }
}
