package p108g8;

import N7.a;
import N7.c;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class qa extends a {
    public static final Parcelable.Creator<qa> CREATOR = new ra();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f35173q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f35174u;

    public qa(int i10, boolean z10) {
        this.f35173q = i10;
        this.f35174u = z10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f35173q;
        int iA = c.a(parcel);
        c.k(parcel, 1, i11);
        c.c(parcel, 2, this.f35174u);
        c.b(parcel, iA);
    }
}
