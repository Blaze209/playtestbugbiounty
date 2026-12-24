package H7;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = N7.b.K(parcel);
        PendingIntent pendingIntent = null;
        Bundle bundleF = null;
        byte[] bArrG = null;
        int iD = 0;
        int iD2 = 0;
        int iD3 = 0;
        while (parcel.dataPosition() < iK) {
            int iB = N7.b.B(parcel);
            int iV = N7.b.v(iB);
            if (iV == 1) {
                iD2 = N7.b.D(parcel, iB);
            } else if (iV == 2) {
                pendingIntent = (PendingIntent) N7.b.o(parcel, iB, PendingIntent.CREATOR);
            } else if (iV == 3) {
                iD3 = N7.b.D(parcel, iB);
            } else if (iV == 4) {
                bundleF = N7.b.f(parcel, iB);
            } else if (iV == 5) {
                bArrG = N7.b.g(parcel, iB);
            } else if (iV != 1000) {
                N7.b.J(parcel, iB);
            } else {
                iD = N7.b.D(parcel, iB);
            }
        }
        N7.b.u(parcel, iK);
        return new b(iD, iD2, pendingIntent, iD3, bundleF, bArrG);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new b[i10];
    }
}
