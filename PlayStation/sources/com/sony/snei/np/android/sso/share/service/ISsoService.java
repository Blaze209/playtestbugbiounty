package com.sony.snei.np.android.sso.share.service;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public interface ISsoService extends IInterface {
    boolean t0(Bundle bundle);

    Bundle v4(Bundle bundle);

    public static abstract class Stub extends Binder implements ISsoService {

        private static class a implements ISsoService {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public static ISsoService f30088u;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private IBinder f30089q;

            a(IBinder iBinder) {
                this.f30089q = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f30089q;
            }

            @Override // com.sony.snei.np.android.sso.share.service.ISsoService
            public boolean t0(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.sony.snei.np.android.sso.share.service.ISsoService");
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.f30089q.transact(2, parcelObtain, parcelObtain2, 0) && Stub.h0() != null) {
                        return Stub.h0().t0(bundle);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sony.snei.np.android.sso.share.service.ISsoService
            public Bundle v4(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.sony.snei.np.android.sso.share.service.ISsoService");
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.f30089q.transact(1, parcelObtain, parcelObtain2, 0) && Stub.h0() != null) {
                        return Stub.h0().v4(bundle);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "com.sony.snei.np.android.sso.share.service.ISsoService");
        }

        public static ISsoService Z(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.sony.snei.np.android.sso.share.service.ISsoService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ISsoService)) ? new a(iBinder) : (ISsoService) iInterfaceQueryLocalInterface;
        }

        public static ISsoService h0() {
            return a.f30088u;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            if (i10 == 1) {
                parcel.enforceInterface("com.sony.snei.np.android.sso.share.service.ISsoService");
                Bundle bundleV4 = v4(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                if (bundleV4 != null) {
                    parcel2.writeInt(1);
                    bundleV4.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            }
            if (i10 != 2) {
                if (i10 != 1598968902) {
                    return super.onTransact(i10, parcel, parcel2, i11);
                }
                parcel2.writeString("com.sony.snei.np.android.sso.share.service.ISsoService");
                return true;
            }
            parcel.enforceInterface("com.sony.snei.np.android.sso.share.service.ISsoService");
            boolean zT0 = t0(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
            parcel2.writeNoException();
            parcel2.writeInt(zT0 ? 1 : 0);
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
