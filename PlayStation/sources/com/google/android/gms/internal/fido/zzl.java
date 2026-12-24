package com.google.android.gms.internal.fido;

import android.app.PendingIntent;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import p044c8.C1795a0;
import p044c8.a1;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zzl extends zzb implements a1 {
    public zzl() {
        super("com.google.android.gms.fido.fido2.internal.privileged.IFido2PrivilegedCallbacks");
    }

    @Override // com.google.android.gms.internal.fido.zzb
    protected final boolean Z(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            return false;
        }
        Status status = (Status) C1795a0.a(parcel, Status.CREATOR);
        PendingIntent pendingIntent = (PendingIntent) C1795a0.a(parcel, PendingIntent.CREATOR);
        C1795a0.c(parcel);
        t(status, pendingIntent);
        return true;
    }
}
