package Z7;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public class a implements IInterface {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final IBinder f12794q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f12795u;

    protected a(IBinder iBinder, String str) {
        this.f12794q = iBinder;
        this.f12795u = str;
    }

    protected final Parcel Z() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f12795u);
        return parcelObtain;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f12794q;
    }

    protected final void h0(int i10, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f12794q.transact(i10, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }

    protected final void o0(int i10, Parcel parcel) {
        try {
            this.f12794q.transact(1, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
