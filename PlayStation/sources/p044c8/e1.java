package p044c8;

import Y7.r;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class e1 extends C1794a implements IInterface {
    e1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.fido.fido2.internal.regular.IFido2AppService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o0(d1 d1Var, r rVar) {
        Parcel parcelZ = Z();
        int i10 = C1795a0.f22701b;
        parcelZ.writeStrongBinder(d1Var);
        C1795a0.d(parcelZ, rVar);
        h0(1, parcelZ);
    }
}
