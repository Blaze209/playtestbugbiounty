package p108g8;

import N7.b;
import android.os.Parcel;
import android.os.Parcelable;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class ma implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = b.K(parcel);
        Q5 q10 = null;
        String strP = null;
        String strP2 = null;
        C2546r6[] c2546r6Arr = null;
        O4[] o4Arr = null;
        String[] strArrQ = null;
        C2455j2[] c2455j2Arr = null;
        while (parcel.dataPosition() < iK) {
            int iB = b.B(parcel);
            switch (b.v(iB)) {
                case 2:
                    q10 = (Q5) b.o(parcel, iB, Q5.CREATOR);
                    break;
                case 3:
                    strP = b.p(parcel, iB);
                    break;
                case 4:
                    strP2 = b.p(parcel, iB);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    c2546r6Arr = (C2546r6[]) b.s(parcel, iB, C2546r6.CREATOR);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    o4Arr = (O4[]) b.s(parcel, iB, O4.CREATOR);
                    break;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    strArrQ = b.q(parcel, iB);
                    break;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    c2455j2Arr = (C2455j2[]) b.s(parcel, iB, C2455j2.CREATOR);
                    break;
                default:
                    b.J(parcel, iB);
                    break;
            }
        }
        b.u(parcel, iK);
        return new M3(q10, strP, strP2, c2546r6Arr, o4Arr, strArrQ, c2455j2Arr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new M3[i10];
    }
}
