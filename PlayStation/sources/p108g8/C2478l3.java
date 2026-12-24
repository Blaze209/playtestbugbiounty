package p108g8;

import N7.a;
import N7.c;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: g8.l3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2478l3 extends a {
    public static final Parcelable.Creator<C2478l3> CREATOR = new U9();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f35079q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f35080u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f35081v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f35082w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f35083x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public K2 f35084y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public K2 f35085z;

    public C2478l3() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.s(parcel, 2, this.f35079q, false);
        c.s(parcel, 3, this.f35080u, false);
        c.s(parcel, 4, this.f35081v, false);
        c.s(parcel, 5, this.f35082w, false);
        c.s(parcel, 6, this.f35083x, false);
        c.q(parcel, 7, this.f35084y, i10, false);
        c.q(parcel, 8, this.f35085z, i10, false);
        c.b(parcel, iA);
    }

    public C2478l3(String str, String str2, String str3, String str4, String str5, K2 k10, K2 k11) {
        this.f35079q = str;
        this.f35080u = str2;
        this.f35081v = str3;
        this.f35082w = str4;
        this.f35083x = str5;
        this.f35084y = k10;
        this.f35085z = k11;
    }
}
