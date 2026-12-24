package p183l8;

import N7.a;
import N7.c;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.g;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class j extends a {
    public static final Parcelable.Creator<j> CREATOR = new k();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f39081q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final com.google.android.gms.common.a f39082u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final g f39083v;

    j(int i10, com.google.android.gms.common.a aVar, g gVar) {
        this.f39081q = i10;
        this.f39082u = aVar;
        this.f39083v = gVar;
    }

    public final com.google.android.gms.common.a i() {
        return this.f39082u;
    }

    public final g p() {
        return this.f39083v;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.k(parcel, 1, this.f39081q);
        c.q(parcel, 2, this.f39082u, i10, false);
        c.q(parcel, 3, this.f39083v, i10, false);
        c.b(parcel, iA);
    }
}
