package com.google.android.gms.common.internal;

import M7.H;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.common.zzb;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zzz extends zzb implements H {
    public zzz() {
        super("com.google.android.gms.common.internal.ICertData");
    }

    @Override // com.google.android.gms.internal.common.zzb
    protected final boolean Z(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            IObjectWrapper iObjectWrapperK = k();
            parcel2.writeNoException();
            p028b8.b.d(parcel2, iObjectWrapperK);
        } else {
            if (i10 != 2) {
                return false;
            }
            int iL = l();
            parcel2.writeNoException();
            parcel2.writeInt(iL);
        }
        return true;
    }
}
