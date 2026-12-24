package p108g8;

import N7.a;
import N7.c;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class Ea extends a {
    public static final Parcelable.Creator<Ea> CREATOR = new Fa();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f34129q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f34130u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f34131v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final int f34132w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final long f34133x;

    public Ea(int i10, int i11, int i12, int i13, long j10) {
        this.f34129q = i10;
        this.f34130u = i11;
        this.f34131v = i12;
        this.f34132w = i13;
        this.f34133x = j10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f34129q;
        int iA = c.a(parcel);
        c.k(parcel, 1, i11);
        c.k(parcel, 2, this.f34130u);
        c.k(parcel, 3, this.f34131v);
        c.k(parcel, 4, this.f34132w);
        c.n(parcel, 5, this.f34133x);
        c.b(parcel, iA);
    }
}
