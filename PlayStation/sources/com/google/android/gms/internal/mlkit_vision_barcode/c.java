package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.ArrayList;
import java.util.List;
import p108g8.C2346a;
import p108g8.Ea;
import p108g8.L;
import p108g8.oa;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends C2346a implements IInterface {
    c(IBinder iBinder) {
        super(iBinder, "com.google.mlkit.vision.barcode.aidls.IBarcodeScanner");
    }

    public final List E4(IObjectWrapper iObjectWrapper, Ea ea2) {
        Parcel parcelZ = Z();
        L.b(parcelZ, iObjectWrapper);
        L.a(parcelZ, ea2);
        Parcel parcelH0 = h0(3, parcelZ);
        ArrayList arrayListCreateTypedArrayList = parcelH0.createTypedArrayList(oa.CREATOR);
        parcelH0.recycle();
        return arrayListCreateTypedArrayList;
    }

    public final void F4() {
        o0(2, Z());
    }

    public final void e0() {
        o0(1, Z());
    }
}
