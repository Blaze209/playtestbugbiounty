package p108g8;

import N7.a;
import N7.c;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class ia extends a {
    public static final Parcelable.Creator<ia> CREATOR = new za();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f35048q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f35049u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final String f35050v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final String f35051w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final String f35052x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final String f35053y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final String f35054z;

    public ia(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f35048q = str;
        this.f35049u = str2;
        this.f35050v = str3;
        this.f35051w = str4;
        this.f35052x = str5;
        this.f35053y = str6;
        this.f35054z = str7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.f35048q;
        int iA = c.a(parcel);
        c.s(parcel, 1, str, false);
        c.s(parcel, 2, this.f35049u, false);
        c.s(parcel, 3, this.f35050v, false);
        c.s(parcel, 4, this.f35051w, false);
        c.s(parcel, 5, this.f35052x, false);
        c.s(parcel, 6, this.f35053y, false);
        c.s(parcel, 7, this.f35054z, false);
        c.b(parcel, iA);
    }
}
