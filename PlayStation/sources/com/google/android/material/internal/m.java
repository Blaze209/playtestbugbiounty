package com.google.android.material.internal;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: compiled from: StaticLayoutBuilderCompat.java */
/* JADX INFO: loaded from: classes2.dex */
final class m {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final int f27876n = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CharSequence f27877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TextPaint f27878b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f27879c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f27881e;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f27888l;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f27880d = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Layout.Alignment f27882f = Layout.Alignment.ALIGN_NORMAL;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f27883g = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f27884h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f27885i = 1.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f27886j = f27876n;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f27887k = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private TextUtils.TruncateAt f27889m = null;

    /* JADX INFO: compiled from: StaticLayoutBuilderCompat.java */
    static class a extends Exception {
    }

    private m(CharSequence charSequence, TextPaint textPaint, int i10) {
        this.f27877a = charSequence;
        this.f27878b = textPaint;
        this.f27879c = i10;
        this.f27881e = charSequence.length();
    }

    public static m b(CharSequence charSequence, TextPaint textPaint, int i10) {
        return new m(charSequence, textPaint, i10);
    }

    public StaticLayout a() {
        if (this.f27877a == null) {
            this.f27877a = "";
        }
        int iMax = Math.max(0, this.f27879c);
        CharSequence charSequenceEllipsize = this.f27877a;
        if (this.f27883g == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.f27878b, iMax, this.f27889m);
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.f27881e);
        this.f27881e = iMin;
        if (this.f27888l && this.f27883g == 1) {
            this.f27882f = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, this.f27880d, iMin, this.f27878b, iMax);
        builderObtain.setAlignment(this.f27882f);
        builderObtain.setIncludePad(this.f27887k);
        builderObtain.setTextDirection(this.f27888l ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.f27889m;
        if (truncateAt != null) {
            builderObtain.setEllipsize(truncateAt);
        }
        builderObtain.setMaxLines(this.f27883g);
        float f10 = this.f27884h;
        if (f10 != 0.0f || this.f27885i != 1.0f) {
            builderObtain.setLineSpacing(f10, this.f27885i);
        }
        if (this.f27883g > 1) {
            builderObtain.setHyphenationFrequency(this.f27886j);
        }
        return builderObtain.build();
    }

    public m c(Layout.Alignment alignment) {
        this.f27882f = alignment;
        return this;
    }

    public m d(TextUtils.TruncateAt truncateAt) {
        this.f27889m = truncateAt;
        return this;
    }

    public m e(int i10) {
        this.f27886j = i10;
        return this;
    }

    public m f(boolean z10) {
        this.f27887k = z10;
        return this;
    }

    public m g(boolean z10) {
        this.f27888l = z10;
        return this;
    }

    public m h(float f10, float f11) {
        this.f27884h = f10;
        this.f27885i = f11;
        return this;
    }

    public m i(int i10) {
        this.f27883g = i10;
        return this;
    }

    public m j(n nVar) {
        return this;
    }
}
