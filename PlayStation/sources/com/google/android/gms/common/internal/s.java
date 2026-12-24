package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.google.android.gms.common.api.Scope;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class s implements Parcelable.Creator {
    static void a(b bVar, Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.k(parcel, 1, bVar.f26765q);
        N7.c.k(parcel, 2, bVar.f26766u);
        N7.c.k(parcel, 3, bVar.f26767v);
        N7.c.s(parcel, 4, bVar.f26768w, false);
        N7.c.j(parcel, 5, bVar.f26769x, false);
        N7.c.v(parcel, 6, bVar.f26770y, i10, false);
        N7.c.e(parcel, 7, bVar.f26771z, false);
        N7.c.q(parcel, 8, bVar.f26758A, i10, false);
        N7.c.v(parcel, 10, bVar.f26759B, i10, false);
        N7.c.v(parcel, 11, bVar.f26760C, i10, false);
        N7.c.c(parcel, 12, bVar.f26761D);
        N7.c.k(parcel, 13, bVar.f26762E);
        N7.c.c(parcel, 14, bVar.f26763F);
        N7.c.s(parcel, 15, bVar.i(), false);
        N7.c.b(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = N7.b.K(parcel);
        Scope[] scopeArr = b.f26756H;
        Bundle bundle = new Bundle();
        com.google.android.gms.common.c[] cVarArr = b.f26757I;
        com.google.android.gms.common.c[] cVarArr2 = cVarArr;
        String strP = null;
        IBinder iBinderC = null;
        Account account = null;
        String strP2 = null;
        int iD = 0;
        int iD2 = 0;
        int iD3 = 0;
        boolean zW = false;
        int iD4 = 0;
        boolean zW2 = false;
        while (parcel.dataPosition() < iK) {
            int iB = N7.b.B(parcel);
            switch (N7.b.v(iB)) {
                case 1:
                    iD = N7.b.D(parcel, iB);
                    break;
                case 2:
                    iD2 = N7.b.D(parcel, iB);
                    break;
                case 3:
                    iD3 = N7.b.D(parcel, iB);
                    break;
                case 4:
                    strP = N7.b.p(parcel, iB);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    iBinderC = N7.b.C(parcel, iB);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    scopeArr = (Scope[]) N7.b.s(parcel, iB, Scope.CREATOR);
                    break;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    bundle = N7.b.f(parcel, iB);
                    break;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    account = (Account) N7.b.o(parcel, iB, Account.CREATOR);
                    break;
                case 9:
                default:
                    N7.b.J(parcel, iB);
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                    cVarArr = (com.google.android.gms.common.c[]) N7.b.s(parcel, iB, com.google.android.gms.common.c.CREATOR);
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                    cVarArr2 = (com.google.android.gms.common.c[]) N7.b.s(parcel, iB, com.google.android.gms.common.c.CREATOR);
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                    zW = N7.b.w(parcel, iB);
                    break;
                case 13:
                    iD4 = N7.b.D(parcel, iB);
                    break;
                case 14:
                    zW2 = N7.b.w(parcel, iB);
                    break;
                case 15:
                    strP2 = N7.b.p(parcel, iB);
                    break;
            }
        }
        N7.b.u(parcel, iK);
        return new b(iD, iD2, iD3, strP, iBinderC, scopeArr, bundle, account, cVarArr, cVarArr2, zW, iD4, zW2, strP2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new b[i10];
    }
}
