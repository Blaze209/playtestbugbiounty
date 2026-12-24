package p044c8;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: c8.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public class C1794a implements IInterface {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final IBinder f22698q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f22699u;

    protected C1794a(IBinder iBinder, String str) {
        this.f22698q = iBinder;
        this.f22699u = str;
    }

    protected final Parcel Z() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f22699u);
        return parcelObtain;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f22698q;
    }

    protected final void h0(int i10, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f22698q.transact(i10, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }
}
