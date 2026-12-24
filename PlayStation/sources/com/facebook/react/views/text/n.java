package com.facebook.react.views.text;

import com.facebook.react.uimanager.C1950e0;

/* JADX INFO: compiled from: TextAttributes.java */
/* JADX INFO: loaded from: classes2.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f25963a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f25964b = Float.NaN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f25965c = Float.NaN;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f25966d = Float.NaN;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f25967e = Float.NaN;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f25968f = Float.NaN;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private p f25969g = p.UNSET;

    public n a(n nVar) {
        n nVar2 = new n();
        nVar2.f25963a = this.f25963a;
        nVar2.f25964b = !Float.isNaN(nVar.f25964b) ? nVar.f25964b : this.f25964b;
        nVar2.f25965c = !Float.isNaN(nVar.f25965c) ? nVar.f25965c : this.f25965c;
        nVar2.f25966d = !Float.isNaN(nVar.f25966d) ? nVar.f25966d : this.f25966d;
        nVar2.f25967e = !Float.isNaN(nVar.f25967e) ? nVar.f25967e : this.f25967e;
        nVar2.f25968f = !Float.isNaN(nVar.f25968f) ? nVar.f25968f : this.f25968f;
        p pVar = nVar.f25969g;
        if (pVar == p.UNSET) {
            pVar = this.f25969g;
        }
        nVar2.f25969g = pVar;
        return nVar2;
    }

    public boolean b() {
        return this.f25963a;
    }

    public int c() {
        float f10 = !Float.isNaN(this.f25964b) ? this.f25964b : 14.0f;
        return (int) (this.f25963a ? Math.ceil(C1950e0.k(f10, f())) : Math.ceil(C1950e0.h(f10)));
    }

    public float d() {
        if (Float.isNaN(this.f25966d)) {
            return Float.NaN;
        }
        return (this.f25963a ? C1950e0.k(this.f25966d, f()) : C1950e0.h(this.f25966d)) / c();
    }

    public float e() {
        if (Float.isNaN(this.f25965c)) {
            return Float.NaN;
        }
        float fK = this.f25963a ? C1950e0.k(this.f25965c, f()) : C1950e0.h(this.f25965c);
        if (Float.isNaN(this.f25968f)) {
            return fK;
        }
        float f10 = this.f25968f;
        return f10 > fK ? f10 : fK;
    }

    public float f() {
        if (Float.isNaN(this.f25967e)) {
            return 0.0f;
        }
        return this.f25967e;
    }

    public float g() {
        return this.f25964b;
    }

    public float h() {
        return this.f25968f;
    }

    public float i() {
        return this.f25966d;
    }

    public float j() {
        return this.f25965c;
    }

    public float k() {
        return this.f25967e;
    }

    public p l() {
        return this.f25969g;
    }

    public void m(boolean z10) {
        this.f25963a = z10;
    }

    public void n(float f10) {
        this.f25964b = f10;
    }

    public void o(float f10) {
        this.f25968f = f10;
    }

    public void p(float f10) {
        this.f25966d = f10;
    }

    public void q(float f10) {
        this.f25965c = f10;
    }

    public void r(float f10) {
        if (f10 == 0.0f || f10 >= 1.0f) {
            this.f25967e = f10;
        } else {
            M4.a.J("ReactNative", "maxFontSizeMultiplier must be NaN, 0, or >= 1");
            this.f25967e = Float.NaN;
        }
    }

    public void s(p pVar) {
        this.f25969g = pVar;
    }

    public String toString() {
        return "TextAttributes {\n  getAllowFontScaling(): " + b() + "\n  getFontSize(): " + g() + "\n  getEffectiveFontSize(): " + c() + "\n  getHeightOfTallestInlineViewOrImage(): " + h() + "\n  getLetterSpacing(): " + i() + "\n  getEffectiveLetterSpacing(): " + d() + "\n  getLineHeight(): " + j() + "\n  getEffectiveLineHeight(): " + e() + "\n  getTextTransform(): " + l() + "\n  getMaxFontSizeMultiplier(): " + k() + "\n  getEffectiveMaxFontSizeMultiplier(): " + f() + "\n}";
    }
}
