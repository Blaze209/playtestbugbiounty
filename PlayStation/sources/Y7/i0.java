package Y7;

import android.os.Parcel;
import android.os.Parcelable;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class i0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = N7.b.K(parcel);
        C1222o c1222o = null;
        v0 v0Var = null;
        B b10 = null;
        B0 b11 = null;
        G g10 = null;
        I i10 = null;
        x0 x0Var = null;
        L l10 = null;
        C1223p c1223p = null;
        N n10 = null;
        while (parcel.dataPosition() < iK) {
            int iB = N7.b.B(parcel);
            switch (N7.b.v(iB)) {
                case 2:
                    c1222o = (C1222o) N7.b.o(parcel, iB, C1222o.CREATOR);
                    break;
                case 3:
                    v0Var = (v0) N7.b.o(parcel, iB, v0.CREATOR);
                    break;
                case 4:
                    b10 = (B) N7.b.o(parcel, iB, B.CREATOR);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    b11 = (B0) N7.b.o(parcel, iB, B0.CREATOR);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    g10 = (G) N7.b.o(parcel, iB, G.CREATOR);
                    break;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    i10 = (I) N7.b.o(parcel, iB, I.CREATOR);
                    break;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    x0Var = (x0) N7.b.o(parcel, iB, x0.CREATOR);
                    break;
                case 9:
                    l10 = (L) N7.b.o(parcel, iB, L.CREATOR);
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                    c1223p = (C1223p) N7.b.o(parcel, iB, C1223p.CREATOR);
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                    n10 = (N) N7.b.o(parcel, iB, N.CREATOR);
                    break;
                default:
                    N7.b.J(parcel, iB);
                    break;
            }
        }
        N7.b.u(parcel, iK);
        return new C1211d(c1222o, v0Var, b10, b11, g10, i10, x0Var, l10, c1223p, n10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C1211d[i10];
    }
}
