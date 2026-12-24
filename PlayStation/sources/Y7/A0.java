package Y7;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class A0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = N7.b.K(parcel);
        String strP = null;
        while (parcel.dataPosition() < iK) {
            int iB = N7.b.B(parcel);
            if (N7.b.v(iB) != 2) {
                N7.b.J(parcel, iB);
            } else {
                strP = N7.b.p(parcel, iB);
            }
        }
        N7.b.u(parcel, iK);
        return new C1222o(strP);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C1222o[i10];
    }
}
