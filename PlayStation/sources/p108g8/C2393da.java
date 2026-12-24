package p108g8;

import N7.a;
import N7.c;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: g8.da, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2393da extends a {
    public static final Parcelable.Creator<C2393da> CREATOR = new ta();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f34947q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f34948u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final String f34949v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final String f34950w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final String f34951x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final C2381ca f34952y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final C2381ca f34953z;

    public C2393da(String str, String str2, String str3, String str4, String str5, C2381ca c2381ca, C2381ca c2381ca2) {
        this.f34947q = str;
        this.f34948u = str2;
        this.f34949v = str3;
        this.f34950w = str4;
        this.f34951x = str5;
        this.f34952y = c2381ca;
        this.f34953z = c2381ca2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.f34947q;
        int iA = c.a(parcel);
        c.s(parcel, 1, str, false);
        c.s(parcel, 2, this.f34948u, false);
        c.s(parcel, 3, this.f34949v, false);
        c.s(parcel, 4, this.f34950w, false);
        c.s(parcel, 5, this.f34951x, false);
        c.q(parcel, 6, this.f34952y, i10, false);
        c.q(parcel, 7, this.f34953z, i10, false);
        c.b(parcel, iA);
    }
}
