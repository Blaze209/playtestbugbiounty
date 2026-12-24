package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = N7.b.K(parcel);
        HashSet hashSet = new HashSet();
        int iD = 0;
        ArrayList arrayListT = null;
        d dVar = null;
        int iD2 = 0;
        while (parcel.dataPosition() < iK) {
            int iB = N7.b.B(parcel);
            int iV = N7.b.v(iB);
            if (iV == 1) {
                iD = N7.b.D(parcel, iB);
                hashSet.add(1);
            } else if (iV == 2) {
                arrayListT = N7.b.t(parcel, iB, f.CREATOR);
                hashSet.add(2);
            } else if (iV == 3) {
                iD2 = N7.b.D(parcel, iB);
                hashSet.add(3);
            } else if (iV != 4) {
                N7.b.J(parcel, iB);
            } else {
                dVar = (d) N7.b.o(parcel, iB, d.CREATOR);
                hashSet.add(4);
            }
        }
        if (parcel.dataPosition() == iK) {
            return new b(hashSet, iD, arrayListT, iD2, dVar);
        }
        throw new N7.b.a("Overread allowed size end=" + iK, parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new b[i10];
    }
}
