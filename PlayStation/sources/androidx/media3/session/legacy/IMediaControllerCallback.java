package androidx.media3.session.legacy;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.text.TextUtils;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.List;
import p037c1.C1774a;

/* JADX INFO: loaded from: classes.dex */
public interface IMediaControllerCallback extends IInterface {
    void E();

    void F(Bundle bundle);

    void G(List<MediaSessionCompat.h> list);

    void J2(j jVar);

    void O3(q qVar);

    void P(boolean z10);

    void S(boolean z10);

    void T(CharSequence charSequence);

    void V();

    void c0(int i10);

    void g3(r rVar);

    void n0(String str, Bundle bundle);

    void p(int i10);

    public static abstract class Stub extends Binder implements IMediaControllerCallback {

        private static class a implements IMediaControllerCallback {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public static IMediaControllerCallback f19304u;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private IBinder f19305q;

            a(IBinder iBinder) {
                this.f19305q = iBinder;
            }

            @Override // androidx.media3.session.legacy.IMediaControllerCallback
            public void G(List<MediaSessionCompat.h> list) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
                    parcelObtain.writeTypedList(list);
                    if (this.f19305q.transact(5, parcelObtain, null, 1) || Stub.h0() == null) {
                        return;
                    }
                    ((IMediaControllerCallback) C1774a.f(Stub.h0())).G(list);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.legacy.IMediaControllerCallback
            public void J2(j jVar) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
                    if (jVar != null) {
                        parcelObtain.writeInt(1);
                        jVar.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.f19305q.transact(4, parcelObtain, null, 1) || Stub.h0() == null) {
                        return;
                    }
                    ((IMediaControllerCallback) C1774a.f(Stub.h0())).J2(jVar);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.legacy.IMediaControllerCallback
            public void O3(q qVar) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
                    if (qVar != null) {
                        parcelObtain.writeInt(1);
                        qVar.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.f19305q.transact(8, parcelObtain, null, 1) || Stub.h0() == null) {
                        return;
                    }
                    ((IMediaControllerCallback) C1774a.f(Stub.h0())).O3(qVar);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.legacy.IMediaControllerCallback
            public void T(CharSequence charSequence) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
                    if (charSequence != null) {
                        parcelObtain.writeInt(1);
                        TextUtils.writeToParcel(charSequence, parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.f19305q.transact(6, parcelObtain, null, 1) || Stub.h0() == null) {
                        return;
                    }
                    ((IMediaControllerCallback) C1774a.f(Stub.h0())).T(charSequence);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.legacy.IMediaControllerCallback
            public void V() {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
                    if (this.f19305q.transact(2, parcelObtain, null, 1) || Stub.h0() == null) {
                        return;
                    }
                    ((IMediaControllerCallback) C1774a.f(Stub.h0())).V();
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f19305q;
            }

            @Override // androidx.media3.session.legacy.IMediaControllerCallback
            public void c0(int i10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
                    parcelObtain.writeInt(i10);
                    if (this.f19305q.transact(12, parcelObtain, null, 1) || Stub.h0() == null) {
                        return;
                    }
                    ((IMediaControllerCallback) C1774a.f(Stub.h0())).c0(i10);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.legacy.IMediaControllerCallback
            public void g3(r rVar) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
                    if (rVar != null) {
                        parcelObtain.writeInt(1);
                        rVar.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.f19305q.transact(3, parcelObtain, null, 1) || Stub.h0() == null) {
                        return;
                    }
                    ((IMediaControllerCallback) C1774a.f(Stub.h0())).g3(rVar);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.legacy.IMediaControllerCallback
            public void p(int i10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
                    parcelObtain.writeInt(i10);
                    if (this.f19305q.transact(9, parcelObtain, null, 1) || Stub.h0() == null) {
                        return;
                    }
                    ((IMediaControllerCallback) C1774a.f(Stub.h0())).p(i10);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        }

        public static IMediaControllerCallback Z(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IMediaControllerCallback)) ? new a(iBinder) : (IMediaControllerCallback) iInterfaceQueryLocalInterface;
        }

        public static IMediaControllerCallback h0() {
            return a.f19304u;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            if (i10 == 1598968902) {
                ((Parcel) C1774a.f(parcel2)).writeString("android.support.v4.media.session.IMediaControllerCallback");
                return true;
            }
            switch (i10) {
                case 1:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    n0(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 2:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    V();
                    return true;
                case 3:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    g3(parcel.readInt() != 0 ? r.CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 4:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    J2(parcel.readInt() != 0 ? j.CREATOR.createFromParcel(parcel) : null);
                    return true;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    G(parcel.createTypedArrayList(MediaSessionCompat.h.CREATOR));
                    return true;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    T(parcel.readInt() != 0 ? (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel) : null);
                    return true;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    F(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    return true;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    O3(parcel.readInt() != 0 ? q.CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 9:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    p(parcel.readInt());
                    return true;
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    S(parcel.readInt() != 0);
                    return true;
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    P(parcel.readInt() != 0);
                    return true;
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    c0(parcel.readInt());
                    return true;
                case 13:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    E();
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
