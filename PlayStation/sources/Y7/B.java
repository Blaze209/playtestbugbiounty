package Y7;

import M7.C0858h;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public class B extends N7.a {
    public static final Parcelable.Creator<B> CREATOR = new C1207a0();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f11145q;

    public B(boolean z10) {
        this.f11145q = z10;
    }

    public boolean equals(Object obj) {
        return (obj instanceof B) && this.f11145q == ((B) obj).f11145q;
    }

    public int hashCode() {
        return C0858h.c(Boolean.valueOf(this.f11145q));
    }

    public boolean i() {
        return this.f11145q;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.c(parcel, 1, i());
        N7.c.b(parcel, iA);
    }
}
