package Y7;

import M7.C0858h;
import M7.C0860j;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class B0 extends N7.a {
    public static final Parcelable.Creator<B0> CREATOR = new F();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f11146q;

    public B0(boolean z10) {
        this.f11146q = ((Boolean) C0860j.l(Boolean.valueOf(z10))).booleanValue();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof B0) && this.f11146q == ((B0) obj).f11146q;
    }

    public final int hashCode() {
        return C0858h.c(Boolean.valueOf(this.f11146q));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.c(parcel, 1, this.f11146q);
        N7.c.b(parcel, iA);
    }
}
