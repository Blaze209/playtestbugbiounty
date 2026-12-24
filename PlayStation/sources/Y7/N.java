package Y7;

import M7.C0858h;
import M7.C0860j;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class N extends N7.a {
    public static final Parcelable.Creator<N> CREATOR = new O();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final byte[][] f11154q;

    public N(byte[][] bArr) {
        C0860j.a(bArr != null);
        C0860j.a(1 == ((bArr.length & 1) ^ 1));
        int i10 = 0;
        while (i10 < bArr.length) {
            C0860j.a(i10 == 0 || bArr[i10] != null);
            int i11 = i10 + 1;
            C0860j.a(bArr[i11] != null);
            int length = bArr[i11].length;
            C0860j.a(length == 32 || length == 64);
            i10 += 2;
        }
        this.f11154q = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof N) {
            return Arrays.deepEquals(this.f11154q, ((N) obj).f11154q);
        }
        return false;
    }

    public final int hashCode() {
        int iC = 0;
        for (byte[] bArr : this.f11154q) {
            iC ^= C0858h.c(bArr);
        }
        return iC;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.g(parcel, 1, this.f11154q, false);
        N7.c.b(parcel, iA);
    }
}
