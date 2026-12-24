package androidx.work.multiprocess;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;

/* JADX INFO: loaded from: classes.dex */
public interface IWorkManagerImpl extends IInterface {
    void D4(byte[] bArr, IWorkManagerImplCallback iWorkManagerImplCallback);

    void F3(String str, byte[] bArr, IWorkManagerImplCallback iWorkManagerImplCallback);

    void Q0(String str, IWorkManagerImplCallback iWorkManagerImplCallback);

    void S3(String str, IWorkManagerImplCallback iWorkManagerImplCallback);

    void V2(String str, IWorkManagerImplCallback iWorkManagerImplCallback);

    void W1(byte[] bArr, IWorkManagerImplCallback iWorkManagerImplCallback);

    void Z0(byte[] bArr, IWorkManagerImplCallback iWorkManagerImplCallback);

    void d1(IWorkManagerImplCallback iWorkManagerImplCallback);

    void u3(byte[] bArr, IWorkManagerImplCallback iWorkManagerImplCallback);

    void w4(byte[] bArr, IWorkManagerImplCallback iWorkManagerImplCallback);

    public static abstract class Stub extends Binder implements IWorkManagerImpl {
        public Stub() {
            attachInterface(this, "androidx.work.multiprocess.IWorkManagerImpl");
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface("androidx.work.multiprocess.IWorkManagerImpl");
            }
            if (i10 == 1598968902) {
                parcel2.writeString("androidx.work.multiprocess.IWorkManagerImpl");
                return true;
            }
            switch (i10) {
                case 1:
                    Z0(parcel.createByteArray(), IWorkManagerImplCallback.Stub.Z(parcel.readStrongBinder()));
                    return true;
                case 2:
                    F3(parcel.readString(), parcel.createByteArray(), IWorkManagerImplCallback.Stub.Z(parcel.readStrongBinder()));
                    return true;
                case 3:
                    D4(parcel.createByteArray(), IWorkManagerImplCallback.Stub.Z(parcel.readStrongBinder()));
                    return true;
                case 4:
                    V2(parcel.readString(), IWorkManagerImplCallback.Stub.Z(parcel.readStrongBinder()));
                    return true;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    S3(parcel.readString(), IWorkManagerImplCallback.Stub.Z(parcel.readStrongBinder()));
                    return true;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    Q0(parcel.readString(), IWorkManagerImplCallback.Stub.Z(parcel.readStrongBinder()));
                    return true;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    d1(IWorkManagerImplCallback.Stub.Z(parcel.readStrongBinder()));
                    return true;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    W1(parcel.createByteArray(), IWorkManagerImplCallback.Stub.Z(parcel.readStrongBinder()));
                    return true;
                case 9:
                    w4(parcel.createByteArray(), IWorkManagerImplCallback.Stub.Z(parcel.readStrongBinder()));
                    return true;
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                    u3(parcel.createByteArray(), IWorkManagerImplCallback.Stub.Z(parcel.readStrongBinder()));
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
