package D7;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = N7.b.K(parcel);
        ArrayList arrayListT = null;
        int iD = 0;
        while (parcel.dataPosition() < iK) {
            int iB = N7.b.B(parcel);
            int iV = N7.b.v(iB);
            if (iV == 1) {
                iD = N7.b.D(parcel, iB);
            } else if (iV != 2) {
                N7.b.J(parcel, iB);
            } else {
                arrayListT = N7.b.t(parcel, iB, a.CREATOR);
            }
        }
        N7.b.u(parcel, iK);
        return new b(iD, arrayListT);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new b[i10];
    }
}
