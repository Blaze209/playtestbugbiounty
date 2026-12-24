package R7;

import android.os.Parcel;
import android.os.Parcelable;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = N7.b.K(parcel);
        String strP = null;
        String strP2 = null;
        Q7.b bVar = null;
        int iD = 0;
        int iD2 = 0;
        boolean zW = false;
        int iD3 = 0;
        boolean zW2 = false;
        int iD4 = 0;
        while (parcel.dataPosition() < iK) {
            int iB = N7.b.B(parcel);
            switch (N7.b.v(iB)) {
                case 1:
                    iD = N7.b.D(parcel, iB);
                    break;
                case 2:
                    iD2 = N7.b.D(parcel, iB);
                    break;
                case 3:
                    zW = N7.b.w(parcel, iB);
                    break;
                case 4:
                    iD3 = N7.b.D(parcel, iB);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    zW2 = N7.b.w(parcel, iB);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    strP = N7.b.p(parcel, iB);
                    break;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    iD4 = N7.b.D(parcel, iB);
                    break;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    strP2 = N7.b.p(parcel, iB);
                    break;
                case 9:
                    bVar = (Q7.b) N7.b.o(parcel, iB, Q7.b.CREATOR);
                    break;
                default:
                    N7.b.J(parcel, iB);
                    break;
            }
        }
        N7.b.u(parcel, iK);
        return new a.C0109a(iD, iD2, zW, iD3, zW2, strP, iD4, strP2, bVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new a.C0109a[i10];
    }
}
