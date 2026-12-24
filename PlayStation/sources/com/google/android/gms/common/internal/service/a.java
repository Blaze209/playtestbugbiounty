package com.google.android.gms.common.internal.service;

import M7.C0864n;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends Z7.a implements IInterface {
    a(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService");
    }

    public final void E4(C0864n c0864n) {
        Parcel parcelZ = Z();
        Z7.b.c(parcelZ, c0864n);
        o0(1, parcelZ);
    }
}
