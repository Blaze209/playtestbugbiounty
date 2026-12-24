package com.google.android.gms.internal.fido;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import p044c8.C1795a0;
import p044c8.X0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zzf extends zzb implements X0 {
    public zzf() {
        super("com.google.android.gms.fido.fido2.api.ICredentialListCallback");
    }

    @Override // com.google.android.gms.internal.fido.zzb
    protected final boolean Z(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            ArrayList arrayListB = C1795a0.b(parcel);
            C1795a0.c(parcel);
            j3(arrayListB);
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
