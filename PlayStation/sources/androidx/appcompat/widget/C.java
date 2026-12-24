package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.core.view.C1382f0;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: AppCompatTextHelper.java */
/* JADX INFO: loaded from: classes.dex */
class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextView f14359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f0 f14360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f0 f14361c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f0 f14362d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f0 f14363e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private f0 f14364f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private f0 f14365g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private f0 f14366h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final E f14367i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f14368j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f14369k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Typeface f14370l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f14371m;

    /* JADX INFO: compiled from: AppCompatTextHelper.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ TextView f14376q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Typeface f14377u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ int f14378v;

        b(TextView textView, Typeface typeface, int i10) {
            this.f14376q = textView;
            this.f14377u = typeface;
            this.f14378v = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f14376q.setTypeface(this.f14377u, this.f14378v);
        }
    }

    /* JADX INFO: compiled from: AppCompatTextHelper.java */
    static class c {
        static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }

        static void b(TextView textView, LocaleList localeList) {
            textView.setTextLocales(localeList);
        }
    }

    /* JADX INFO: compiled from: AppCompatTextHelper.java */
    static class d {
        static int a(TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }

        static void b(TextView textView, int i10, int i11, int i12, int i13) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
        }

        static void c(TextView textView, int[] iArr, int i10) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i10);
        }

        static boolean d(TextView textView, String str) {
            return textView.setFontVariationSettings(str);
        }
    }

    /* JADX INFO: compiled from: AppCompatTextHelper.java */
    static class e {
        static Typeface a(Typeface typeface, int i10, boolean z10) {
            return Typeface.create(typeface, i10, z10);
        }
    }

    C(TextView textView) {
        this.f14359a = textView;
        this.f14367i = new E(textView);
    }

    private void B(int i10, float f10) {
        this.f14367i.t(i10, f10);
    }

    private void C(Context context, h0 h0Var) {
        String strO;
        this.f14368j = h0Var.k(p067e.j.f31522V2, this.f14368j);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            int iK = h0Var.k(p067e.j.f31534Y2, -1);
            this.f14369k = iK;
            if (iK != -1) {
                this.f14368j &= 2;
            }
        }
        if (!h0Var.s(p067e.j.f31530X2) && !h0Var.s(p067e.j.f31538Z2)) {
            if (h0Var.s(p067e.j.f31518U2)) {
                this.f14371m = false;
                int iK2 = h0Var.k(p067e.j.f31518U2, 1);
                if (iK2 == 1) {
                    this.f14370l = Typeface.SANS_SERIF;
                    return;
                } else if (iK2 == 2) {
                    this.f14370l = Typeface.SERIF;
                    return;
                } else {
                    if (iK2 != 3) {
                        return;
                    }
                    this.f14370l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f14370l = null;
        int i11 = h0Var.s(p067e.j.f31538Z2) ? p067e.j.f31538Z2 : p067e.j.f31530X2;
        int i12 = this.f14369k;
        int i13 = this.f14368j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceJ = h0Var.j(i11, this.f14368j, new a(i12, i13, new WeakReference(this.f14359a)));
                if (typefaceJ != null) {
                    if (i10 < 28 || this.f14369k == -1) {
                        this.f14370l = typefaceJ;
                    } else {
                        this.f14370l = e.a(Typeface.create(typefaceJ, 0), this.f14369k, (this.f14368j & 2) != 0);
                    }
                }
                this.f14371m = this.f14370l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f14370l != null || (strO = h0Var.o(i11)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f14369k == -1) {
            this.f14370l = Typeface.create(strO, this.f14368j);
        } else {
            this.f14370l = e.a(Typeface.create(strO, 0), this.f14369k, (this.f14368j & 2) != 0);
        }
    }

    private void a(Drawable drawable, f0 f0Var) {
        if (drawable == null || f0Var == null) {
            return;
        }
        C1356k.i(drawable, f0Var, this.f14359a.getDrawableState());
    }

    private static f0 d(Context context, C1356k c1356k, int i10) {
        ColorStateList colorStateListF = c1356k.f(context, i10);
        if (colorStateListF == null) {
            return null;
        }
        f0 f0Var = new f0();
        f0Var.f14830d = true;
        f0Var.f14827a = colorStateListF;
        return f0Var;
    }

    private void y(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            Drawable[] compoundDrawablesRelative = this.f14359a.getCompoundDrawablesRelative();
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative[2];
            }
            TextView textView = this.f14359a;
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative2 = this.f14359a.getCompoundDrawablesRelative();
        Drawable drawable7 = compoundDrawablesRelative2[0];
        if (drawable7 != null || compoundDrawablesRelative2[2] != null) {
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative2[1];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative2[3];
            }
            this.f14359a.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, compoundDrawablesRelative2[2], drawable4);
            return;
        }
        Drawable[] compoundDrawables = this.f14359a.getCompoundDrawables();
        TextView textView2 = this.f14359a;
        if (drawable == null) {
            drawable = compoundDrawables[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawables[1];
        }
        if (drawable3 == null) {
            drawable3 = compoundDrawables[2];
        }
        if (drawable4 == null) {
            drawable4 = compoundDrawables[3];
        }
        textView2.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    private void z() {
        f0 f0Var = this.f14366h;
        this.f14360b = f0Var;
        this.f14361c = f0Var;
        this.f14362d = f0Var;
        this.f14363e = f0Var;
        this.f14364f = f0Var;
        this.f14365g = f0Var;
    }

    void A(int i10, float f10) {
        if (o0.f14904c || l()) {
            return;
        }
        B(i10, f10);
    }

    void b() {
        if (this.f14360b != null || this.f14361c != null || this.f14362d != null || this.f14363e != null) {
            Drawable[] compoundDrawables = this.f14359a.getCompoundDrawables();
            a(compoundDrawables[0], this.f14360b);
            a(compoundDrawables[1], this.f14361c);
            a(compoundDrawables[2], this.f14362d);
            a(compoundDrawables[3], this.f14363e);
        }
        if (this.f14364f == null && this.f14365g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = this.f14359a.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f14364f);
        a(compoundDrawablesRelative[2], this.f14365g);
    }

    void c() {
        this.f14367i.a();
    }

    int e() {
        return this.f14367i.f();
    }

    int f() {
        return this.f14367i.g();
    }

    int g() {
        return this.f14367i.h();
    }

    int[] h() {
        return this.f14367i.i();
    }

    int i() {
        return this.f14367i.j();
    }

    ColorStateList j() {
        f0 f0Var = this.f14366h;
        if (f0Var != null) {
            return f0Var.f14827a;
        }
        return null;
    }

    PorterDuff.Mode k() {
        f0 f0Var = this.f14366h;
        if (f0Var != null) {
            return f0Var.f14828b;
        }
        return null;
    }

    boolean l() {
        return this.f14367i.n();
    }

    /* JADX WARN: Code duplicated, block: B:123:0x0293  */
    /* JADX WARN: Code duplicated, block: B:125:0x029a  */
    /* JADX WARN: Code duplicated, block: B:128:0x02a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:130:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:132:? A[RETURN, SYNTHETIC] */
    @SuppressLint({"NewApi"})
    void m(AttributeSet attributeSet, int i10) {
        boolean zA;
        boolean z10;
        String strO;
        String strO2;
        float f10;
        int iA;
        Context context = this.f14359a.getContext();
        C1356k c1356kB = C1356k.b();
        h0 h0VarV = h0.v(context, attributeSet, p067e.j.f31531Y, i10, 0);
        TextView textView = this.f14359a;
        C1382f0.l0(textView, textView.getContext(), p067e.j.f31531Y, attributeSet, h0VarV.r(), i10, 0);
        int iN = h0VarV.n(p067e.j.f31535Z, -1);
        if (h0VarV.s(p067e.j.f31550c0)) {
            this.f14360b = d(context, c1356kB, h0VarV.n(p067e.j.f31550c0, 0));
        }
        if (h0VarV.s(p067e.j.f31540a0)) {
            this.f14361c = d(context, c1356kB, h0VarV.n(p067e.j.f31540a0, 0));
        }
        if (h0VarV.s(p067e.j.f31555d0)) {
            this.f14362d = d(context, c1356kB, h0VarV.n(p067e.j.f31555d0, 0));
        }
        if (h0VarV.s(p067e.j.f31545b0)) {
            this.f14363e = d(context, c1356kB, h0VarV.n(p067e.j.f31545b0, 0));
        }
        if (h0VarV.s(p067e.j.f31560e0)) {
            this.f14364f = d(context, c1356kB, h0VarV.n(p067e.j.f31560e0, 0));
        }
        if (h0VarV.s(p067e.j.f31565f0)) {
            this.f14365g = d(context, c1356kB, h0VarV.n(p067e.j.f31565f0, 0));
        }
        h0VarV.x();
        boolean z11 = this.f14359a.getTransformationMethod() instanceof PasswordTransformationMethod;
        boolean z12 = true;
        if (iN != -1) {
            h0 h0VarT = h0.t(context, iN, p067e.j.f31510S2);
            if (z11 || !h0VarT.s(p067e.j.f31548b3)) {
                zA = false;
                z10 = false;
            } else {
                zA = h0VarT.a(p067e.j.f31548b3, false);
                z10 = true;
            }
            C(context, h0VarT);
            strO = h0VarT.s(p067e.j.f31553c3) ? h0VarT.o(p067e.j.f31553c3) : null;
            strO2 = h0VarT.s(p067e.j.f31543a3) ? h0VarT.o(p067e.j.f31543a3) : null;
            h0VarT.x();
        } else {
            zA = false;
            z10 = false;
            strO = null;
            strO2 = null;
        }
        h0 h0VarV2 = h0.v(context, attributeSet, p067e.j.f31510S2, i10, 0);
        if (z11 || !h0VarV2.s(p067e.j.f31548b3)) {
            z12 = z10;
        } else {
            zA = h0VarV2.a(p067e.j.f31548b3, false);
        }
        int i11 = Build.VERSION.SDK_INT;
        if (h0VarV2.s(p067e.j.f31553c3)) {
            strO = h0VarV2.o(p067e.j.f31553c3);
        }
        if (h0VarV2.s(p067e.j.f31543a3)) {
            strO2 = h0VarV2.o(p067e.j.f31543a3);
        }
        if (i11 >= 28 && h0VarV2.s(p067e.j.f31514T2) && h0VarV2.f(p067e.j.f31514T2, -1) == 0) {
            this.f14359a.setTextSize(0, 0.0f);
        }
        C(context, h0VarV2);
        h0VarV2.x();
        if (!z11 && z12) {
            s(zA);
        }
        Typeface typeface = this.f14370l;
        if (typeface != null) {
            if (this.f14369k == -1) {
                this.f14359a.setTypeface(typeface, this.f14368j);
            } else {
                this.f14359a.setTypeface(typeface);
            }
        }
        if (strO2 != null) {
            d.d(this.f14359a, strO2);
        }
        if (strO != null) {
            c.b(this.f14359a, c.a(strO));
        }
        this.f14367i.o(attributeSet, i10);
        if (o0.f14904c && this.f14367i.j() != 0) {
            int[] iArrI = this.f14367i.i();
            if (iArrI.length > 0) {
                if (d.a(this.f14359a) != -1.0f) {
                    d.b(this.f14359a, this.f14367i.g(), this.f14367i.f(), this.f14367i.h(), 0);
                } else {
                    d.c(this.f14359a, iArrI, 0);
                }
            }
        }
        h0 h0VarU = h0.u(context, attributeSet, p067e.j.f31570g0);
        int iN2 = h0VarU.n(p067e.j.f31610o0, -1);
        Drawable drawableC = iN2 != -1 ? c1356kB.c(context, iN2) : null;
        int iN3 = h0VarU.n(p067e.j.f31635t0, -1);
        Drawable drawableC2 = iN3 != -1 ? c1356kB.c(context, iN3) : null;
        int iN4 = h0VarU.n(p067e.j.f31615p0, -1);
        Drawable drawableC3 = iN4 != -1 ? c1356kB.c(context, iN4) : null;
        int iN5 = h0VarU.n(p067e.j.f31600m0, -1);
        Drawable drawableC4 = iN5 != -1 ? c1356kB.c(context, iN5) : null;
        int iN6 = h0VarU.n(p067e.j.f31620q0, -1);
        Drawable drawableC5 = iN6 != -1 ? c1356kB.c(context, iN6) : null;
        int iN7 = h0VarU.n(p067e.j.f31605n0, -1);
        y(drawableC, drawableC2, drawableC3, drawableC4, drawableC5, iN7 != -1 ? c1356kB.c(context, iN7) : null);
        if (h0VarU.s(p067e.j.f31625r0)) {
            androidx.core.widget.i.g(this.f14359a, h0VarU.c(p067e.j.f31625r0));
        }
        if (h0VarU.s(p067e.j.f31630s0)) {
            androidx.core.widget.i.h(this.f14359a, O.e(h0VarU.k(p067e.j.f31630s0, -1), null));
        }
        int iF = h0VarU.f(p067e.j.f31645v0, -1);
        int iF2 = h0VarU.f(p067e.j.f31650w0, -1);
        if (h0VarU.s(p067e.j.f31655x0)) {
            TypedValue typedValueW = h0VarU.w(p067e.j.f31655x0);
            if (typedValueW == null || typedValueW.type != 5) {
                f10 = h0VarU.f(p067e.j.f31655x0, -1);
            } else {
                iA = p340w0.i.a(typedValueW.data);
                f10 = TypedValue.complexToFloat(typedValueW.data);
            }
            h0VarU.x();
            if (iF != -1) {
                androidx.core.widget.i.j(this.f14359a, iF);
            }
            if (iF2 != -1) {
                androidx.core.widget.i.k(this.f14359a, iF2);
            }
            if (f10 != -1.0f) {
                if (iA == -1) {
                    androidx.core.widget.i.l(this.f14359a, (int) f10);
                } else {
                    androidx.core.widget.i.m(this.f14359a, iA, f10);
                }
            }
        }
        f10 = -1.0f;
        iA = -1;
        h0VarU.x();
        if (iF != -1) {
            androidx.core.widget.i.j(this.f14359a, iF);
        }
        if (iF2 != -1) {
            androidx.core.widget.i.k(this.f14359a, iF2);
        }
        if (f10 != -1.0f) {
            if (iA == -1) {
                androidx.core.widget.i.l(this.f14359a, (int) f10);
            } else {
                androidx.core.widget.i.m(this.f14359a, iA, f10);
            }
        }
    }

    void n(WeakReference<TextView> weakReference, Typeface typeface) {
        if (this.f14371m) {
            this.f14370l = typeface;
            TextView textView = weakReference.get();
            if (textView != null) {
                if (textView.isAttachedToWindow()) {
                    textView.post(new b(textView, typeface, this.f14368j));
                } else {
                    textView.setTypeface(typeface, this.f14368j);
                }
            }
        }
    }

    void o(boolean z10, int i10, int i11, int i12, int i13) {
        if (o0.f14904c) {
            return;
        }
        c();
    }

    void p() {
        b();
    }

    void q(Context context, int i10) {
        String strO;
        h0 h0VarT = h0.t(context, i10, p067e.j.f31510S2);
        if (h0VarT.s(p067e.j.f31548b3)) {
            s(h0VarT.a(p067e.j.f31548b3, false));
        }
        if (h0VarT.s(p067e.j.f31514T2) && h0VarT.f(p067e.j.f31514T2, -1) == 0) {
            this.f14359a.setTextSize(0, 0.0f);
        }
        C(context, h0VarT);
        if (h0VarT.s(p067e.j.f31543a3) && (strO = h0VarT.o(p067e.j.f31543a3)) != null) {
            d.d(this.f14359a, strO);
        }
        h0VarT.x();
        Typeface typeface = this.f14370l;
        if (typeface != null) {
            this.f14359a.setTypeface(typeface, this.f14368j);
        }
    }

    void r(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 30 || inputConnection == null) {
            return;
        }
        A0.a.e(editorInfo, textView.getText());
    }

    void s(boolean z10) {
        this.f14359a.setAllCaps(z10);
    }

    void t(int i10, int i11, int i12, int i13) {
        this.f14367i.p(i10, i11, i12, i13);
    }

    void u(int[] iArr, int i10) {
        this.f14367i.q(iArr, i10);
    }

    void v(int i10) {
        this.f14367i.r(i10);
    }

    void w(ColorStateList colorStateList) {
        if (this.f14366h == null) {
            this.f14366h = new f0();
        }
        f0 f0Var = this.f14366h;
        f0Var.f14827a = colorStateList;
        f0Var.f14830d = colorStateList != null;
        z();
    }

    void x(PorterDuff.Mode mode) {
        if (this.f14366h == null) {
            this.f14366h = new f0();
        }
        f0 f0Var = this.f14366h;
        f0Var.f14828b = mode;
        f0Var.f14829c = mode != null;
        z();
    }

    /* JADX INFO: compiled from: AppCompatTextHelper.java */
    class a extends androidx.core.content.res.h.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f14372a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f14373b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ WeakReference f14374c;

        a(int i10, int i11, WeakReference weakReference) {
            this.f14372a = i10;
            this.f14373b = i11;
            this.f14374c = weakReference;
        }

        @Override // androidx.core.content.res.h.e
        /* JADX INFO: renamed from: i */
        public void g(Typeface typeface) {
            int i10;
            if (Build.VERSION.SDK_INT >= 28 && (i10 = this.f14372a) != -1) {
                typeface = e.a(typeface, i10, (this.f14373b & 2) != 0);
            }
            C.this.n(this.f14374c, typeface);
        }

        @Override // androidx.core.content.res.h.e
        /* JADX INFO: renamed from: h */
        public void f(int i10) {
        }
    }
}
