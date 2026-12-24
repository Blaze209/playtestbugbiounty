package p108g8;

import N7.a;
import N7.c;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: g8.fa, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2417fa extends a {
    public static final Parcelable.Creator<C2417fa> CREATOR = new va();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final String f34974A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final String f34975B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final String f34976C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final String f34977D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final String f34978E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final String f34979F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final String f34980G;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f34981q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f34982u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final String f34983v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final String f34984w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final String f34985x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final String f34986y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final String f34987z;

    public C2417fa(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
        this.f34981q = str;
        this.f34982u = str2;
        this.f34983v = str3;
        this.f34984w = str4;
        this.f34985x = str5;
        this.f34986y = str6;
        this.f34987z = str7;
        this.f34974A = str8;
        this.f34975B = str9;
        this.f34976C = str10;
        this.f34977D = str11;
        this.f34978E = str12;
        this.f34979F = str13;
        this.f34980G = str14;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.f34981q;
        int iA = c.a(parcel);
        c.s(parcel, 1, str, false);
        c.s(parcel, 2, this.f34982u, false);
        c.s(parcel, 3, this.f34983v, false);
        c.s(parcel, 4, this.f34984w, false);
        c.s(parcel, 5, this.f34985x, false);
        c.s(parcel, 6, this.f34986y, false);
        c.s(parcel, 7, this.f34987z, false);
        c.s(parcel, 8, this.f34974A, false);
        c.s(parcel, 9, this.f34975B, false);
        c.s(parcel, 10, this.f34976C, false);
        c.s(parcel, 11, this.f34977D, false);
        c.s(parcel, 12, this.f34978E, false);
        c.s(parcel, 13, this.f34979F, false);
        c.s(parcel, 14, this.f34980G, false);
        c.b(parcel, iA);
    }
}
