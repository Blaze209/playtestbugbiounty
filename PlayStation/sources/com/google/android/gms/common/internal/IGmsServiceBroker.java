package com.google.android.gms.common.internal;

import M7.C0860j;
import M7.InterfaceC0855e;
import M7.L;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public interface IGmsServiceBroker extends IInterface {
    void M3(InterfaceC0855e interfaceC0855e, b bVar);

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    public static abstract class Stub extends Binder implements IGmsServiceBroker {
        public Stub() {
            attachInterface(this, "com.google.android.gms.common.internal.IGmsServiceBroker");
        }

        /* JADX WARN: Code duplicated, block: B:61:0x00d2  */
        /* JADX WARN: Code duplicated, block: B:63:0x00de  */
        /* JADX WARN: Code duplicated, block: B:64:0x00e7  */
        /* JADX WARN: Code duplicated, block: B:66:0x00ed  */
        @Override // android.os.Binder
        public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            InterfaceC0855e jVar;
            if (i10 > 16777215) {
                return super.onTransact(i10, parcel, parcel2, i11);
            }
            parcel.enforceInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder == null) {
                jVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsCallbacks");
                jVar = iInterfaceQueryLocalInterface instanceof InterfaceC0855e ? (InterfaceC0855e) iInterfaceQueryLocalInterface : new j(strongBinder);
            }
            if (i10 == 46) {
                M3(jVar, parcel.readInt() != 0 ? b.CREATOR.createFromParcel(parcel) : null);
                C0860j.l(parcel2);
                parcel2.writeNoException();
                return true;
            }
            if (i10 == 47) {
                if (parcel.readInt() != 0) {
                    L.CREATOR.createFromParcel(parcel);
                }
                throw new UnsupportedOperationException();
            }
            parcel.readInt();
            if (i10 != 4) {
                parcel.readString();
                if (i10 == 1) {
                    parcel.readString();
                    parcel.createStringArray();
                    parcel.readString();
                    if (parcel.readInt() != 0) {
                    }
                } else if (i10 == 2 || i10 == 23 || i10 == 25 || i10 == 27) {
                    if (parcel.readInt() != 0) {
                    }
                } else if (i10 == 30) {
                    parcel.createStringArray();
                    parcel.readString();
                    if (parcel.readInt() != 0) {
                    }
                } else if (i10 == 34) {
                    parcel.readString();
                } else if (i10 != 41 && i10 != 43 && i10 != 37 && i10 != 38) {
                    switch (i10) {
                        case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                        case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                        case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                        case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                        case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                        case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                            if (parcel.readInt() != 0) {
                            }
                            break;
                        case 9:
                            parcel.readString();
                            parcel.createStringArray();
                            parcel.readString();
                            parcel.readStrongBinder();
                            parcel.readString();
                            if (parcel.readInt() != 0) {
                            }
                            break;
                        case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                            parcel.readString();
                            parcel.createStringArray();
                            break;
                        case 19:
                            parcel.readStrongBinder();
                            if (parcel.readInt() != 0) {
                            }
                            break;
                        case 20:
                            parcel.createStringArray();
                            parcel.readString();
                            if (parcel.readInt() != 0) {
                            }
                            break;
                    }
                } else if (parcel.readInt() != 0) {
                }
            }
            throw new UnsupportedOperationException();
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
