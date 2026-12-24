package Y7;

import M7.C0858h;
import M7.C0860j;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class G extends N7.a {
    public static final Parcelable.Creator<G> CREATOR = new H();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final long f11151q;

    public G(long j10) {
        this.f11151q = ((Long) C0860j.l(Long.valueOf(j10))).longValue();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof G) && this.f11151q == ((G) obj).f11151q;
    }

    public final int hashCode() {
        return C0858h.c(Long.valueOf(this.f11151q));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.n(parcel, 1, this.f11151q);
        N7.c.b(parcel, iA);
    }
}
