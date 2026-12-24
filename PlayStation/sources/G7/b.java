package G7;

import M7.C0858h;
import M7.C0860j;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class b extends N7.a {
    public static final Parcelable.Creator<b> CREATOR = new n();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final boolean f3233A;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final e f3234q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final C0047b f3235u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final String f3236v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final boolean f3237w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int f3238x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final d f3239y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final c f3240z;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
    @Deprecated
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private e f3241a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private C0047b f3242b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private d f3243c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c f3244d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f3245e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f3246f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f3247g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f3248h;

        public a() {
            e.a aVarI = e.i();
            aVarI.b(false);
            this.f3241a = aVarI.a();
            C0047b.a aVarI2 = C0047b.i();
            aVarI2.g(false);
            this.f3242b = aVarI2.b();
            d.a aVarI3 = d.i();
            aVarI3.d(false);
            this.f3243c = aVarI3.a();
            c.a aVarI4 = c.i();
            aVarI4.c(false);
            this.f3244d = aVarI4.a();
        }

        public b a() {
            return new b(this.f3241a, this.f3242b, this.f3245e, this.f3246f, this.f3247g, this.f3243c, this.f3244d, this.f3248h);
        }

        public a b(boolean z10) {
            this.f3246f = z10;
            return this;
        }

        public a c(C0047b c0047b) {
            this.f3242b = (C0047b) C0860j.l(c0047b);
            return this;
        }

        public a d(c cVar) {
            this.f3244d = (c) C0860j.l(cVar);
            return this;
        }

        @Deprecated
        public a e(d dVar) {
            this.f3243c = (d) C0860j.l(dVar);
            return this;
        }

        public a f(e eVar) {
            this.f3241a = (e) C0860j.l(eVar);
            return this;
        }

        public a g(boolean z10) {
            this.f3248h = z10;
            return this;
        }

        public final a h(String str) {
            this.f3245e = str;
            return this;
        }

        public final a i(int i10) {
            this.f3247g = i10;
            return this;
        }
    }

    /* JADX INFO: renamed from: G7.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
    @Deprecated
    public static final class C0047b extends N7.a {
        public static final Parcelable.Creator<C0047b> CREATOR = new r();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final boolean f3249q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final String f3250u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final String f3251v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final boolean f3252w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final String f3253x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final List f3254y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final boolean f3255z;

        /* JADX INFO: renamed from: G7.b$b$a */
        /* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private boolean f3256a = false;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f3257b = null;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private String f3258c = null;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private boolean f3259d = true;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private String f3260e = null;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private List f3261f = null;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private boolean f3262g = false;

            public a a(String str, List<String> list) {
                this.f3260e = (String) C0860j.m(str, "linkedServiceId must be provided if you want to associate linked accounts.");
                this.f3261f = list;
                return this;
            }

            public C0047b b() {
                return new C0047b(this.f3256a, this.f3257b, this.f3258c, this.f3259d, this.f3260e, this.f3261f, this.f3262g);
            }

            public a c(boolean z10) {
                this.f3259d = z10;
                return this;
            }

            public a d(String str) {
                this.f3258c = str;
                return this;
            }

            @Deprecated
            public a e(boolean z10) {
                this.f3262g = z10;
                return this;
            }

            public a f(String str) {
                this.f3257b = C0860j.f(str);
                return this;
            }

            public a g(boolean z10) {
                this.f3256a = z10;
                return this;
            }
        }

        C0047b(boolean z10, String str, String str2, boolean z11, String str3, List list, boolean z12) {
            boolean z13 = true;
            if (z11 && z12) {
                z13 = false;
            }
            C0860j.b(z13, "filterByAuthorizedAccounts and requestVerifiedPhoneNumber must not both be true; the Verified Phone Number feature only works in sign-ups.");
            this.f3249q = z10;
            if (z10) {
                C0860j.m(str, "serverClientId must be provided if Google ID tokens are requested");
            }
            this.f3250u = str;
            this.f3251v = str2;
            this.f3252w = z11;
            Parcelable.Creator<b> creator = b.CREATOR;
            ArrayList arrayList = null;
            if (list != null && !list.isEmpty()) {
                arrayList = new ArrayList(list);
                Collections.sort(arrayList);
            }
            this.f3254y = arrayList;
            this.f3253x = str3;
            this.f3255z = z12;
        }

        public static a i() {
            return new a();
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C0047b)) {
                return false;
            }
            C0047b c0047b = (C0047b) obj;
            return this.f3249q == c0047b.f3249q && C0858h.b(this.f3250u, c0047b.f3250u) && C0858h.b(this.f3251v, c0047b.f3251v) && this.f3252w == c0047b.f3252w && C0858h.b(this.f3253x, c0047b.f3253x) && C0858h.b(this.f3254y, c0047b.f3254y) && this.f3255z == c0047b.f3255z;
        }

        public int hashCode() {
            return C0858h.c(Boolean.valueOf(this.f3249q), this.f3250u, this.f3251v, Boolean.valueOf(this.f3252w), this.f3253x, this.f3254y, Boolean.valueOf(this.f3255z));
        }

        public boolean p() {
            return this.f3252w;
        }

        public List<String> r() {
            return this.f3254y;
        }

        public String s() {
            return this.f3253x;
        }

        public String t() {
            return this.f3251v;
        }

        public String w() {
            return this.f3250u;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            int iA = N7.c.a(parcel);
            N7.c.c(parcel, 1, x());
            N7.c.s(parcel, 2, w(), false);
            N7.c.s(parcel, 3, t(), false);
            N7.c.c(parcel, 4, p());
            N7.c.s(parcel, 5, s(), false);
            N7.c.u(parcel, 6, r(), false);
            N7.c.c(parcel, 7, y());
            N7.c.b(parcel, iA);
        }

        public boolean x() {
            return this.f3249q;
        }

        @Deprecated
        public boolean y() {
            return this.f3255z;
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
    @Deprecated
    public static final class c extends N7.a {
        public static final Parcelable.Creator<c> CREATOR = new s();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final boolean f3263q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final String f3264u;

        /* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private boolean f3265a = false;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f3266b;

            public c a() {
                return new c(this.f3265a, this.f3266b);
            }

            public a b(String str) {
                this.f3266b = str;
                return this;
            }

            public a c(boolean z10) {
                this.f3265a = z10;
                return this;
            }
        }

        c(boolean z10, String str) {
            if (z10) {
                C0860j.l(str);
            }
            this.f3263q = z10;
            this.f3264u = str;
        }

        public static a i() {
            return new a();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f3263q == cVar.f3263q && C0858h.b(this.f3264u, cVar.f3264u);
        }

        public int hashCode() {
            return C0858h.c(Boolean.valueOf(this.f3263q), this.f3264u);
        }

        public String p() {
            return this.f3264u;
        }

        public boolean r() {
            return this.f3263q;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            int iA = N7.c.a(parcel);
            N7.c.c(parcel, 1, r());
            N7.c.s(parcel, 2, p(), false);
            N7.c.b(parcel, iA);
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
    @Deprecated
    public static final class d extends N7.a {
        public static final Parcelable.Creator<d> CREATOR = new t();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final boolean f3267q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final byte[] f3268u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final String f3269v;

        /* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private boolean f3270a = false;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private byte[] f3271b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private String f3272c;

            public d a() {
                return new d(this.f3270a, this.f3271b, this.f3272c);
            }

            public a b(byte[] bArr) {
                this.f3271b = bArr;
                return this;
            }

            public a c(String str) {
                this.f3272c = str;
                return this;
            }

            public a d(boolean z10) {
                this.f3270a = z10;
                return this;
            }
        }

        d(boolean z10, byte[] bArr, String str) {
            if (z10) {
                C0860j.l(bArr);
                C0860j.l(str);
            }
            this.f3267q = z10;
            this.f3268u = bArr;
            this.f3269v = str;
        }

        public static a i() {
            return new a();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f3267q == dVar.f3267q && Arrays.equals(this.f3268u, dVar.f3268u) && Objects.equals(this.f3269v, dVar.f3269v);
        }

        public int hashCode() {
            return (Objects.hash(Boolean.valueOf(this.f3267q), this.f3269v) * 31) + Arrays.hashCode(this.f3268u);
        }

        public byte[] p() {
            return this.f3268u;
        }

        public String r() {
            return this.f3269v;
        }

        public boolean s() {
            return this.f3267q;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            int iA = N7.c.a(parcel);
            N7.c.c(parcel, 1, s());
            N7.c.f(parcel, 2, p(), false);
            N7.c.s(parcel, 3, r(), false);
            N7.c.b(parcel, iA);
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
    @Deprecated
    public static final class e extends N7.a {
        public static final Parcelable.Creator<e> CREATOR = new u();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final boolean f3273q;

        /* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private boolean f3274a = false;

            public e a() {
                return new e(this.f3274a);
            }

            public a b(boolean z10) {
                this.f3274a = z10;
                return this;
            }
        }

        e(boolean z10) {
            this.f3273q = z10;
        }

        public static a i() {
            return new a();
        }

        public boolean equals(Object obj) {
            return (obj instanceof e) && this.f3273q == ((e) obj).f3273q;
        }

        public int hashCode() {
            return C0858h.c(Boolean.valueOf(this.f3273q));
        }

        public boolean p() {
            return this.f3273q;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            int iA = N7.c.a(parcel);
            N7.c.c(parcel, 1, p());
            N7.c.b(parcel, iA);
        }
    }

    b(e eVar, C0047b c0047b, String str, boolean z10, int i10, d dVar, c cVar, boolean z11) {
        this.f3234q = (e) C0860j.l(eVar);
        this.f3235u = (C0047b) C0860j.l(c0047b);
        this.f3236v = str;
        this.f3237w = z10;
        this.f3238x = i10;
        if (dVar == null) {
            d.a aVarI = d.i();
            aVarI.d(false);
            dVar = aVarI.a();
        }
        this.f3239y = dVar;
        if (cVar == null) {
            c.a aVarI2 = c.i();
            aVarI2.c(false);
            cVar = aVarI2.a();
        }
        this.f3240z = cVar;
        this.f3233A = z11;
    }

    public static a i() {
        return new a();
    }

    public static a y(b bVar) {
        C0860j.l(bVar);
        a aVarI = i();
        aVarI.c(bVar.p());
        aVarI.f(bVar.t());
        aVarI.e(bVar.s());
        aVarI.d(bVar.r());
        aVarI.b(bVar.f3237w);
        aVarI.i(bVar.f3238x);
        aVarI.g(bVar.f3233A);
        String str = bVar.f3236v;
        if (str != null) {
            aVarI.h(str);
        }
        return aVarI;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return C0858h.b(this.f3234q, bVar.f3234q) && C0858h.b(this.f3235u, bVar.f3235u) && C0858h.b(this.f3239y, bVar.f3239y) && C0858h.b(this.f3240z, bVar.f3240z) && C0858h.b(this.f3236v, bVar.f3236v) && this.f3237w == bVar.f3237w && this.f3238x == bVar.f3238x && this.f3233A == bVar.f3233A;
    }

    public int hashCode() {
        return C0858h.c(this.f3234q, this.f3235u, this.f3239y, this.f3240z, this.f3236v, Boolean.valueOf(this.f3237w), Integer.valueOf(this.f3238x), Boolean.valueOf(this.f3233A));
    }

    public C0047b p() {
        return this.f3235u;
    }

    public c r() {
        return this.f3240z;
    }

    public d s() {
        return this.f3239y;
    }

    public e t() {
        return this.f3234q;
    }

    public boolean w() {
        return this.f3233A;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.q(parcel, 1, t(), i10, false);
        N7.c.q(parcel, 2, p(), i10, false);
        N7.c.s(parcel, 3, this.f3236v, false);
        N7.c.c(parcel, 4, x());
        N7.c.k(parcel, 5, this.f3238x);
        N7.c.q(parcel, 6, s(), i10, false);
        N7.c.q(parcel, 7, r(), i10, false);
        N7.c.c(parcel, 8, w());
        N7.c.b(parcel, iA);
    }

    public boolean x() {
        return this.f3237w;
    }
}
