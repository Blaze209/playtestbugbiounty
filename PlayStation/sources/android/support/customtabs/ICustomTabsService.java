package android.support.customtabs;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface ICustomTabsService extends IInterface {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f13527h = "android$support$customtabs$ICustomTabsService".replace('$', '.');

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

    Bundle B1(String str, Bundle bundle);

    int I2(ICustomTabsCallback iCustomTabsCallback, String str, Bundle bundle);

    boolean M0(ICustomTabsCallback iCustomTabsCallback, Uri uri, Bundle bundle, List<Bundle> list);

    boolean Q2(ICustomTabsCallback iCustomTabsCallback);

    boolean R0(ICustomTabsCallback iCustomTabsCallback, int i10, Uri uri, Bundle bundle);

    boolean S1(long j10);

    boolean S2(ICustomTabsCallback iCustomTabsCallback, Uri uri, Bundle bundle);

    boolean T2(ICustomTabsCallback iCustomTabsCallback, Bundle bundle);

    boolean c3(ICustomTabsCallback iCustomTabsCallback, IBinder iBinder, Bundle bundle);

    boolean f1(ICustomTabsCallback iCustomTabsCallback, Uri uri, int i10, Bundle bundle);

    boolean i3(ICustomTabsCallback iCustomTabsCallback, Bundle bundle);

    boolean n4(ICustomTabsCallback iCustomTabsCallback, Bundle bundle);

    boolean w3(ICustomTabsCallback iCustomTabsCallback, Uri uri);

    public static abstract class Stub extends Binder implements ICustomTabsService {
        public Stub() {
            attachInterface(this, ICustomTabsService.f13527h);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            String str = ICustomTabsService.f13527h;
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i10 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            switch (i10) {
                case 2:
                    boolean zS1 = S1(parcel.readLong());
                    parcel2.writeNoException();
                    parcel2.writeInt(zS1 ? 1 : 0);
                    return true;
                case 3:
                    boolean zQ2 = Q2(ICustomTabsCallback.Stub.Z(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zQ2 ? 1 : 0);
                    return true;
                case 4:
                    ICustomTabsCallback iCustomTabsCallbackZ = ICustomTabsCallback.Stub.Z(parcel.readStrongBinder());
                    Uri uri = (Uri) a.c(parcel, Uri.CREATOR);
                    Parcelable.Creator creator = Bundle.CREATOR;
                    boolean zM0 = M0(iCustomTabsCallbackZ, uri, (Bundle) a.c(parcel, creator), parcel.createTypedArrayList(creator));
                    parcel2.writeNoException();
                    parcel2.writeInt(zM0 ? 1 : 0);
                    return true;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    Bundle bundleB1 = B1(parcel.readString(), (Bundle) a.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    a.d(parcel2, bundleB1, 1);
                    return true;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    boolean zI3 = i3(ICustomTabsCallback.Stub.Z(parcel.readStrongBinder()), (Bundle) a.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zI3 ? 1 : 0);
                    return true;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    boolean zW3 = w3(ICustomTabsCallback.Stub.Z(parcel.readStrongBinder()), (Uri) a.c(parcel, Uri.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zW3 ? 1 : 0);
                    return true;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    int iI2 = I2(ICustomTabsCallback.Stub.Z(parcel.readStrongBinder()), parcel.readString(), (Bundle) a.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(iI2);
                    return true;
                case 9:
                    boolean zR0 = R0(ICustomTabsCallback.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), (Uri) a.c(parcel, Uri.CREATOR), (Bundle) a.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zR0 ? 1 : 0);
                    return true;
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                    boolean zT2 = T2(ICustomTabsCallback.Stub.Z(parcel.readStrongBinder()), (Bundle) a.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zT2 ? 1 : 0);
                    return true;
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                    boolean zS2 = S2(ICustomTabsCallback.Stub.Z(parcel.readStrongBinder()), (Uri) a.c(parcel, Uri.CREATOR), (Bundle) a.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zS2 ? 1 : 0);
                    return true;
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                    boolean zF1 = f1(ICustomTabsCallback.Stub.Z(parcel.readStrongBinder()), (Uri) a.c(parcel, Uri.CREATOR), parcel.readInt(), (Bundle) a.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zF1 ? 1 : 0);
                    return true;
                case 13:
                    boolean zN4 = n4(ICustomTabsCallback.Stub.Z(parcel.readStrongBinder()), (Bundle) a.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zN4 ? 1 : 0);
                    return true;
                case 14:
                    boolean zC3 = c3(ICustomTabsCallback.Stub.Z(parcel.readStrongBinder()), parcel.readStrongBinder(), (Bundle) a.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zC3 ? 1 : 0);
                    return true;
                default:
                    return super.onTransact(i10, parcel, parcel2, i11);
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
