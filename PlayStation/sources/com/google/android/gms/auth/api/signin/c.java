package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.google.android.gms.common.api.Scope;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = N7.b.K(parcel);
        String strP = null;
        String strP2 = null;
        String strP3 = null;
        String strP4 = null;
        Uri uri = null;
        String strP5 = null;
        String strP6 = null;
        ArrayList arrayListT = null;
        String strP7 = null;
        String strP8 = null;
        long jF = 0;
        int iD = 0;
        while (parcel.dataPosition() < iK) {
            int iB = N7.b.B(parcel);
            switch (N7.b.v(iB)) {
                case 1:
                    iD = N7.b.D(parcel, iB);
                    break;
                case 2:
                    strP = N7.b.p(parcel, iB);
                    break;
                case 3:
                    strP2 = N7.b.p(parcel, iB);
                    break;
                case 4:
                    strP3 = N7.b.p(parcel, iB);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    strP4 = N7.b.p(parcel, iB);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    uri = (Uri) N7.b.o(parcel, iB, Uri.CREATOR);
                    break;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    strP5 = N7.b.p(parcel, iB);
                    break;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    jF = N7.b.F(parcel, iB);
                    break;
                case 9:
                    strP6 = N7.b.p(parcel, iB);
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                    arrayListT = N7.b.t(parcel, iB, Scope.CREATOR);
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                    strP7 = N7.b.p(parcel, iB);
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                    strP8 = N7.b.p(parcel, iB);
                    break;
                default:
                    N7.b.J(parcel, iB);
                    break;
            }
        }
        N7.b.u(parcel, iK);
        return new GoogleSignInAccount(iD, strP, strP2, strP3, strP4, uri, strP5, jF, strP6, arrayListT, strP7, strP8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new GoogleSignInAccount[i10];
    }
}
