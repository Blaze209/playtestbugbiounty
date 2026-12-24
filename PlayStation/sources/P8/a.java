package P8;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public class a implements IInterface {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final IBinder f7155q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f7156u = "com.google.android.play.core.inappreview.protocol.IInAppReviewService";

    protected a(IBinder iBinder, String str) {
        this.f7155q = iBinder;
    }

    protected final Parcel Z() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f7156u);
        return parcelObtain;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f7155q;
    }

    protected final void h0(int i10, Parcel parcel) {
        try {
            this.f7155q.transact(2, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
