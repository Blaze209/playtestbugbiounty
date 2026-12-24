package com.google.android.finsky.externalreferrer;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.a.b;
import com.google.android.a.c;

/* JADX INFO: loaded from: classes2.dex */
public interface IGetInstallReferrerService extends IInterface {

    public static abstract class Stub extends b implements IGetInstallReferrerService {

        public static class a extends com.google.android.a.a implements IGetInstallReferrerService {
            a(IBinder iBinder) {
                super(iBinder);
            }

            @Override // com.google.android.finsky.externalreferrer.IGetInstallReferrerService
            public final Bundle E1(Bundle bundle) {
                Parcel parcelZ = Z();
                c.b(parcelZ, bundle);
                Parcel parcelH0 = h0(parcelZ);
                Bundle bundle2 = (Bundle) c.a(parcelH0, Bundle.CREATOR);
                parcelH0.recycle();
                return bundle2;
            }
        }

        public static IGetInstallReferrerService h0(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            return iInterfaceQueryLocalInterface instanceof IGetInstallReferrerService ? (IGetInstallReferrerService) iInterfaceQueryLocalInterface : new a(iBinder);
        }

        @Override // com.google.android.a.b
        protected final boolean Z(int i10, Parcel parcel, Parcel parcel2) {
            if (i10 != 1) {
                return false;
            }
            Bundle bundleE1 = E1((Bundle) c.a(parcel, Bundle.CREATOR));
            parcel2.writeNoException();
            c.c(parcel2, bundleE1);
            return true;
        }
    }

    Bundle E1(Bundle bundle);
}
