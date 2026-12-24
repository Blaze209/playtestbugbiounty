package K7;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: K7.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0798d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iK = N7.b.K(parcel);
        Intent intent = null;
        while (parcel.dataPosition() < iK) {
            int iB = N7.b.B(parcel);
            if (N7.b.v(iB) != 1) {
                N7.b.J(parcel, iB);
            } else {
                intent = (Intent) N7.b.o(parcel, iB, Intent.CREATOR);
            }
        }
        N7.b.u(parcel, iK);
        return new C0795a(intent);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C0795a[i10];
    }
}
