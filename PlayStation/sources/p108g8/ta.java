package p108g8;

import N7.b;
import android.os.Parcel;
import android.os.Parcelable;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class ta implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = b.K(parcel);
        String strP = null;
        String strP2 = null;
        String strP3 = null;
        String strP4 = null;
        String strP5 = null;
        C2381ca c2381ca = null;
        C2381ca c2381ca2 = null;
        while (parcel.dataPosition() < iK) {
            int iB = b.B(parcel);
            switch (b.v(iB)) {
                case 1:
                    strP = b.p(parcel, iB);
                    break;
                case 2:
                    strP2 = b.p(parcel, iB);
                    break;
                case 3:
                    strP3 = b.p(parcel, iB);
                    break;
                case 4:
                    strP4 = b.p(parcel, iB);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    strP5 = b.p(parcel, iB);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    c2381ca = (C2381ca) b.o(parcel, iB, C2381ca.CREATOR);
                    break;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    c2381ca2 = (C2381ca) b.o(parcel, iB, C2381ca.CREATOR);
                    break;
                default:
                    b.J(parcel, iB);
                    break;
            }
        }
        b.u(parcel, iK);
        return new C2393da(strP, strP2, strP3, strP4, strP5, c2381ca, c2381ca2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C2393da[i10];
    }
}
