package p108g8;

import N7.a;
import N7.c;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: g8.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2474l extends a {
    public static final Parcelable.Creator<C2474l> CREATOR = new C2485m();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f35073q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f35074u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f35075v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f35076w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f35077x;

    public C2474l(int i10, int i11, int i12, long j10, int i13) {
        this.f35073q = i10;
        this.f35074u = i11;
        this.f35075v = i12;
        this.f35076w = j10;
        this.f35077x = i13;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.k(parcel, 2, this.f35073q);
        c.k(parcel, 3, this.f35074u);
        c.k(parcel, 4, this.f35075v);
        c.n(parcel, 5, this.f35076w);
        c.k(parcel, 6, this.f35077x);
        c.b(parcel, iA);
    }
}
