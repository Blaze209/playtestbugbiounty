package G7;

import M7.C0858h;
import M7.C0860j;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class e extends N7.a {
    public static final Parcelable.Creator<e> CREATOR = new q();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f3276q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f3277u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final String f3278v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final String f3279w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final boolean f3280x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final int f3281y;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f3282a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f3283b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f3284c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f3285d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f3286e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f3287f;

        public e a() {
            return new e(this.f3282a, this.f3283b, this.f3284c, this.f3285d, this.f3286e, this.f3287f);
        }

        public a b(String str) {
            this.f3283b = str;
            return this;
        }

        public a c(String str) {
            this.f3285d = str;
            return this;
        }

        @Deprecated
        public a d(boolean z10) {
            this.f3286e = z10;
            return this;
        }

        public a e(String str) {
            C0860j.l(str);
            this.f3282a = str;
            return this;
        }

        public final a f(String str) {
            this.f3284c = str;
            return this;
        }

        public final a g(int i10) {
            this.f3287f = i10;
            return this;
        }
    }

    e(String str, String str2, String str3, String str4, boolean z10, int i10) {
        C0860j.l(str);
        this.f3276q = str;
        this.f3277u = str2;
        this.f3278v = str3;
        this.f3279w = str4;
        this.f3280x = z10;
        this.f3281y = i10;
    }

    public static a i() {
        return new a();
    }

    public static a w(e eVar) {
        C0860j.l(eVar);
        a aVarI = i();
        aVarI.e(eVar.s());
        aVarI.c(eVar.r());
        aVarI.b(eVar.p());
        aVarI.d(eVar.f3280x);
        aVarI.g(eVar.f3281y);
        String str = eVar.f3278v;
        if (str != null) {
            aVarI.f(str);
        }
        return aVarI;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return C0858h.b(this.f3276q, eVar.f3276q) && C0858h.b(this.f3279w, eVar.f3279w) && C0858h.b(this.f3277u, eVar.f3277u) && C0858h.b(Boolean.valueOf(this.f3280x), Boolean.valueOf(eVar.f3280x)) && this.f3281y == eVar.f3281y;
    }

    public int hashCode() {
        return C0858h.c(this.f3276q, this.f3277u, this.f3279w, Boolean.valueOf(this.f3280x), Integer.valueOf(this.f3281y));
    }

    public String p() {
        return this.f3277u;
    }

    public String r() {
        return this.f3279w;
    }

    public String s() {
        return this.f3276q;
    }

    @Deprecated
    public boolean t() {
        return this.f3280x;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.s(parcel, 1, s(), false);
        N7.c.s(parcel, 2, p(), false);
        N7.c.s(parcel, 3, this.f3278v, false);
        N7.c.s(parcel, 4, r(), false);
        N7.c.c(parcel, 5, t());
        N7.c.k(parcel, 6, this.f3281y);
        N7.c.b(parcel, iA);
    }
}
