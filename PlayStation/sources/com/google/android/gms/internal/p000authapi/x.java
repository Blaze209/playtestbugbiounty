package com.google.android.gms.internal.p000authapi;

import G7.b;
import G7.e;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.internal.IStatusCallback;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class x extends a implements IInterface {
    x(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.api.identity.internal.ISignInService");
    }

    public final void E4(u uVar, e eVar) {
        Parcel parcelZ = Z();
        m.d(parcelZ, uVar);
        m.c(parcelZ, eVar);
        h0(3, parcelZ);
    }

    public final void F4(IStatusCallback iStatusCallback, String str) {
        Parcel parcelZ = Z();
        m.d(parcelZ, iStatusCallback);
        parcelZ.writeString(str);
        h0(2, parcelZ);
    }

    public final void o0(r rVar, b bVar) {
        Parcel parcelZ = Z();
        m.d(parcelZ, rVar);
        m.c(parcelZ, bVar);
        h0(1, parcelZ);
    }
}
