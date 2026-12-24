package com.google.android.gms.common.internal;

import M7.InterfaceC0855e;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
final class k implements IGmsServiceBroker {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final IBinder f26790q;

    k(IBinder iBinder) {
        this.f26790q = iBinder;
    }

    @Override // com.google.android.gms.common.internal.IGmsServiceBroker
    public final void M3(InterfaceC0855e interfaceC0855e, b bVar) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            parcelObtain.writeStrongBinder(interfaceC0855e != null ? interfaceC0855e.asBinder() : null);
            if (bVar != null) {
                parcelObtain.writeInt(1);
                s.a(bVar, parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            this.f26790q.transact(46, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f26790q;
    }
}
