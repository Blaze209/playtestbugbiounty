package p108g8;

import N7.a;
import N7.c;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class M3 extends a {
    public static final Parcelable.Creator<M3> CREATOR = new ma();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Q5 f34356q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f34357u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f34358v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public C2546r6[] f34359w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public O4[] f34360x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String[] f34361y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public C2455j2[] f34362z;

    public M3() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.q(parcel, 2, this.f34356q, i10, false);
        c.s(parcel, 3, this.f34357u, false);
        c.s(parcel, 4, this.f34358v, false);
        c.v(parcel, 5, this.f34359w, i10, false);
        c.v(parcel, 6, this.f34360x, i10, false);
        c.t(parcel, 7, this.f34361y, false);
        c.v(parcel, 8, this.f34362z, i10, false);
        c.b(parcel, iA);
    }

    public M3(Q5 q10, String str, String str2, C2546r6[] c2546r6Arr, O4[] o4Arr, String[] strArr, C2455j2[] c2455j2Arr) {
        this.f34356q = q10;
        this.f34357u = str;
        this.f34358v = str2;
        this.f34359w = c2546r6Arr;
        this.f34360x = o4Arr;
        this.f34361y = strArr;
        this.f34362z = c2455j2Arr;
    }
}
