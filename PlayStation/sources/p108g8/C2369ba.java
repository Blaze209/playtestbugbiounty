package p108g8;

import N7.a;
import N7.c;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: g8.ba, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2369ba extends a {
    public static final Parcelable.Creator<C2369ba> CREATOR = new C2357aa();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f34925q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String[] f34926u;

    public C2369ba(int i10, String[] strArr) {
        this.f34925q = i10;
        this.f34926u = strArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.k(parcel, 1, this.f34925q);
        c.t(parcel, 2, this.f34926u, false);
        c.b(parcel, iA);
    }
}
