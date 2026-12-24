package Z0;

import android.os.Bundle;
import java.util.Arrays;

/* JADX INFO: renamed from: Z0.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ColorInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1266j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C1266j f12222h = new b().d(1).c(2).e(3).a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C1266j f12223i = new b().d(1).c(1).e(2).a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f12224j = p037c1.S.L0(0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f12225k = p037c1.S.L0(1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f12226l = p037c1.S.L0(2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f12227m = p037c1.S.L0(3);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f12228n = p037c1.S.L0(4);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f12229o = p037c1.S.L0(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12231b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f12232c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f12233d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f12234e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f12235f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f12236g;

    /* JADX INFO: renamed from: Z0.j$b */
    /* JADX INFO: compiled from: ColorInfo.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f12237a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f12238b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f12239c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f12240d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f12241e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f12242f;

        public C1266j a() {
            return new C1266j(this.f12237a, this.f12238b, this.f12239c, this.f12240d, this.f12241e, this.f12242f);
        }

        public b b(int i10) {
            this.f12242f = i10;
            return this;
        }

        public b c(int i10) {
            this.f12238b = i10;
            return this;
        }

        public b d(int i10) {
            this.f12237a = i10;
            return this;
        }

        public b e(int i10) {
            this.f12239c = i10;
            return this;
        }

        public b f(byte[] bArr) {
            this.f12240d = bArr;
            return this;
        }

        public b g(int i10) {
            this.f12241e = i10;
            return this;
        }

        public b() {
            this.f12237a = -1;
            this.f12238b = -1;
            this.f12239c = -1;
            this.f12241e = -1;
            this.f12242f = -1;
        }

        private b(C1266j c1266j) {
            this.f12237a = c1266j.f12230a;
            this.f12238b = c1266j.f12231b;
            this.f12239c = c1266j.f12232c;
            this.f12240d = c1266j.f12233d;
            this.f12241e = c1266j.f12234e;
            this.f12242f = c1266j.f12235f;
        }
    }

    private static String b(int i10) {
        if (i10 == -1) {
            return "NA";
        }
        return i10 + "bit Chroma";
    }

    private static String c(int i10) {
        if (i10 == -1) {
            return "Unset color range";
        }
        if (i10 == 1) {
            return "Full range";
        }
        if (i10 == 2) {
            return "Limited range";
        }
        return "Undefined color range " + i10;
    }

    private static String d(int i10) {
        if (i10 == -1) {
            return "Unset color space";
        }
        if (i10 == 6) {
            return "BT2020";
        }
        if (i10 == 1) {
            return "BT709";
        }
        if (i10 == 2) {
            return "BT601";
        }
        return "Undefined color space " + i10;
    }

    private static String e(int i10) {
        if (i10 == -1) {
            return "Unset color transfer";
        }
        if (i10 == 10) {
            return "Gamma 2.2";
        }
        if (i10 == 1) {
            return "Linear";
        }
        if (i10 == 2) {
            return "sRGB";
        }
        if (i10 == 3) {
            return "SDR SMPTE 170M";
        }
        if (i10 == 6) {
            return "ST2084 PQ";
        }
        if (i10 == 7) {
            return "HLG";
        }
        return "Undefined color transfer " + i10;
    }

    public static C1266j f(Bundle bundle) {
        return new C1266j(bundle.getInt(f12224j, -1), bundle.getInt(f12225k, -1), bundle.getInt(f12226l, -1), bundle.getByteArray(f12227m), bundle.getInt(f12228n, -1), bundle.getInt(f12229o, -1));
    }

    public static boolean i(C1266j c1266j) {
        int i10;
        int i11;
        int i12;
        int i13;
        if (c1266j == null) {
            return true;
        }
        int i14 = c1266j.f12230a;
        return (i14 == -1 || i14 == 1 || i14 == 2) && ((i10 = c1266j.f12231b) == -1 || i10 == 2) && (((i11 = c1266j.f12232c) == -1 || i11 == 3) && c1266j.f12233d == null && (((i12 = c1266j.f12235f) == -1 || i12 == 8) && ((i13 = c1266j.f12234e) == -1 || i13 == 8)));
    }

    public static int k(int i10) {
        if (i10 == 1) {
            return 1;
        }
        if (i10 != 9) {
            return (i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? 2 : -1;
        }
        return 6;
    }

    public static int l(int i10) {
        if (i10 == 1) {
            return 3;
        }
        if (i10 == 4) {
            return 10;
        }
        if (i10 == 13) {
            return 2;
        }
        if (i10 == 16) {
            return 6;
        }
        if (i10 != 18) {
            return (i10 == 6 || i10 == 7) ? 3 : -1;
        }
        return 7;
    }

    private static String m(int i10) {
        if (i10 == -1) {
            return "NA";
        }
        return i10 + "bit Luma";
    }

    public b a() {
        return new b();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1266j.class != obj.getClass()) {
            return false;
        }
        C1266j c1266j = (C1266j) obj;
        return this.f12230a == c1266j.f12230a && this.f12231b == c1266j.f12231b && this.f12232c == c1266j.f12232c && Arrays.equals(this.f12233d, c1266j.f12233d) && this.f12234e == c1266j.f12234e && this.f12235f == c1266j.f12235f;
    }

    public boolean g() {
        return (this.f12234e == -1 || this.f12235f == -1) ? false : true;
    }

    public boolean h() {
        return (this.f12230a == -1 || this.f12231b == -1 || this.f12232c == -1) ? false : true;
    }

    public int hashCode() {
        if (this.f12236g == 0) {
            this.f12236g = ((((((((((527 + this.f12230a) * 31) + this.f12231b) * 31) + this.f12232c) * 31) + Arrays.hashCode(this.f12233d)) * 31) + this.f12234e) * 31) + this.f12235f;
        }
        return this.f12236g;
    }

    public boolean j() {
        return g() || h();
    }

    public Bundle n() {
        Bundle bundle = new Bundle();
        bundle.putInt(f12224j, this.f12230a);
        bundle.putInt(f12225k, this.f12231b);
        bundle.putInt(f12226l, this.f12232c);
        bundle.putByteArray(f12227m, this.f12233d);
        bundle.putInt(f12228n, this.f12234e);
        bundle.putInt(f12229o, this.f12235f);
        return bundle;
    }

    public String o() {
        String str;
        String strK = h() ? p037c1.S.K("%s/%s/%s", d(this.f12230a), c(this.f12231b), e(this.f12232c)) : "NA/NA/NA";
        if (g()) {
            str = this.f12234e + "/" + this.f12235f;
        } else {
            str = "NA/NA";
        }
        return strK + "/" + str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("ColorInfo(");
        sb2.append(d(this.f12230a));
        sb2.append(", ");
        sb2.append(c(this.f12231b));
        sb2.append(", ");
        sb2.append(e(this.f12232c));
        sb2.append(", ");
        sb2.append(this.f12233d != null);
        sb2.append(", ");
        sb2.append(m(this.f12234e));
        sb2.append(", ");
        sb2.append(b(this.f12235f));
        sb2.append(")");
        return sb2.toString();
    }

    private C1266j(int i10, int i11, int i12, byte[] bArr, int i13, int i14) {
        this.f12230a = i10;
        this.f12231b = i11;
        this.f12232c = i12;
        this.f12233d = bArr;
        this.f12234e = i13;
        this.f12235f = i14;
    }
}
