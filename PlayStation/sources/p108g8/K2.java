package p108g8;

import N7.a;
import N7.c;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class K2 extends a {
    public static final Parcelable.Creator<K2> CREATOR = new C2571t9();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public String f34320A;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f34321q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f34322u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f34323v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f34324w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f34325x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f34326y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f34327z;

    public K2() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.k(parcel, 2, this.f34321q);
        c.k(parcel, 3, this.f34322u);
        c.k(parcel, 4, this.f34323v);
        c.k(parcel, 5, this.f34324w);
        c.k(parcel, 6, this.f34325x);
        c.k(parcel, 7, this.f34326y);
        c.c(parcel, 8, this.f34327z);
        c.s(parcel, 9, this.f34320A, false);
        c.b(parcel, iA);
    }

    public K2(int i10, int i11, int i12, int i13, int i14, int i15, boolean z10, String str) {
        this.f34321q = i10;
        this.f34322u = i11;
        this.f34323v = i12;
        this.f34324w = i13;
        this.f34325x = i14;
        this.f34326y = i15;
        this.f34327z = z10;
        this.f34320A = str;
    }
}
