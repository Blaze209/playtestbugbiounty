package P7;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public class g extends N7.a {
    public static final Parcelable.Creator<g> CREATOR = new l();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f7145q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f7146u;

    public g(int i10) {
        this(i10, false);
    }

    public int i() {
        return this.f7145q;
    }

    public final boolean p() {
        return this.f7146u;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.k(parcel, 1, i());
        N7.c.c(parcel, 2, this.f7146u);
        N7.c.b(parcel, iA);
    }

    public g(int i10, boolean z10) {
        this.f7145q = i10;
        this.f7146u = z10;
    }
}
