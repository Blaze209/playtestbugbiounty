package p108g8;

import N7.b;
import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class pa implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = b.K(parcel);
        String strP = null;
        String strP2 = null;
        byte[] bArrG = null;
        Point[] pointArr = null;
        C2429ga c2429ga = null;
        ja jaVar = null;
        ka kaVar = null;
        na naVar = null;
        la laVar = null;
        ha haVar = null;
        C2393da c2393da = null;
        C2405ea c2405ea = null;
        C2417fa c2417fa = null;
        int iD = 0;
        int iD2 = 0;
        while (parcel.dataPosition() < iK) {
            int iB = b.B(parcel);
            switch (b.v(iB)) {
                case 1:
                    iD = b.D(parcel, iB);
                    break;
                case 2:
                    strP = b.p(parcel, iB);
                    break;
                case 3:
                    strP2 = b.p(parcel, iB);
                    break;
                case 4:
                    bArrG = b.g(parcel, iB);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    pointArr = (Point[]) b.s(parcel, iB, Point.CREATOR);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    iD2 = b.D(parcel, iB);
                    break;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    c2429ga = (C2429ga) b.o(parcel, iB, C2429ga.CREATOR);
                    break;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    jaVar = (ja) b.o(parcel, iB, ja.CREATOR);
                    break;
                case 9:
                    kaVar = (ka) b.o(parcel, iB, ka.CREATOR);
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                    naVar = (na) b.o(parcel, iB, na.CREATOR);
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                    laVar = (la) b.o(parcel, iB, la.CREATOR);
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                    haVar = (ha) b.o(parcel, iB, ha.CREATOR);
                    break;
                case 13:
                    c2393da = (C2393da) b.o(parcel, iB, C2393da.CREATOR);
                    break;
                case 14:
                    c2405ea = (C2405ea) b.o(parcel, iB, C2405ea.CREATOR);
                    break;
                case 15:
                    c2417fa = (C2417fa) b.o(parcel, iB, C2417fa.CREATOR);
                    break;
                default:
                    b.J(parcel, iB);
                    break;
            }
        }
        b.u(parcel, iK);
        return new oa(iD, strP, strP2, bArrG, pointArr, iD2, c2429ga, jaVar, kaVar, naVar, laVar, haVar, c2393da, c2405ea, c2417fa);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new oa[i10];
    }
}
