package G7;

import M7.C0858h;
import M7.C0860j;
import Y7.C1224q;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class k extends N7.a {
    public static final Parcelable.Creator<k> CREATOR = new y();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final String f3296A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final C1224q f3297B;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f3298q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f3299u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final String f3300v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final String f3301w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Uri f3302x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final String f3303y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final String f3304z;

    k(String str, String str2, String str3, String str4, Uri uri, String str5, String str6, String str7, C1224q c1224q) {
        this.f3298q = (String) C0860j.l(str);
        this.f3299u = str2;
        this.f3300v = str3;
        this.f3301w = str4;
        this.f3302x = uri;
        this.f3303y = str5;
        this.f3304z = str6;
        this.f3296A = str7;
        this.f3297B = c1224q;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return C0858h.b(this.f3298q, kVar.f3298q) && C0858h.b(this.f3299u, kVar.f3299u) && C0858h.b(this.f3300v, kVar.f3300v) && C0858h.b(this.f3301w, kVar.f3301w) && C0858h.b(this.f3302x, kVar.f3302x) && C0858h.b(this.f3303y, kVar.f3303y) && C0858h.b(this.f3304z, kVar.f3304z) && C0858h.b(this.f3296A, kVar.f3296A) && C0858h.b(this.f3297B, kVar.f3297B);
    }

    public int hashCode() {
        return C0858h.c(this.f3298q, this.f3299u, this.f3300v, this.f3301w, this.f3302x, this.f3303y, this.f3304z, this.f3296A, this.f3297B);
    }

    public String i() {
        return this.f3299u;
    }

    public String p() {
        return this.f3301w;
    }

    public String r() {
        return this.f3300v;
    }

    public String s() {
        return this.f3304z;
    }

    public String t() {
        return this.f3298q;
    }

    public String w() {
        return this.f3303y;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.s(parcel, 1, t(), false);
        N7.c.s(parcel, 2, i(), false);
        N7.c.s(parcel, 3, r(), false);
        N7.c.s(parcel, 4, p(), false);
        N7.c.q(parcel, 5, y(), i10, false);
        N7.c.s(parcel, 6, w(), false);
        N7.c.s(parcel, 7, s(), false);
        N7.c.s(parcel, 8, x(), false);
        N7.c.q(parcel, 9, z(), i10, false);
        N7.c.b(parcel, iA);
    }

    @Deprecated
    public String x() {
        return this.f3296A;
    }

    public Uri y() {
        return this.f3302x;
    }

    public C1224q z() {
        return this.f3297B;
    }
}
