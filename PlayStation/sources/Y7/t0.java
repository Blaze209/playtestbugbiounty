package Y7;

import M7.C0858h;
import M7.C0860j;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class t0 extends N7.a {
    public static final Parcelable.Creator<t0> CREATOR = new u0();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final long f11279q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final byte[] f11280u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final byte[] f11281v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final byte[] f11282w;

    t0(long j10, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this.f11279q = j10;
        this.f11280u = (byte[]) C0860j.l(bArr);
        this.f11281v = (byte[]) C0860j.l(bArr2);
        this.f11282w = (byte[]) C0860j.l(bArr3);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof t0)) {
            return false;
        }
        t0 t0Var = (t0) obj;
        return this.f11279q == t0Var.f11279q && Arrays.equals(this.f11280u, t0Var.f11280u) && Arrays.equals(this.f11281v, t0Var.f11281v) && Arrays.equals(this.f11282w, t0Var.f11282w);
    }

    public final int hashCode() {
        return C0858h.c(Long.valueOf(this.f11279q), this.f11280u, this.f11281v, this.f11282w);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.n(parcel, 1, this.f11279q);
        N7.c.f(parcel, 2, this.f11280u, false);
        N7.c.f(parcel, 3, this.f11281v, false);
        N7.c.f(parcel, 4, this.f11282w, false);
        N7.c.b(parcel, iA);
    }
}
