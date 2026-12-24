package p183l8;

import Z7.a;
import Z7.b;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends a implements IInterface {
    e(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.signin.internal.ISignInService");
    }

    public final void E4(h hVar, d dVar) {
        Parcel parcelZ = Z();
        b.c(parcelZ, hVar);
        b.d(parcelZ, dVar);
        h0(12, parcelZ);
    }
}
