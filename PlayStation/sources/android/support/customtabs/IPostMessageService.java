package android.support.customtabs;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public interface IPostMessageService extends IInterface {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f13530j = "android$support$customtabs$IPostMessageService".replace('$', '.');

    public static class a {
        /* JADX INFO: Access modifiers changed from: private */
        public static <T> T b(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }
    }

    void M1(ICustomTabsCallback iCustomTabsCallback, Bundle bundle);

    void m2(ICustomTabsCallback iCustomTabsCallback, String str, Bundle bundle);

    public static abstract class Stub extends Binder implements IPostMessageService {
        public Stub() {
            attachInterface(this, IPostMessageService.f13530j);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            String str = IPostMessageService.f13530j;
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i10 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i10 == 2) {
                M1(ICustomTabsCallback.Stub.Z(parcel.readStrongBinder()), (Bundle) a.b(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
            } else {
                if (i10 != 3) {
                    return super.onTransact(i10, parcel, parcel2, i11);
                }
                m2(ICustomTabsCallback.Stub.Z(parcel.readStrongBinder()), parcel.readString(), (Bundle) a.b(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
            }
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
