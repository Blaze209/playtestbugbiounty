package com.google.android.material.chip;

import G8.d;
import J8.g;
import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.core.graphics.c;
import com.google.android.material.internal.o;
import com.google.android.material.internal.r;
import com.google.android.material.internal.u;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import p243p8.l;
import p258q8.h;

/* JADX INFO: compiled from: ChipDrawable.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends g implements Drawable.Callback, o.b {

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private static final int[] f27426c1 = {R.attr.state_enabled};

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private static final ShapeDrawable f27427d1 = new ShapeDrawable(new OvalShape());

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private final Paint f27428A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    private final Paint f27429B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    private final Paint.FontMetrics f27430C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    private final RectF f27431D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    private final PointF f27432E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    private final Path f27433F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    private final o f27434G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    private int f27435H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    private int f27436I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    private int f27437J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    private int f27438K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    private int f27439L0;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    private int f27440M0;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    private boolean f27441N0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    private int f27442O0;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    private int f27443P0;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    private ColorFilter f27444Q0;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    private PorterDuffColorFilter f27445R0;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private ColorStateList f27446S;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    private ColorStateList f27447S0;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private ColorStateList f27448T;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    private PorterDuff.Mode f27449T0;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private float f27450U;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    private int[] f27451U0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private float f27452V;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    private boolean f27453V0;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private ColorStateList f27454W;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    private ColorStateList f27455W0;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private float f27456X;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    private WeakReference<InterfaceC0328a> f27457X0;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private ColorStateList f27458Y;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    private TextUtils.TruncateAt f27459Y0;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private CharSequence f27460Z;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    private boolean f27461Z0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private boolean f27462a0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private int f27463a1;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private Drawable f27464b0;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private boolean f27465b1;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private ColorStateList f27466c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private float f27467d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private boolean f27468e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private boolean f27469f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private Drawable f27470g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private Drawable f27471h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private ColorStateList f27472i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private float f27473j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private CharSequence f27474k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private boolean f27475l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private boolean f27476m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private Drawable f27477n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private ColorStateList f27478o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private h f27479p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private h f27480q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private float f27481r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private float f27482s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private float f27483t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private float f27484u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private float f27485v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private float f27486w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private float f27487x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private float f27488y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private final Context f27489z0;

    /* JADX INFO: renamed from: com.google.android.material.chip.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ChipDrawable.java */
    public interface InterfaceC0328a {
        void a();
    }

    private a(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f27452V = -1.0f;
        this.f27428A0 = new Paint(1);
        this.f27430C0 = new Paint.FontMetrics();
        this.f27431D0 = new RectF();
        this.f27432E0 = new PointF();
        this.f27433F0 = new Path();
        this.f27443P0 = 255;
        this.f27449T0 = PorterDuff.Mode.SRC_IN;
        this.f27457X0 = new WeakReference<>(null);
        O(context);
        this.f27489z0 = context;
        o oVar = new o(this);
        this.f27434G0 = oVar;
        this.f27460Z = "";
        oVar.g().density = context.getResources().getDisplayMetrics().density;
        this.f27429B0 = null;
        int[] iArr = f27426c1;
        setState(iArr);
        l2(iArr);
        this.f27461Z0 = true;
        if (H8.b.f3523a) {
            f27427d1.setTint(-1);
        }
    }

    private void A0(Canvas canvas, Rect rect) {
        if (this.f27465b1) {
            return;
        }
        this.f27428A0.setColor(this.f27435H0);
        this.f27428A0.setStyle(Paint.Style.FILL);
        this.f27431D0.set(rect);
        canvas.drawRoundRect(this.f27431D0, I0(), I0(), this.f27428A0);
    }

    private void B0(Canvas canvas, Rect rect) {
        if (P2()) {
            o0(rect, this.f27431D0);
            RectF rectF = this.f27431D0;
            float f10 = rectF.left;
            float f11 = rectF.top;
            canvas.translate(f10, f11);
            this.f27470g0.setBounds(0, 0, (int) this.f27431D0.width(), (int) this.f27431D0.height());
            if (H8.b.f3523a) {
                this.f27471h0.setBounds(this.f27470g0.getBounds());
                this.f27471h0.jumpToCurrentState();
                this.f27471h0.draw(canvas);
            } else {
                this.f27470g0.draw(canvas);
            }
            canvas.translate(-f10, -f11);
        }
    }

    private void C0(Canvas canvas, Rect rect) {
        this.f27428A0.setColor(this.f27439L0);
        this.f27428A0.setStyle(Paint.Style.FILL);
        this.f27431D0.set(rect);
        if (!this.f27465b1) {
            canvas.drawRoundRect(this.f27431D0, I0(), I0(), this.f27428A0);
        } else {
            h(new RectF(rect), this.f27433F0);
            super.q(canvas, this.f27428A0, this.f27433F0, s());
        }
    }

    private void D0(Canvas canvas, Rect rect) {
        Paint paint = this.f27429B0;
        if (paint != null) {
            paint.setColor(c.k(-16777216, 127));
            canvas.drawRect(rect, this.f27429B0);
            if (O2() || N2()) {
                l0(rect, this.f27431D0);
                canvas.drawRect(this.f27431D0, this.f27429B0);
            }
            if (this.f27460Z != null) {
                canvas.drawLine(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), this.f27429B0);
            }
            if (P2()) {
                o0(rect, this.f27431D0);
                canvas.drawRect(this.f27431D0, this.f27429B0);
            }
            this.f27429B0.setColor(c.k(-65536, 127));
            n0(rect, this.f27431D0);
            canvas.drawRect(this.f27431D0, this.f27429B0);
            this.f27429B0.setColor(c.k(-16711936, 127));
            p0(rect, this.f27431D0);
            canvas.drawRect(this.f27431D0, this.f27429B0);
        }
    }

    private void E0(Canvas canvas, Rect rect) {
        if (this.f27460Z != null) {
            Paint.Align alignT0 = t0(rect, this.f27432E0);
            r0(rect, this.f27431D0);
            if (this.f27434G0.e() != null) {
                this.f27434G0.g().drawableState = getState();
                this.f27434G0.n(this.f27489z0);
            }
            this.f27434G0.g().setTextAlign(alignT0);
            int iSave = 0;
            boolean z10 = Math.round(this.f27434G0.h(h1().toString())) > Math.round(this.f27431D0.width());
            if (z10) {
                iSave = canvas.save();
                canvas.clipRect(this.f27431D0);
            }
            CharSequence charSequenceEllipsize = this.f27460Z;
            if (z10 && this.f27459Y0 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.f27434G0.g(), this.f27431D0.width(), this.f27459Y0);
            }
            CharSequence charSequence = charSequenceEllipsize;
            int length = charSequence.length();
            PointF pointF = this.f27432E0;
            canvas.drawText(charSequence, 0, length, pointF.x, pointF.y, this.f27434G0.g());
            if (z10) {
                canvas.restoreToCount(iSave);
            }
        }
    }

    private boolean N2() {
        return this.f27476m0 && this.f27477n0 != null && this.f27441N0;
    }

    private boolean O2() {
        return this.f27462a0 && this.f27464b0 != null;
    }

    private boolean P2() {
        return this.f27469f0 && this.f27470g0 != null;
    }

    private void Q2(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    private void R2() {
        this.f27455W0 = this.f27453V0 ? H8.b.d(this.f27458Y) : null;
    }

    @TargetApi(21)
    private void S2() {
        this.f27471h0 = new RippleDrawable(H8.b.d(f1()), this.f27470g0, f27427d1);
    }

    private float Z0() {
        Drawable drawable = this.f27441N0 ? this.f27477n0 : this.f27464b0;
        float fCeil = this.f27467d0;
        if (fCeil <= 0.0f && drawable != null) {
            fCeil = (float) Math.ceil(u.c(this.f27489z0, 24));
            if (drawable.getIntrinsicHeight() <= fCeil) {
                return drawable.getIntrinsicHeight();
            }
        }
        return fCeil;
    }

    private float a1() {
        Drawable drawable = this.f27441N0 ? this.f27477n0 : this.f27464b0;
        float f10 = this.f27467d0;
        return (f10 > 0.0f || drawable == null) ? f10 : drawable.getIntrinsicWidth();
    }

    private void b2(ColorStateList colorStateList) {
        if (this.f27446S != colorStateList) {
            this.f27446S = colorStateList;
            onStateChange(getState());
        }
    }

    private void k0(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        androidx.core.graphics.drawable.a.m(drawable, androidx.core.graphics.drawable.a.f(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.f27470g0) {
            if (drawable.isStateful()) {
                drawable.setState(W0());
            }
            androidx.core.graphics.drawable.a.o(drawable, this.f27472i0);
            return;
        }
        Drawable drawable2 = this.f27464b0;
        if (drawable == drawable2 && this.f27468e0) {
            androidx.core.graphics.drawable.a.o(drawable2, this.f27466c0);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    private void l0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (O2() || N2()) {
            float f10 = this.f27481r0 + this.f27482s0;
            float fA1 = a1();
            if (androidx.core.graphics.drawable.a.f(this) == 0) {
                float f11 = rect.left + f10;
                rectF.left = f11;
                rectF.right = f11 + fA1;
            } else {
                float f12 = rect.right - f10;
                rectF.right = f12;
                rectF.left = f12 - fA1;
            }
            float fZ0 = Z0();
            float fExactCenterY = rect.exactCenterY() - (fZ0 / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fZ0;
        }
    }

    private ColorFilter l1() {
        ColorFilter colorFilter = this.f27444Q0;
        return colorFilter != null ? colorFilter : this.f27445R0;
    }

    private void n0(Rect rect, RectF rectF) {
        rectF.set(rect);
        if (P2()) {
            float f10 = this.f27488y0 + this.f27487x0 + this.f27473j0 + this.f27486w0 + this.f27485v0;
            if (androidx.core.graphics.drawable.a.f(this) == 0) {
                rectF.right = rect.right - f10;
            } else {
                rectF.left = rect.left + f10;
            }
        }
    }

    private static boolean n1(int[] iArr, int i10) {
        if (iArr == null) {
            return false;
        }
        for (int i11 : iArr) {
            if (i11 == i10) {
                return true;
            }
        }
        return false;
    }

    private void o0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (P2()) {
            float f10 = this.f27488y0 + this.f27487x0;
            if (androidx.core.graphics.drawable.a.f(this) == 0) {
                float f11 = rect.right - f10;
                rectF.right = f11;
                rectF.left = f11 - this.f27473j0;
            } else {
                float f12 = rect.left + f10;
                rectF.left = f12;
                rectF.right = f12 + this.f27473j0;
            }
            float fExactCenterY = rect.exactCenterY();
            float f13 = this.f27473j0;
            float f14 = fExactCenterY - (f13 / 2.0f);
            rectF.top = f14;
            rectF.bottom = f14 + f13;
        }
    }

    private void p0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (P2()) {
            float f10 = this.f27488y0 + this.f27487x0 + this.f27473j0 + this.f27486w0 + this.f27485v0;
            if (androidx.core.graphics.drawable.a.f(this) == 0) {
                float f11 = rect.right;
                rectF.right = f11;
                rectF.left = f11 - f10;
            } else {
                int i10 = rect.left;
                rectF.left = i10;
                rectF.right = i10 + f10;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    private void r0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (this.f27460Z != null) {
            float fM0 = this.f27481r0 + m0() + this.f27484u0;
            float fQ0 = this.f27488y0 + q0() + this.f27485v0;
            if (androidx.core.graphics.drawable.a.f(this) == 0) {
                rectF.left = rect.left + fM0;
                rectF.right = rect.right - fQ0;
            } else {
                rectF.left = rect.left + fQ0;
                rectF.right = rect.right - fM0;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    private static boolean r1(d dVar) {
        return (dVar == null || dVar.i() == null || !dVar.i().isStateful()) ? false : true;
    }

    private float s0() {
        this.f27434G0.g().getFontMetrics(this.f27430C0);
        Paint.FontMetrics fontMetrics = this.f27430C0;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    private static boolean s1(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    private static boolean t1(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    private boolean u0() {
        return this.f27476m0 && this.f27477n0 != null && this.f27475l0;
    }

    private void u1(AttributeSet attributeSet, int i10, int i11) {
        TypedArray typedArrayI = r.i(this.f27489z0, attributeSet, l.f42914R0, i10, i11, new int[0]);
        this.f27465b1 = typedArrayI.hasValue(l.f42780C1);
        b2(G8.c.a(this.f27489z0, typedArrayI, l.f43136p1));
        F1(G8.c.a(this.f27489z0, typedArrayI, l.f43016c1));
        T1(typedArrayI.getDimension(l.f43091k1, 0.0f));
        if (typedArrayI.hasValue(l.f43026d1)) {
            H1(typedArrayI.getDimension(l.f43026d1, 0.0f));
        }
        X1(G8.c.a(this.f27489z0, typedArrayI, l.f43118n1));
        Z1(typedArrayI.getDimension(l.f43127o1, 0.0f));
        y2(G8.c.a(this.f27489z0, typedArrayI, l.f42771B1));
        D2(typedArrayI.getText(l.f42959W0));
        d dVarH = G8.c.h(this.f27489z0, typedArrayI, l.f42923S0);
        dVarH.l(typedArrayI.getDimension(l.f42932T0, dVarH.j()));
        E2(dVarH);
        int i12 = typedArrayI.getInt(l.f42941U0, 0);
        if (i12 == 1) {
            q2(TextUtils.TruncateAt.START);
        } else if (i12 == 2) {
            q2(TextUtils.TruncateAt.MIDDLE);
        } else if (i12 == 3) {
            q2(TextUtils.TruncateAt.END);
        }
        S1(typedArrayI.getBoolean(l.f43082j1, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            S1(typedArrayI.getBoolean(l.f43055g1, false));
        }
        L1(G8.c.e(this.f27489z0, typedArrayI, l.f43046f1));
        if (typedArrayI.hasValue(l.f43073i1)) {
            P1(G8.c.a(this.f27489z0, typedArrayI, l.f43073i1));
        }
        N1(typedArrayI.getDimension(l.f43064h1, -1.0f));
        o2(typedArrayI.getBoolean(l.f43199w1, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            o2(typedArrayI.getBoolean(l.f43154r1, false));
        }
        c2(G8.c.e(this.f27489z0, typedArrayI, l.f43145q1));
        m2(G8.c.a(this.f27489z0, typedArrayI, l.f43190v1));
        h2(typedArrayI.getDimension(l.f43172t1, 0.0f));
        x1(typedArrayI.getBoolean(l.f42968X0, false));
        E1(typedArrayI.getBoolean(l.f43006b1, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            E1(typedArrayI.getBoolean(l.f42986Z0, false));
        }
        z1(G8.c.e(this.f27489z0, typedArrayI, l.f42977Y0));
        if (typedArrayI.hasValue(l.f42996a1)) {
            B1(G8.c.a(this.f27489z0, typedArrayI, l.f42996a1));
        }
        B2(h.b(this.f27489z0, typedArrayI, l.f42789D1));
        r2(h.b(this.f27489z0, typedArrayI, l.f43217y1));
        V1(typedArrayI.getDimension(l.f43109m1, 0.0f));
        v2(typedArrayI.getDimension(l.f42762A1, 0.0f));
        t2(typedArrayI.getDimension(l.f43226z1, 0.0f));
        J2(typedArrayI.getDimension(l.f42807F1, 0.0f));
        G2(typedArrayI.getDimension(l.f42798E1, 0.0f));
        j2(typedArrayI.getDimension(l.f43181u1, 0.0f));
        e2(typedArrayI.getDimension(l.f43163s1, 0.0f));
        J1(typedArrayI.getDimension(l.f43036e1, 0.0f));
        x2(typedArrayI.getDimensionPixelSize(l.f42950V0, Integer.MAX_VALUE));
        typedArrayI.recycle();
    }

    public static a v0(Context context, AttributeSet attributeSet, int i10, int i11) {
        a aVar = new a(context, attributeSet, i10, i11);
        aVar.u1(attributeSet, i10, i11);
        return aVar;
    }

    private void w0(Canvas canvas, Rect rect) {
        if (N2()) {
            l0(rect, this.f27431D0);
            RectF rectF = this.f27431D0;
            float f10 = rectF.left;
            float f11 = rectF.top;
            canvas.translate(f10, f11);
            this.f27477n0.setBounds(0, 0, (int) this.f27431D0.width(), (int) this.f27431D0.height());
            this.f27477n0.draw(canvas);
            canvas.translate(-f10, -f11);
        }
    }

    private boolean w1(int[] iArr, int[] iArr2) {
        boolean z10;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList = this.f27446S;
        int iL = l(colorStateList != null ? colorStateList.getColorForState(iArr, this.f27435H0) : 0);
        boolean state = true;
        if (this.f27435H0 != iL) {
            this.f27435H0 = iL;
            zOnStateChange = true;
        }
        ColorStateList colorStateList2 = this.f27448T;
        int iL2 = l(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.f27436I0) : 0);
        if (this.f27436I0 != iL2) {
            this.f27436I0 = iL2;
            zOnStateChange = true;
        }
        int i10 = p393z8.a.i(iL, iL2);
        if ((this.f27437J0 != i10) | (v() == null)) {
            this.f27437J0 = i10;
            Z(ColorStateList.valueOf(i10));
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.f27454W;
        int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.f27438K0) : 0;
        if (this.f27438K0 != colorForState) {
            this.f27438K0 = colorForState;
            zOnStateChange = true;
        }
        int colorForState2 = (this.f27455W0 == null || !H8.b.e(iArr)) ? 0 : this.f27455W0.getColorForState(iArr, this.f27439L0);
        if (this.f27439L0 != colorForState2) {
            this.f27439L0 = colorForState2;
            if (this.f27453V0) {
                zOnStateChange = true;
            }
        }
        int colorForState3 = (this.f27434G0.e() == null || this.f27434G0.e().i() == null) ? 0 : this.f27434G0.e().i().getColorForState(iArr, this.f27440M0);
        if (this.f27440M0 != colorForState3) {
            this.f27440M0 = colorForState3;
            zOnStateChange = true;
        }
        boolean z11 = n1(getState(), R.attr.state_checked) && this.f27475l0;
        if (this.f27441N0 == z11 || this.f27477n0 == null) {
            z10 = false;
        } else {
            float fM0 = m0();
            this.f27441N0 = z11;
            if (fM0 != m0()) {
                zOnStateChange = true;
                z10 = true;
            } else {
                z10 = false;
                zOnStateChange = true;
            }
        }
        ColorStateList colorStateList4 = this.f27447S0;
        int colorForState4 = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.f27442O0) : 0;
        if (this.f27442O0 != colorForState4) {
            this.f27442O0 = colorForState4;
            this.f27445R0 = com.google.android.material.drawable.d.k(this, this.f27447S0, this.f27449T0);
        } else {
            state = zOnStateChange;
        }
        if (t1(this.f27464b0)) {
            state |= this.f27464b0.setState(iArr);
        }
        if (t1(this.f27477n0)) {
            state |= this.f27477n0.setState(iArr);
        }
        if (t1(this.f27470g0)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.f27470g0.setState(iArr3);
        }
        if (H8.b.f3523a && t1(this.f27471h0)) {
            state |= this.f27471h0.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z10) {
            v1();
        }
        return state;
    }

    private void x0(Canvas canvas, Rect rect) {
        if (this.f27465b1) {
            return;
        }
        this.f27428A0.setColor(this.f27436I0);
        this.f27428A0.setStyle(Paint.Style.FILL);
        this.f27428A0.setColorFilter(l1());
        this.f27431D0.set(rect);
        canvas.drawRoundRect(this.f27431D0, I0(), I0(), this.f27428A0);
    }

    private void y0(Canvas canvas, Rect rect) {
        if (O2()) {
            l0(rect, this.f27431D0);
            RectF rectF = this.f27431D0;
            float f10 = rectF.left;
            float f11 = rectF.top;
            canvas.translate(f10, f11);
            this.f27464b0.setBounds(0, 0, (int) this.f27431D0.width(), (int) this.f27431D0.height());
            this.f27464b0.draw(canvas);
            canvas.translate(-f10, -f11);
        }
    }

    private void z0(Canvas canvas, Rect rect) {
        if (this.f27456X <= 0.0f || this.f27465b1) {
            return;
        }
        this.f27428A0.setColor(this.f27438K0);
        this.f27428A0.setStyle(Paint.Style.STROKE);
        if (!this.f27465b1) {
            this.f27428A0.setColorFilter(l1());
        }
        RectF rectF = this.f27431D0;
        float f10 = rect.left;
        float f11 = this.f27456X;
        rectF.set(f10 + (f11 / 2.0f), rect.top + (f11 / 2.0f), rect.right - (f11 / 2.0f), rect.bottom - (f11 / 2.0f));
        float f12 = this.f27452V - (this.f27456X / 2.0f);
        canvas.drawRoundRect(this.f27431D0, f12, f12, this.f27428A0);
    }

    public void A1(int i10) {
        z1(p083f.a.b(this.f27489z0, i10));
    }

    void A2(boolean z10) {
        this.f27461Z0 = z10;
    }

    public void B1(ColorStateList colorStateList) {
        if (this.f27478o0 != colorStateList) {
            this.f27478o0 = colorStateList;
            if (u0()) {
                androidx.core.graphics.drawable.a.o(this.f27477n0, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void B2(h hVar) {
        this.f27479p0 = hVar;
    }

    public void C1(int i10) {
        B1(p083f.a.a(this.f27489z0, i10));
    }

    public void C2(int i10) {
        B2(h.c(this.f27489z0, i10));
    }

    public void D1(int i10) {
        E1(this.f27489z0.getResources().getBoolean(i10));
    }

    public void D2(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (TextUtils.equals(this.f27460Z, charSequence)) {
            return;
        }
        this.f27460Z = charSequence;
        this.f27434G0.m(true);
        invalidateSelf();
        v1();
    }

    public void E1(boolean z10) {
        if (this.f27476m0 != z10) {
            boolean zN2 = N2();
            this.f27476m0 = z10;
            boolean zN3 = N2();
            if (zN2 != zN3) {
                if (zN3) {
                    k0(this.f27477n0);
                } else {
                    Q2(this.f27477n0);
                }
                invalidateSelf();
                v1();
            }
        }
    }

    public void E2(d dVar) {
        this.f27434G0.k(dVar, this.f27489z0);
    }

    public Drawable F0() {
        return this.f27477n0;
    }

    public void F1(ColorStateList colorStateList) {
        if (this.f27448T != colorStateList) {
            this.f27448T = colorStateList;
            onStateChange(getState());
        }
    }

    public void F2(int i10) {
        E2(new d(this.f27489z0, i10));
    }

    public ColorStateList G0() {
        return this.f27478o0;
    }

    public void G1(int i10) {
        F1(p083f.a.a(this.f27489z0, i10));
    }

    public void G2(float f10) {
        if (this.f27485v0 != f10) {
            this.f27485v0 = f10;
            invalidateSelf();
            v1();
        }
    }

    public ColorStateList H0() {
        return this.f27448T;
    }

    @Deprecated
    public void H1(float f10) {
        if (this.f27452V != f10) {
            this.f27452V = f10;
            setShapeAppearanceModel(C().w(f10));
        }
    }

    public void H2(int i10) {
        G2(this.f27489z0.getResources().getDimension(i10));
    }

    public float I0() {
        return this.f27465b1 ? H() : this.f27452V;
    }

    @Deprecated
    public void I1(int i10) {
        H1(this.f27489z0.getResources().getDimension(i10));
    }

    public void I2(float f10) {
        d dVarI1 = i1();
        if (dVarI1 != null) {
            dVarI1.l(f10);
            this.f27434G0.g().setTextSize(f10);
            a();
        }
    }

    public float J0() {
        return this.f27488y0;
    }

    public void J1(float f10) {
        if (this.f27488y0 != f10) {
            this.f27488y0 = f10;
            invalidateSelf();
            v1();
        }
    }

    public void J2(float f10) {
        if (this.f27484u0 != f10) {
            this.f27484u0 = f10;
            invalidateSelf();
            v1();
        }
    }

    public Drawable K0() {
        Drawable drawable = this.f27464b0;
        if (drawable != null) {
            return androidx.core.graphics.drawable.a.q(drawable);
        }
        return null;
    }

    public void K1(int i10) {
        J1(this.f27489z0.getResources().getDimension(i10));
    }

    public void K2(int i10) {
        J2(this.f27489z0.getResources().getDimension(i10));
    }

    public float L0() {
        return this.f27467d0;
    }

    public void L1(Drawable drawable) {
        Drawable drawableK0 = K0();
        if (drawableK0 != drawable) {
            float fM0 = m0();
            this.f27464b0 = drawable != null ? androidx.core.graphics.drawable.a.r(drawable).mutate() : null;
            float fM1 = m0();
            Q2(drawableK0);
            if (O2()) {
                k0(this.f27464b0);
            }
            invalidateSelf();
            if (fM0 != fM1) {
                v1();
            }
        }
    }

    public void L2(boolean z10) {
        if (this.f27453V0 != z10) {
            this.f27453V0 = z10;
            R2();
            onStateChange(getState());
        }
    }

    public ColorStateList M0() {
        return this.f27466c0;
    }

    public void M1(int i10) {
        L1(p083f.a.b(this.f27489z0, i10));
    }

    boolean M2() {
        return this.f27461Z0;
    }

    public float N0() {
        return this.f27450U;
    }

    public void N1(float f10) {
        if (this.f27467d0 != f10) {
            float fM0 = m0();
            this.f27467d0 = f10;
            float fM1 = m0();
            invalidateSelf();
            if (fM0 != fM1) {
                v1();
            }
        }
    }

    public float O0() {
        return this.f27481r0;
    }

    public void O1(int i10) {
        N1(this.f27489z0.getResources().getDimension(i10));
    }

    public ColorStateList P0() {
        return this.f27454W;
    }

    public void P1(ColorStateList colorStateList) {
        this.f27468e0 = true;
        if (this.f27466c0 != colorStateList) {
            this.f27466c0 = colorStateList;
            if (O2()) {
                androidx.core.graphics.drawable.a.o(this.f27464b0, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public float Q0() {
        return this.f27456X;
    }

    public void Q1(int i10) {
        P1(p083f.a.a(this.f27489z0, i10));
    }

    public Drawable R0() {
        Drawable drawable = this.f27470g0;
        if (drawable != null) {
            return androidx.core.graphics.drawable.a.q(drawable);
        }
        return null;
    }

    public void R1(int i10) {
        S1(this.f27489z0.getResources().getBoolean(i10));
    }

    public CharSequence S0() {
        return this.f27474k0;
    }

    public void S1(boolean z10) {
        if (this.f27462a0 != z10) {
            boolean zO2 = O2();
            this.f27462a0 = z10;
            boolean zO3 = O2();
            if (zO2 != zO3) {
                if (zO3) {
                    k0(this.f27464b0);
                } else {
                    Q2(this.f27464b0);
                }
                invalidateSelf();
                v1();
            }
        }
    }

    public float T0() {
        return this.f27487x0;
    }

    public void T1(float f10) {
        if (this.f27450U != f10) {
            this.f27450U = f10;
            invalidateSelf();
            v1();
        }
    }

    public float U0() {
        return this.f27473j0;
    }

    public void U1(int i10) {
        T1(this.f27489z0.getResources().getDimension(i10));
    }

    public float V0() {
        return this.f27486w0;
    }

    public void V1(float f10) {
        if (this.f27481r0 != f10) {
            this.f27481r0 = f10;
            invalidateSelf();
            v1();
        }
    }

    public int[] W0() {
        return this.f27451U0;
    }

    public void W1(int i10) {
        V1(this.f27489z0.getResources().getDimension(i10));
    }

    public ColorStateList X0() {
        return this.f27472i0;
    }

    public void X1(ColorStateList colorStateList) {
        if (this.f27454W != colorStateList) {
            this.f27454W = colorStateList;
            if (this.f27465b1) {
                f0(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void Y0(RectF rectF) {
        p0(getBounds(), rectF);
    }

    public void Y1(int i10) {
        X1(p083f.a.a(this.f27489z0, i10));
    }

    public void Z1(float f10) {
        if (this.f27456X != f10) {
            this.f27456X = f10;
            this.f27428A0.setStrokeWidth(f10);
            if (this.f27465b1) {
                super.g0(f10);
            }
            invalidateSelf();
        }
    }

    @Override // com.google.android.material.internal.o.b
    public void a() {
        v1();
        invalidateSelf();
    }

    public void a2(int i10) {
        Z1(this.f27489z0.getResources().getDimension(i10));
    }

    public TextUtils.TruncateAt b1() {
        return this.f27459Y0;
    }

    public h c1() {
        return this.f27480q0;
    }

    public void c2(Drawable drawable) {
        Drawable drawableR0 = R0();
        if (drawableR0 != drawable) {
            float fQ0 = q0();
            this.f27470g0 = drawable != null ? androidx.core.graphics.drawable.a.r(drawable).mutate() : null;
            if (H8.b.f3523a) {
                S2();
            }
            float fQ1 = q0();
            Q2(drawableR0);
            if (P2()) {
                k0(this.f27470g0);
            }
            invalidateSelf();
            if (fQ0 != fQ1) {
                v1();
            }
        }
    }

    public float d1() {
        return this.f27483t0;
    }

    public void d2(CharSequence charSequence) {
        if (this.f27474k0 != charSequence) {
            this.f27474k0 = androidx.core.text.a.c().h(charSequence);
            invalidateSelf();
        }
    }

    @Override // J8.g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        if (bounds.isEmpty() || getAlpha() == 0) {
            return;
        }
        int i10 = this.f27443P0;
        int iA = i10 < 255 ? p303t8.a.a(canvas, bounds.left, bounds.top, bounds.right, bounds.bottom, i10) : 0;
        A0(canvas, bounds);
        x0(canvas, bounds);
        if (this.f27465b1) {
            super.draw(canvas);
        }
        z0(canvas, bounds);
        C0(canvas, bounds);
        y0(canvas, bounds);
        w0(canvas, bounds);
        if (this.f27461Z0) {
            E0(canvas, bounds);
        }
        B0(canvas, bounds);
        D0(canvas, bounds);
        if (this.f27443P0 < 255) {
            canvas.restoreToCount(iA);
        }
    }

    public float e1() {
        return this.f27482s0;
    }

    public void e2(float f10) {
        if (this.f27487x0 != f10) {
            this.f27487x0 = f10;
            invalidateSelf();
            if (P2()) {
                v1();
            }
        }
    }

    public ColorStateList f1() {
        return this.f27458Y;
    }

    public void f2(int i10) {
        e2(this.f27489z0.getResources().getDimension(i10));
    }

    public h g1() {
        return this.f27479p0;
    }

    public void g2(int i10) {
        c2(p083f.a.b(this.f27489z0, i10));
    }

    @Override // J8.g, android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f27443P0;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f27444Q0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.f27450U;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.f27481r0 + m0() + this.f27484u0 + this.f27434G0.h(h1().toString()) + this.f27485v0 + q0() + this.f27488y0), this.f27463a1);
    }

    @Override // J8.g, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // J8.g, android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        if (this.f27465b1) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.f27452V);
        } else {
            outline.setRoundRect(bounds, this.f27452V);
        }
        outline.setAlpha(getAlpha() / 255.0f);
    }

    public CharSequence h1() {
        return this.f27460Z;
    }

    public void h2(float f10) {
        if (this.f27473j0 != f10) {
            this.f27473j0 = f10;
            invalidateSelf();
            if (P2()) {
                v1();
            }
        }
    }

    public d i1() {
        return this.f27434G0.e();
    }

    public void i2(int i10) {
        h2(this.f27489z0.getResources().getDimension(i10));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // J8.g, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return s1(this.f27446S) || s1(this.f27448T) || s1(this.f27454W) || (this.f27453V0 && s1(this.f27455W0)) || r1(this.f27434G0.e()) || u0() || t1(this.f27464b0) || t1(this.f27477n0) || s1(this.f27447S0);
    }

    public float j1() {
        return this.f27485v0;
    }

    public void j2(float f10) {
        if (this.f27486w0 != f10) {
            this.f27486w0 = f10;
            invalidateSelf();
            if (P2()) {
                v1();
            }
        }
    }

    public float k1() {
        return this.f27484u0;
    }

    public void k2(int i10) {
        j2(this.f27489z0.getResources().getDimension(i10));
    }

    public boolean l2(int[] iArr) {
        if (Arrays.equals(this.f27451U0, iArr)) {
            return false;
        }
        this.f27451U0 = iArr;
        if (P2()) {
            return w1(getState(), iArr);
        }
        return false;
    }

    float m0() {
        if (O2() || N2()) {
            return this.f27482s0 + a1() + this.f27483t0;
        }
        return 0.0f;
    }

    public boolean m1() {
        return this.f27453V0;
    }

    public void m2(ColorStateList colorStateList) {
        if (this.f27472i0 != colorStateList) {
            this.f27472i0 = colorStateList;
            if (P2()) {
                androidx.core.graphics.drawable.a.o(this.f27470g0, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void n2(int i10) {
        m2(p083f.a.a(this.f27489z0, i10));
    }

    public boolean o1() {
        return this.f27475l0;
    }

    public void o2(boolean z10) {
        if (this.f27469f0 != z10) {
            boolean zP2 = P2();
            this.f27469f0 = z10;
            boolean zP3 = P2();
            if (zP2 != zP3) {
                if (zP3) {
                    k0(this.f27470g0);
                } else {
                    Q2(this.f27470g0);
                }
                invalidateSelf();
                v1();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i10) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i10);
        if (O2()) {
            zOnLayoutDirectionChanged |= androidx.core.graphics.drawable.a.m(this.f27464b0, i10);
        }
        if (N2()) {
            zOnLayoutDirectionChanged |= androidx.core.graphics.drawable.a.m(this.f27477n0, i10);
        }
        if (P2()) {
            zOnLayoutDirectionChanged |= androidx.core.graphics.drawable.a.m(this.f27470g0, i10);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i10) {
        boolean zOnLevelChange = super.onLevelChange(i10);
        if (O2()) {
            zOnLevelChange |= this.f27464b0.setLevel(i10);
        }
        if (N2()) {
            zOnLevelChange |= this.f27477n0.setLevel(i10);
        }
        if (P2()) {
            zOnLevelChange |= this.f27470g0.setLevel(i10);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // J8.g, android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        if (this.f27465b1) {
            super.onStateChange(iArr);
        }
        return w1(iArr, W0());
    }

    public boolean p1() {
        return t1(this.f27470g0);
    }

    public void p2(InterfaceC0328a interfaceC0328a) {
        this.f27457X0 = new WeakReference<>(interfaceC0328a);
    }

    float q0() {
        if (P2()) {
            return this.f27486w0 + this.f27473j0 + this.f27487x0;
        }
        return 0.0f;
    }

    public boolean q1() {
        return this.f27469f0;
    }

    public void q2(TextUtils.TruncateAt truncateAt) {
        this.f27459Y0 = truncateAt;
    }

    public void r2(h hVar) {
        this.f27480q0 = hVar;
    }

    public void s2(int i10) {
        r2(h.c(this.f27489z0, i10));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j10);
        }
    }

    @Override // J8.g, android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (this.f27443P0 != i10) {
            this.f27443P0 = i10;
            invalidateSelf();
        }
    }

    @Override // J8.g, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f27444Q0 != colorFilter) {
            this.f27444Q0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // J8.g, android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        if (this.f27447S0 != colorStateList) {
            this.f27447S0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // J8.g, android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.f27449T0 != mode) {
            this.f27449T0 = mode;
            this.f27445R0 = com.google.android.material.drawable.d.k(this, this.f27447S0, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        boolean visible = super.setVisible(z10, z11);
        if (O2()) {
            visible |= this.f27464b0.setVisible(z10, z11);
        }
        if (N2()) {
            visible |= this.f27477n0.setVisible(z10, z11);
        }
        if (P2()) {
            visible |= this.f27470g0.setVisible(z10, z11);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    Paint.Align t0(Rect rect, PointF pointF) {
        pointF.set(0.0f, 0.0f);
        Paint.Align align = Paint.Align.LEFT;
        if (this.f27460Z != null) {
            float fM0 = this.f27481r0 + m0() + this.f27484u0;
            if (androidx.core.graphics.drawable.a.f(this) == 0) {
                pointF.x = rect.left + fM0;
            } else {
                pointF.x = rect.right - fM0;
                align = Paint.Align.RIGHT;
            }
            pointF.y = rect.centerY() - s0();
        }
        return align;
    }

    public void t2(float f10) {
        if (this.f27483t0 != f10) {
            float fM0 = m0();
            this.f27483t0 = f10;
            float fM1 = m0();
            invalidateSelf();
            if (fM0 != fM1) {
                v1();
            }
        }
    }

    public void u2(int i10) {
        t2(this.f27489z0.getResources().getDimension(i10));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    protected void v1() {
        InterfaceC0328a interfaceC0328a = this.f27457X0.get();
        if (interfaceC0328a != null) {
            interfaceC0328a.a();
        }
    }

    public void v2(float f10) {
        if (this.f27482s0 != f10) {
            float fM0 = m0();
            this.f27482s0 = f10;
            float fM1 = m0();
            invalidateSelf();
            if (fM0 != fM1) {
                v1();
            }
        }
    }

    public void w2(int i10) {
        v2(this.f27489z0.getResources().getDimension(i10));
    }

    public void x1(boolean z10) {
        if (this.f27475l0 != z10) {
            this.f27475l0 = z10;
            float fM0 = m0();
            if (!z10 && this.f27441N0) {
                this.f27441N0 = false;
            }
            float fM1 = m0();
            invalidateSelf();
            if (fM0 != fM1) {
                v1();
            }
        }
    }

    public void x2(int i10) {
        this.f27463a1 = i10;
    }

    public void y1(int i10) {
        x1(this.f27489z0.getResources().getBoolean(i10));
    }

    public void y2(ColorStateList colorStateList) {
        if (this.f27458Y != colorStateList) {
            this.f27458Y = colorStateList;
            R2();
            onStateChange(getState());
        }
    }

    public void z1(Drawable drawable) {
        if (this.f27477n0 != drawable) {
            float fM0 = m0();
            this.f27477n0 = drawable;
            float fM1 = m0();
            Q2(this.f27477n0);
            k0(this.f27477n0);
            invalidateSelf();
            if (fM0 != fM1) {
                v1();
            }
        }
    }

    public void z2(int i10) {
        y2(p083f.a.a(this.f27489z0, i10));
    }
}
