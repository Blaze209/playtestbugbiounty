package M7;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class L extends N7.a {
    public static final Parcelable.Creator<L> CREATOR = new M();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f5917q;

    L(int i10) {
        this.f5917q = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f5917q;
        int iA = N7.c.a(parcel);
        N7.c.k(parcel, 1, i11);
        N7.c.b(parcel, iA);
    }
}
