package p162k2;

import S8.d;
import T8.AbstractC1093y;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.nio.charset.Charset;
import java.util.List;
import p037c1.C;
import p037c1.C1774a;
import p037c1.InterfaceC1782i;
import p037c1.S;
import p054d2.r;

/* JADX INFO: compiled from: Tx3gParser.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C f38024a = new C();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f38025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f38026c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f38027d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f38028e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f38029f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f38030g;

    public a(List<byte[]> list) {
        if (list.size() != 1 || (list.get(0).length != 48 && list.get(0).length != 53)) {
            this.f38026c = 0;
            this.f38027d = -1;
            this.f38028e = "sans-serif";
            this.f38025b = false;
            this.f38029f = 0.85f;
            this.f38030g = -1;
            return;
        }
        byte[] bArr = list.get(0);
        this.f38026c = bArr[24];
        this.f38027d = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.f38028e = "Serif".equals(S.M(bArr, 43, bArr.length - 43)) ? "serif" : "sans-serif";
        int i10 = bArr[25] * 20;
        this.f38030g = i10;
        boolean z10 = (bArr[0] & 32) != 0;
        this.f38025b = z10;
        if (z10) {
            this.f38029f = S.r(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i10, 0.0f, 0.95f);
        } else {
            this.f38029f = 0.85f;
        }
    }

    private void d(C c10, SpannableStringBuilder spannableStringBuilder) {
        C1774a.a(c10.a() >= 12);
        int iN = c10.N();
        int iN2 = c10.N();
        c10.V(2);
        int iH = c10.H();
        c10.V(1);
        int iQ = c10.q();
        if (iN2 > spannableStringBuilder.length()) {
            p037c1.r.i("Tx3gParser", "Truncating styl end (" + iN2 + ") to cueText.length() (" + spannableStringBuilder.length() + ").");
            iN2 = spannableStringBuilder.length();
        }
        if (iN < iN2) {
            int i10 = iN2;
            f(spannableStringBuilder, iH, this.f38026c, iN, i10, 0);
            e(spannableStringBuilder, iQ, this.f38027d, iN, i10, 0);
            return;
        }
        p037c1.r.i("Tx3gParser", "Ignoring styl with start (" + iN + ") >= end (" + iN2 + ").");
    }

    private static void e(SpannableStringBuilder spannableStringBuilder, int i10, int i11, int i12, int i13, int i14) {
        if (i10 != i11) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i10 >>> 8) | ((i10 & 255) << 24)), i12, i13, i14 | 33);
        }
    }

    private static void f(SpannableStringBuilder spannableStringBuilder, int i10, int i11, int i12, int i13, int i14) {
        if (i10 != i11) {
            int i15 = i14 | 33;
            boolean z10 = (i10 & 1) != 0;
            boolean z11 = (i10 & 2) != 0;
            if (z10) {
                if (z11) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i12, i13, i15);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i12, i13, i15);
                }
            } else if (z11) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i12, i13, i15);
            }
            boolean z12 = (i10 & 4) != 0;
            if (z12) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i12, i13, i15);
            }
            if (z12 || z10 || z11) {
                return;
            }
            spannableStringBuilder.setSpan(new StyleSpan(0), i12, i13, i15);
        }
    }

    private static void g(SpannableStringBuilder spannableStringBuilder, String str, int i10, int i11) {
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), i10, i11, 16711713);
        }
    }

    private static String h(C c10) {
        C1774a.a(c10.a() >= 2);
        int iN = c10.N();
        if (iN == 0) {
            return "";
        }
        int iF = c10.f();
        Charset charsetP = c10.P();
        int iF2 = iN - (c10.f() - iF);
        if (charsetP == null) {
            charsetP = d.f7951c;
        }
        return c10.F(iF2, charsetP);
    }

    @Override // p054d2.r
    public void b(byte[] bArr, int i10, int i11, r.b bVar, InterfaceC1782i<p054d2.d> interfaceC1782i) {
        this.f38024a.S(bArr, i10 + i11);
        this.f38024a.U(i10);
        String strH = h(this.f38024a);
        if (strH.isEmpty()) {
            interfaceC1782i.accept(new p054d2.d(AbstractC1093y.z(), -9223372036854775807L, -9223372036854775807L));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strH);
        f(spannableStringBuilder, this.f38026c, 0, 0, spannableStringBuilder.length(), 16711680);
        e(spannableStringBuilder, this.f38027d, -1, 0, spannableStringBuilder.length(), 16711680);
        g(spannableStringBuilder, this.f38028e, 0, spannableStringBuilder.length());
        float fR = this.f38029f;
        while (this.f38024a.a() >= 8) {
            int iF = this.f38024a.f();
            int iQ = this.f38024a.q();
            int iQ2 = this.f38024a.q();
            if (iQ2 == 1937013100) {
                C1774a.a(this.f38024a.a() >= 2);
                int iN = this.f38024a.N();
                for (int i12 = 0; i12 < iN; i12++) {
                    d(this.f38024a, spannableStringBuilder);
                }
            } else if (iQ2 == 1952608120 && this.f38025b) {
                C1774a.a(this.f38024a.a() >= 2);
                fR = S.r(this.f38024a.N() / this.f38030g, 0.0f, 0.95f);
            }
            this.f38024a.U(iF + iQ);
        }
        interfaceC1782i.accept(new p054d2.d(AbstractC1093y.A(new b1.a.b().o(spannableStringBuilder).h(fR, 0).i(0).a()), -9223372036854775807L, -9223372036854775807L));
    }

    @Override // p054d2.r
    public int c() {
        return 2;
    }
}
