package Y7;

import M7.C0858h;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: Y7.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public class C1223p extends N7.a {
    public static final Parcelable.Creator<C1223p> CREATOR = new K();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f11242q;

    public C1223p(boolean z10) {
        this.f11242q = z10;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C1223p) && this.f11242q == ((C1223p) obj).i();
    }

    public int hashCode() {
        return C0858h.c(Boolean.valueOf(this.f11242q));
    }

    public boolean i() {
        return this.f11242q;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.c(parcel, 1, i());
        N7.c.b(parcel, iA);
    }
}
