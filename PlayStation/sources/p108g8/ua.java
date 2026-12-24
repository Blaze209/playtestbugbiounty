package p108g8;

import N7.b;
import android.os.Parcel;
import android.os.Parcelable;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class ua implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = b.K(parcel);
        ia iaVar = null;
        String strP = null;
        String strP2 = null;
        ja[] jaVarArr = null;
        C2429ga[] c2429gaArr = null;
        String[] strArrQ = null;
        C2369ba[] c2369baArr = null;
        while (parcel.dataPosition() < iK) {
            int iB = b.B(parcel);
            switch (b.v(iB)) {
                case 1:
                    iaVar = (ia) b.o(parcel, iB, ia.CREATOR);
                    break;
                case 2:
                    strP = b.p(parcel, iB);
                    break;
                case 3:
                    strP2 = b.p(parcel, iB);
                    break;
                case 4:
                    jaVarArr = (ja[]) b.s(parcel, iB, ja.CREATOR);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    c2429gaArr = (C2429ga[]) b.s(parcel, iB, C2429ga.CREATOR);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    strArrQ = b.q(parcel, iB);
                    break;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    c2369baArr = (C2369ba[]) b.s(parcel, iB, C2369ba.CREATOR);
                    break;
                default:
                    b.J(parcel, iB);
                    break;
            }
        }
        b.u(parcel, iK);
        return new C2405ea(iaVar, strP, strP2, jaVarArr, c2429gaArr, strArrQ, c2369baArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C2405ea[i10];
    }
}
