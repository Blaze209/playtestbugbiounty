package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.google.android.gms.common.api.Scope;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = N7.b.K(parcel);
        ArrayList arrayListT = null;
        Account account = null;
        String strP = null;
        String strP2 = null;
        ArrayList arrayListT2 = null;
        String strP3 = null;
        int iD = 0;
        boolean zW = false;
        boolean zW2 = false;
        boolean zW3 = false;
        while (parcel.dataPosition() < iK) {
            int iB = N7.b.B(parcel);
            switch (N7.b.v(iB)) {
                case 1:
                    iD = N7.b.D(parcel, iB);
                    break;
                case 2:
                    arrayListT = N7.b.t(parcel, iB, Scope.CREATOR);
                    break;
                case 3:
                    account = (Account) N7.b.o(parcel, iB, Account.CREATOR);
                    break;
                case 4:
                    zW = N7.b.w(parcel, iB);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    zW2 = N7.b.w(parcel, iB);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    zW3 = N7.b.w(parcel, iB);
                    break;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    strP = N7.b.p(parcel, iB);
                    break;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    strP2 = N7.b.p(parcel, iB);
                    break;
                case 9:
                    arrayListT2 = N7.b.t(parcel, iB, com.google.android.gms.auth.api.signin.internal.a.CREATOR);
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                    strP3 = N7.b.p(parcel, iB);
                    break;
                default:
                    N7.b.J(parcel, iB);
                    break;
            }
        }
        N7.b.u(parcel, iK);
        return new GoogleSignInOptions(iD, arrayListT, account, zW, zW2, zW3, strP, strP2, arrayListT2, strP3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new GoogleSignInOptions[i10];
    }
}
