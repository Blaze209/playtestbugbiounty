package androidx.media3.session;

import android.app.PendingIntent;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface IMediaController extends IInterface {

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

    void A(int i10);

    void A4(int i10, Bundle bundle);

    void K2(int i10, Bundle bundle, Bundle bundle2);

    void O1(int i10, Bundle bundle);

    void Q3(int i10, Bundle bundle);

    void R1(int i10, Bundle bundle);

    void V1(int i10, Bundle bundle, Bundle bundle2);

    void d2(int i10, Bundle bundle, Bundle bundle2);

    void d4(int i10, Bundle bundle, boolean z10);

    void g4(int i10, String str, int i11, Bundle bundle);

    void q0(int i10, List<Bundle> list);

    void r2(int i10, PendingIntent pendingIntent);

    void s1(int i10, Bundle bundle);

    void t1(int i10, Bundle bundle);

    void u2(int i10, Bundle bundle);

    void v(int i10);

    void x2(int i10, String str, int i11, Bundle bundle);

    public static abstract class Stub extends Binder implements IMediaController {

        private static class a implements IMediaController {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private IBinder f18419q;

            a(IBinder iBinder) {
                this.f18419q = iBinder;
            }

            @Override // androidx.media3.session.IMediaController
            public void A(int i10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                    parcelObtain.writeInt(i10);
                    this.f18419q.transact(3011, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaController
            public void A4(int i10, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                    parcelObtain.writeInt(i10);
                    a.d(parcelObtain, bundle, 0);
                    this.f18419q.transact(3002, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaController
            public void O1(int i10, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                    parcelObtain.writeInt(i10);
                    a.d(parcelObtain, bundle, 0);
                    this.f18419q.transact(3009, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaController
            public void R1(int i10, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                    parcelObtain.writeInt(i10);
                    a.d(parcelObtain, bundle, 0);
                    this.f18419q.transact(3008, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f18419q;
            }

            @Override // androidx.media3.session.IMediaController
            public void d2(int i10, Bundle bundle, Bundle bundle2) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                    parcelObtain.writeInt(i10);
                    a.d(parcelObtain, bundle, 0);
                    a.d(parcelObtain, bundle2, 0);
                    this.f18419q.transact(3013, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaController
            public void d4(int i10, Bundle bundle, boolean z10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                    parcelObtain.writeInt(i10);
                    a.d(parcelObtain, bundle, 0);
                    parcelObtain.writeInt(z10 ? 1 : 0);
                    this.f18419q.transact(3007, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaController
            public void t1(int i10, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                    parcelObtain.writeInt(i10);
                    a.d(parcelObtain, bundle, 0);
                    this.f18419q.transact(3001, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaController
            public void u2(int i10, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                    parcelObtain.writeInt(i10);
                    a.d(parcelObtain, bundle, 0);
                    this.f18419q.transact(3003, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaController
            public void v(int i10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                    parcelObtain.writeInt(i10);
                    this.f18419q.transact(3006, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "androidx.media3.session.IMediaController");
        }

        public static IMediaController Z(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("androidx.media3.session.IMediaController");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IMediaController)) ? new a(iBinder) : (IMediaController) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface("androidx.media3.session.IMediaController");
            }
            if (i10 == 1598968902) {
                parcel2.writeString("androidx.media3.session.IMediaController");
                return true;
            }
            if (i10 == 4001) {
                g4(parcel.readInt(), parcel.readString(), parcel.readInt(), (Bundle) a.c(parcel, Bundle.CREATOR));
            } else if (i10 != 4002) {
                switch (i10) {
                    case 3001:
                        t1(parcel.readInt(), (Bundle) a.c(parcel, Bundle.CREATOR));
                        break;
                    case 3002:
                        A4(parcel.readInt(), (Bundle) a.c(parcel, Bundle.CREATOR));
                        break;
                    case 3003:
                        u2(parcel.readInt(), (Bundle) a.c(parcel, Bundle.CREATOR));
                        break;
                    case 3004:
                        q0(parcel.readInt(), parcel.createTypedArrayList(Bundle.CREATOR));
                        break;
                    case 3005:
                        int i12 = parcel.readInt();
                        Parcelable.Creator creator = Bundle.CREATOR;
                        V1(i12, (Bundle) a.c(parcel, creator), (Bundle) a.c(parcel, creator));
                        break;
                    case 3006:
                        v(parcel.readInt());
                        break;
                    case 3007:
                        d4(parcel.readInt(), (Bundle) a.c(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                        break;
                    case 3008:
                        R1(parcel.readInt(), (Bundle) a.c(parcel, Bundle.CREATOR));
                        break;
                    case 3009:
                        O1(parcel.readInt(), (Bundle) a.c(parcel, Bundle.CREATOR));
                        break;
                    case 3010:
                        int i13 = parcel.readInt();
                        Parcelable.Creator creator2 = Bundle.CREATOR;
                        K2(i13, (Bundle) a.c(parcel, creator2), (Bundle) a.c(parcel, creator2));
                        break;
                    case 3011:
                        A(parcel.readInt());
                        break;
                    case 3012:
                        Q3(parcel.readInt(), (Bundle) a.c(parcel, Bundle.CREATOR));
                        break;
                    case 3013:
                        int i14 = parcel.readInt();
                        Parcelable.Creator creator3 = Bundle.CREATOR;
                        d2(i14, (Bundle) a.c(parcel, creator3), (Bundle) a.c(parcel, creator3));
                        break;
                    case 3014:
                        r2(parcel.readInt(), (PendingIntent) a.c(parcel, PendingIntent.CREATOR));
                        break;
                    case 3015:
                        s1(parcel.readInt(), (Bundle) a.c(parcel, Bundle.CREATOR));
                        break;
                    default:
                        return super.onTransact(i10, parcel, parcel2, i11);
                }
            } else {
                x2(parcel.readInt(), parcel.readString(), parcel.readInt(), (Bundle) a.c(parcel, Bundle.CREATOR));
            }
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
