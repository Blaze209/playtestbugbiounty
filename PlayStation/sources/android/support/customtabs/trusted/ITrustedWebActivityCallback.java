package android.support.customtabs.trusted;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public interface ITrustedWebActivityCallback extends IInterface {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f13531k = "android$support$customtabs$trusted$ITrustedWebActivityCallback".replace('$', '.');

    public static class a {
        /* JADX INFO: Access modifiers changed from: private */
        public static <T> T b(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }
    }

    void b4(String str, Bundle bundle);

    public static abstract class Stub extends Binder implements ITrustedWebActivityCallback {

        private static class a implements ITrustedWebActivityCallback {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private IBinder f13532q;

            a(IBinder iBinder) {
                this.f13532q = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f13532q;
            }
        }

        public Stub() {
            attachInterface(this, ITrustedWebActivityCallback.f13531k);
        }

        public static ITrustedWebActivityCallback Z(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(ITrustedWebActivityCallback.f13531k);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ITrustedWebActivityCallback)) ? new a(iBinder) : (ITrustedWebActivityCallback) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            String str = ITrustedWebActivityCallback.f13531k;
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i10 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i10 != 2) {
                return super.onTransact(i10, parcel, parcel2, i11);
            }
            b4(parcel.readString(), (Bundle) a.b(parcel, Bundle.CREATOR));
            parcel2.writeNoException();
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
