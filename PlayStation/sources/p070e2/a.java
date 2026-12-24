package p070e2;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p037c1.C;
import p037c1.C1774a;
import p037c1.r;
import p054d2.j;
import p054d2.o;
import p054d2.p;

/* JADX INFO: compiled from: Cea608Decoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f31805i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f31806j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f31807k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f31808l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List<p021b1.a> f31811o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List<p021b1.a> f31812p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f31813q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f31814r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f31815s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f31816t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private byte f31817u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private byte f31818v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f31820x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f31821y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int[] f31803z = {11, 1, 3, 12, 14, 5, 7, 9};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final int[] f31796A = {0, 4, 8, 12, 16, 20, 24, 28};

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final int[] f31797B = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final int[] f31798C = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final int[] f31799D = {174, 176, 189, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, 244, 251};

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final int[] f31800E = {193, 201, 211, 218, 220, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, 192, 194, 199, 200, 202, 203, 235, 206, 207, 239, 212, 217, 249, 219, 171, 187};

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final int[] f31801F = {195, 227, 205, 204, 236, 210, 242, 213, 245, 123, 125, 92, 94, 95, 124, 126, 196, 228, 214, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final boolean[] f31802G = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final C f31804h = new C();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final ArrayList<C0383a> f31809m = new ArrayList<>();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private C0383a f31810n = new C0383a(0, 4);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f31819w = 0;

    /* JADX INFO: renamed from: e2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Cea608Decoder.java */
    private static final class C0383a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<C0384a> f31822a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<SpannableString> f31823b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final StringBuilder f31824c = new StringBuilder();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f31825d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f31826e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f31827f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f31828g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f31829h;

        /* JADX INFO: renamed from: e2.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Cea608Decoder.java */
        private static class C0384a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f31830a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final boolean f31831b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f31832c;

            public C0384a(int i10, boolean z10, int i11) {
                this.f31830a = i10;
                this.f31831b = z10;
                this.f31832c = i11;
            }
        }

        public C0383a(int i10, int i11) {
            j(i10);
            this.f31829h = i11;
        }

        private SpannableString h() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f31824c);
            int length = spannableStringBuilder.length();
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = 0;
            int i15 = 0;
            boolean z10 = false;
            while (i14 < this.f31822a.size()) {
                C0384a c0384a = this.f31822a.get(i14);
                boolean z11 = c0384a.f31831b;
                int i16 = c0384a.f31830a;
                if (i16 != 8) {
                    boolean z12 = i16 == 7;
                    if (i16 != 7) {
                        i13 = a.f31797B[i16];
                    }
                    z10 = z12;
                }
                int i17 = c0384a.f31832c;
                i14++;
                if (i17 != (i14 < this.f31822a.size() ? this.f31822a.get(i14).f31832c : length)) {
                    if (i10 != -1 && !z11) {
                        q(spannableStringBuilder, i10, i17);
                        i10 = -1;
                    } else if (i10 == -1 && z11) {
                        i10 = i17;
                    }
                    if (i11 != -1 && !z10) {
                        o(spannableStringBuilder, i11, i17);
                        i11 = -1;
                    } else if (i11 == -1 && z10) {
                        i11 = i17;
                    }
                    if (i13 != i12) {
                        n(spannableStringBuilder, i15, i17, i12);
                        i12 = i13;
                        i15 = i17;
                    }
                }
            }
            if (i10 != -1 && i10 != length) {
                q(spannableStringBuilder, i10, length);
            }
            if (i11 != -1 && i11 != length) {
                o(spannableStringBuilder, i11, length);
            }
            if (i15 != length) {
                n(spannableStringBuilder, i15, length, i12);
            }
            return new SpannableString(spannableStringBuilder);
        }

        private static void n(SpannableStringBuilder spannableStringBuilder, int i10, int i11, int i12) {
            if (i12 == -1) {
                return;
            }
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i12), i10, i11, 33);
        }

        private static void o(SpannableStringBuilder spannableStringBuilder, int i10, int i11) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i10, i11, 33);
        }

        private static void q(SpannableStringBuilder spannableStringBuilder, int i10, int i11) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i10, i11, 33);
        }

        public void e(char c10) {
            if (this.f31824c.length() < 32) {
                this.f31824c.append(c10);
            }
        }

        public void f() {
            int length = this.f31824c.length();
            if (length > 0) {
                this.f31824c.delete(length - 1, length);
                for (int size = this.f31822a.size() - 1; size >= 0; size--) {
                    C0384a c0384a = this.f31822a.get(size);
                    int i10 = c0384a.f31832c;
                    if (i10 != length) {
                        return;
                    }
                    c0384a.f31832c = i10 - 1;
                }
            }
        }

        public p021b1.a g(int i10) {
            float f10;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i11 = 0; i11 < this.f31823b.size(); i11++) {
                spannableStringBuilder.append((CharSequence) this.f31823b.get(i11));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) h());
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int i12 = this.f31826e + this.f31827f;
            int length = (32 - i12) - spannableStringBuilder.length();
            int i13 = i12 - length;
            if (i10 == Integer.MIN_VALUE) {
                i10 = (this.f31828g != 2 || (Math.abs(i13) >= 3 && length >= 0)) ? (this.f31828g != 2 || i13 <= 0) ? 0 : 2 : 1;
            }
            if (i10 != 1) {
                if (i10 == 2) {
                    i12 = 32 - length;
                }
                f10 = ((i12 / 32.0f) * 0.8f) + 0.1f;
            } else {
                f10 = 0.5f;
            }
            int i14 = this.f31825d;
            if (i14 > 7) {
                i14 -= 17;
            } else if (this.f31828g == 1) {
                i14 -= this.f31829h - 1;
            }
            return new b1.a.b().o(spannableStringBuilder).p(Layout.Alignment.ALIGN_NORMAL).h(i14, 1).k(f10).l(i10).a();
        }

        public boolean i() {
            return this.f31822a.isEmpty() && this.f31823b.isEmpty() && this.f31824c.length() == 0;
        }

        public void j(int i10) {
            this.f31828g = i10;
            this.f31822a.clear();
            this.f31823b.clear();
            this.f31824c.setLength(0);
            this.f31825d = 15;
            this.f31826e = 0;
            this.f31827f = 0;
        }

        public void k() {
            this.f31823b.add(h());
            this.f31824c.setLength(0);
            this.f31822a.clear();
            int iMin = Math.min(this.f31829h, this.f31825d);
            while (this.f31823b.size() >= iMin) {
                this.f31823b.remove(0);
            }
        }

        public void l(int i10) {
            this.f31828g = i10;
        }

        public void m(int i10) {
            this.f31829h = i10;
        }

        public void p(int i10, boolean z10) {
            this.f31822a.add(new C0384a(i10, z10, this.f31824c.length()));
        }
    }

    public a(String str, int i10, long j10) {
        if (j10 != -9223372036854775807L) {
            C1774a.a(j10 >= 16000);
            this.f31808l = j10 * 1000;
        } else {
            this.f31808l = -9223372036854775807L;
        }
        this.f31805i = "application/x-mp4-cea-608".equals(str) ? 2 : 3;
        if (i10 == 1) {
            this.f31807k = 0;
            this.f31806j = 0;
        } else if (i10 == 2) {
            this.f31807k = 1;
            this.f31806j = 0;
        } else if (i10 == 3) {
            this.f31807k = 0;
            this.f31806j = 1;
        } else if (i10 != 4) {
            r.i("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            this.f31807k = 0;
            this.f31806j = 0;
        } else {
            this.f31807k = 1;
            this.f31806j = 1;
        }
        O(0);
        N();
        this.f31820x = true;
        this.f31821y = -9223372036854775807L;
    }

    private void A(byte b10, byte b11) {
        int i10 = f31803z[b10 & 7];
        if ((b11 & 32) != 0) {
            i10++;
        }
        if (i10 != this.f31810n.f31825d) {
            if (this.f31813q != 1 && !this.f31810n.i()) {
                C0383a c0383a = new C0383a(this.f31813q, this.f31814r);
                this.f31810n = c0383a;
                this.f31809m.add(c0383a);
            }
            this.f31810n.f31825d = i10;
        }
        boolean z10 = (b11 & 16) == 16;
        boolean z11 = (b11 & 1) == 1;
        int i11 = (b11 >> 1) & 7;
        this.f31810n.p(z10 ? 8 : i11, z11);
        if (z10) {
            this.f31810n.f31826e = f31796A[i11];
        }
    }

    private static boolean B(byte b10) {
        return (b10 & 224) == 0;
    }

    private static boolean C(byte b10, byte b11) {
        return (b10 & 246) == 18 && (b11 & 224) == 32;
    }

    private static boolean D(byte b10, byte b11) {
        return (b10 & 247) == 17 && (b11 & 240) == 32;
    }

    private static boolean E(byte b10, byte b11) {
        return (b10 & 246) == 20 && (b11 & 240) == 32;
    }

    private static boolean F(byte b10, byte b11) {
        return (b10 & 240) == 16 && (b11 & 192) == 64;
    }

    private static boolean G(byte b10) {
        return (b10 & 240) == 16;
    }

    private boolean H(boolean z10, byte b10, byte b11) {
        if (!z10 || !G(b10)) {
            this.f31816t = false;
        } else {
            if (this.f31816t && this.f31817u == b10 && this.f31818v == b11) {
                this.f31816t = false;
                return true;
            }
            this.f31816t = true;
            this.f31817u = b10;
            this.f31818v = b11;
        }
        return false;
    }

    private static boolean I(byte b10) {
        return (b10 & 246) == 20;
    }

    private static boolean J(byte b10, byte b11) {
        return (b10 & 247) == 17 && (b11 & 240) == 48;
    }

    private static boolean K(byte b10, byte b11) {
        return (b10 & 247) == 23 && b11 >= 33 && b11 <= 35;
    }

    private static boolean L(byte b10) {
        return 1 <= b10 && b10 <= 15;
    }

    private void M(byte b10, byte b11) {
        if (L(b10)) {
            this.f31820x = false;
            return;
        }
        if (I(b10)) {
            if (b11 != 32 && b11 != 47) {
                switch (b11) {
                    case 37:
                    case 38:
                    case 39:
                        break;
                    default:
                        switch (b11) {
                            case 42:
                            case 43:
                                this.f31820x = false;
                                break;
                        }
                }
            }
            this.f31820x = true;
        }
    }

    private void N() {
        this.f31810n.j(this.f31813q);
        this.f31809m.clear();
        this.f31809m.add(this.f31810n);
    }

    private void O(int i10) {
        int i11 = this.f31813q;
        if (i11 == i10) {
            return;
        }
        this.f31813q = i10;
        if (i10 == 3) {
            for (int i12 = 0; i12 < this.f31809m.size(); i12++) {
                this.f31809m.get(i12).l(i10);
            }
            return;
        }
        N();
        if (i11 == 3 || i10 == 1 || i10 == 0) {
            this.f31811o = Collections.emptyList();
        }
    }

    private void P(int i10) {
        this.f31814r = i10;
        this.f31810n.m(i10);
    }

    private boolean Q() {
        return (this.f31808l == -9223372036854775807L || this.f31821y == -9223372036854775807L || l() - this.f31821y < this.f31808l) ? false : true;
    }

    private boolean R(byte b10) {
        if (B(b10)) {
            this.f31819w = s(b10);
        }
        return this.f31819w == this.f31807k;
    }

    private static char r(byte b10) {
        return (char) f31798C[(b10 & 127) - 32];
    }

    private static int s(byte b10) {
        return (b10 >> 3) & 1;
    }

    private List<p021b1.a> t() {
        int size = this.f31809m.size();
        ArrayList arrayList = new ArrayList(size);
        int iMin = 2;
        for (int i10 = 0; i10 < size; i10++) {
            p021b1.a aVarG = this.f31809m.get(i10).g(Integer.MIN_VALUE);
            arrayList.add(aVarG);
            if (aVarG != null) {
                iMin = Math.min(iMin, aVarG.f21754i);
            }
        }
        ArrayList arrayList2 = new ArrayList(size);
        for (int i11 = 0; i11 < size; i11++) {
            p021b1.a aVar = (p021b1.a) arrayList.get(i11);
            if (aVar != null) {
                if (aVar.f21754i != iMin) {
                    aVar = (p021b1.a) C1774a.f(this.f31809m.get(i11).g(iMin));
                }
                arrayList2.add(aVar);
            }
        }
        return arrayList2;
    }

    private static char u(byte b10) {
        return (char) f31800E[b10 & 31];
    }

    private static char v(byte b10) {
        return (char) f31801F[b10 & 31];
    }

    private static char w(byte b10, byte b11) {
        return (b10 & 1) == 0 ? u(b11) : v(b11);
    }

    private static char x(byte b10) {
        return (char) f31799D[b10 & 15];
    }

    private void y(byte b10) {
        this.f31810n.e(' ');
        this.f31810n.p((b10 >> 1) & 7, (b10 & 1) == 1);
    }

    private void z(byte b10) {
        if (b10 == 32) {
            O(2);
            return;
        }
        if (b10 == 41) {
            O(3);
            return;
        }
        switch (b10) {
            case 37:
                O(1);
                P(2);
                break;
            case 38:
                O(1);
                P(3);
                break;
            case 39:
                O(1);
                P(4);
                break;
            default:
                int i10 = this.f31813q;
                if (i10 != 0) {
                    if (b10 != 33) {
                        switch (b10) {
                            case 44:
                                this.f31811o = Collections.emptyList();
                                int i11 = this.f31813q;
                                if (i11 == 1 || i11 == 3) {
                                    N();
                                }
                                break;
                            case 45:
                                if (i10 == 1 && !this.f31810n.i()) {
                                    this.f31810n.k();
                                    break;
                                }
                                break;
                            case 46:
                                N();
                                break;
                            case 47:
                                this.f31811o = t();
                                N();
                                break;
                        }
                    } else {
                        this.f31810n.f();
                        break;
                    }
                }
                break;
        }
    }

    @Override // p070e2.e, p054d2.k
    public /* bridge */ /* synthetic */ void d(long j10) {
        super.d(j10);
    }

    @Override // p070e2.e, p131i1.d
    public void flush() {
        super.flush();
        this.f31811o = null;
        this.f31812p = null;
        O(0);
        P(4);
        N();
        this.f31815s = false;
        this.f31816t = false;
        this.f31817u = (byte) 0;
        this.f31818v = (byte) 0;
        this.f31819w = 0;
        this.f31820x = true;
        this.f31821y = -9223372036854775807L;
    }

    @Override // p070e2.e
    protected j g() {
        List<p021b1.a> list = this.f31811o;
        this.f31812p = list;
        return new f((List) C1774a.f(list));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0063  */
    @Override // p070e2.e
    protected void h(o oVar) {
        boolean z10;
        ByteBuffer byteBuffer = (ByteBuffer) C1774a.f(oVar.f36815w);
        this.f31804h.S(byteBuffer.array(), byteBuffer.limit());
        boolean z11 = false;
        while (true) {
            int iA = this.f31804h.a();
            int i10 = this.f31805i;
            if (iA < i10) {
                break;
            }
            int iH = i10 == 2 ? -4 : this.f31804h.H();
            int iH2 = this.f31804h.H();
            int iH3 = this.f31804h.H();
            if ((iH & 2) == 0 && (iH & 1) == this.f31806j) {
                byte b10 = (byte) (iH2 & 127);
                byte b11 = (byte) (iH3 & 127);
                if (b10 != 0 || b11 != 0) {
                    boolean z12 = this.f31815s;
                    if ((iH & 4) == 4) {
                        boolean[] zArr = f31802G;
                        if (zArr[iH2] && zArr[iH3]) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                    this.f31815s = z10;
                    if (!H(z10, b10, b11)) {
                        if (this.f31815s) {
                            M(b10, b11);
                            if (this.f31820x && R(b10)) {
                                if (!B(b10)) {
                                    this.f31810n.e(r(b10));
                                    if ((b11 & 224) != 0) {
                                        this.f31810n.e(r(b11));
                                    }
                                } else if (J(b10, b11)) {
                                    this.f31810n.e(x(b11));
                                } else if (C(b10, b11)) {
                                    this.f31810n.f();
                                    this.f31810n.e(w(b10, b11));
                                } else if (D(b10, b11)) {
                                    y(b11);
                                } else if (F(b10, b11)) {
                                    A(b10, b11);
                                } else if (K(b10, b11)) {
                                    this.f31810n.f31827f = b11 - 32;
                                } else if (E(b10, b11)) {
                                    z(b11);
                                }
                                z11 = true;
                            }
                        } else if (z12) {
                            N();
                            z11 = true;
                        }
                    }
                }
            }
        }
        if (z11) {
            int i11 = this.f31813q;
            if (i11 == 1 || i11 == 3) {
                this.f31811o = t();
                this.f31821y = l();
            }
        }
    }

    @Override // p070e2.e
    /* JADX INFO: renamed from: i */
    public /* bridge */ /* synthetic */ o e() {
        return super.e();
    }

    @Override // p070e2.e, p131i1.d
    /* JADX INFO: renamed from: j */
    public p a() {
        p pVarK;
        p pVarA = super.a();
        if (pVarA != null) {
            return pVarA;
        }
        if (!Q() || (pVarK = k()) == null) {
            return null;
        }
        this.f31811o = Collections.emptyList();
        this.f31821y = -9223372036854775807L;
        pVarK.u(l(), g(), Long.MAX_VALUE);
        return pVarK;
    }

    @Override // p070e2.e
    protected boolean m() {
        return this.f31811o != this.f31812p;
    }

    @Override // p070e2.e
    /* JADX INFO: renamed from: n */
    public /* bridge */ /* synthetic */ void f(o oVar) {
        super.f(oVar);
    }

    @Override // p070e2.e, p131i1.d
    public void release() {
    }
}
