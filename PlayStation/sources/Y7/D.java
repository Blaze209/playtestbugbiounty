package Y7;

import M7.C0858h;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public class D extends N7.a {
    public static final Parcelable.Creator<D> CREATOR = new g0();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f11148q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final short f11149u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final short f11150v;

    D(int i10, short s10, short s11) {
        this.f11148q = i10;
        this.f11149u = s10;
        this.f11150v = s11;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof D)) {
            return false;
        }
        D d10 = (D) obj;
        return this.f11148q == d10.f11148q && this.f11149u == d10.f11149u && this.f11150v == d10.f11150v;
    }

    public int hashCode() {
        return C0858h.c(Integer.valueOf(this.f11148q), Short.valueOf(this.f11149u), Short.valueOf(this.f11150v));
    }

    public short i() {
        return this.f11149u;
    }

    public short p() {
        return this.f11150v;
    }

    public int r() {
        return this.f11148q;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.k(parcel, 1, r());
        N7.c.r(parcel, 2, i());
        N7.c.r(parcel, 3, p());
        N7.c.b(parcel, iA);
    }
}
