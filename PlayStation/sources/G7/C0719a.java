package G7;

import M7.C0858h;
import M7.C0860j;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import java.util.List;

/* JADX INFO: renamed from: G7.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0719a extends N7.a {
    public static final Parcelable.Creator<C0719a> CREATOR = new m();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f3227q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f3228u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final String f3229v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final List f3230w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final GoogleSignInAccount f3231x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final PendingIntent f3232y;

    public C0719a(String str, String str2, String str3, List<String> list, GoogleSignInAccount googleSignInAccount, PendingIntent pendingIntent) {
        this.f3227q = str;
        this.f3228u = str2;
        this.f3229v = str3;
        this.f3230w = (List) C0860j.l(list);
        this.f3232y = pendingIntent;
        this.f3231x = googleSignInAccount;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C0719a)) {
            return false;
        }
        C0719a c0719a = (C0719a) obj;
        return C0858h.b(this.f3227q, c0719a.f3227q) && C0858h.b(this.f3228u, c0719a.f3228u) && C0858h.b(this.f3229v, c0719a.f3229v) && C0858h.b(this.f3230w, c0719a.f3230w) && C0858h.b(this.f3232y, c0719a.f3232y) && C0858h.b(this.f3231x, c0719a.f3231x);
    }

    public int hashCode() {
        return C0858h.c(this.f3227q, this.f3228u, this.f3229v, this.f3230w, this.f3232y, this.f3231x);
    }

    public String i() {
        return this.f3228u;
    }

    public List<String> p() {
        return this.f3230w;
    }

    public PendingIntent r() {
        return this.f3232y;
    }

    public String s() {
        return this.f3227q;
    }

    public GoogleSignInAccount t() {
        return this.f3231x;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.s(parcel, 1, s(), false);
        N7.c.s(parcel, 2, i(), false);
        N7.c.s(parcel, 3, this.f3229v, false);
        N7.c.u(parcel, 4, p(), false);
        N7.c.q(parcel, 5, t(), i10, false);
        N7.c.q(parcel, 6, r(), i10, false);
        N7.c.b(parcel, iA);
    }
}
