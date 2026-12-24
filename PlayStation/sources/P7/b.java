package P7;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public class b extends N7.a {
    public static final Parcelable.Creator<b> CREATOR = new i();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f7136q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f7137u;

    public b(boolean z10, int i10) {
        this.f7136q = z10;
        this.f7137u = i10;
    }

    public boolean i() {
        return this.f7136q;
    }

    public int p() {
        return this.f7137u;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.c(parcel, 1, i());
        N7.c.k(parcel, 2, p());
        N7.c.b(parcel, iA);
    }
}
