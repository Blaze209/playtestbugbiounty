package com.google.android.gms.auth.api.accounttransfer;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import app.notifee.core.event.BlockStateEvent;
import java.util.HashSet;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
/* JADX INFO: loaded from: classes2.dex */
public final class i implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = N7.b.K(parcel);
        HashSet hashSet = new HashSet();
        int iD = 0;
        String strP = null;
        byte[] bArrG = null;
        PendingIntent pendingIntent = null;
        a aVar = null;
        int iD2 = 0;
        while (parcel.dataPosition() < iK) {
            int iB = N7.b.B(parcel);
            switch (N7.b.v(iB)) {
                case 1:
                    iD = N7.b.D(parcel, iB);
                    hashSet.add(1);
                    break;
                case 2:
                    strP = N7.b.p(parcel, iB);
                    hashSet.add(2);
                    break;
                case 3:
                    iD2 = N7.b.D(parcel, iB);
                    hashSet.add(3);
                    break;
                case 4:
                    bArrG = N7.b.g(parcel, iB);
                    hashSet.add(4);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    pendingIntent = (PendingIntent) N7.b.o(parcel, iB, PendingIntent.CREATOR);
                    hashSet.add(5);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    aVar = (a) N7.b.o(parcel, iB, a.CREATOR);
                    hashSet.add(6);
                    break;
                default:
                    N7.b.J(parcel, iB);
                    break;
            }
        }
        if (parcel.dataPosition() == iK) {
            return new h(hashSet, iD, strP, iD2, bArrG, pendingIntent, aVar);
        }
        throw new N7.b.a("Overread allowed size end=" + iK, parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new h[i10];
    }
}
