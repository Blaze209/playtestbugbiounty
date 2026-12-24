package android.support.customtabs;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public interface IEngagementSignalsCallback extends IInterface {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f13528i = "android$support$customtabs$IEngagementSignalsCallback".replace('$', '.');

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

    void M(boolean z10, Bundle bundle);

    void Q(boolean z10, Bundle bundle);

    void d0(int i10, Bundle bundle);

    public static abstract class Stub extends Binder implements IEngagementSignalsCallback {

        private static class a implements IEngagementSignalsCallback {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private IBinder f13529q;

            a(IBinder iBinder) {
                this.f13529q = iBinder;
            }

            @Override // android.support.customtabs.IEngagementSignalsCallback
            public void M(boolean z10, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IEngagementSignalsCallback.f13528i);
                    parcelObtain.writeInt(z10 ? 1 : 0);
                    a.d(parcelObtain, bundle, 0);
                    this.f13529q.transact(4, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.support.customtabs.IEngagementSignalsCallback
            public void Q(boolean z10, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IEngagementSignalsCallback.f13528i);
                    parcelObtain.writeInt(z10 ? 1 : 0);
                    a.d(parcelObtain, bundle, 0);
                    this.f13529q.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f13529q;
            }

            @Override // android.support.customtabs.IEngagementSignalsCallback
            public void d0(int i10, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IEngagementSignalsCallback.f13528i);
                    parcelObtain.writeInt(i10);
                    a.d(parcelObtain, bundle, 0);
                    this.f13529q.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IEngagementSignalsCallback.f13528i);
        }

        public static IEngagementSignalsCallback Z(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IEngagementSignalsCallback.f13528i);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IEngagementSignalsCallback)) ? new a(iBinder) : (IEngagementSignalsCallback) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            String str = IEngagementSignalsCallback.f13528i;
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i10 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i10 == 2) {
                Q(parcel.readInt() != 0, (Bundle) a.c(parcel, Bundle.CREATOR));
            } else if (i10 == 3) {
                d0(parcel.readInt(), (Bundle) a.c(parcel, Bundle.CREATOR));
            } else {
                if (i10 != 4) {
                    return super.onTransact(i10, parcel, parcel2, i11);
                }
                M(parcel.readInt() != 0, (Bundle) a.c(parcel, Bundle.CREATOR));
            }
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
