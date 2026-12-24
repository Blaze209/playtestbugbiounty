package G7;

import android.os.Parcel;
import android.os.Parcelable;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class n implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = N7.b.K(parcel);
        boolean zW = false;
        int iD = 0;
        boolean zW2 = false;
        b.e eVar = null;
        b.C0047b c0047b = null;
        String strP = null;
        b.d dVar = null;
        b.c cVar = null;
        while (parcel.dataPosition() < iK) {
            int iB = N7.b.B(parcel);
            switch (N7.b.v(iB)) {
                case 1:
                    eVar = (b.e) N7.b.o(parcel, iB, b.e.CREATOR);
                    break;
                case 2:
                    c0047b = (b.C0047b) N7.b.o(parcel, iB, b.C0047b.CREATOR);
                    break;
                case 3:
                    strP = N7.b.p(parcel, iB);
                    break;
                case 4:
                    zW = N7.b.w(parcel, iB);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    iD = N7.b.D(parcel, iB);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    dVar = (b.d) N7.b.o(parcel, iB, b.d.CREATOR);
                    break;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    cVar = (b.c) N7.b.o(parcel, iB, b.c.CREATOR);
                    break;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    zW2 = N7.b.w(parcel, iB);
                    break;
                default:
                    N7.b.J(parcel, iB);
                    break;
            }
        }
        N7.b.u(parcel, iK);
        return new b(eVar, c0047b, strP, zW, iD, dVar, cVar, zW2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new b[i10];
    }
}
