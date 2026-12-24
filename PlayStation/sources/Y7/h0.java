package Y7;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class h0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = N7.b.K(parcel);
        C c10 = null;
        k0 k0Var = null;
        C1213f c1213f = null;
        m0 m0Var = null;
        while (parcel.dataPosition() < iK) {
            int iB = N7.b.B(parcel);
            int iV = N7.b.v(iB);
            if (iV == 1) {
                c10 = (C) N7.b.o(parcel, iB, C.CREATOR);
            } else if (iV == 2) {
                k0Var = (k0) N7.b.o(parcel, iB, k0.CREATOR);
            } else if (iV == 3) {
                c1213f = (C1213f) N7.b.o(parcel, iB, C1213f.CREATOR);
            } else if (iV != 4) {
                N7.b.J(parcel, iB);
            } else {
                m0Var = (m0) N7.b.o(parcel, iB, m0.CREATOR);
            }
        }
        N7.b.u(parcel, iK);
        return new C1212e(c10, k0Var, c1213f, m0Var);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C1212e[i10];
    }
}
