package com.google.android.gms.internal.auth;

import android.os.Parcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbf extends zzb implements h {
    public zzbf() {
        super("com.google.android.gms.auth.api.internal.IAuthCallbacks");
    }

    @Override // com.google.android.gms.internal.auth.zzb
    protected final boolean Z(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            H7.b bVar = (H7.b) n.a(parcel, H7.b.CREATOR);
            n.b(parcel);
            f3(bVar);
        } else {
            if (i10 != 2) {
                return false;
            }
            String string = parcel.readString();
            n.b(parcel);
            v0(string);
        }
        parcel2.writeNoException();
        return true;
    }
}
