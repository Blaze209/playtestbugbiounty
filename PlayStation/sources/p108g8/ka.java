package p108g8;

import N7.a;
import N7.c;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class ka extends a {
    public static final Parcelable.Creator<ka> CREATOR = new Ba();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f35071q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f35072u;

    public ka(String str, String str2) {
        this.f35071q = str;
        this.f35072u = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.f35071q;
        int iA = c.a(parcel);
        c.s(parcel, 1, str, false);
        c.s(parcel, 2, this.f35072u, false);
        c.b(parcel, iA);
    }
}
