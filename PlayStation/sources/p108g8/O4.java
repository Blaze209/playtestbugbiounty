package p108g8;

import N7.a;
import N7.c;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class O4 extends a {
    public static final Parcelable.Creator<O4> CREATOR = new C2358b();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f34386q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f34387u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f34388v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f34389w;

    public O4() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.k(parcel, 2, this.f34386q);
        c.s(parcel, 3, this.f34387u, false);
        c.s(parcel, 4, this.f34388v, false);
        c.s(parcel, 5, this.f34389w, false);
        c.b(parcel, iA);
    }

    public O4(int i10, String str, String str2, String str3) {
        this.f34386q = i10;
        this.f34387u = str;
        this.f34388v = str2;
        this.f34389w = str3;
    }
}
