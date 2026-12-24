package p108g8;

import N7.a;
import N7.c;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class ha extends a {
    public static final Parcelable.Creator<ha> CREATOR = new xa();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final double f35034q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final double f35035u;

    public ha(double d10, double d11) {
        this.f35034q = d10;
        this.f35035u = d11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.h(parcel, 1, this.f35034q);
        c.h(parcel, 2, this.f35035u);
        c.b(parcel, iA);
    }
}
