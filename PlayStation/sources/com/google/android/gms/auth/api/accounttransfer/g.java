package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashSet;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
/* JADX INFO: loaded from: classes2.dex */
public final class g implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = N7.b.K(parcel);
        HashSet hashSet = new HashSet();
        int iD = 0;
        h hVar = null;
        String strP = null;
        String strP2 = null;
        String strP3 = null;
        while (parcel.dataPosition() < iK) {
            int iB = N7.b.B(parcel);
            int iV = N7.b.v(iB);
            if (iV == 1) {
                iD = N7.b.D(parcel, iB);
                hashSet.add(1);
            } else if (iV == 2) {
                hVar = (h) N7.b.o(parcel, iB, h.CREATOR);
                hashSet.add(2);
            } else if (iV == 3) {
                strP = N7.b.p(parcel, iB);
                hashSet.add(3);
            } else if (iV == 4) {
                strP2 = N7.b.p(parcel, iB);
                hashSet.add(4);
            } else if (iV != 5) {
                N7.b.J(parcel, iB);
            } else {
                strP3 = N7.b.p(parcel, iB);
                hashSet.add(5);
            }
        }
        if (parcel.dataPosition() == iK) {
            return new f(hashSet, iD, hVar, strP, strP2, strP3);
        }
        throw new N7.b.a("Overread allowed size end=" + iK, parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new f[i10];
    }
}
