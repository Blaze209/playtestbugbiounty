package M7;

import android.os.Parcel;
import android.os.Parcelable;
import app.notifee.core.event.BlockStateEvent;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class N implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = N7.b.K(parcel);
        C0862l c0862l = null;
        int[] iArrK = null;
        int[] iArrK2 = null;
        boolean zW = false;
        boolean zW2 = false;
        int iD = 0;
        while (parcel.dataPosition() < iK) {
            int iB = N7.b.B(parcel);
            switch (N7.b.v(iB)) {
                case 1:
                    c0862l = (C0862l) N7.b.o(parcel, iB, C0862l.CREATOR);
                    break;
                case 2:
                    zW = N7.b.w(parcel, iB);
                    break;
                case 3:
                    zW2 = N7.b.w(parcel, iB);
                    break;
                case 4:
                    iArrK = N7.b.k(parcel, iB);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    iD = N7.b.D(parcel, iB);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    iArrK2 = N7.b.k(parcel, iB);
                    break;
                default:
                    N7.b.J(parcel, iB);
                    break;
            }
        }
        N7.b.u(parcel, iK);
        return new C0853c(c0862l, zW, zW2, iArrK, iD, iArrK2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C0853c[i10];
    }
}
