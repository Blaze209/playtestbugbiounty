package p108g8;

import N7.a;
import N7.c;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: g8.n4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2501n4 extends a {
    public static final Parcelable.Creator<C2501n4> CREATOR = new Ga();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public String f35104A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public String f35105B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public String f35106C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public String f35107D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public String f35108E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public String f35109F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public String f35110G;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f35111q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f35112u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f35113v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f35114w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f35115x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f35116y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public String f35117z;

    public C2501n4() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.s(parcel, 2, this.f35111q, false);
        c.s(parcel, 3, this.f35112u, false);
        c.s(parcel, 4, this.f35113v, false);
        c.s(parcel, 5, this.f35114w, false);
        c.s(parcel, 6, this.f35115x, false);
        c.s(parcel, 7, this.f35116y, false);
        c.s(parcel, 8, this.f35117z, false);
        c.s(parcel, 9, this.f35104A, false);
        c.s(parcel, 10, this.f35105B, false);
        c.s(parcel, 11, this.f35106C, false);
        c.s(parcel, 12, this.f35107D, false);
        c.s(parcel, 13, this.f35108E, false);
        c.s(parcel, 14, this.f35109F, false);
        c.s(parcel, 15, this.f35110G, false);
        c.b(parcel, iA);
    }

    public C2501n4(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
        this.f35111q = str;
        this.f35112u = str2;
        this.f35113v = str3;
        this.f35114w = str4;
        this.f35115x = str5;
        this.f35116y = str6;
        this.f35117z = str7;
        this.f35104A = str8;
        this.f35105B = str9;
        this.f35106C = str10;
        this.f35107D = str11;
        this.f35108E = str12;
        this.f35109F = str13;
        this.f35110G = str14;
    }
}
