package com.google.android.gms.common.internal;

import M7.InterfaceC0855e;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.common.zzb;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zzac extends zzb implements InterfaceC0855e {
    public zzac() {
        super("com.google.android.gms.common.internal.IGmsCallbacks");
    }

    @Override // com.google.android.gms.internal.common.zzb
    protected final boolean Z(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            int i12 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) p028b8.b.a(parcel, Bundle.CREATOR);
            p028b8.b.b(parcel);
            p2(i12, strongBinder, bundle);
        } else if (i10 == 2) {
            int i13 = parcel.readInt();
            Bundle bundle2 = (Bundle) p028b8.b.a(parcel, Bundle.CREATOR);
            p028b8.b.b(parcel);
            y1(i13, bundle2);
        } else {
            if (i10 != 3) {
                return false;
            }
            int i14 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            q qVar = (q) p028b8.b.a(parcel, q.CREATOR);
            p028b8.b.b(parcel);
            Z3(i14, strongBinder2, qVar);
        }
        parcel2.writeNoException();
        return true;
    }
}
