package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import p108g8.C2346a;
import p108g8.C2441i;
import p108g8.InterfaceC2463k;
import p108g8.L;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends C2346a implements InterfaceC2463k {
    b(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
    }

    @Override // p108g8.InterfaceC2463k
    public final a A3(IObjectWrapper iObjectWrapper, C2441i c2441i) {
        a aVar;
        Parcel parcelZ = Z();
        L.b(parcelZ, iObjectWrapper);
        L.a(parcelZ, c2441i);
        Parcel parcelH0 = h0(1, parcelZ);
        IBinder strongBinder = parcelH0.readStrongBinder();
        if (strongBinder == null) {
            aVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
            aVar = iInterfaceQueryLocalInterface instanceof a ? (a) iInterfaceQueryLocalInterface : new a(strongBinder);
        }
        parcelH0.recycle();
        return aVar;
    }
}
