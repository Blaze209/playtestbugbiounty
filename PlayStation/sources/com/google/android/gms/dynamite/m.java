package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class m extends p028b8.a implements IInterface {
    m(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    public final int E4(IObjectWrapper iObjectWrapper, String str, boolean z10) {
        Parcel parcelH0 = h0();
        p028b8.b.d(parcelH0, iObjectWrapper);
        parcelH0.writeString(str);
        parcelH0.writeInt(z10 ? 1 : 0);
        Parcel parcelZ = Z(3, parcelH0);
        int i10 = parcelZ.readInt();
        parcelZ.recycle();
        return i10;
    }

    public final int F4(IObjectWrapper iObjectWrapper, String str, boolean z10) {
        Parcel parcelH0 = h0();
        p028b8.b.d(parcelH0, iObjectWrapper);
        parcelH0.writeString(str);
        parcelH0.writeInt(z10 ? 1 : 0);
        Parcel parcelZ = Z(5, parcelH0);
        int i10 = parcelZ.readInt();
        parcelZ.recycle();
        return i10;
    }

    public final IObjectWrapper G4(IObjectWrapper iObjectWrapper, String str, int i10) {
        Parcel parcelH0 = h0();
        p028b8.b.d(parcelH0, iObjectWrapper);
        parcelH0.writeString(str);
        parcelH0.writeInt(i10);
        Parcel parcelZ = Z(2, parcelH0);
        IObjectWrapper iObjectWrapperH0 = IObjectWrapper.Stub.h0(parcelZ.readStrongBinder());
        parcelZ.recycle();
        return iObjectWrapperH0;
    }

    public final IObjectWrapper H4(IObjectWrapper iObjectWrapper, String str, int i10, IObjectWrapper iObjectWrapper2) {
        Parcel parcelH0 = h0();
        p028b8.b.d(parcelH0, iObjectWrapper);
        parcelH0.writeString(str);
        parcelH0.writeInt(i10);
        p028b8.b.d(parcelH0, iObjectWrapper2);
        Parcel parcelZ = Z(8, parcelH0);
        IObjectWrapper iObjectWrapperH0 = IObjectWrapper.Stub.h0(parcelZ.readStrongBinder());
        parcelZ.recycle();
        return iObjectWrapperH0;
    }

    public final IObjectWrapper I4(IObjectWrapper iObjectWrapper, String str, int i10) {
        Parcel parcelH0 = h0();
        p028b8.b.d(parcelH0, iObjectWrapper);
        parcelH0.writeString(str);
        parcelH0.writeInt(i10);
        Parcel parcelZ = Z(4, parcelH0);
        IObjectWrapper iObjectWrapperH0 = IObjectWrapper.Stub.h0(parcelZ.readStrongBinder());
        parcelZ.recycle();
        return iObjectWrapperH0;
    }

    public final IObjectWrapper J4(IObjectWrapper iObjectWrapper, String str, boolean z10, long j10) {
        Parcel parcelH0 = h0();
        p028b8.b.d(parcelH0, iObjectWrapper);
        parcelH0.writeString(str);
        parcelH0.writeInt(z10 ? 1 : 0);
        parcelH0.writeLong(j10);
        Parcel parcelZ = Z(7, parcelH0);
        IObjectWrapper iObjectWrapperH0 = IObjectWrapper.Stub.h0(parcelZ.readStrongBinder());
        parcelZ.recycle();
        return iObjectWrapperH0;
    }

    public final int o0() {
        Parcel parcelZ = Z(6, h0());
        int i10 = parcelZ.readInt();
        parcelZ.recycle();
        return i10;
    }
}
