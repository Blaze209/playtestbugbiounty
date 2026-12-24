package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import p108g8.C2346a;
import p108g8.C2474l;
import p108g8.C2592v8;
import p108g8.L;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends C2346a implements IInterface {
    a(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
    }

    public final void E4() {
        o0(3, Z());
    }

    public final C2592v8[] F4(IObjectWrapper iObjectWrapper, C2474l c2474l) {
        Parcel parcelZ = Z();
        L.b(parcelZ, iObjectWrapper);
        L.a(parcelZ, c2474l);
        Parcel parcelH0 = h0(1, parcelZ);
        C2592v8[] c2592v8Arr = (C2592v8[]) parcelH0.createTypedArray(C2592v8.CREATOR);
        parcelH0.recycle();
        return c2592v8Arr;
    }

    public final C2592v8[] G4(IObjectWrapper iObjectWrapper, C2474l c2474l) {
        Parcel parcelZ = Z();
        L.b(parcelZ, iObjectWrapper);
        L.a(parcelZ, c2474l);
        Parcel parcelH0 = h0(2, parcelZ);
        C2592v8[] c2592v8Arr = (C2592v8[]) parcelH0.createTypedArray(C2592v8.CREATOR);
        parcelH0.recycle();
        return c2592v8Arr;
    }
}
