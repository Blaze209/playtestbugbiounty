package M7;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class G implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = N7.b.K(parcel);
        Account account = null;
        int iD = 0;
        int iD2 = 0;
        GoogleSignInAccount googleSignInAccount = null;
        while (parcel.dataPosition() < iK) {
            int iB = N7.b.B(parcel);
            int iV = N7.b.v(iB);
            if (iV == 1) {
                iD = N7.b.D(parcel, iB);
            } else if (iV == 2) {
                account = (Account) N7.b.o(parcel, iB, Account.CREATOR);
            } else if (iV == 3) {
                iD2 = N7.b.D(parcel, iB);
            } else if (iV != 4) {
                N7.b.J(parcel, iB);
            } else {
                googleSignInAccount = (GoogleSignInAccount) N7.b.o(parcel, iB, GoogleSignInAccount.CREATOR);
            }
        }
        N7.b.u(parcel, iK);
        return new F(iD, account, iD2, googleSignInAccount);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new F[i10];
    }
}
