package G7;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import app.notifee.core.event.BlockStateEvent;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class m implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = N7.b.K(parcel);
        String strP = null;
        String strP2 = null;
        String strP3 = null;
        ArrayList<String> arrayListR = null;
        GoogleSignInAccount googleSignInAccount = null;
        PendingIntent pendingIntent = null;
        while (parcel.dataPosition() < iK) {
            int iB = N7.b.B(parcel);
            switch (N7.b.v(iB)) {
                case 1:
                    strP = N7.b.p(parcel, iB);
                    break;
                case 2:
                    strP2 = N7.b.p(parcel, iB);
                    break;
                case 3:
                    strP3 = N7.b.p(parcel, iB);
                    break;
                case 4:
                    arrayListR = N7.b.r(parcel, iB);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    googleSignInAccount = (GoogleSignInAccount) N7.b.o(parcel, iB, GoogleSignInAccount.CREATOR);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    pendingIntent = (PendingIntent) N7.b.o(parcel, iB, PendingIntent.CREATOR);
                    break;
                default:
                    N7.b.J(parcel, iB);
                    break;
            }
        }
        N7.b.u(parcel, iK);
        return new C0719a(strP, strP2, strP3, arrayListR, googleSignInAccount, pendingIntent);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C0719a[i10];
    }
}
