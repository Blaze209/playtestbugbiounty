package Y7;

import M7.C0858h;
import M7.C0860j;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: Y7.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public class C1226t extends N7.a {
    public static final Parcelable.Creator<C1226t> CREATOR = new T();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final EnumC1228v f11277q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final C1219l f11278u;

    public C1226t(String str, int i10) {
        C0860j.l(str);
        try {
            this.f11277q = EnumC1228v.b(str);
            C0860j.l(Integer.valueOf(i10));
            try {
                this.f11278u = C1219l.a(i10);
            } catch (C1219l.a e10) {
                throw new IllegalArgumentException(e10);
            }
        } catch (EnumC1228v.a e11) {
            throw new IllegalArgumentException(e11);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C1226t)) {
            return false;
        }
        C1226t c1226t = (C1226t) obj;
        return this.f11277q.equals(c1226t.f11277q) && this.f11278u.equals(c1226t.f11278u);
    }

    public int hashCode() {
        return C0858h.c(this.f11277q, this.f11278u);
    }

    public int i() {
        return this.f11278u.b();
    }

    public String p() {
        return this.f11277q.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.s(parcel, 2, p(), false);
        N7.c.m(parcel, 3, Integer.valueOf(i()), false);
        N7.c.b(parcel, iA);
    }
}
