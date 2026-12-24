package p108g8;

import N7.a;
import N7.c;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: g8.j2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2455j2 extends a {
    public static final Parcelable.Creator<C2455j2> CREATOR = new I1();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f35055q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String[] f35056u;

    public C2455j2() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.k(parcel, 2, this.f35055q);
        c.t(parcel, 3, this.f35056u, false);
        c.b(parcel, iA);
    }

    public C2455j2(int i10, String[] strArr) {
        this.f35055q = i10;
        this.f35056u = strArr;
    }
}
