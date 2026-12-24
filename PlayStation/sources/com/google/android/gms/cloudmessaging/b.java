package com.google.android.gms.cloudmessaging;

import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    Messenger f26472q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    IMessengerCompat f26473u;

    public b(IBinder iBinder) {
        this.f26472q = new Messenger(iBinder);
    }

    public final IBinder a() {
        Messenger messenger = this.f26472q;
        return messenger != null ? messenger.getBinder() : this.f26473u.asBinder();
    }

    public final void b(Message message) throws RemoteException {
        Messenger messenger = this.f26472q;
        if (messenger != null) {
            messenger.send(message);
        } else {
            this.f26473u.X0(message);
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            return a().equals(((b) obj).a());
        } catch (ClassCastException unused) {
            return false;
        }
    }

    public final int hashCode() {
        return a().hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        Messenger messenger = this.f26472q;
        if (messenger != null) {
            parcel.writeStrongBinder(messenger.getBinder());
        } else {
            parcel.writeStrongBinder(this.f26473u.asBinder());
        }
    }
}
