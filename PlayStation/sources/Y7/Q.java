package Y7;

import android.os.Parcel;
import android.os.Parcelable;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class Q implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = N7.b.K(parcel);
        String strP = null;
        String strP2 = null;
        byte[] bArrG = null;
        C1215h c1215h = null;
        C1214g c1214g = null;
        C1216i c1216i = null;
        C1212e c1212e = null;
        String strP3 = null;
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
                    bArrG = N7.b.g(parcel, iB);
                    break;
                case 4:
                    c1215h = (C1215h) N7.b.o(parcel, iB, C1215h.CREATOR);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    c1214g = (C1214g) N7.b.o(parcel, iB, C1214g.CREATOR);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    c1216i = (C1216i) N7.b.o(parcel, iB, C1216i.CREATOR);
                    break;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    c1212e = (C1212e) N7.b.o(parcel, iB, C1212e.CREATOR);
                    break;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    strP3 = N7.b.p(parcel, iB);
                    break;
                default:
                    N7.b.J(parcel, iB);
                    break;
            }
        }
        N7.b.u(parcel, iK);
        return new C1224q(strP, strP2, bArrG, c1215h, c1214g, c1216i, c1212e, strP3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C1224q[i10];
    }
}
