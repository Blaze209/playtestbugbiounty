package androidx.media3.session.legacy;

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.text.TextUtils;
import android.view.KeyEvent;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.bugsnag.android.SessionFilenameInfo;
import com.bugsnag.android.internal.ImmutableConfigKt;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.List;
import p037c1.C1774a;

/* JADX INFO: loaded from: classes.dex */
public interface IMediaSession extends IInterface {
    boolean B();

    PendingIntent C();

    void D(String str, Bundle bundle);

    void H(String str, Bundle bundle);

    Bundle I();

    void K(String str, Bundle bundle);

    void K0(s sVar);

    void L(String str, Bundle bundle);

    void N();

    void O(Uri uri, Bundle bundle);

    boolean R(KeyEvent keyEvent);

    void T0(i iVar, int i10);

    void U(int i10, int i11, String str);

    void V0(s sVar, Bundle bundle);

    void W(boolean z10);

    void X(i iVar);

    void a();

    void a0(int i10);

    r b();

    void b2(i iVar);

    void c();

    void d(float f10);

    void e();

    void f(int i10);

    void f0();

    long g();

    Bundle getExtras();

    j getMetadata();

    int h();

    String i();

    void j(long j10);

    void j0(long j10);

    void k0(boolean z10);

    q l0();

    int m();

    CharSequence n();

    void next();

    String o();

    void previous();

    int q();

    boolean r();

    List<MediaSessionCompat.h> s();

    void stop();

    void u(int i10);

    void u0(String str, Bundle bundle, MediaSessionCompat.i iVar);

    void w(String str, Bundle bundle);

    boolean x();

    void y(int i10, int i11, String str);

    void y2(IMediaControllerCallback iMediaControllerCallback);

    void y4(IMediaControllerCallback iMediaControllerCallback);

    void z(Uri uri, Bundle bundle);

    public static abstract class Stub extends Binder implements IMediaSession {

        private static class a implements IMediaSession {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public static IMediaSession f19306u;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private IBinder f19307q;

