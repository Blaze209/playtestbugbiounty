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
public final class S8 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = b.K(parcel);
        double dY = 0.0d;
        int iD = 0;
        int iD2 = 0;
        boolean zW = false;
        String strP = null;
        String strP2 = null;
        Point[] pointArr = null;
        O4 o10 = null;
        C2546r6 c2546r6 = null;
        S6 s10 = null;
        U7 u10 = null;
        C2569t7 c2569t7 = null;
        C2524p5 c2524p5 = null;
        C2478l3 c2478l3 = null;
        M3 m10 = null;
        C2501n4 c2501n4 = null;
        byte[] bArrG = null;
        while (parcel.dataPosition() < iK) {
            int iB = b.B(parcel);
            switch (b.v(iB)) {
                case 2:
                    iD = b.D(parcel, iB);
                    break;
                case 3:
                    strP = b.p(parcel, iB);
                    break;
                case 4:
                    strP2 = b.p(parcel, iB);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    iD2 = b.D(parcel, iB);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    pointArr = (Point[]) b.s(parcel, iB, Point.CREATOR);
                    break;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    o10 = (O4) b.o(parcel, iB, O4.CREATOR);
                    break;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    c2546r6 = (C2546r6) b.o(parcel, iB, C2546r6.CREATOR);
                    break;
                case 9:
                    s10 = (S6) b.o(parcel, iB, S6.CREATOR);
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                    u10 = (U7) b.o(parcel, iB, U7.CREATOR);
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                    c2569t7 = (C2569t7) b.o(parcel, iB, C2569t7.CREATOR);
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                    c2524p5 = (C2524p5) b.o(parcel, iB, C2524p5.CREATOR);
                    break;
                case 13:
                    c2478l3 = (C2478l3) b.o(parcel, iB, C2478l3.CREATOR);
                    break;
                case 14:
                    m10 = (M3) b.o(parcel, iB, M3.CREATOR);
                    break;
                case 15:
                    c2501n4 = (C2501n4) b.o(parcel, iB, C2501n4.CREATOR);
                    break;
                case 16:
                    bArrG = b.g(parcel, iB);
                    break;
                case 17:
                    zW = b.w(parcel, iB);
                    break;
                case 18:
                    dY = b.y(parcel, iB);
                    break;
                default:
                    b.J(parcel, iB);
                    break;
            }
        }
        b.u(parcel, iK);
        return new C2592v8(iD, strP, strP2, iD2, pointArr, o10, c2546r6, s10, u10, c2569t7, c2524p5, c2478l3, m10, c2501n4, bArrG, zW, dY);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C2592v8[i10];
    }
}
