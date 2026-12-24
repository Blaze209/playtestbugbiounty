package p183l8;

import M7.F;
import N7.a;
import N7.c;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends a {
    public static final Parcelable.Creator<h> CREATOR = new i();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f39079q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final F f39080u;

    h(int i10, F f10) {
        this.f39079q = i10;
        this.f39080u = f10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.k(parcel, 1, this.f39079q);
        c.q(parcel, 2, this.f39080u, i10, false);
        c.b(parcel, iA);
    }
}
