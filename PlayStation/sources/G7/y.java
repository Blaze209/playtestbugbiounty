package G7;

import Y7.C1224q;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class y implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = N7.b.K(parcel);
        String strP = null;
        String strP2 = null;
        String strP3 = null;
        String strP4 = null;
        Uri uri = null;
        String strP5 = null;
        String strP6 = null;
        String strP7 = null;
        C1224q c1224q = null;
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
                    uri = (Uri) N7.b.o(parcel, iB, Uri.CREATOR);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    strP5 = N7.b.p(parcel, iB);
                    break;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    strP6 = N7.b.p(parcel, iB);
                    break;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    strP7 = N7.b.p(parcel, iB);
                    break;
                case 9:
                    c1224q = (C1224q) N7.b.o(parcel, iB, C1224q.CREATOR);
                    break;
                default:
                    N7.b.J(parcel, iB);
                    break;
            }
        }
        N7.b.u(parcel, iK);
        return new k(strP, strP2, strP3, strP4, uri, strP5, strP6, strP7, c1224q);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new k[i10];
    }
}
