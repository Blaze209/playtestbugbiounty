package com.google.android.gms.signin.internal;

import Z7.b;
import android.os.Parcel;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.google.android.gms.internal.base.zab;
import p183l8.d;
import p183l8.j;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zad extends zab implements d {
    public zad() {
        super("com.google.android.gms.signin.internal.ISignInCallbacks");
    }

    @Override // com.google.android.gms.internal.base.zab
    protected final boolean E4(int i10, Parcel parcel, Parcel parcel2, int i11) {
        switch (i10) {
            case 3:
                b.b(parcel);
                break;
            case 4:
                b.b(parcel);
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            default:
                return false;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                b.b(parcel);
                break;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                b.b(parcel);
                break;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                j jVar = (j) b.a(parcel, j.CREATOR);
                b.b(parcel);
                n3(jVar);
                break;
            case 9:
                b.b(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
