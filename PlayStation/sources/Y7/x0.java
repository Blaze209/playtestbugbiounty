package Y7;

import M7.C0858h;
import M7.C0860j;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class x0 extends N7.a {
    public static final Parcelable.Creator<x0> CREATOR = new y0();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f11304q;

    public x0(boolean z10) {
        this.f11304q = ((Boolean) C0860j.l(Boolean.valueOf(z10))).booleanValue();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof x0) && this.f11304q == ((x0) obj).f11304q;
    }

    public final int hashCode() {
        return C0858h.c(Boolean.valueOf(this.f11304q));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.c(parcel, 1, this.f11304q);
        N7.c.b(parcel, iA);
    }
}
