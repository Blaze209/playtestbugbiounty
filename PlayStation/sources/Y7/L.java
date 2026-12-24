package Y7;

import M7.C0858h;
import M7.C0860j;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class L extends N7.a {
    public static final Parcelable.Creator<L> CREATOR = new M();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f11153q;

    public L(String str) {
        this.f11153q = (String) C0860j.l(str);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof L) {
            return this.f11153q.equals(((L) obj).f11153q);
        }
        return false;
    }

    public final int hashCode() {
        return C0858h.c(this.f11153q);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.s(parcel, 1, this.f11153q, false);
        N7.c.b(parcel, iA);
    }
}
