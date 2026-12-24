package com.google.android.gms.auth.api.signin.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class p extends com.google.android.gms.internal.p000authapi.a implements IInterface {
    p(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService");
    }

    public final void E4(o oVar, GoogleSignInOptions googleSignInOptions) {
        Parcel parcelZ = Z();
        com.google.android.gms.internal.p000authapi.m.d(parcelZ, oVar);
        com.google.android.gms.internal.p000authapi.m.c(parcelZ, googleSignInOptions);
        h0(102, parcelZ);
    }

    public final void o0(o oVar, GoogleSignInOptions googleSignInOptions) {
        Parcel parcelZ = Z();
        com.google.android.gms.internal.p000authapi.m.d(parcelZ, oVar);
        com.google.android.gms.internal.p000authapi.m.c(parcelZ, googleSignInOptions);
        h0(103, parcelZ);
    }
}
