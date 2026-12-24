package com.sony.snei.np.android.sso.share.service;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public interface ISsoServiceResponse extends IInterface {
    void s2(Bundle bundle, Bundle bundle2);

    public static abstract class Stub extends Binder implements ISsoServiceResponse {

        private static class a implements ISsoServiceResponse {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public static ISsoServiceResponse f30090u;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private IBinder f30091q;

            a(IBinder iBinder) {
                this.f30091q = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f30091q;
            }

            @Override // com.sony.snei.np.android.sso.share.service.ISsoServiceResponse
            public void s2(Bundle bundle, Bundle bundle2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.sony.snei.np.android.sso.share.service.ISsoServiceResponse");
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (bundle2 != null) {
                        parcelObtain.writeInt(1);
                        bundle2.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.f30091q.transact(1, parcelObtain, parcelObtain2, 0) || Stub.h0() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.h0().s2(bundle, bundle2);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "com.sony.snei.np.android.sso.share.service.ISsoServiceResponse");
        }

        public static ISsoServiceResponse Z(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.sony.snei.np.android.sso.share.service.ISsoServiceResponse");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ISsoServiceResponse)) ? new a(iBinder) : (ISsoServiceResponse) iInterfaceQueryLocalInterface;
        }

        public static ISsoServiceResponse h0() {
            return a.f30090u;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            if (i10 != 1) {
                if (i10 != 1598968902) {
                    return super.onTransact(i10, parcel, parcel2, i11);
                }
                parcel2.writeString("com.sony.snei.np.android.sso.share.service.ISsoServiceResponse");
                return true;
            }
            parcel.enforceInterface("com.sony.snei.np.android.sso.share.service.ISsoServiceResponse");
            s2(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
            parcel2.writeNoException();
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
