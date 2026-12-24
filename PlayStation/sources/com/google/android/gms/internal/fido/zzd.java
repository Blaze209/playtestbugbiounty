package com.google.android.gms.internal.fido;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import p044c8.C1795a0;
import p044c8.W0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zzd extends zzb implements W0 {
    public zzd() {
        super("com.google.android.gms.fido.fido2.api.IBooleanCallback");
    }

    @Override // com.google.android.gms.internal.fido.zzb
    protected final boolean Z(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            int i12 = C1795a0.f22701b;
            int i13 = parcel.readInt();
            C1795a0.c(parcel);
            G1(i13 != 0);
        } else {
            if (i10 != 2) {
                return false;
            }
            Status status = (Status) C1795a0.a(parcel, Status.CREATOR);
            C1795a0.c(parcel);
            m0(status);
        }
        parcel2.writeNoException();
        return true;
    }
}
