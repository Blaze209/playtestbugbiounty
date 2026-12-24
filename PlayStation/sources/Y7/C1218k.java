package Y7;

import M7.C0858h;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: Y7.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public class C1218k extends N7.a {
    public static final Parcelable.Creator<C1218k> CREATOR = new r0();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final EnumC1208b f11206q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Boolean f11207u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final d0 f11208v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final EnumC1232z f11209w;

    /* JADX INFO: renamed from: Y7.k$a */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private EnumC1208b f11210a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Boolean f11211b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private EnumC1232z f11212c;

        public C1218k a() {
            EnumC1208b enumC1208b = this.f11210a;
            String string = enumC1208b == null ? null : enumC1208b.toString();
            Boolean bool = this.f11211b;
            EnumC1232z enumC1232z = this.f11212c;
            return new C1218k(string, bool, null, enumC1232z == null ? null : enumC1232z.toString());
        }

        public a b(EnumC1208b enumC1208b) {
            this.f11210a = enumC1208b;
            return this;
        }

        public a c(Boolean bool) {
            this.f11211b = bool;
            return this;
        }

        public a d(EnumC1232z enumC1232z) {
            this.f11212c = enumC1232z;
            return this;
        }
    }

    C1218k(String str, Boolean bool, String str2, String str3) {
        EnumC1208b enumC1208bB;
        EnumC1232z enumC1232zB = null;
        if (str == null) {
            enumC1208bB = null;
        } else {
            try {
                enumC1208bB = EnumC1208b.b(str);
            } catch (EnumC1208b.a | c0 | EnumC1232z.a e10) {
                throw new IllegalArgumentException(e10);
            }
        }
        this.f11206q = enumC1208bB;
        this.f11207u = bool;
        this.f11208v = str2 == null ? null : d0.b(str2);
        if (str3 != null) {
            enumC1232zB = EnumC1232z.b(str3);
        }
        this.f11209w = enumC1232zB;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C1218k)) {
            return false;
        }
        C1218k c1218k = (C1218k) obj;
        return C0858h.b(this.f11206q, c1218k.f11206q) && C0858h.b(this.f11207u, c1218k.f11207u) && C0858h.b(this.f11208v, c1218k.f11208v) && C0858h.b(r(), c1218k.r());
    }

    public int hashCode() {
        return C0858h.c(this.f11206q, this.f11207u, this.f11208v, r());
    }

    public String i() {
        EnumC1208b enumC1208b = this.f11206q;
        if (enumC1208b == null) {
            return null;
        }
        return enumC1208b.toString();
    }

    public Boolean p() {
        return this.f11207u;
    }

    public EnumC1232z r() {
        EnumC1232z enumC1232z = this.f11209w;
        if (enumC1232z != null) {
            return enumC1232z;
        }
        Boolean bool = this.f11207u;
        if (bool == null || !bool.booleanValue()) {
            return null;
        }
        return EnumC1232z.RESIDENT_KEY_REQUIRED;
    }

    public String s() {
        if (r() == null) {
            return null;
        }
        return r().toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = N7.c.a(parcel);
        N7.c.s(parcel, 2, i(), false);
        N7.c.d(parcel, 3, p(), false);
        d0 d0Var = this.f11208v;
        N7.c.s(parcel, 4, d0Var == null ? null : d0Var.toString(), false);
        N7.c.s(parcel, 5, s(), false);
        N7.c.b(parcel, iA);
    }
}