            a(IBinder iBinder) {
                this.f19307q = iBinder;
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void D(String str, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    parcelObtain.writeString(str);
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.f19307q.transact(35, parcelObtain, parcelObtain2, 0) || Stub.h0() == null) {
                        parcelObtain2.readException();
                    } else {
                        ((IMediaSession) C1774a.f(Stub.h0())).D(str, bundle);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void H(String str, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    parcelObtain.writeString(str);
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.f19307q.transact(34, parcelObtain, parcelObtain2, 0) || Stub.h0() == null) {
                        parcelObtain2.readException();
                    } else {
                        ((IMediaSession) C1774a.f(Stub.h0())).H(str, bundle);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void K(String str, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    parcelObtain.writeString(str);
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.f19307q.transact(14, parcelObtain, parcelObtain2, 0) || Stub.h0() == null) {
                        parcelObtain2.readException();
                    } else {
                        ((IMediaSession) C1774a.f(Stub.h0())).K(str, bundle);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void L(String str, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    parcelObtain.writeString(str);
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.f19307q.transact(15, parcelObtain, parcelObtain2, 0) || Stub.h0() == null) {
                        parcelObtain2.readException();
                    } else {
                        ((IMediaSession) C1774a.f(Stub.h0())).L(str, bundle);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void N() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (this.f19307q.transact(22, parcelObtain, parcelObtain2, 0) || Stub.h0() == null) {
                        parcelObtain2.readException();
                    } else {
                        ((IMediaSession) C1774a.f(Stub.h0())).N();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void O(Uri uri, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (uri != null) {
                        parcelObtain.writeInt(1);
                        uri.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.f19307q.transact(16, parcelObtain, parcelObtain2, 0) || Stub.h0() == null) {
                        parcelObtain2.readException();
                    } else {
                        ((IMediaSession) C1774a.f(Stub.h0())).O(uri, bundle);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public boolean R(KeyEvent keyEvent) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (keyEvent != null) {
                        parcelObtain.writeInt(1);
                        keyEvent.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.f19307q.transact(2, parcelObtain, parcelObtain2, 0) && Stub.h0() != null) {
                        return ((IMediaSession) C1774a.f(Stub.h0())).R(keyEvent);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void T0(i iVar, int i10) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (iVar != null) {
                        parcelObtain.writeInt(1);
                        iVar.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeInt(i10);
                    if (this.f19307q.transact(42, parcelObtain, parcelObtain2, 0) || Stub.h0() == null) {
                        parcelObtain2.readException();
                    } else {
                        ((IMediaSession) C1774a.f(Stub.h0())).T0(iVar, i10);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void U(int i10, int i11, String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeString(str);
                    if (this.f19307q.transact(11, parcelObtain, parcelObtain2, 0) || Stub.h0() == null) {
                        parcelObtain2.readException();
                    } else {
                        ((IMediaSession) C1774a.f(Stub.h0())).U(i10, i11, str);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void X(i iVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (iVar != null) {
                        parcelObtain.writeInt(1);
                        iVar.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.f19307q.transact(43, parcelObtain, parcelObtain2, 0) || Stub.h0() == null) {
                        parcelObtain2.readException();
                    } else {
                        ((IMediaSession) C1774a.f(Stub.h0())).X(iVar);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void a() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (this.f19307q.transact(18, parcelObtain, parcelObtain2, 0) || Stub.h0() == null) {
                        parcelObtain2.readException();
                    } else {
                        ((IMediaSession) C1774a.f(Stub.h0())).a();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f19307q;
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public r b() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (!this.f19307q.transact(28, parcelObtain, parcelObtain2, 0) && Stub.h0() != null) {
                        return ((IMediaSession) C1774a.f(Stub.h0())).b();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? r.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void c() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (this.f19307q.transact(33, parcelObtain, parcelObtain2, 0) || Stub.h0() == null) {
                        parcelObtain2.readException();
                    } else {
                        ((IMediaSession) C1774a.f(Stub.h0())).c();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void d(float f10) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    parcelObtain.writeFloat(f10);
                    if (this.f19307q.transact(49, parcelObtain, parcelObtain2, 0) || Stub.h0() == null) {
                        parcelObtain2.readException();
                    } else {
                        ((IMediaSession) C1774a.f(Stub.h0())).d(f10);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void e() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (this.f19307q.transact(13, parcelObtain, parcelObtain2, 0) || Stub.h0() == null) {
                        parcelObtain2.readException();
                    } else {
                        ((IMediaSession) C1774a.f(Stub.h0())).e();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void f(int i10) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    parcelObtain.writeInt(i10);
                    if (this.f19307q.transact(39, parcelObtain, parcelObtain2, 0) || Stub.h0() == null) {
                        parcelObtain2.readException();
                    } else {
                        ((IMediaSession) C1774a.f(Stub.h0())).f(i10);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void f0() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (this.f19307q.transact(23, parcelObtain, parcelObtain2, 0) || Stub.h0() == null) {
                        parcelObtain2.readException();
                    } else {
                        ((IMediaSession) C1774a.f(Stub.h0())).f0();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public long g() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (!this.f19307q.transact(9, parcelObtain, parcelObtain2, 0) && Stub.h0() != null) {
                        return ((IMediaSession) C1774a.f(Stub.h0())).g();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readLong();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public Bundle getExtras() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (!this.f19307q.transact(31, parcelObtain, parcelObtain2, 0) && Stub.h0() != null) {
                        return ((IMediaSession) C1774a.f(Stub.h0())).getExtras();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public j getMetadata() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (!this.f19307q.transact(27, parcelObtain, parcelObtain2, 0) && Stub.h0() != null) {
                        return ((IMediaSession) C1774a.f(Stub.h0())).getMetadata();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? j.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public int h() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (!this.f19307q.transact(37, parcelObtain, parcelObtain2, 0) && Stub.h0() != null) {
                        return ((IMediaSession) C1774a.f(Stub.h0())).h();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public String i() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (!this.f19307q.transact(6, parcelObtain, parcelObtain2, 0) && Stub.h0() != null) {
                        return ((IMediaSession) C1774a.f(Stub.h0())).i();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void j(long j10) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    parcelObtain.writeLong(j10);
                    if (this.f19307q.transact(24, parcelObtain, parcelObtain2, 0) || Stub.h0() == null) {
                        parcelObtain2.readException();
                    } else {
                        ((IMediaSession) C1774a.f(Stub.h0())).j(j10);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void j0(long j10) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    parcelObtain.writeLong(j10);
                    if (this.f19307q.transact(17, parcelObtain, parcelObtain2, 0) || Stub.h0() == null) {
                        parcelObtain2.readException();
                    } else {
                        ((IMediaSession) C1774a.f(Stub.h0())).j0(j10);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public q l0() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (!this.f19307q.transact(10, parcelObtain, parcelObtain2, 0) && Stub.h0() != null) {
                        return ((IMediaSession) C1774a.f(Stub.h0())).l0();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? q.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public int m() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (!this.f19307q.transact(32, parcelObtain, parcelObtain2, 0) && Stub.h0() != null) {
                        return ((IMediaSession) C1774a.f(Stub.h0())).m();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public CharSequence n() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (!this.f19307q.transact(30, parcelObtain, parcelObtain2, 0) && Stub.h0() != null) {
                        return ((IMediaSession) C1774a.f(Stub.h0())).n();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void next() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (this.f19307q.transact(20, parcelObtain, parcelObtain2, 0) || Stub.h0() == null) {
                        parcelObtain2.readException();
                    } else {
                        ((IMediaSession) C1774a.f(Stub.h0())).next();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void previous() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (this.f19307q.transact(21, parcelObtain, parcelObtain2, 0) || Stub.h0() == null) {
                        parcelObtain2.readException();
                    } else {
                        ((IMediaSession) C1774a.f(Stub.h0())).previous();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public int q() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (!this.f19307q.transact(47, parcelObtain, parcelObtain2, 0) && Stub.h0() != null) {
                        return ((IMediaSession) C1774a.f(Stub.h0())).q();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public boolean r() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (!this.f19307q.transact(45, parcelObtain, parcelObtain2, 0) && Stub.h0() != null) {
                        return ((IMediaSession) C1774a.f(Stub.h0())).r();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public List<MediaSessionCompat.h> s() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (!this.f19307q.transact(29, parcelObtain, parcelObtain2, 0) && Stub.h0() != null) {
                        return ((IMediaSession) C1774a.f(Stub.h0())).s();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(MediaSessionCompat.h.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void stop() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (this.f19307q.transact(19, parcelObtain, parcelObtain2, 0) || Stub.h0() == null) {
                        parcelObtain2.readException();
                    } else {
                        ((IMediaSession) C1774a.f(Stub.h0())).stop();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void u(int i10) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    parcelObtain.writeInt(i10);
                    if (this.f19307q.transact(48, parcelObtain, parcelObtain2, 0) || Stub.h0() == null) {
                        parcelObtain2.readException();
                    } else {
                        ((IMediaSession) C1774a.f(Stub.h0())).u(i10);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void u0(String str, Bundle bundle, MediaSessionCompat.i iVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    parcelObtain.writeString(str);
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (iVar != null) {
                        parcelObtain.writeInt(1);
                        iVar.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.f19307q.transact(1, parcelObtain, parcelObtain2, 0) || Stub.h0() == null) {
                        parcelObtain2.readException();
                    } else {
                        ((IMediaSession) C1774a.f(Stub.h0())).u0(str, bundle, iVar);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void w(String str, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    parcelObtain.writeString(str);
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.f19307q.transact(26, parcelObtain, parcelObtain2, 0) || Stub.h0() == null) {
                        parcelObtain2.readException();
                    } else {
                        ((IMediaSession) C1774a.f(Stub.h0())).w(str, bundle);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void y(int i10, int i11, String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeString(str);
                    if (this.f19307q.transact(12, parcelObtain, parcelObtain2, 0) || Stub.h0() == null) {
                        parcelObtain2.readException();
                    } else {
                        ((IMediaSession) C1774a.f(Stub.h0())).y(i10, i11, str);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void y2(IMediaControllerCallback iMediaControllerCallback) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    parcelObtain.writeStrongBinder(iMediaControllerCallback != null ? iMediaControllerCallback.asBinder() : null);
                    if (this.f19307q.transact(4, parcelObtain, parcelObtain2, 0) || Stub.h0() == null) {
                        parcelObtain2.readException();
                    } else {
                        ((IMediaSession) C1774a.f(Stub.h0())).y2(iMediaControllerCallback);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void y4(IMediaControllerCallback iMediaControllerCallback) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    parcelObtain.writeStrongBinder(iMediaControllerCallback != null ? iMediaControllerCallback.asBinder() : null);
                    if (this.f19307q.transact(3, parcelObtain, parcelObtain2, 0) || Stub.h0() == null) {
                        parcelObtain2.readException();
                    } else {
                        ((IMediaSession) C1774a.f(Stub.h0())).y4(iMediaControllerCallback);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void z(Uri uri, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (uri != null) {
                        parcelObtain.writeInt(1);
                        uri.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.f19307q.transact(36, parcelObtain, parcelObtain2, 0) || Stub.h0() == null) {
                        parcelObtain2.readException();
                    } else {
                        ((IMediaSession) C1774a.f(Stub.h0())).z(uri, bundle);
                    }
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

        public static IMediaSession h0() {
            return a.f19306u;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            if (i10 == 1598968902) {
                ((Parcel) C1774a.f(parcel2)).writeString("android.support.v4.media.session.IMediaSession");
                return true;
            }
            switch (i10) {
                case 1:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    u0(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? MediaSessionCompat.i.CREATOR.createFromParcel(parcel) : null);
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    boolean zR = R(parcel.readInt() != 0 ? (KeyEvent) KeyEvent.CREATOR.createFromParcel(parcel) : null);
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    ((Parcel) C1774a.f(parcel2)).writeInt(zR ? 1 : 0);
                    return true;
                case 3:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    y4(IMediaControllerCallback.Stub.Z(parcel.readStrongBinder()));
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    return true;
                case 4:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    y2(IMediaControllerCallback.Stub.Z(parcel.readStrongBinder()));
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    return true;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    boolean zB = B();
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    ((Parcel) C1774a.f(parcel2)).writeInt(zB ? 1 : 0);
                    return true;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    String strI = i();
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    ((Parcel) C1774a.f(parcel2)).writeString(strI);
                    return true;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    String strO = o();
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    ((Parcel) C1774a.f(parcel2)).writeString(strO);
                    return true;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    PendingIntent pendingIntentC = C();
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    if (pendingIntentC != null) {
                        ((Parcel) C1774a.f(parcel2)).writeInt(1);
                        pendingIntentC.writeToParcel(parcel2, 1);
                    } else {
                        ((Parcel) C1774a.f(parcel2)).writeInt(0);
                    }
                    return true;
                case 9:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    long jG = g();
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    ((Parcel) C1774a.f(parcel2)).writeLong(jG);
                    return true;
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    q qVarL0 = l0();
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    if (qVarL0 != null) {
                        ((Parcel) C1774a.f(parcel2)).writeInt(1);
                        qVarL0.writeToParcel(parcel2, 1);
                    } else {
                        ((Parcel) C1774a.f(parcel2)).writeInt(0);
                    }
                    return true;
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    U(parcel.readInt(), parcel.readInt(), parcel.readString());
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    return true;
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    y(parcel.readInt(), parcel.readInt(), parcel.readString());
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    return true;
                case 13:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    e();
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    return true;
                case 14:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    K(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    return true;
                case 15:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    L(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    return true;
                case 16:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    O(parcel.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    return true;
                case 17:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    j0(parcel.readLong());
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    return true;
                case 18:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    a();
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    return true;
                case 19:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    stop();
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    return true;
                case 20:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    next();
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    return true;
                case 21:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    previous();
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    return true;
                case 22:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    N();
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    return true;
                case 23:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    f0();
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    return true;
                case 24:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    j(parcel.readLong());
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    return true;
                case 25:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    K0(parcel.readInt() != 0 ? s.CREATOR.createFromParcel(parcel) : null);
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    return true;
                case 26:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    w(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    return true;
                case 27:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    j metadata = getMetadata();
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    if (metadata != null) {
                        ((Parcel) C1774a.f(parcel2)).writeInt(1);
                        metadata.writeToParcel(parcel2, 1);
                    } else {
                        ((Parcel) C1774a.f(parcel2)).writeInt(0);
                    }
                    return true;
                case 28:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    r rVarB = b();
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    if (rVarB != null) {
                        ((Parcel) C1774a.f(parcel2)).writeInt(1);
                        rVarB.writeToParcel(parcel2, 1);
                    } else {
                        ((Parcel) C1774a.f(parcel2)).writeInt(0);
                    }
                    return true;
                case 29:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    List<MediaSessionCompat.h> listS = s();
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    ((Parcel) C1774a.f(parcel2)).writeTypedList(listS);
                    return true;
                case 30:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    CharSequence charSequenceN = n();
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    if (charSequenceN != null) {
                        ((Parcel) C1774a.f(parcel2)).writeInt(1);
                        TextUtils.writeToParcel(charSequenceN, parcel2, 1);
                    } else {
                        ((Parcel) C1774a.f(parcel2)).writeInt(0);
                    }
                    return true;
                case 31:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    Bundle extras = getExtras();
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    if (extras != null) {
                        ((Parcel) C1774a.f(parcel2)).writeInt(1);
                        extras.writeToParcel(parcel2, 1);
                    } else {
                        ((Parcel) C1774a.f(parcel2)).writeInt(0);
                    }
                    return true;
                case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    int iM = m();
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    ((Parcel) C1774a.f(parcel2)).writeInt(iM);
                    return true;
                case 33:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    c();
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    return true;
                case 34:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    H(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    return true;
                case 35:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    D(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    return true;
                case SessionFilenameInfo.uuidLength /* 36 */:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    z(parcel.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    return true;
                case 37:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    int iH = h();
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    ((Parcel) C1774a.f(parcel2)).writeInt(iH);
                    return true;
                case 38:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    boolean zX = x();
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    ((Parcel) C1774a.f(parcel2)).writeInt(zX ? 1 : 0);
                    return true;
                case 39:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    f(parcel.readInt());
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    return true;
                case 40:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    k0(parcel.readInt() != 0);
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    return true;
                case 41:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    b2(parcel.readInt() != 0 ? i.CREATOR.createFromParcel(parcel) : null);
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    return true;
                case 42:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    T0(parcel.readInt() != 0 ? i.CREATOR.createFromParcel(parcel) : null, parcel.readInt());
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    return true;
                case 43:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    X(parcel.readInt() != 0 ? i.CREATOR.createFromParcel(parcel) : null);
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    return true;
                case 44:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    a0(parcel.readInt());
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    return true;
                case 45:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    boolean zR2 = r();
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    ((Parcel) C1774a.f(parcel2)).writeInt(zR2 ? 1 : 0);
                    return true;
                case 46:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    W(parcel.readInt() != 0);
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    return true;
                case 47:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    int iQ = q();
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    ((Parcel) C1774a.f(parcel2)).writeInt(iQ);
                    return true;
                case 48:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    u(parcel.readInt());
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    return true;
                case 49:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    d(parcel.readFloat());
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    return true;
                case 50:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    Bundle bundleI = I();
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
                    if (bundleI != null) {
                        ((Parcel) C1774a.f(parcel2)).writeInt(1);
                        bundleI.writeToParcel(parcel2, 1);
                    } else {
                        ((Parcel) C1774a.f(parcel2)).writeInt(0);
                    }
                    return true;
                case 51:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    V0(parcel.readInt() != 0 ? s.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    ((Parcel) C1774a.f(parcel2)).writeNoException();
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
