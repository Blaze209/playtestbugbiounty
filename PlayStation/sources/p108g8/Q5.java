package p108g8;

import N7.a;
import N7.c;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class Q5 extends a {
    public static final Parcelable.Creator<Q5> CREATOR = new C2382d();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f34409q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f34410u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f34411v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f34412w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f34413x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f34414y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public String f34415z;

    public Q5() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.s(parcel, 2, this.f34409q, false);
        c.s(parcel, 3, this.f34410u, false);
        c.s(parcel, 4, this.f34411v, false);
        c.s(parcel, 5, this.f34412w, false);
        c.s(parcel, 6, this.f34413x, false);
        c.s(parcel, 7, this.f34414y, false);
        c.s(parcel, 8, this.f34415z, false);
        c.b(parcel, iA);
    }

    public Q5(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f34409q = str;
        this.f34410u = str2;
        this.f34411v = str3;
        this.f34412w = str4;
        this.f34413x = str5;
        this.f34414y = str6;
        this.f34415z = str7;
    }
}
