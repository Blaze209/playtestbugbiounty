package p108g8;

import N7.a;
import N7.c;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: g8.ca, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2381ca extends a {
    public static final Parcelable.Creator<C2381ca> CREATOR = new sa();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final String f34931A;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f34932q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f34933u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f34934v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final int f34935w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int f34936x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final int f34937y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final boolean f34938z;

    public C2381ca(int i10, int i11, int i12, int i13, int i14, int i15, boolean z10, String str) {
        this.f34932q = i10;
        this.f34933u = i11;
        this.f34934v = i12;
        this.f34935w = i13;
        this.f34936x = i14;
        this.f34937y = i15;
        this.f34938z = z10;
        this.f34931A = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.k(parcel, 1, this.f34932q);
        c.k(parcel, 2, this.f34933u);
        c.k(parcel, 3, this.f34934v);
        c.k(parcel, 4, this.f34935w);
        c.k(parcel, 5, this.f34936x);
        c.k(parcel, 6, this.f34937y);
        c.c(parcel, 7, this.f34938z);
        c.s(parcel, 8, this.f34931A, false);
        c.b(parcel, iA);
    }
}
