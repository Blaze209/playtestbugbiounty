package Y7;

import M7.C0858h;
import M7.C0860j;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class v0 extends N7.a {
    public static final Parcelable.Creator<v0> CREATOR = new w0();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List f11289q;

    public v0(List list) {
        this.f11289q = (List) C0860j.l(list);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof v0)) {
            return false;
        }
        v0 v0Var = (v0) obj;
        return this.f11289q.containsAll(v0Var.f11289q) && v0Var.f11289q.containsAll(this.f11289q);
    }

    public final int hashCode() {
        return C0858h.c(new HashSet(this.f11289q));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.w(parcel, 1, this.f11289q, false);
        N7.c.b(parcel, iA);
    }
}
