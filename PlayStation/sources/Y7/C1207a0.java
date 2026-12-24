package Y7;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: Y7.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1207a0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = N7.b.K(parcel);
        boolean zW = false;
        while (parcel.dataPosition() < iK) {
            int iB = N7.b.B(parcel);
            if (N7.b.v(iB) != 1) {
                N7.b.J(parcel, iB);
            } else {
                zW = N7.b.w(parcel, iB);
            }
        }
        N7.b.u(parcel, iK);
        return new B(zW);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new B[i10];
    }
}
