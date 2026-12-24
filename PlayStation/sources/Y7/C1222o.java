package Y7;

import M7.C0858h;
import M7.C0860j;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: Y7.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public class C1222o extends N7.a {
    public static final Parcelable.Creator<C1222o> CREATOR = new A0();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f11241q;

    public C1222o(String str) {
        this.f11241q = (String) C0860j.l(str);
    }

    public boolean equals(Object obj) {
        if (obj instanceof C1222o) {
            return this.f11241q.equals(((C1222o) obj).f11241q);
        }
        return false;
    }

    public int hashCode() {
        return C0858h.c(this.f11241q);
    }

    public String i() {
        return this.f11241q;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.s(parcel, 2, i(), false);
        N7.c.b(parcel, iA);
    }
}
