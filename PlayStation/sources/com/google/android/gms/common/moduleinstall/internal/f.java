package com.google.android.gms.common.moduleinstall.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.internal.IStatusCallback;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends Z7.a implements IInterface {
    f(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService");
    }

    public final void E4(e eVar, a aVar) {
        Parcel parcelZ = Z();
        Z7.b.d(parcelZ, eVar);
        Z7.b.c(parcelZ, aVar);
        h0(1, parcelZ);
    }

    public final void F4(e eVar, a aVar, g gVar) {
        Parcel parcelZ = Z();
        Z7.b.d(parcelZ, eVar);
        Z7.b.c(parcelZ, aVar);
        Z7.b.d(parcelZ, gVar);
        h0(2, parcelZ);
    }

    public final void G4(IStatusCallback iStatusCallback, g gVar) {
        Parcel parcelZ = Z();
        Z7.b.d(parcelZ, iStatusCallback);
        Z7.b.d(parcelZ, gVar);
        h0(6, parcelZ);
    }
}
