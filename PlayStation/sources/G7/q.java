package G7;

import android.os.Parcel;
import android.os.Parcelable;
import app.notifee.core.event.BlockStateEvent;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class q implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = N7.b.K(parcel);
        boolean zW = false;
        int iD = 0;
        String strP = null;
        String strP2 = null;
        String strP3 = null;
        String strP4 = null;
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
                    strP4 = N7.b.p(parcel, iB);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    zW = N7.b.w(parcel, iB);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    iD = N7.b.D(parcel, iB);
                    break;
                default:
                    N7.b.J(parcel, iB);
                    break;
            }
        }
        N7.b.u(parcel, iK);
        return new e(strP, strP2, strP3, strP4, zW, iD);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new e[i10];
    }
}
