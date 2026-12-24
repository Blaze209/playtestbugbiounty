package Y7;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.fido.common.Transport;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class S implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = N7.b.K(parcel);
        String strP = null;
        byte[] bArrG = null;
        ArrayList arrayListT = null;
        while (parcel.dataPosition() < iK) {
            int iB = N7.b.B(parcel);
            int iV = N7.b.v(iB);
            if (iV == 2) {
                strP = N7.b.p(parcel, iB);
            } else if (iV == 3) {
                bArrG = N7.b.g(parcel, iB);
            } else if (iV != 4) {
                N7.b.J(parcel, iB);
            } else {
                arrayListT = N7.b.t(parcel, iB, Transport.CREATOR);
            }
        }
        N7.b.u(parcel, iK);
        return new C1225s(strP, bArrG, arrayListT);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C1225s[i10];
    }
}
