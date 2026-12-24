package com.google.android.material.internal;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.C1382f0;
import androidx.core.view.C1416x;

/* JADX INFO: compiled from: CollapsingTextHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private static final boolean f27779t0 = false;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private static final Paint f27780u0 = null;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private Typeface f27781A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private Typeface f27782B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private Typeface f27783C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private G8.a f27784D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private G8.a f27785E;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private CharSequence f27787G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private CharSequence f27788H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f27789I;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f27791K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private Bitmap f27792L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private Paint f27793M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private float f27794N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private float f27795O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private float f27796P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private float f27797Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private float f27798R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private int f27799S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private int[] f27800T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private boolean f27801U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private final TextPaint f27802V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private final TextPaint f27803W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private TimeInterpolator f27804X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private TimeInterpolator f27805Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private float f27806Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f27807a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private float f27808a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f27809b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private float f27810b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f27811c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private ColorStateList f27812c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f27813d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private float f27814d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f27815e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private float f27816e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f27817f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private float f27818f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Rect f27819g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private ColorStateList f27820g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Rect f27821h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private float f27822h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final RectF f27823i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private float f27824i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private float f27826j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private StaticLayout f27828k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private float f27830l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private float f27832m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ColorStateList f27833n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private float f27834n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ColorStateList f27835o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private CharSequence f27836o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f27837p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f27839q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f27841r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f27843s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f27845t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f27846u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f27847v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Typeface f27848w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Typeface f27849x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Typeface f27850y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Typeface f27851z;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f27825j = 16;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f27827k = 16;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f27829l = 15.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f27831m = 15.0f;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private TextUtils.TruncateAt f27786F = TextUtils.TruncateAt.END;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f27790J = true;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f27838p0 = 1;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private float f27840q0 = 0.0f;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private float f27842r0 = 1.0f;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private int f27844s0 = m.f27876n;

    /* JADX INFO: renamed from: com.google.android.material.internal.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CollapsingTextHelper.java */
    class C0333a implements G8.a.InterfaceC0048a {
        C0333a() {
        }

        @Override // G8.a.InterfaceC0048a
        public void a(Typeface typeface) {
            a.this.T(typeface);
        }
    }

    public a(View view) {
        this.f27807a = view;
        TextPaint textPaint = new TextPaint(129);
        this.f27802V = textPaint;
        this.f27803W = new TextPaint(textPaint);
        this.f27821h = new Rect();
        this.f27819g = new Rect();
        this.f27823i = new RectF();
        this.f27815e = e();
        H(view.getContext().getResources().getConfiguration());
    }

    private void A(TextPaint textPaint) {
        textPaint.setTextSize(this.f27829l);
        textPaint.setTypeface(this.f27851z);
        textPaint.setLetterSpacing(this.f27824i0);
    }

    private void B(float f10) {
        if (this.f27811c) {
            this.f27823i.set(f10 < this.f27815e ? this.f27819g : this.f27821h);
            return;
        }
        this.f27823i.left = G(this.f27819g.left, this.f27821h.left, f10, this.f27804X);
        this.f27823i.top = G(this.f27839q, this.f27841r, f10, this.f27804X);
        this.f27823i.right = G(this.f27819g.right, this.f27821h.right, f10, this.f27804X);
        this.f27823i.bottom = G(this.f27819g.bottom, this.f27821h.bottom, f10, this.f27804X);
    }

    private static boolean C(float f10, float f11) {
        return Math.abs(f10 - f11) < 1.0E-5f;
    }

    private boolean D() {
        return C1382f0.z(this.f27807a) == 1;
    }

    private boolean F(CharSequence charSequence, boolean z10) {
        return (z10 ? androidx.core.text.t.f16296d : androidx.core.text.t.f16295c).a(charSequence, 0, charSequence.length());
    }

    private static float G(float f10, float f11, float f12, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f12 = timeInterpolator.getInterpolation(f12);
        }
        return p258q8.a.a(f10, f11, f12);
    }

    private float I(TextPaint textPaint, CharSequence charSequence) {
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    private static boolean L(Rect rect, int i10, int i11, int i12, int i13) {
        return rect.left == i10 && rect.top == i11 && rect.right == i12 && rect.bottom == i13;
    }

    private void Q(float f10) {
        this.f27832m0 = f10;
        C1382f0.e0(this.f27807a);
    }

    private boolean U(Typeface typeface) {
        G8.a aVar = this.f27785E;
        if (aVar != null) {
            aVar.c();
        }
        if (this.f27850y == typeface) {
            return false;
        }
        this.f27850y = typeface;
        Typeface typefaceB = G8.i.b(this.f27807a.getContext().getResources().getConfiguration(), typeface);
        this.f27849x = typefaceB;
        if (typefaceB == null) {
            typefaceB = this.f27850y;
        }
        this.f27848w = typefaceB;
        return true;
    }

    private void Y(float f10) {
        this.f27834n0 = f10;
        C1382f0.e0(this.f27807a);
    }

    private static int a(int i10, int i11, float f10) {
        float f11 = 1.0f - f10;
        return Color.argb(Math.round((Color.alpha(i10) * f11) + (Color.alpha(i11) * f10)), Math.round((Color.red(i10) * f11) + (Color.red(i11) * f10)), Math.round((Color.green(i10) * f11) + (Color.green(i11) * f10)), Math.round((Color.blue(i10) * f11) + (Color.blue(i11) * f10)));
    }

    private void b(boolean z10) {
        StaticLayout staticLayout;
        i(1.0f, z10);
        CharSequence charSequence = this.f27788H;
        if (charSequence != null && (staticLayout = this.f27828k0) != null) {
            this.f27836o0 = TextUtils.ellipsize(charSequence, this.f27802V, staticLayout.getWidth(), this.f27786F);
        }
        CharSequence charSequence2 = this.f27836o0;
        float fI = 0.0f;
        if (charSequence2 != null) {
            this.f27830l0 = I(this.f27802V, charSequence2);
        } else {
            this.f27830l0 = 0.0f;
        }
        int iB = C1416x.b(this.f27827k, this.f27789I ? 1 : 0);
        int i10 = iB & 112;
        if (i10 == 48) {
            this.f27841r = this.f27821h.top;
        } else if (i10 != 80) {
            this.f27841r = this.f27821h.centerY() - ((this.f27802V.descent() - this.f27802V.ascent()) / 2.0f);
        } else {
            this.f27841r = this.f27821h.bottom + this.f27802V.ascent();
        }
        int i11 = iB & 8388615;
        if (i11 == 1) {
            this.f27845t = this.f27821h.centerX() - (this.f27830l0 / 2.0f);
        } else if (i11 != 5) {
            this.f27845t = this.f27821h.left;
        } else {
            this.f27845t = this.f27821h.right - this.f27830l0;
        }
        i(0.0f, z10);
        StaticLayout staticLayout2 = this.f27828k0;
        float height = staticLayout2 != null ? staticLayout2.getHeight() : 0.0f;
        StaticLayout staticLayout3 = this.f27828k0;
        if (staticLayout3 == null || this.f27838p0 <= 1) {
            CharSequence charSequence3 = this.f27788H;
            if (charSequence3 != null) {
                fI = I(this.f27802V, charSequence3);
            }
        } else {
            fI = staticLayout3.getWidth();
        }
        StaticLayout staticLayout4 = this.f27828k0;
        this.f27837p = staticLayout4 != null ? staticLayout4.getLineCount() : 0;
        int iB2 = C1416x.b(this.f27825j, this.f27789I ? 1 : 0);
        int i12 = iB2 & 112;
        if (i12 == 48) {
            this.f27839q = this.f27819g.top;
        } else if (i12 != 80) {
            this.f27839q = this.f27819g.centerY() - (height / 2.0f);
        } else {
            this.f27839q = (this.f27819g.bottom - height) + this.f27802V.descent();
        }
        int i13 = iB2 & 8388615;
        if (i13 == 1) {
            this.f27843s = this.f27819g.centerX() - (fI / 2.0f);
        } else if (i13 != 5) {
            this.f27843s = this.f27819g.left;
        } else {
            this.f27843s = this.f27819g.right - fI;
        }
        j();
        d0(this.f27809b);
    }

    private boolean b0(Typeface typeface) {
        G8.a aVar = this.f27784D;
        if (aVar != null) {
            aVar.c();
        }
        if (this.f27782B == typeface) {
            return false;
        }
        this.f27782B = typeface;
        Typeface typefaceB = G8.i.b(this.f27807a.getContext().getResources().getConfiguration(), typeface);
        this.f27781A = typefaceB;
        if (typefaceB == null) {
            typefaceB = this.f27782B;
        }
        this.f27851z = typefaceB;
        return true;
    }

    private void c() {
        g(this.f27809b);
    }

    private float d(float f10) {
        float f11 = this.f27815e;
        return f10 <= f11 ? p258q8.a.b(1.0f, 0.0f, this.f27813d, f11, f10) : p258q8.a.b(0.0f, 1.0f, f11, 1.0f, f10);
    }

    private void d0(float f10) {
        h(f10);
        boolean z10 = f27779t0 && this.f27794N != 1.0f;
        this.f27791K = z10;
        if (z10) {
            n();
        }
        C1382f0.e0(this.f27807a);
    }

    private float e() {
        float f10 = this.f27813d;
        return f10 + ((1.0f - f10) * 0.5f);
    }

    private boolean f(CharSequence charSequence) {
        boolean zD = D();
        return this.f27790J ? F(charSequence, zD) : zD;
    }

    private void g(float f10) {
        float f11;
        B(f10);
        if (!this.f27811c) {
            this.f27846u = G(this.f27843s, this.f27845t, f10, this.f27804X);
            this.f27847v = G(this.f27839q, this.f27841r, f10, this.f27804X);
            d0(f10);
            f11 = f10;
        } else if (f10 < this.f27815e) {
            this.f27846u = this.f27843s;
            this.f27847v = this.f27839q;
            d0(0.0f);
            f11 = 0.0f;
        } else {
            this.f27846u = this.f27845t;
            this.f27847v = this.f27841r - Math.max(0, this.f27817f);
            d0(1.0f);
            f11 = 1.0f;
        }
        TimeInterpolator timeInterpolator = p258q8.a.f45175b;
        Q(1.0f - G(0.0f, 1.0f, 1.0f - f10, timeInterpolator));
        Y(G(1.0f, 0.0f, f10, timeInterpolator));
        if (this.f27835o != this.f27833n) {
            this.f27802V.setColor(a(v(), t(), f11));
        } else {
            this.f27802V.setColor(t());
        }
        int i10 = Build.VERSION.SDK_INT;
        float f12 = this.f27822h0;
        float f13 = this.f27824i0;
        if (f12 != f13) {
            this.f27802V.setLetterSpacing(G(f13, f12, f10, timeInterpolator));
        } else {
            this.f27802V.setLetterSpacing(f12);
        }
        this.f27796P = G(this.f27814d0, this.f27806Z, f10, null);
        this.f27797Q = G(this.f27816e0, this.f27808a0, f10, null);
        this.f27798R = G(this.f27818f0, this.f27810b0, f10, null);
        int iA = a(u(this.f27820g0), u(this.f27812c0), f10);
        this.f27799S = iA;
        this.f27802V.setShadowLayer(this.f27796P, this.f27797Q, this.f27798R, iA);
        if (this.f27811c) {
            this.f27802V.setAlpha((int) (d(f10) * this.f27802V.getAlpha()));
            if (i10 >= 31) {
                TextPaint textPaint = this.f27802V;
                textPaint.setShadowLayer(this.f27796P, this.f27797Q, this.f27798R, p393z8.a.a(this.f27799S, textPaint.getAlpha()));
            }
        }
        C1382f0.e0(this.f27807a);
    }

    private void h(float f10) {
        i(f10, false);
    }

    private void i(float f10, boolean z10) {
        float f11;
        float f12;
        Typeface typeface;
        if (this.f27787G == null) {
            return;
        }
        float fWidth = this.f27821h.width();
        float fWidth2 = this.f27819g.width();
        if (C(f10, 1.0f)) {
            f11 = this.f27831m;
            f12 = this.f27822h0;
            this.f27794N = 1.0f;
            typeface = this.f27848w;
        } else {
            float f13 = this.f27829l;
            float f14 = this.f27824i0;
            Typeface typeface2 = this.f27851z;
            if (C(f10, 0.0f)) {
                this.f27794N = 1.0f;
            } else {
                this.f27794N = G(this.f27829l, this.f27831m, f10, this.f27805Y) / this.f27829l;
            }
            float f15 = this.f27831m / this.f27829l;
            fWidth = (z10 || this.f27811c || fWidth2 * f15 <= fWidth) ? fWidth2 : Math.min(fWidth / f15, fWidth2);
            f11 = f13;
            f12 = f14;
            typeface = typeface2;
        }
        boolean z11 = false;
        if (fWidth > 0.0f) {
            boolean z12 = this.f27795O != f11;
            boolean z13 = this.f27826j0 != f12;
            boolean z14 = this.f27783C != typeface;
            StaticLayout staticLayout = this.f27828k0;
            boolean z15 = z12 || z13 || (staticLayout != null && (fWidth > ((float) staticLayout.getWidth()) ? 1 : (fWidth == ((float) staticLayout.getWidth()) ? 0 : -1)) != 0) || z14 || this.f27801U;
            this.f27795O = f11;
            this.f27826j0 = f12;
            this.f27783C = typeface;
            this.f27801U = false;
            this.f27802V.setLinearText(this.f27794N != 1.0f);
            z11 = z15;
        }
        if (this.f27788H == null || z11) {
            this.f27802V.setTextSize(this.f27795O);
            this.f27802V.setTypeface(this.f27783C);
            this.f27802V.setLetterSpacing(this.f27826j0);
            this.f27789I = f(this.f27787G);
            StaticLayout staticLayoutK = k(j0() ? this.f27838p0 : 1, fWidth, this.f27789I);
            this.f27828k0 = staticLayoutK;
            this.f27788H = staticLayoutK.getText();
        }
    }

    private void j() {
        Bitmap bitmap = this.f27792L;
        if (bitmap != null) {
            bitmap.recycle();
            this.f27792L = null;
        }
    }

    private boolean j0() {
        return this.f27838p0 > 1 && (!this.f27789I || this.f27811c) && !this.f27791K;
    }

    private StaticLayout k(int i10, float f10, boolean z10) {
        return (StaticLayout) p340w0.f.g(m.b(this.f27787G, this.f27802V, (int) f10).d(this.f27786F).g(z10).c(i10 == 1 ? Layout.Alignment.ALIGN_NORMAL : y()).f(false).i(i10).h(this.f27840q0, this.f27842r0).e(this.f27844s0).j(null).a());
    }

    private void m(Canvas canvas, float f10, float f11) {
        int alpha = this.f27802V.getAlpha();
        canvas.translate(f10, f11);
        if (!this.f27811c) {
            this.f27802V.setAlpha((int) (this.f27834n0 * alpha));
            if (Build.VERSION.SDK_INT >= 31) {
                TextPaint textPaint = this.f27802V;
                textPaint.setShadowLayer(this.f27796P, this.f27797Q, this.f27798R, p393z8.a.a(this.f27799S, textPaint.getAlpha()));
            }
            this.f27828k0.draw(canvas);
        }
        if (!this.f27811c) {
            this.f27802V.setAlpha((int) (this.f27832m0 * alpha));
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            TextPaint textPaint2 = this.f27802V;
            textPaint2.setShadowLayer(this.f27796P, this.f27797Q, this.f27798R, p393z8.a.a(this.f27799S, textPaint2.getAlpha()));
        }
        int lineBaseline = this.f27828k0.getLineBaseline(0);
        CharSequence charSequence = this.f27836o0;
        float f12 = lineBaseline;
        canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f12, this.f27802V);
        if (i10 >= 31) {
            this.f27802V.setShadowLayer(this.f27796P, this.f27797Q, this.f27798R, this.f27799S);
        }
        if (this.f27811c) {
            return;
        }
        String strTrim = this.f27836o0.toString().trim();
        if (strTrim.endsWith("…")) {
            strTrim = strTrim.substring(0, strTrim.length() - 1);
        }
        String str = strTrim;
        this.f27802V.setAlpha(alpha);
        canvas.drawText(str, 0, Math.min(this.f27828k0.getLineEnd(0), str.length()), 0.0f, f12, (Paint) this.f27802V);
    }

    private void n() {
        if (this.f27792L != null || this.f27819g.isEmpty() || TextUtils.isEmpty(this.f27788H)) {
            return;
        }
        g(0.0f);
        int width = this.f27828k0.getWidth();
        int height = this.f27828k0.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        this.f27792L = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        this.f27828k0.draw(new Canvas(this.f27792L));
        if (this.f27793M == null) {
            this.f27793M = new Paint(3);
        }
    }

    private float r(int i10, int i11) {
        if (i11 == 17 || (i11 & 7) == 1) {
            return (i10 / 2.0f) - (this.f27830l0 / 2.0f);
        }
        if ((i11 & 8388613) == 8388613 || (i11 & 5) == 5) {
            return this.f27789I ? this.f27821h.left : this.f27821h.right - this.f27830l0;
        }
        return this.f27789I ? this.f27821h.right - this.f27830l0 : this.f27821h.left;
    }

    private float s(RectF rectF, int i10, int i11) {
        if (i11 == 17 || (i11 & 7) == 1) {
            return (i10 / 2.0f) + (this.f27830l0 / 2.0f);
        }
        if ((i11 & 8388613) == 8388613 || (i11 & 5) == 5) {
            return this.f27789I ? rectF.left + this.f27830l0 : this.f27821h.right;
        }
        return this.f27789I ? this.f27821h.right : rectF.left + this.f27830l0;
    }

    private int u(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.f27800T;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    private int v() {
        return u(this.f27833n);
    }

    private Layout.Alignment y() {
        int iB = C1416x.b(this.f27825j, this.f27789I ? 1 : 0) & 7;
        if (iB == 1) {
            return Layout.Alignment.ALIGN_CENTER;
        }
        if (iB != 5) {
            return this.f27789I ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return this.f27789I ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
    }

    private void z(TextPaint textPaint) {
        textPaint.setTextSize(this.f27831m);
        textPaint.setTypeface(this.f27848w);
        textPaint.setLetterSpacing(this.f27822h0);
    }

    public final boolean E() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f27835o;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f27833n) != null && colorStateList.isStateful());
    }

    public void H(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.f27850y;
            if (typeface != null) {
                this.f27849x = G8.i.b(configuration, typeface);
            }
            Typeface typeface2 = this.f27782B;
            if (typeface2 != null) {
                this.f27781A = G8.i.b(configuration, typeface2);
            }
            Typeface typeface3 = this.f27849x;
            if (typeface3 == null) {
                typeface3 = this.f27850y;
            }
            this.f27848w = typeface3;
            Typeface typeface4 = this.f27781A;
            if (typeface4 == null) {
                typeface4 = this.f27782B;
            }
            this.f27851z = typeface4;
            K(true);
        }
    }

    public void J() {
        K(false);
    }

    public void K(boolean z10) {
        if ((this.f27807a.getHeight() <= 0 || this.f27807a.getWidth() <= 0) && !z10) {
            return;
        }
        b(z10);
        c();
    }

    public void M(ColorStateList colorStateList) {
        if (this.f27835o == colorStateList && this.f27833n == colorStateList) {
            return;
        }
        this.f27835o = colorStateList;
        this.f27833n = colorStateList;
        J();
    }

    public void N(int i10, int i11, int i12, int i13) {
        if (L(this.f27821h, i10, i11, i12, i13)) {
            return;
        }
        this.f27821h.set(i10, i11, i12, i13);
        this.f27801U = true;
    }

    public void O(Rect rect) {
        N(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void P(int i10) {
        G8.d dVar = new G8.d(this.f27807a.getContext(), i10);
        if (dVar.i() != null) {
            this.f27835o = dVar.i();
        }
        if (dVar.j() != 0.0f) {
            this.f27831m = dVar.j();
        }
        ColorStateList colorStateList = dVar.f3312c;
        if (colorStateList != null) {
            this.f27812c0 = colorStateList;
        }
        this.f27808a0 = dVar.f3317h;
        this.f27810b0 = dVar.f3318i;
        this.f27806Z = dVar.f3319j;
        this.f27822h0 = dVar.f3321l;
        G8.a aVar = this.f27785E;
        if (aVar != null) {
            aVar.c();
        }
        this.f27785E = new G8.a(new C0333a(), dVar.e());
        dVar.g(this.f27807a.getContext(), this.f27785E);
        J();
    }

    public void R(ColorStateList colorStateList) {
        if (this.f27835o != colorStateList) {
            this.f27835o = colorStateList;
            J();
        }
    }

    public void S(int i10) {
        if (this.f27827k != i10) {
            this.f27827k = i10;
            J();
        }
    }

    public void T(Typeface typeface) {
        if (U(typeface)) {
            J();
        }
    }

    public void V(int i10, int i11, int i12, int i13) {
        if (L(this.f27819g, i10, i11, i12, i13)) {
            return;
        }
        this.f27819g.set(i10, i11, i12, i13);
        this.f27801U = true;
    }

    public void W(Rect rect) {
        V(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void X(float f10) {
        if (this.f27824i0 != f10) {
            this.f27824i0 = f10;
            J();
        }
    }

    public void Z(int i10) {
        if (this.f27825j != i10) {
            this.f27825j = i10;
            J();
        }
    }

    public void a0(float f10) {
        if (this.f27829l != f10) {
            this.f27829l = f10;
            J();
        }
    }

    public void c0(float f10) {
        float fA = p295t0.a.a(f10, 0.0f, 1.0f);
        if (fA != this.f27809b) {
            this.f27809b = fA;
            c();
        }
    }

    public void e0(TimeInterpolator timeInterpolator) {
        this.f27804X = timeInterpolator;
        J();
    }

    public final boolean f0(int[] iArr) {
        this.f27800T = iArr;
        if (!E()) {
            return false;
        }
        J();
        return true;
    }

    public void g0(CharSequence charSequence) {
        if (charSequence == null || !TextUtils.equals(this.f27787G, charSequence)) {
            this.f27787G = charSequence;
            this.f27788H = null;
            j();
            J();
        }
    }

    public void h0(TimeInterpolator timeInterpolator) {
        this.f27805Y = timeInterpolator;
        J();
    }

    public void i0(Typeface typeface) {
        boolean zU = U(typeface);
        boolean zB0 = b0(typeface);
        if (zU || zB0) {
            J();
        }
    }

    public void l(Canvas canvas) {
        int iSave = canvas.save();
        if (this.f27788H == null || this.f27823i.width() <= 0.0f || this.f27823i.height() <= 0.0f) {
            return;
        }
        this.f27802V.setTextSize(this.f27795O);
        float f10 = this.f27846u;
        float f11 = this.f27847v;
        boolean z10 = this.f27791K && this.f27792L != null;
        float f12 = this.f27794N;
        if (f12 != 1.0f && !this.f27811c) {
            canvas.scale(f12, f12, f10, f11);
        }
        if (z10) {
            canvas.drawBitmap(this.f27792L, f10, f11, this.f27793M);
            canvas.restoreToCount(iSave);
            return;
        }
        if (!j0() || (this.f27811c && this.f27809b <= this.f27815e)) {
            canvas.translate(f10, f11);
            this.f27828k0.draw(canvas);
        } else {
            m(canvas, this.f27846u - this.f27828k0.getLineStart(0), f11);
        }
        canvas.restoreToCount(iSave);
    }

    public void o(RectF rectF, int i10, int i11) {
        this.f27789I = f(this.f27787G);
        rectF.left = Math.max(r(i10, i11), this.f27821h.left);
        rectF.top = this.f27821h.top;
        rectF.right = Math.min(s(rectF, i10, i11), this.f27821h.right);
        rectF.bottom = this.f27821h.top + q();
    }

    public ColorStateList p() {
        return this.f27835o;
    }

    public float q() {
        z(this.f27803W);
        return -this.f27803W.ascent();
    }

    public int t() {
        return u(this.f27835o);
    }

    public float w() {
        A(this.f27803W);
        return -this.f27803W.ascent();
    }

    public float x() {
        return this.f27809b;
    }
}
