package p108g8;

import N7.b;
import android.os.Parcel;
import android.os.Parcelable;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class Ga implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = b.K(parcel);
        String strP = null;
        String strP2 = null;
        String strP3 = null;
        String strP4 = null;
        String strP5 = null;
        String strP6 = null;
        String strP7 = null;
        String strP8 = null;
        String strP9 = null;
        String strP10 = null;
        String strP11 = null;
        String strP12 = null;
        String strP13 = null;
        String strP14 = null;
        while (parcel.dataPosition() < iK) {
            int iB = b.B(parcel);
            switch (b.v(iB)) {
                case 2:
                    strP = b.p(parcel, iB);
                    break;
                case 3:
                    strP2 = b.p(parcel, iB);
                    break;
                case 4:
                    strP3 = b.p(parcel, iB);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    strP4 = b.p(parcel, iB);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    strP5 = b.p(parcel, iB);
                    break;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    strP6 = b.p(parcel, iB);
                    break;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    strP7 = b.p(parcel, iB);
                    break;
                case 9:
                    strP8 = b.p(parcel, iB);
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                    strP9 = b.p(parcel, iB);
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                    strP10 = b.p(parcel, iB);
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                    strP11 = b.p(parcel, iB);
                    break;
                case 13:
                    strP12 = b.p(parcel, iB);
                    break;
                case 14:
                    strP13 = b.p(parcel, iB);
                    break;
                case 15:
                    strP14 = b.p(parcel, iB);
                    break;
                default:
                    b.J(parcel, iB);
                    break;
            }
        }
        b.u(parcel, iK);
        return new C2501n4(strP, strP2, strP3, strP4, strP5, strP6, strP7, strP8, strP9, strP10, strP11, strP12, strP13, strP14);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C2501n4[i10];
    }
}
