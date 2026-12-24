package com.google.android.gms.auth.api.signin;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class g implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = N7.b.K(parcel);
        String strP = "";
        GoogleSignInAccount googleSignInAccount = null;
        String strP2 = "";
        while (parcel.dataPosition() < iK) {
            int iB = N7.b.B(parcel);
            int iV = N7.b.v(iB);
            if (iV == 4) {
                strP = N7.b.p(parcel, iB);
            } else if (iV == 7) {
                googleSignInAccount = (GoogleSignInAccount) N7.b.o(parcel, iB, GoogleSignInAccount.CREATOR);
            } else if (iV != 8) {
                N7.b.J(parcel, iB);
            } else {
                strP2 = N7.b.p(parcel, iB);
            }
        }
        N7.b.u(parcel, iK);
        return new SignInAccount(strP, googleSignInAccount, strP2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new SignInAccount[i10];
    }
}
