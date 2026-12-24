package android.support.customtabs.trusted;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;

/* JADX INFO: loaded from: classes.dex */
public interface ITrustedWebActivityService extends IInterface {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f13533l = "android$support$customtabs$trusted$ITrustedWebActivityService".replace('$', '.');

    public static class a {
        /* JADX INFO: Access modifiers changed from: private */
        public static <T> T c(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void d(Parcel parcel, T t10, int i10) {
            if (t10 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t10.writeToParcel(parcel, i10);
            }
        }
    }

    Bundle D2();

    Bundle H2(Bundle bundle);

    Bundle J1(String str, Bundle bundle, IBinder iBinder);

    Bundle Y0();

    void b3(Bundle bundle);

    Bundle d3(Bundle bundle);

    int w2();

    public static abstract class Stub extends Binder implements ITrustedWebActivityService {
        public Stub() {
            attachInterface(this, ITrustedWebActivityService.f13533l);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            String str = ITrustedWebActivityService.f13533l;
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i10 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            switch (i10) {
                case 2:
                    Bundle bundleD3 = d3((Bundle) a.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    a.d(parcel2, bundleD3, 1);
                    return true;
                case 3:
                    b3((Bundle) a.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 4:
                    int iW2 = w2();
                    parcel2.writeNoException();
                    parcel2.writeInt(iW2);
                    return true;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    Bundle bundleY0 = Y0();
                    parcel2.writeNoException();
                    a.d(parcel2, bundleY0, 1);
                    return true;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    Bundle bundleH2 = H2((Bundle) a.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    a.d(parcel2, bundleH2, 1);
                    return true;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    Bundle bundleD2 = D2();
                    parcel2.writeNoException();
                    a.d(parcel2, bundleD2, 1);
                    return true;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                default:
                    return super.onTransact(i10, parcel, parcel2, i11);
                case 9:
                    Bundle bundleJ1 = J1(parcel.readString(), (Bundle) a.c(parcel, Bundle.CREATOR), parcel.readStrongBinder());
                    parcel2.writeNoException();
                    a.d(parcel2, bundleJ1, 1);
                    return true;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
