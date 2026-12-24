package Y7;

import android.os.Parcel;
import android.os.Parcelable;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class P implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = N7.b.K(parcel);
        C1227u c1227u = null;
        C1229w c1229w = null;
        byte[] bArrG = null;
        ArrayList arrayListT = null;
        Double dZ = null;
        ArrayList arrayListT2 = null;
        C1218k c1218k = null;
        Integer numE = null;
        A a10 = null;
        String strP = null;
        C1211d c1211d = null;
        while (parcel.dataPosition() < iK) {
            int iB = N7.b.B(parcel);
            switch (N7.b.v(iB)) {
                case 2:
                    c1227u = (C1227u) N7.b.o(parcel, iB, C1227u.CREATOR);
                    break;
                case 3:
                    c1229w = (C1229w) N7.b.o(parcel, iB, C1229w.CREATOR);
                    break;
                case 4:
                    bArrG = N7.b.g(parcel, iB);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    arrayListT = N7.b.t(parcel, iB, C1226t.CREATOR);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    dZ = N7.b.z(parcel, iB);
                    break;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    arrayListT2 = N7.b.t(parcel, iB, C1225s.CREATOR);
                    break;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    c1218k = (C1218k) N7.b.o(parcel, iB, C1218k.CREATOR);
                    break;
                case 9:
                    numE = N7.b.E(parcel, iB);
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                    a10 = (A) N7.b.o(parcel, iB, A.CREATOR);
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                    strP = N7.b.p(parcel, iB);
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                    c1211d = (C1211d) N7.b.o(parcel, iB, C1211d.CREATOR);
                    break;
                default:
                    N7.b.J(parcel, iB);
                    break;
            }
        }
        N7.b.u(parcel, iK);
        return new r(c1227u, c1229w, bArrG, arrayListT, dZ, arrayListT2, c1218k, numE, a10, strP, c1211d);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new r[i10];
    }
}
