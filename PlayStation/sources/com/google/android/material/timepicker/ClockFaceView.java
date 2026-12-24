package com.google.android.material.timepicker;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.core.view.C1371a;
import androidx.core.view.C1382f0;
import java.util.Arrays;
import p243p8.h;
import p243p8.k;
import p243p8.l;
import p355x0.v;

/* JADX INFO: loaded from: classes2.dex */
class ClockFaceView extends d implements ClockHandView.b {

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private final ClockHandView f28385T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private final Rect f28386U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private final RectF f28387V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private final Rect f28388W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private final SparseArray<TextView> f28389a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private final C1371a f28390b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private final int[] f28391c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private final float[] f28392d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private final int f28393e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final int f28394f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final int f28395g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final int f28396h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private String[] f28397i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private float f28398j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final ColorStateList f28399k0;

    class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (!ClockFaceView.this.isShown()) {
                return true;
            }
            ClockFaceView.this.getViewTreeObserver().removeOnPreDrawListener(this);
            ClockFaceView.this.x(((ClockFaceView.this.getHeight() / 2) - ClockFaceView.this.f28385T.i()) - ClockFaceView.this.f28393e0);
            return true;
        }
    }

    class b extends C1371a {
        b() {
        }

        @Override // androidx.core.view.C1371a
        public void g(View view, v vVar) {
            super.g(view, vVar);
            int iIntValue = ((Integer) view.getTag(p243p8.f.f42669p)).intValue();
            if (iIntValue > 0) {
                vVar.N0((View) ClockFaceView.this.f28389a0.get(iIntValue - 1));
            }
            vVar.n0(v.f.b(0, 1, iIntValue, 1, false, view.isSelected()));
            vVar.l0(true);
            vVar.b(v.a.f48748i);
        }

        @Override // androidx.core.view.C1371a
        public boolean j(View view, int i10, Bundle bundle) {
            if (i10 != 16) {
                return super.j(view, i10, bundle);
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            view.getHitRect(ClockFaceView.this.f28386U);
            float fCenterX = ClockFaceView.this.f28386U.centerX();
            float fCenterY = ClockFaceView.this.f28386U.centerY();
            ClockFaceView.this.f28385T.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, fCenterX, fCenterY, 0));
            ClockFaceView.this.f28385T.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 1, fCenterX, fCenterY, 0));
            return true;
        }
    }

    public ClockFaceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p243p8.b.f42477E);
    }

    private void F() {
        RectF rectFE = this.f28385T.e();
        TextView textViewH = H(rectFE);
        for (int i10 = 0; i10 < this.f28389a0.size(); i10++) {
            TextView textView = this.f28389a0.get(i10);
            if (textView != null) {
                textView.setSelected(textView == textViewH);
                textView.getPaint().setShader(G(rectFE, textView));
                textView.invalidate();
            }
        }
    }

    private RadialGradient G(RectF rectF, TextView textView) {
        textView.getHitRect(this.f28386U);
        this.f28387V.set(this.f28386U);
        textView.getLineBounds(0, this.f28388W);
        RectF rectF2 = this.f28387V;
        Rect rect = this.f28388W;
        rectF2.inset(rect.left, rect.top);
        if (RectF.intersects(rectF, this.f28387V)) {
            return new RadialGradient(rectF.centerX() - this.f28387V.left, rectF.centerY() - this.f28387V.top, rectF.width() * 0.5f, this.f28391c0, this.f28392d0, Shader.TileMode.CLAMP);
        }
        return null;
    }

    private TextView H(RectF rectF) {
        float f10 = Float.MAX_VALUE;
        TextView textView = null;
        for (int i10 = 0; i10 < this.f28389a0.size(); i10++) {
            TextView textView2 = this.f28389a0.get(i10);
            if (textView2 != null) {
                textView2.getHitRect(this.f28386U);
                this.f28387V.set(this.f28386U);
                this.f28387V.union(rectF);
                float fWidth = this.f28387V.width() * this.f28387V.height();
                if (fWidth < f10) {
                    textView = textView2;
                    f10 = fWidth;
                }
            }
        }
        return textView;
    }

    private static float I(float f10, float f11, float f12) {
        return Math.max(Math.max(f10, f11), f12);
    }

    private void K(int i10) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int size = this.f28389a0.size();
        boolean z10 = false;
        for (int i11 = 0; i11 < Math.max(this.f28397i0.length, size); i11++) {
            TextView textView = this.f28389a0.get(i11);
            if (i11 >= this.f28397i0.length) {
                removeView(textView);
                this.f28389a0.remove(i11);
            } else {
                if (textView == null) {
                    textView = (TextView) layoutInflaterFrom.inflate(h.f42687e, (ViewGroup) this, false);
                    this.f28389a0.put(i11, textView);
                    addView(textView);
                }
                textView.setText(this.f28397i0[i11]);
                textView.setTag(p243p8.f.f42669p, Integer.valueOf(i11));
                int i12 = (i11 / 12) + 1;
                textView.setTag(p243p8.f.f42664k, Integer.valueOf(i12));
                if (i12 > 1) {
                    z10 = true;
                }
                C1382f0.n0(textView, this.f28390b0);
                textView.setTextColor(this.f28399k0);
                if (i10 != 0) {
                    textView.setContentDescription(getResources().getString(i10, this.f28397i0[i11]));
                }
            }
        }
        this.f28385T.q(z10);
    }

    public void J(String[] strArr, int i10) {
        this.f28397i0 = strArr;
        K(i10);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.b
    public void a(float f10, boolean z10) {
        if (Math.abs(this.f28398j0 - f10) > 0.001f) {
            this.f28398j0 = f10;
            F();
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        v.R0(accessibilityNodeInfo).m0(v.e.b(1, this.f28397i0.length, false, 1));
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        F();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int I10 = (int) (this.f28396h0 / I(this.f28394f0 / displayMetrics.heightPixels, this.f28395g0 / displayMetrics.widthPixels, 1.0f));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(I10, 1073741824);
        setMeasuredDimension(I10, I10);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }

    @Override // com.google.android.material.timepicker.d
    public void x(int i10) {
        if (i10 != w()) {
            super.x(i10);
            this.f28385T.m(w());
        }
    }

    @Override // com.google.android.material.timepicker.d
    protected void z() {
        super.z();
        for (int i10 = 0; i10 < this.f28389a0.size(); i10++) {
            this.f28389a0.get(i10).setVisibility(0);
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public ClockFaceView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f28386U = new Rect();
        this.f28387V = new RectF();
        this.f28388W = new Rect();
        this.f28389a0 = new SparseArray<>();
        this.f28392d0 = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.f42834I1, i10, k.f42732B);
        Resources resources = getResources();
        ColorStateList colorStateListA = G8.c.a(context, typedArrayObtainStyledAttributes, l.f42852K1);
        this.f28399k0 = colorStateListA;
        LayoutInflater.from(context).inflate(h.f42688f, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(p243p8.f.f42663j);
        this.f28385T = clockHandView;
        this.f28393e0 = resources.getDimensionPixelSize(p243p8.d.f42548I);
        int colorForState = colorStateListA.getColorForState(new int[]{R.attr.state_selected}, colorStateListA.getDefaultColor());
        this.f28391c0 = new int[]{colorForState, colorForState, colorStateListA.getDefaultColor()};
        clockHandView.b(this);
        int defaultColor = p083f.a.a(context, p243p8.c.f42535c).getDefaultColor();
        ColorStateList colorStateListA2 = G8.c.a(context, typedArrayObtainStyledAttributes, l.f42843J1);
        setBackgroundColor(colorStateListA2 != null ? colorStateListA2.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new a());
        setFocusable(true);
        typedArrayObtainStyledAttributes.recycle();
        this.f28390b0 = new b();
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        J(strArr, 0);
        this.f28394f0 = resources.getDimensionPixelSize(p243p8.d.f42561V);
        this.f28395g0 = resources.getDimensionPixelSize(p243p8.d.f42562W);
        this.f28396h0 = resources.getDimensionPixelSize(p243p8.d.f42550K);
    }
}
