package com.google.android.gms.internal.p000authapi;

import G7.h;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class s extends a implements IInterface {
    s(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.api.identity.internal.ICredentialSavingService");
    }

    public final void o0(w wVar, h hVar) {
        Parcel parcelZ = Z();
        m.d(parcelZ, wVar);
        m.c(parcelZ, hVar);
        h0(2, parcelZ);
    }
}
