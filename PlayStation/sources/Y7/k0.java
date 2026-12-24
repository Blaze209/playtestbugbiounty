package Y7;

import M7.C0858h;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class k0 extends N7.a {
    public static final Parcelable.Creator<k0> CREATOR = new l0();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final byte[] f11213q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final byte[] f11214u;

    public k0(byte[] bArr, byte[] bArr2) {
        this.f11213q = bArr;
        this.f11214u = bArr2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return Arrays.equals(this.f11213q, k0Var.f11213q) && Arrays.equals(this.f11214u, k0Var.f11214u);
    }

    public final int hashCode() {
        return C0858h.c(this.f11213q, this.f11214u);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.f(parcel, 1, this.f11213q, false);
        N7.c.f(parcel, 2, this.f11214u, false);
        N7.c.b(parcel, iA);
    }
}
