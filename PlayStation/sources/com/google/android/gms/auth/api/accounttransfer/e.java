package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import app.notifee.core.event.BlockStateEvent;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = N7.b.K(parcel);
        ArrayList<String> arrayListR = null;
        ArrayList<String> arrayListR2 = null;
        ArrayList<String> arrayListR3 = null;
        ArrayList<String> arrayListR4 = null;
        ArrayList<String> arrayListR5 = null;
        int iD = 0;
        while (parcel.dataPosition() < iK) {
            int iB = N7.b.B(parcel);
            switch (N7.b.v(iB)) {
                case 1:
                    iD = N7.b.D(parcel, iB);
                    break;
                case 2:
                    arrayListR = N7.b.r(parcel, iB);
                    break;
                case 3:
                    arrayListR2 = N7.b.r(parcel, iB);
                    break;
                case 4:
                    arrayListR3 = N7.b.r(parcel, iB);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    arrayListR4 = N7.b.r(parcel, iB);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    arrayListR5 = N7.b.r(parcel, iB);
                    break;
                default:
                    N7.b.J(parcel, iB);
                    break;
            }
        }
        N7.b.u(parcel, iK);
        return new d(iD, arrayListR, arrayListR2, arrayListR3, arrayListR4, arrayListR5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new d[i10];
    }
}
