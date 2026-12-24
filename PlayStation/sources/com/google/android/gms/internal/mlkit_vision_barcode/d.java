package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import p108g8.C2346a;
import p108g8.L;
import p108g8.qa;
import p108g8.ya;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends C2346a implements ya {
    d(IBinder iBinder) {
        super(iBinder, "com.google.mlkit.vision.barcode.aidls.IBarcodeScannerCreator");
    }

    @Override // p108g8.ya
    public final c l1(IObjectWrapper iObjectWrapper, qa qaVar) {
        c cVar;
        Parcel parcelZ = Z();
        L.b(parcelZ, iObjectWrapper);
        L.a(parcelZ, qaVar);
        Parcel parcelH0 = h0(1, parcelZ);
        IBinder strongBinder = parcelH0.readStrongBinder();
        if (strongBinder == null) {
            cVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.mlkit.vision.barcode.aidls.IBarcodeScanner");
            cVar = iInterfaceQueryLocalInterface instanceof c ? (c) iInterfaceQueryLocalInterface : new c(strongBinder);
        }
        parcelH0.recycle();
        return cVar;
    }
}
