package android.support.v4.media.session;

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.text.TextUtils;
import android.view.KeyEvent;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.bugsnag.android.SessionFilenameInfo;
import com.bugsnag.android.internal.ImmutableConfigKt;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface IMediaSession extends IInterface {

    public static class a {
        /* JADX INFO: Access modifiers changed from: private */
        public static <T> T d(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void e(Parcel parcel, List<T> list, int i10) {
            if (list == null) {
                parcel.writeInt(-1);
                return;
            }
            int size = list.size();
            parcel.writeInt(size);
            for (int i11 = 0; i11 < size; i11++) {
                f(parcel, list.get(i11), i10);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void f(Parcel parcel, T t10, int i10) {
            if (t10 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t10.writeToParcel(parcel, i10);
            }
        }
    }

    boolean B();

    void B2(RatingCompat ratingCompat, Bundle bundle);

    PendingIntent C();

    void C1(IMediaControllerCallback iMediaControllerCallback);

    void D(String str, Bundle bundle);

    void E2(MediaDescriptionCompat mediaDescriptionCompat, int i10);

    void F0(RatingCompat ratingCompat);

    void H(String str, Bundle bundle);

    Bundle I();

    void K(String str, Bundle bundle);

    void L(String str, Bundle bundle);

    void N();

    void O(Uri uri, Bundle bundle);

    boolean R(KeyEvent keyEvent);

    void U(int i10, int i11, String str);

    void U0(MediaDescriptionCompat mediaDescriptionCompat);

    void W(boolean z10);

    void W0(MediaDescriptionCompat mediaDescriptionCompat);

    void a();

    void a0(int i10);

    PlaybackStateCompat b();

    void c();

    void d(float f10);

    void e();

    void f(int i10);

    void f0();

    long g();

    Bundle getExtras();

    MediaMetadataCompat getMetadata();

    int h();

    String i();

    void j(long j10);

    void j0(long j10);

    void k0(boolean z10);

    ParcelableVolumeInfo l0();

    void l3(String str, Bundle bundle, MediaSessionCompat.ResultReceiverWrapper resultReceiverWrapper);

    int m();

    CharSequence n();

    void next();

    String o();

    void previous();

    int q();

    boolean r();

    List<MediaSessionCompat.QueueItem> s();

    void stop();

    void u(int i10);

    void w(String str, Bundle bundle);

    void w0(IMediaControllerCallback iMediaControllerCallback);

    boolean x();

    void y(int i10, int i11, String str);

    void z(Uri uri, Bundle bundle);

    public static abstract class Stub extends Binder implements IMediaSession {

        private static class a implements IMediaSession {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private IBinder f13564q;

            a(IBinder iBinder) {
                this.f13564q = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f13564q;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void w0(IMediaControllerCallback iMediaControllerCallback) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaControllerCallback);
                    this.f13564q.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "android.support.v4.media.session.IMediaSession");
        }

        public static IMediaSession Z(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IMediaSession)) ? new a(iBinder) : (IMediaSession) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            }
            if (i10 == 1598968902) {
                parcel2.writeString("android.support.v4.media.session.IMediaSession");
                return true;
            }
            switch (i10) {
                case 1:
                    l3(parcel.readString(), (Bundle) a.d(parcel, Bundle.CREATOR), (MediaSessionCompat.ResultReceiverWrapper) a.d(parcel, MediaSessionCompat.ResultReceiverWrapper.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 2:
                    boolean zR = R((KeyEvent) a.d(parcel, KeyEvent.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zR ? 1 : 0);
                    return true;
                case 3:
                    w0(IMediaControllerCallback.Stub.Z(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 4:
                    C1(IMediaControllerCallback.Stub.Z(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    boolean zB = B();
                    parcel2.writeNoException();
                    parcel2.writeInt(zB ? 1 : 0);
                    return true;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    String strI = i();
                    parcel2.writeNoException();
                    parcel2.writeString(strI);
                    return true;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    String strO = o();
                    parcel2.writeNoException();
                    parcel2.writeString(strO);
                    return true;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    PendingIntent pendingIntentC = C();
                    parcel2.writeNoException();
                    a.f(parcel2, pendingIntentC, 1);
                    return true;
                case 9:
                    long jG = g();
                    parcel2.writeNoException();
                    parcel2.writeLong(jG);
                    return true;
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                    ParcelableVolumeInfo parcelableVolumeInfoL0 = l0();
                    parcel2.writeNoException();
                    a.f(parcel2, parcelableVolumeInfoL0, 1);
                    return true;
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                    U(parcel.readInt(), parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                    y(parcel.readInt(), parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 13:
                    e();
                    parcel2.writeNoException();
                    return true;
                case 14:
                    K(parcel.readString(), (Bundle) a.d(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 15:
                    L(parcel.readString(), (Bundle) a.d(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 16:
                    O((Uri) a.d(parcel, Uri.CREATOR), (Bundle) a.d(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 17:
                    j0(parcel.readLong());
                    parcel2.writeNoException();
                    return true;
                case 18:
                    a();
                    parcel2.writeNoException();
                    return true;
                case 19:
                    stop();
                    parcel2.writeNoException();
                    return true;
                case 20:
                    next();
                    parcel2.writeNoException();
                    return true;
                case 21:
                    previous();
                    parcel2.writeNoException();
                    return true;
                case 22:
                    N();
                    parcel2.writeNoException();
                    return true;
                case 23:
                    f0();
                    parcel2.writeNoException();
                    return true;
                case 24:
                    j(parcel.readLong());
                    parcel2.writeNoException();
                    return true;
                case 25:
                    F0((RatingCompat) a.d(parcel, RatingCompat.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 26:
                    w(parcel.readString(), (Bundle) a.d(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 27:
                    MediaMetadataCompat metadata = getMetadata();
                    parcel2.writeNoException();
                    a.f(parcel2, metadata, 1);
                    return true;
                case 28:
                    PlaybackStateCompat playbackStateCompatB = b();
                    parcel2.writeNoException();
                    a.f(parcel2, playbackStateCompatB, 1);
                    return true;
                case 29:
                    List<MediaSessionCompat.QueueItem> listS = s();
                    parcel2.writeNoException();
                    a.e(parcel2, listS, 1);
                    return true;
                case 30:
                    CharSequence charSequenceN = n();
                    parcel2.writeNoException();
                    if (charSequenceN != null) {
                        parcel2.writeInt(1);
                        TextUtils.writeToParcel(charSequenceN, parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 31:
                    Bundle extras = getExtras();
                    parcel2.writeNoException();
                    a.f(parcel2, extras, 1);
                    return true;
                case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
                    int iM = m();
                    parcel2.writeNoException();
                    parcel2.writeInt(iM);
                    return true;
                case 33:
                    c();
                    parcel2.writeNoException();
                    return true;
                case 34:
                    H(parcel.readString(), (Bundle) a.d(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 35:
                    D(parcel.readString(), (Bundle) a.d(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case SessionFilenameInfo.uuidLength /* 36 */:
                    z((Uri) a.d(parcel, Uri.CREATOR), (Bundle) a.d(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 37:
                    int iH = h();
                    parcel2.writeNoException();
                    parcel2.writeInt(iH);
                    return true;
                case 38:
                    boolean zX = x();
                    parcel2.writeNoException();
                    parcel2.writeInt(zX ? 1 : 0);
                    return true;
                case 39:
                    f(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 40:
                    k0(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 41:
                    W0((MediaDescriptionCompat) a.d(parcel, MediaDescriptionCompat.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 42:
                    E2((MediaDescriptionCompat) a.d(parcel, MediaDescriptionCompat.CREATOR), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 43:
                    U0((MediaDescriptionCompat) a.d(parcel, MediaDescriptionCompat.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 44:
                    a0(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 45:
                    boolean zR2 = r();
                    parcel2.writeNoException();
                    parcel2.writeInt(zR2 ? 1 : 0);
                    return true;
                case 46:
                    W(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 47:
                    int iQ = q();
                    parcel2.writeNoException();
                    parcel2.writeInt(iQ);
                    return true;
                case 48:
                    u(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 49:
                    d(parcel.readFloat());
                    parcel2.writeNoException();
                    return true;
                case 50:
                    Bundle bundleI = I();
                    parcel2.writeNoException();
                    a.f(parcel2, bundleI, 1);
                    return true;
                case 51:
                    B2((RatingCompat) a.d(parcel, RatingCompat.CREATOR), (Bundle) a.d(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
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
