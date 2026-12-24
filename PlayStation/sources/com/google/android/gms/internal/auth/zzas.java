package com.google.android.gms.internal.auth;

import android.os.Parcel;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zzas extends zzb implements f {
    public zzas() {
        super("com.google.android.gms.auth.api.accounttransfer.internal.IAccountTransferCallbacks");
    }

    @Override // com.google.android.gms.internal.auth.zzb
    protected final boolean Z(int i10, Parcel parcel, Parcel parcel2, int i11) {
        switch (i10) {
            case 1:
                Status status = (Status) n.a(parcel, Status.CREATOR);
                n.b(parcel);
                a2(status);
                return true;
            case 2:
                Status status2 = (Status) n.a(parcel, Status.CREATOR);
                com.google.android.gms.auth.api.accounttransfer.h hVar = (com.google.android.gms.auth.api.accounttransfer.h) n.a(parcel, com.google.android.gms.auth.api.accounttransfer.h.CREATOR);
                n.b(parcel);
                i1(status2, hVar);
                return true;
            case 3:
                Status status3 = (Status) n.a(parcel, Status.CREATOR);
                com.google.android.gms.auth.api.accounttransfer.b bVar = (com.google.android.gms.auth.api.accounttransfer.b) n.a(parcel, com.google.android.gms.auth.api.accounttransfer.b.CREATOR);
                n.b(parcel);
                a4(status3, bVar);
                return true;
            case 4:
                e0();
                return true;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                Status status4 = (Status) n.a(parcel, Status.CREATOR);
                n.b(parcel);
                x0(status4);
                return true;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                byte[] bArrCreateByteArray = parcel.createByteArray();
                n.b(parcel);
                T1(bArrCreateByteArray);
                return true;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                com.google.android.gms.auth.api.accounttransfer.a aVar = (com.google.android.gms.auth.api.accounttransfer.a) n.a(parcel, com.google.android.gms.auth.api.accounttransfer.a.CREATOR);
                n.b(parcel);
                I0(aVar);
                return true;
            default:
                return false;
        }
    }
}
