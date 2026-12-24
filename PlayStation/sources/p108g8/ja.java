package p108g8;

import N7.a;
import N7.c;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class ja extends a {
    public static final Parcelable.Creator<ja> CREATOR = new Aa();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f35060q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f35061u;

    public ja(int i10, String str) {
        this.f35060q = i10;
        this.f35061u = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.k(parcel, 1, this.f35060q);
        c.s(parcel, 2, this.f35061u, false);
        c.b(parcel, iA);
    }
}
