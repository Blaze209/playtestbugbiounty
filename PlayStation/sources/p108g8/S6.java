package p108g8;

import N7.a;
import N7.c;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class S6 extends a {
    public static final Parcelable.Creator<S6> CREATOR = new C2406f();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f34440q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f34441u;

    public S6() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.s(parcel, 2, this.f34440q, false);
        c.s(parcel, 3, this.f34441u, false);
        c.b(parcel, iA);
    }

    public S6(String str, String str2) {
        this.f34440q = str;
        this.f34441u = str2;
    }
}
