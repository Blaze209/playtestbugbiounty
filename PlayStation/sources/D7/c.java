package D7;

import android.os.Parcel;
import android.os.Parcelable;
import app.notifee.core.event.BlockStateEvent;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = N7.b.K(parcel);
        String strP = null;
        String strP2 = null;
        int iD = 0;
        int iD2 = 0;
        int iD3 = 0;
        long jF = 0;
        while (parcel.dataPosition() < iK) {
            int iB = N7.b.B(parcel);
            switch (N7.b.v(iB)) {
                case 1:
                    iD = N7.b.D(parcel, iB);
                    break;
                case 2:
                    jF = N7.b.F(parcel, iB);
                    break;
                case 3:
                    strP = N7.b.p(parcel, iB);
                    break;
                case 4:
                    iD2 = N7.b.D(parcel, iB);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    iD3 = N7.b.D(parcel, iB);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    strP2 = N7.b.p(parcel, iB);
                    break;
                default:
                    N7.b.J(parcel, iB);
                    break;
            }
        }
        N7.b.u(parcel, iK);
        return new a(iD, jF, strP, iD2, iD3, strP2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new a[i10];
    }
}
