package p070e2;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p037c1.B;
import p037c1.C;
import p037c1.C1774a;
import p037c1.C1779f;
import p037c1.r;
import p054d2.j;
import p054d2.o;
import p054d2.p;

/* JADX INFO: compiled from: Cea708Decoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class c extends e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final C f31833h = new C();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final B f31834i = new B();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f31835j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f31836k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f31837l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final b[] f31838m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private b f31839n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List<p021b1.a> f31840o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List<p021b1.a> f31841p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private C0385c f31842q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f31843r;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Cea708Decoder.java */
    static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Comparator<a> f31844c = new Comparator() { // from class: e2.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return c.a.c((c.a) obj, (c.a) obj2);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p021b1.a f31845a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f31846b;

        public a(CharSequence charSequence, Layout.Alignment alignment, float f10, int i10, int i11, float f11, int i12, float f12, boolean z10, int i13, int i14) {
            b1.a.b bVarN = new b1.a.b().o(charSequence).p(alignment).h(f10, i10).i(i11).k(f11).l(i12).n(f12);
            if (z10) {
                bVarN.s(i13);
            }
            this.f31845a = bVarN.a();
            this.f31846b = i14;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ int c(a aVar, a aVar2) {
            return Integer.compare(aVar2.f31846b, aVar.f31846b);
        }
    }

    /* JADX INFO: compiled from: Cea708Decoder.java */
    private static final class b {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private static final int[] f31847A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private static final boolean[] f31848B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private static final int[] f31849C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private static final int[] f31850D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        private static final int[] f31851E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        private static final int[] f31852F;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static final int f31853v = h(2, 2, 2, 0);

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final int f31854w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final int f31855x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final int[] f31856y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private static final int[] f31857z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<SpannableString> f31858a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SpannableStringBuilder f31859b = new SpannableStringBuilder();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f31860c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f31861d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f31862e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f31863f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f31864g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f31865h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f31866i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f31867j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f31868k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f31869l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f31870m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f31871n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f31872o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f31873p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f31874q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f31875r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f31876s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f31877t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f31878u;

        static {
            int iH = h(0, 0, 0, 0);
            f31854w = iH;
            int iH2 = h(0, 0, 0, 3);
            f31855x = iH2;
            f31856y = new int[]{0, 0, 0, 0, 0, 2, 0};
            f31857z = new int[]{0, 0, 0, 0, 0, 0, 2};
            f31847A = new int[]{3, 3, 3, 3, 3, 3, 1};
            f31848B = new boolean[]{false, false, false, true, true, true, false};
            f31849C = new int[]{iH, iH2, iH, iH, iH2, iH, iH};
            f31850D = new int[]{0, 1, 2, 3, 4, 3, 4};
            f31851E = new int[]{0, 0, 0, 0, 0, 3, 3};
            f31852F = new int[]{iH, iH, iH, iH, iH, iH2, iH2};
        }

        public b() {
            l();
        }

        public static int g(int i10, int i11, int i12) {
            return h(i10, i11, i12, 0);
        }

        /* JADX WARN: Code duplicated, block: B:9:0x001b  */
        public static int h(int i10, int i11, int i12, int i13) {
            int i14;
            C1774a.c(i10, 0, 4);
            C1774a.c(i11, 0, 4);
            C1774a.c(i12, 0, 4);
            C1774a.c(i13, 0, 4);
            if (i13 == 0 || i13 == 1) {
                i14 = 255;
            } else if (i13 == 2) {
                i14 = 127;
            } else if (i13 != 3) {
                i14 = 255;
            } else {
                i14 = 0;
            }
            return Color.argb(i14, i10 > 1 ? 255 : 0, i11 > 1 ? 255 : 0, i12 > 1 ? 255 : 0);
        }

        public void a(char c10) {
            if (c10 != '\n') {
                this.f31859b.append(c10);
                return;
            }
            this.f31858a.add(d());
            this.f31859b.clear();
            if (this.f31872o != -1) {
                this.f31872o = 0;
            }
            if (this.f31873p != -1) {
                this.f31873p = 0;
            }
            if (this.f31874q != -1) {
                this.f31874q = 0;
            }
            if (this.f31876s != -1) {
                this.f31876s = 0;
            }
            while (true) {
                if (this.f31858a.size() < this.f31867j && this.f31858a.size() < 15) {
                    this.f31878u = this.f31858a.size();
                    return;
                }
                this.f31858a.remove(0);
            }
        }

        public void b() {
            int length = this.f31859b.length();
            if (length > 0) {
                this.f31859b.delete(length - 1, length);
            }
        }

        public a c() {
            Layout.Alignment alignment;
            float f10;
            float f11;
            if (j()) {
                return null;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i10 = 0; i10 < this.f31858a.size(); i10++) {
                spannableStringBuilder.append((CharSequence) this.f31858a.get(i10));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) d());
            int i11 = this.f31868k;
            if (i11 == 0) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else if (i11 == 1) {
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            } else if (i11 != 2) {
                if (i11 != 3) {
                    throw new IllegalArgumentException("Unexpected justification value: " + this.f31868k);
                }
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else {
                alignment = Layout.Alignment.ALIGN_CENTER;
            }
            Layout.Alignment alignment2 = alignment;
            if (this.f31863f) {
                f10 = this.f31865h / 99.0f;
                f11 = this.f31864g / 99.0f;
            } else {
                f10 = this.f31865h / 209.0f;
                f11 = this.f31864g / 74.0f;
            }
            float f12 = (f10 * 0.9f) + 0.05f;
            float f13 = (f11 * 0.9f) + 0.05f;
            int i12 = this.f31866i;
            return new a(spannableStringBuilder, alignment2, f13, 0, i12 / 3 == 0 ? 0 : i12 / 3 == 1 ? 1 : 2, f12, i12 % 3 == 0 ? 0 : i12 % 3 == 1 ? 1 : 2, -3.4028235E38f, this.f31871n != f31854w, this.f31871n, this.f31862e);
        }

        public SpannableString d() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f31859b);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.f31872o != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.f31872o, length, 33);
                }
                if (this.f31873p != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.f31873p, length, 33);
                }
                if (this.f31874q != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f31875r), this.f31874q, length, 33);
                }
                if (this.f31876s != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f31877t), this.f31876s, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        public void e() {
            this.f31858a.clear();
            this.f31859b.clear();
            this.f31872o = -1;
            this.f31873p = -1;
            this.f31874q = -1;
            this.f31876s = -1;
            this.f31878u = 0;
        }

        public void f(boolean z10, int i10, boolean z11, int i11, int i12, int i13, int i14, int i15, int i16) {
            this.f31860c = true;
            this.f31861d = z10;
            this.f31862e = i10;
            this.f31863f = z11;
            this.f31864g = i11;
            this.f31865h = i12;
            this.f31866i = i14;
            int i17 = i13 + 1;
            if (this.f31867j != i17) {
                this.f31867j = i17;
                while (true) {
                    if (this.f31858a.size() < this.f31867j && this.f31858a.size() < 15) {
                        break;
                    } else {
                        this.f31858a.remove(0);
                    }
                }
            }
            if (i15 != 0 && this.f31869l != i15) {
                this.f31869l = i15;
                int i18 = i15 - 1;
                q(f31849C[i18], f31855x, f31848B[i18], 0, f31857z[i18], f31847A[i18], f31856y[i18]);
            }
            if (i16 == 0 || this.f31870m == i16) {
                return;
            }
            this.f31870m = i16;
            int i19 = i16 - 1;
            m(0, 1, 1, false, false, f31851E[i19], f31850D[i19]);
            n(f31853v, f31852F[i19], f31854w);
        }

        public boolean i() {
            return this.f31860c;
        }

        public boolean j() {
            return !i() || (this.f31858a.isEmpty() && this.f31859b.length() == 0);
        }

        public boolean k() {
            return this.f31861d;
        }

        public void l() {
            e();
            this.f31860c = false;
            this.f31861d = false;
            this.f31862e = 4;
            this.f31863f = false;
            this.f31864g = 0;
            this.f31865h = 0;
            this.f31866i = 0;
            this.f31867j = 15;
            this.f31868k = 0;
            this.f31869l = 0;
            this.f31870m = 0;
            int i10 = f31854w;
            this.f31871n = i10;
            this.f31875r = f31853v;
            this.f31877t = i10;
        }

        public void m(int i10, int i11, int i12, boolean z10, boolean z11, int i13, int i14) {
            if (this.f31872o != -1) {
                if (!z10) {
                    this.f31859b.setSpan(new StyleSpan(2), this.f31872o, this.f31859b.length(), 33);
                    this.f31872o = -1;
                }
            } else if (z10) {
                this.f31872o = this.f31859b.length();
            }
            if (this.f31873p == -1) {
                if (z11) {
                    this.f31873p = this.f31859b.length();
                }
            } else {
                if (z11) {
                    return;
                }
                this.f31859b.setSpan(new UnderlineSpan(), this.f31873p, this.f31859b.length(), 33);
                this.f31873p = -1;
            }
        }

        public void n(int i10, int i11, int i12) {
            if (this.f31874q != -1 && this.f31875r != i10) {
                this.f31859b.setSpan(new ForegroundColorSpan(this.f31875r), this.f31874q, this.f31859b.length(), 33);
            }
            if (i10 != f31853v) {
                this.f31874q = this.f31859b.length();
                this.f31875r = i10;
            }
            if (this.f31876s != -1 && this.f31877t != i11) {
                this.f31859b.setSpan(new BackgroundColorSpan(this.f31877t), this.f31876s, this.f31859b.length(), 33);
            }
            if (i11 != f31854w) {
                this.f31876s = this.f31859b.length();
                this.f31877t = i11;
            }
        }

        public void o(int i10, int i11) {
            if (this.f31878u != i10) {
                a('\n');
            }
            this.f31878u = i10;
        }

        public void p(boolean z10) {
            this.f31861d = z10;
        }

        public void q(int i10, int i11, boolean z10, int i12, int i13, int i14, int i15) {
            this.f31871n = i10;
            this.f31868k = i15;
        }
    }

    /* JADX INFO: renamed from: e2.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Cea708Decoder.java */
    private static final class C0385c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f31879a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f31880b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f31881c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f31882d = 0;

        public C0385c(int i10, int i11) {
            this.f31879a = i10;
            this.f31880b = i11;
            this.f31881c = new byte[(i11 * 2) - 1];
        }
    }

    public c(int i10, List<byte[]> list) {
        this.f31837l = i10 == -1 ? 1 : i10;
        this.f31836k = list != null && C1779f.h(list);
        this.f31838m = new b[8];
        for (int i11 = 0; i11 < 8; i11++) {
            this.f31838m[i11] = new b();
        }
        this.f31839n = this.f31838m[0];
    }

    private void A(int i10) {
        if (i10 == 160) {
            this.f31839n.a((char) 13252);
            return;
        }
        r.i("Cea708Decoder", "Invalid G3 character: " + i10);
        this.f31839n.a('_');
    }

    private void B() {
        this.f31839n.m(this.f31834i.h(4), this.f31834i.h(2), this.f31834i.h(2), this.f31834i.g(), this.f31834i.g(), this.f31834i.h(3), this.f31834i.h(3));
    }

    private void C() {
        int iH = b.h(this.f31834i.h(2), this.f31834i.h(2), this.f31834i.h(2), this.f31834i.h(2));
        int iH2 = b.h(this.f31834i.h(2), this.f31834i.h(2), this.f31834i.h(2), this.f31834i.h(2));
        this.f31834i.r(2);
        this.f31839n.n(iH, iH2, b.g(this.f31834i.h(2), this.f31834i.h(2), this.f31834i.h(2)));
    }

    private void D() {
        this.f31834i.r(4);
        int iH = this.f31834i.h(4);
        this.f31834i.r(2);
        this.f31839n.o(iH, this.f31834i.h(6));
    }

    private void E() {
        int iH = b.h(this.f31834i.h(2), this.f31834i.h(2), this.f31834i.h(2), this.f31834i.h(2));
        int iH2 = this.f31834i.h(2);
        int iG = b.g(this.f31834i.h(2), this.f31834i.h(2), this.f31834i.h(2));
        if (this.f31834i.g()) {
            iH2 |= 4;
        }
        boolean zG = this.f31834i.g();
        int iH3 = this.f31834i.h(2);
        int iH4 = this.f31834i.h(2);
        int iH5 = this.f31834i.h(2);
        this.f31834i.r(8);
        this.f31839n.q(iH, iG, zG, iH2, iH3, iH4, iH5);
    }

    private void F() {
        C0385c c0385c = this.f31842q;
        if (c0385c.f31882d != (c0385c.f31880b * 2) - 1) {
            r.b("Cea708Decoder", "DtvCcPacket ended prematurely; size is " + ((this.f31842q.f31880b * 2) - 1) + ", but current index is " + this.f31842q.f31882d + " (sequence number " + this.f31842q.f31879a + ");");
        }
        B b10 = this.f31834i;
        C0385c c0385c2 = this.f31842q;
        b10.o(c0385c2.f31881c, c0385c2.f31882d);
        boolean z10 = false;
        while (this.f31834i.b() > 0) {
            int iH = this.f31834i.h(3);
            int iH2 = this.f31834i.h(5);
            if (iH == 7) {
                this.f31834i.r(2);
                iH = this.f31834i.h(6);
                if (iH < 7) {
                    r.i("Cea708Decoder", "Invalid extended service number: " + iH);
                }
            }
            if (iH2 == 0) {
                if (iH == 0) {
                    break;
                }
                r.i("Cea708Decoder", "serviceNumber is non-zero (" + iH + ") when blockSize is 0");
                break;
            }
            if (iH != this.f31837l) {
                this.f31834i.s(iH2);
            } else {
                int iE = this.f31834i.e() + (iH2 * 8);
                while (this.f31834i.e() < iE) {
                    int iH3 = this.f31834i.h(8);
                    if (iH3 == 16) {
                        int iH4 = this.f31834i.h(8);
                        if (iH4 <= 31) {
                            u(iH4);
                        } else {
                            if (iH4 <= 127) {
                                z(iH4);
                            } else if (iH4 <= 159) {
                                v(iH4);
                            } else if (iH4 <= 255) {
                                A(iH4);
                            } else {
                                r.i("Cea708Decoder", "Invalid extended command: " + iH4);
                            }
                            z10 = true;
                        }
                    } else if (iH3 <= 31) {
                        s(iH3);
                    } else {
                        if (iH3 <= 127) {
                            x(iH3);
                        } else if (iH3 <= 159) {
                            t(iH3);
                        } else if (iH3 <= 255) {
                            y(iH3);
                        } else {
                            r.i("Cea708Decoder", "Invalid base command: " + iH3);
                        }
                        z10 = true;
                    }
                }
            }
        }
        if (z10) {
            this.f31840o = r();
        }
    }

    private void G() {
        for (int i10 = 0; i10 < 8; i10++) {
            this.f31838m[i10].l();
        }
    }

    private void q() {
        if (this.f31842q == null) {
            return;
        }
        F();
        this.f31842q = null;
    }

    private List<p021b1.a> r() {
        a aVarC;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < 8; i10++) {
            if (!this.f31838m[i10].j() && this.f31838m[i10].k() && (aVarC = this.f31838m[i10].c()) != null) {
                arrayList.add(aVarC);
            }
        }
        Collections.sort(arrayList, a.f31844c);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            arrayList2.add(((a) arrayList.get(i11)).f31845a);
        }
        return Collections.unmodifiableList(arrayList2);
    }

    private void s(int i10) {
        if (i10 != 0) {
            if (i10 == 3) {
                this.f31840o = r();
            }
            if (i10 == 8) {
                this.f31839n.b();
                return;
            }
            switch (i10) {
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                    G();
                    break;
                case 13:
                    this.f31839n.a('\n');
                    break;
                case 14:
                    break;
                default:
                    if (i10 >= 17 && i10 <= 23) {
                        r.i("Cea708Decoder", "Currently unsupported COMMAND_EXT1 Command: " + i10);
                        this.f31834i.r(8);
                    } else if (i10 >= 24 && i10 <= 31) {
                        r.i("Cea708Decoder", "Currently unsupported COMMAND_P16 Command: " + i10);
                        this.f31834i.r(16);
                    } else {
                        r.i("Cea708Decoder", "Invalid C0 command: " + i10);
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private void t(int i10) {
        int i11 = 1;
        switch (i10) {
            case 128:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case 135:
                int i12 = i10 - 128;
                if (this.f31843r != i12) {
                    this.f31843r = i12;
                    this.f31839n = this.f31838m[i12];
                }
                break;
            case 136:
                while (i11 <= 8) {
                    if (this.f31834i.g()) {
                        this.f31838m[8 - i11].e();
                    }
                    i11++;
                }
                break;
            case 137:
                for (int i13 = 1; i13 <= 8; i13++) {
                    if (this.f31834i.g()) {
                        this.f31838m[8 - i13].p(true);
                    }
                }
                break;
            case 138:
                while (i11 <= 8) {
                    if (this.f31834i.g()) {
                        this.f31838m[8 - i11].p(false);
                    }
                    i11++;
                }
                break;
            case 139:
                for (int i14 = 1; i14 <= 8; i14++) {
                    if (this.f31834i.g()) {
                        b bVar = this.f31838m[8 - i14];
                        bVar.p(!bVar.k());
                    }
                }
                break;
            case 140:
                while (i11 <= 8) {
                    if (this.f31834i.g()) {
                        this.f31838m[8 - i11].l();
                    }
                    i11++;
                }
                break;
            case 141:
                this.f31834i.r(8);
                break;
            case 142:
                break;
            case 143:
                G();
                break;
            case 144:
                if (this.f31839n.i()) {
                    B();
                } else {
                    this.f31834i.r(16);
                }
                break;
            case 145:
                if (this.f31839n.i()) {
                    C();
                } else {
                    this.f31834i.r(24);
                }
                break;
            case 146:
                if (this.f31839n.i()) {
                    D();
                } else {
                    this.f31834i.r(16);
                }
                break;
            case 147:
            case 148:
            case 149:
            case 150:
            default:
                r.i("Cea708Decoder", "Invalid C1 command: " + i10);
                break;
            case 151:
                if (this.f31839n.i()) {
                    E();
                } else {
                    this.f31834i.r(32);
                }
                break;
            case 152:
            case 153:
            case 154:
            case 155:
            case 156:
            case 157:
            case 158:
            case 159:
                int i15 = i10 - 152;
                w(i15);
                if (this.f31843r != i15) {
                    this.f31843r = i15;
                    this.f31839n = this.f31838m[i15];
                }
                break;
        }
    }

    private void u(int i10) {
        if (i10 <= 7) {
            return;
        }
        if (i10 <= 15) {
            this.f31834i.r(8);
        } else if (i10 <= 23) {
            this.f31834i.r(16);
        } else if (i10 <= 31) {
            this.f31834i.r(24);
        }
    }

    private void v(int i10) {
        if (i10 <= 135) {
            this.f31834i.r(32);
            return;
        }
        if (i10 <= 143) {
            this.f31834i.r(40);
        } else if (i10 <= 159) {
            this.f31834i.r(2);
            this.f31834i.r(this.f31834i.h(6) * 8);
        }
    }

    private void w(int i10) {
        b bVar = this.f31838m[i10];
        this.f31834i.r(2);
        boolean zG = this.f31834i.g();
        this.f31834i.r(2);
        int iH = this.f31834i.h(3);
        boolean zG2 = this.f31834i.g();
        int iH2 = this.f31834i.h(7);
        int iH3 = this.f31834i.h(8);
        int iH4 = this.f31834i.h(4);
        int iH5 = this.f31834i.h(4);
        this.f31834i.r(2);
        this.f31834i.r(6);
        this.f31834i.r(2);
        bVar.f(zG, iH, zG2, iH2, iH3, iH5, iH4, this.f31834i.h(3), this.f31834i.h(3));
    }

    private void x(int i10) {
        if (i10 == 127) {
            this.f31839n.a((char) 9835);
        } else {
            this.f31839n.a((char) (i10 & 255));
        }
    }

    private void y(int i10) {
        this.f31839n.a((char) (i10 & 255));
    }

    private void z(int i10) {
        if (i10 == 32) {
            this.f31839n.a(' ');
        }
        if (i10 == 33) {
            this.f31839n.a((char) 160);
            return;
        }
        if (i10 == 37) {
            this.f31839n.a((char) 8230);
            return;
        }
        if (i10 == 42) {
            this.f31839n.a((char) 352);
            return;
        }
        if (i10 == 44) {
            this.f31839n.a((char) 338);
            return;
        }
        if (i10 == 63) {
            this.f31839n.a((char) 376);
            return;
        }
        if (i10 == 57) {
            this.f31839n.a((char) 8482);
            return;
        }
        if (i10 == 58) {
            this.f31839n.a((char) 353);
            return;
        }
        if (i10 == 60) {
            this.f31839n.a((char) 339);
            return;
        }
        if (i10 == 61) {
            this.f31839n.a((char) 8480);
            return;
        }
        switch (i10) {
            case 48:
                this.f31839n.a((char) 9608);
                break;
            case 49:
                this.f31839n.a((char) 8216);
                break;
            case 50:
                this.f31839n.a((char) 8217);
                break;
            case 51:
                this.f31839n.a((char) 8220);
                break;
            case 52:
                this.f31839n.a((char) 8221);
                break;
            case 53:
                this.f31839n.a((char) 8226);
                break;
            default:
                switch (i10) {
                    case 118:
                        this.f31839n.a((char) 8539);
                        break;
                    case 119:
                        this.f31839n.a((char) 8540);
                        break;
                    case 120:
                        this.f31839n.a((char) 8541);
                        break;
                    case 121:
                        this.f31839n.a((char) 8542);
                        break;
                    case 122:
                        this.f31839n.a((char) 9474);
                        break;
                    case 123:
                        this.f31839n.a((char) 9488);
                        break;
                    case 124:
                        this.f31839n.a((char) 9492);
                        break;
                    case 125:
                        this.f31839n.a((char) 9472);
                        break;
                    case 126:
                        this.f31839n.a((char) 9496);
                        break;
                    case 127:
                        this.f31839n.a((char) 9484);
                        break;
                    default:
                        r.i("Cea708Decoder", "Invalid G2 character: " + i10);
                        break;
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
        this.f31840o = null;
        this.f31841p = null;
        this.f31843r = 0;
        this.f31839n = this.f31838m[0];
        G();
        this.f31842q = null;
    }

    @Override // p070e2.e
    protected j g() {
        List<p021b1.a> list = this.f31840o;
        this.f31841p = list;
        return new f((List) C1774a.f(list));
    }

    @Override // p070e2.e
    protected void h(o oVar) {
        ByteBuffer byteBuffer = (ByteBuffer) C1774a.f(oVar.f36815w);
        this.f31833h.S(byteBuffer.array(), byteBuffer.limit());
        while (this.f31833h.a() >= 3) {
            int iH = this.f31833h.H();
            int i10 = iH & 3;
            boolean z10 = (iH & 4) == 4;
            byte bH = (byte) this.f31833h.H();
            byte bH2 = (byte) this.f31833h.H();
            if (i10 == 2 || i10 == 3) {
                if (z10) {
                    if (i10 == 3) {
                        q();
                        int i11 = (bH & 192) >> 6;
                        int i12 = this.f31835j;
                        if (i12 != -1 && i11 != (i12 + 1) % 4) {
                            G();
                            r.i("Cea708Decoder", "Sequence number discontinuity. previous=" + this.f31835j + " current=" + i11);
                        }
                        this.f31835j = i11;
                        int i13 = bH & 63;
                        if (i13 == 0) {
                            i13 = 64;
                        }
                        C0385c c0385c = new C0385c(i11, i13);
                        this.f31842q = c0385c;
                        byte[] bArr = c0385c.f31881c;
                        int i14 = c0385c.f31882d;
                        c0385c.f31882d = i14 + 1;
                        bArr[i14] = bH2;
                    } else {
                        C1774a.a(i10 == 2);
                        C0385c c0385c2 = this.f31842q;
                        if (c0385c2 == null) {
                            r.d("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = c0385c2.f31881c;
                            int i15 = c0385c2.f31882d;
                            int i16 = i15 + 1;
                            c0385c2.f31882d = i16;
                            bArr2[i15] = bH;
                            c0385c2.f31882d = i15 + 2;
                            bArr2[i16] = bH2;
                        }
                    }
                    C0385c c0385c3 = this.f31842q;
                    if (c0385c3.f31882d == (c0385c3.f31880b * 2) - 1) {
                        q();
                    }
                }
            }
        }
    }

    @Override // p070e2.e
    /* JADX INFO: renamed from: i */
    public /* bridge */ /* synthetic */ o e() {
        return super.e();
    }

    @Override // p070e2.e
    /* JADX INFO: renamed from: j */
    public /* bridge */ /* synthetic */ p a() {
        return super.a();
    }

    @Override // p070e2.e
    protected boolean m() {
        return this.f31840o != this.f31841p;
    }

    @Override // p070e2.e
    /* JADX INFO: renamed from: n */
    public /* bridge */ /* synthetic */ void f(o oVar) {
        super.f(oVar);
    }

    @Override // p070e2.e, p131i1.d
    public /* bridge */ /* synthetic */ void release() {
        super.release();
    }
}
