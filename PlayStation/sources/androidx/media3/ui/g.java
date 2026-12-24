package androidx.media3.ui;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import p037c1.C1774a;
import p037c1.S;
import p037c1.r;

/* JADX INFO: compiled from: SubtitlePainter.java */
/* JADX INFO: loaded from: classes.dex */
final class g {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f20061A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f20062B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f20063C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f20064D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private StaticLayout f20065E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private StaticLayout f20066F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f20067G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f20068H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private int f20069I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private Rect f20070J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f20071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f20072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f20073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f20074d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f20075e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final TextPaint f20076f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Paint f20077g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Paint f20078h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CharSequence f20079i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Layout.Alignment f20080j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Bitmap f20081k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f20082l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f20083m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f20084n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f20085o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f20086p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f20087q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f20088r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f20089s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f20090t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f20091u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f20092v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f20093w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f20094x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f20095y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f20096z;

    public g(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{R.attr.lineSpacingExtra, R.attr.lineSpacingMultiplier}, 0, 0);
        this.f20075e = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f20074d = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
        float fRound = Math.round((context.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.f20071a = fRound;
        this.f20072b = fRound;
        this.f20073c = fRound;
        TextPaint textPaint = new TextPaint();
        this.f20076f = textPaint;
        textPaint.setAntiAlias(true);
        textPaint.setSubpixelText(true);
        Paint paint = new Paint();
        this.f20077g = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.f20078h = paint2;
        paint2.setAntiAlias(true);
        paint2.setFilterBitmap(true);
    }

    private static boolean a(CharSequence charSequence, CharSequence charSequence2) {
        return charSequence == charSequence2 || (charSequence != null && charSequence.equals(charSequence2));
    }

    private void c(Canvas canvas) {
        canvas.drawBitmap(this.f20081k, (Rect) null, this.f20070J, this.f20078h);
    }

    private void d(Canvas canvas, boolean z10) {
        if (z10) {
            e(canvas);
            return;
        }
        C1774a.f(this.f20070J);
        C1774a.f(this.f20081k);
        c(canvas);
    }

    private void e(Canvas canvas) {
        StaticLayout staticLayout = this.f20065E;
        StaticLayout staticLayout2 = this.f20066F;
        if (staticLayout == null || staticLayout2 == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(this.f20067G, this.f20068H);
        if (Color.alpha(this.f20091u) > 0) {
            this.f20077g.setColor(this.f20091u);
            canvas.drawRect(-this.f20069I, 0.0f, staticLayout.getWidth() + this.f20069I, staticLayout.getHeight(), this.f20077g);
        }
        int i10 = this.f20093w;
        if (i10 == 1) {
            this.f20076f.setStrokeJoin(Paint.Join.ROUND);
            this.f20076f.setStrokeWidth(this.f20071a);
            this.f20076f.setColor(this.f20092v);
            this.f20076f.setStyle(Paint.Style.FILL_AND_STROKE);
            staticLayout2.draw(canvas);
        } else if (i10 == 2) {
            TextPaint textPaint = this.f20076f;
            float f10 = this.f20072b;
            float f11 = this.f20073c;
            textPaint.setShadowLayer(f10, f11, f11, this.f20092v);
        } else if (i10 == 3 || i10 == 4) {
            boolean z10 = i10 == 3;
            int i11 = z10 ? -1 : this.f20092v;
            int i12 = z10 ? this.f20092v : -1;
            float f12 = this.f20072b / 2.0f;
            this.f20076f.setColor(this.f20089s);
            this.f20076f.setStyle(Paint.Style.FILL);
            float f13 = -f12;
            this.f20076f.setShadowLayer(this.f20072b, f13, f13, i11);
            staticLayout2.draw(canvas);
            this.f20076f.setShadowLayer(this.f20072b, f12, f12, i12);
        }
        this.f20076f.setColor(this.f20089s);
        this.f20076f.setStyle(Paint.Style.FILL);
        staticLayout.draw(canvas);
        this.f20076f.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        canvas.restoreToCount(iSave);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0056  */
    /* JADX WARN: Code duplicated, block: B:16:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x005b  */
    private void f() {
        float f10;
        int i10;
        float f11;
        Bitmap bitmap = this.f20081k;
        int i11 = this.f20063C;
        int i12 = this.f20061A;
        int i13 = this.f20064D;
        int i14 = this.f20062B;
        float f12 = i11 - i12;
        float f13 = i12 + (this.f20085o * f12);
        float f14 = i13 - i14;
        float f15 = i14 + (this.f20082l * f14);
        int iRound = Math.round(f12 * this.f20087q);
        float f16 = this.f20088r;
        int iRound2 = f16 != -3.4028235E38f ? Math.round(f14 * f16) : Math.round(iRound * (bitmap.getHeight() / bitmap.getWidth()));
        int i15 = this.f20086p;
        if (i15 != 2) {
            if (i15 == 1) {
                f10 = iRound / 2;
            }
            int iRound3 = Math.round(f13);
            i10 = this.f20084n;
            if (i10 == 2) {
                if (i10 == 1) {
                    f11 = iRound2 / 2;
                }
                int iRound4 = Math.round(f15);
                this.f20070J = new Rect(iRound3, iRound4, iRound + iRound3, iRound2 + iRound4);
            }
            f11 = iRound2;
            f15 -= f11;
            int iRound5 = Math.round(f15);
            this.f20070J = new Rect(iRound3, iRound5, iRound + iRound3, iRound2 + iRound5);
        }
        f10 = iRound;
        f13 -= f10;
        int iRound6 = Math.round(f13);
        i10 = this.f20084n;
        if (i10 == 2) {
            if (i10 == 1) {
                f11 = iRound2 / 2;
            }
            int iRound7 = Math.round(f15);
            this.f20070J = new Rect(iRound6, iRound7, iRound + iRound6, iRound2 + iRound7);
        }
        f11 = iRound2;
        f15 -= f11;
        int iRound8 = Math.round(f15);
        this.f20070J = new Rect(iRound6, iRound8, iRound + iRound6, iRound2 + iRound8);
    }

    private void g() {
        int i10;
        int i11;
        int iMax;
        int iMin;
        int iRound;
        int i12;
        CharSequence charSequence = this.f20079i;
        SpannableStringBuilder spannableStringBuilder = charSequence instanceof SpannableStringBuilder ? (SpannableStringBuilder) charSequence : new SpannableStringBuilder(this.f20079i);
        int i13 = this.f20063C - this.f20061A;
        int i14 = this.f20064D - this.f20062B;
        this.f20076f.setTextSize(this.f20094x);
        int i15 = (int) ((this.f20094x * 0.125f) + 0.5f);
        int i16 = i15 * 2;
        int i17 = i13 - i16;
        float f10 = this.f20087q;
        if (f10 != -3.4028235E38f) {
            i17 = (int) (i17 * f10);
        }
        int i18 = i17;
        if (i18 <= 0) {
            r.i("SubtitlePainter", "Skipped drawing subtitle cue (insufficient space)");
            return;
        }
        if (this.f20095y > 0.0f) {
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) this.f20095y), 0, spannableStringBuilder.length(), 16711680);
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        if (this.f20093w == 1) {
            for (ForegroundColorSpan foregroundColorSpan : (ForegroundColorSpan[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), ForegroundColorSpan.class)) {
                spannableStringBuilder2.removeSpan(foregroundColorSpan);
            }
        }
        if (Color.alpha(this.f20090t) > 0) {
            int i19 = this.f20093w;
            if (i19 == 0 || i19 == 2) {
                spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f20090t), 0, spannableStringBuilder.length(), 16711680);
            } else {
                spannableStringBuilder2.setSpan(new BackgroundColorSpan(this.f20090t), 0, spannableStringBuilder2.length(), 16711680);
            }
        }
        Layout.Alignment alignment = this.f20080j;
        if (alignment == null) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        }
        Layout.Alignment alignment2 = alignment;
        StaticLayout staticLayout = new StaticLayout(spannableStringBuilder, this.f20076f, i18, alignment2, this.f20074d, this.f20075e, true);
        this.f20065E = staticLayout;
        int height = staticLayout.getHeight();
        int lineCount = this.f20065E.getLineCount();
        int iMax2 = 0;
        for (int i20 = 0; i20 < lineCount; i20++) {
            iMax2 = Math.max((int) Math.ceil(this.f20065E.getLineWidth(i20)), iMax2);
        }
        if (this.f20087q == -3.4028235E38f || iMax2 >= i18) {
            i18 = iMax2;
        }
        int i21 = i18 + i16;
        float f11 = this.f20085o;
        if (f11 != -3.4028235E38f) {
            int iRound2 = Math.round(i13 * f11);
            int i22 = this.f20061A;
            int i23 = iRound2 + i22;
            int i24 = this.f20086p;
            i10 = 1;
            if (i24 != 1) {
                i11 = 2;
                if (i24 == 2) {
                    i23 -= i21;
                }
            } else {
                i11 = 2;
                i23 = ((i23 * 2) - i21) / 2;
            }
            iMax = Math.max(i23, i22);
            iMin = Math.min(i21 + iMax, this.f20063C);
        } else {
            i10 = 1;
            i11 = 2;
            iMax = ((i13 - i21) / 2) + this.f20061A;
            iMin = iMax + i21;
        }
        int i25 = iMin - iMax;
        if (i25 <= 0) {
            r.i("SubtitlePainter", "Skipped drawing subtitle cue (invalid horizontal positioning)");
            return;
        }
        float f12 = this.f20082l;
        if (f12 != -3.4028235E38f) {
            if (this.f20083m == 0) {
                iRound = Math.round(i14 * f12) + this.f20062B;
                int i26 = this.f20084n;
                if (i26 == i11) {
                    iRound -= height;
                } else if (i26 == i10) {
                    iRound = ((iRound * 2) - height) / i11;
                }
            } else {
                int lineBottom = this.f20065E.getLineBottom(0) - this.f20065E.getLineTop(0);
                float f13 = this.f20082l;
                if (f13 >= 0.0f) {
                    iRound = Math.round(f13 * lineBottom) + this.f20062B;
                } else {
                    iRound = Math.round((f13 + 1.0f) * lineBottom) + this.f20064D;
                    iRound -= height;
                }
            }
            int i27 = iRound + height;
            int i28 = this.f20064D;
            if (i27 <= i28) {
                int i29 = this.f20062B;
                if (iRound < i29) {
                    i12 = i29;
                }
                this.f20065E = new StaticLayout(spannableStringBuilder, this.f20076f, i25, alignment2, this.f20074d, this.f20075e, true);
                this.f20066F = new StaticLayout(spannableStringBuilder2, this.f20076f, i25, alignment2, this.f20074d, this.f20075e, true);
                this.f20067G = iMax;
                this.f20068H = i12;
                this.f20069I = i15;
            }
            iRound = i28 - height;
        } else {
            iRound = (this.f20064D - height) - ((int) (i14 * this.f20096z));
        }
        i12 = iRound;
        this.f20065E = new StaticLayout(spannableStringBuilder, this.f20076f, i25, alignment2, this.f20074d, this.f20075e, true);
        this.f20066F = new StaticLayout(spannableStringBuilder2, this.f20076f, i25, alignment2, this.f20074d, this.f20075e, true);
        this.f20067G = iMax;
        this.f20068H = i12;
        this.f20069I = i15;
    }

    public void b(p021b1.a aVar, p237p2.a aVar2, float f10, float f11, float f12, Canvas canvas, int i10, int i11, int i12, int i13) {
        int i14;
        boolean z10 = aVar.f21749d == null;
        if (!z10) {
            i14 = -16777216;
        } else if (TextUtils.isEmpty(aVar.f21746a)) {
            return;
        } else {
            i14 = aVar.f21757l ? aVar.f21758m : aVar2.f42284c;
        }
        if (a(this.f20079i, aVar.f21746a) && S.f(this.f20080j, aVar.f21747b) && this.f20081k == aVar.f21749d && this.f20082l == aVar.f21750e && this.f20083m == aVar.f21751f && S.f(Integer.valueOf(this.f20084n), Integer.valueOf(aVar.f21752g)) && this.f20085o == aVar.f21753h && S.f(Integer.valueOf(this.f20086p), Integer.valueOf(aVar.f21754i)) && this.f20087q == aVar.f21755j && this.f20088r == aVar.f21756k && this.f20089s == aVar2.f42282a && this.f20090t == aVar2.f42283b && this.f20091u == i14 && this.f20093w == aVar2.f42285d && this.f20092v == aVar2.f42286e && S.f(this.f20076f.getTypeface(), aVar2.f42287f) && this.f20094x == f10 && this.f20095y == f11 && this.f20096z == f12 && this.f20061A == i10 && this.f20062B == i11 && this.f20063C == i12 && this.f20064D == i13) {
            d(canvas, z10);
            return;
        }
        this.f20079i = aVar.f21746a;
        this.f20080j = aVar.f21747b;
        this.f20081k = aVar.f21749d;
        this.f20082l = aVar.f21750e;
        this.f20083m = aVar.f21751f;
        this.f20084n = aVar.f21752g;
        this.f20085o = aVar.f21753h;
        this.f20086p = aVar.f21754i;
        this.f20087q = aVar.f21755j;
        this.f20088r = aVar.f21756k;
        this.f20089s = aVar2.f42282a;
        this.f20090t = aVar2.f42283b;
        this.f20091u = i14;
        this.f20093w = aVar2.f42285d;
        this.f20092v = aVar2.f42286e;
        this.f20076f.setTypeface(aVar2.f42287f);
        this.f20094x = f10;
        this.f20095y = f11;
        this.f20096z = f12;
        this.f20061A = i10;
        this.f20062B = i11;
        this.f20063C = i12;
        this.f20064D = i13;
        if (z10) {
            C1774a.f(this.f20079i);
            g();
        } else {
            C1774a.f(this.f20081k);
            f();
        }
        d(canvas, z10);
    }
}
