package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class n extends p028b8.a implements IInterface {
    n(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
    }

    public final IObjectWrapper E4(IObjectWrapper iObjectWrapper, String str, int i10, IObjectWrapper iObjectWrapper2) {
        Parcel parcelH0 = h0();
        p028b8.b.d(parcelH0, iObjectWrapper);
        parcelH0.writeString(str);
        parcelH0.writeInt(i10);
        p028b8.b.d(parcelH0, iObjectWrapper2);
        Parcel parcelZ = Z(3, parcelH0);
        IObjectWrapper iObjectWrapperH0 = IObjectWrapper.Stub.h0(parcelZ.readStrongBinder());
        parcelZ.recycle();
        return iObjectWrapperH0;
    }

    public final IObjectWrapper o0(IObjectWrapper iObjectWrapper, String str, int i10, IObjectWrapper iObjectWrapper2) {
        Parcel parcelH0 = h0();
        p028b8.b.d(parcelH0, iObjectWrapper);
        parcelH0.writeString(str);
        parcelH0.writeInt(i10);
        p028b8.b.d(parcelH0, iObjectWrapper2);
        Parcel parcelZ = Z(2, parcelH0);
        IObjectWrapper iObjectWrapperH0 = IObjectWrapper.Stub.h0(parcelZ.readStrongBinder());
        parcelZ.recycle();
        return iObjectWrapperH0;
    }
}
