package p108g8;

import M7.C0858h;
import N7.a;
import N7.c;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: g8.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2441i extends a {
    public static final Parcelable.Creator<C2441i> CREATOR = new C2452j();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f35036q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f35037u;

    public C2441i() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2441i)) {
            return false;
        }
        C2441i c2441i = (C2441i) obj;
        return this.f35036q == c2441i.f35036q && C0858h.b(Boolean.valueOf(this.f35037u), Boolean.valueOf(c2441i.f35037u));
    }

    public final int hashCode() {
        return C0858h.c(Integer.valueOf(this.f35036q), Boolean.valueOf(this.f35037u));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.k(parcel, 2, this.f35036q);
        c.c(parcel, 3, this.f35037u);
        c.b(parcel, iA);
    }

    public C2441i(int i10, boolean z10) {
        this.f35036q = i10;
        this.f35037u = z10;
    }
}
