package K7;

import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Messenger f5057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.cloudmessaging.b f5058b;

    w(IBinder iBinder) throws RemoteException {
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.f5057a = new Messenger(iBinder);
            this.f5058b = null;
        } else {
            if (!Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
                Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
                throw new RemoteException();
            }
            this.f5058b = new com.google.android.gms.cloudmessaging.b(iBinder);
            this.f5057a = null;
        }
    }

    final void a(Message message) throws RemoteException {
        Messenger messenger = this.f5057a;
        if (messenger != null) {
            messenger.send(message);
            return;
        }
        com.google.android.gms.cloudmessaging.b bVar = this.f5058b;
        if (bVar == null) {
            throw new IllegalStateException("Both messengers are null");
        }
        bVar.b(message);
    }
}
