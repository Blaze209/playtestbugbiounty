package com.google.android.material.timepicker;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.C1382f0;
import com.google.android.material.internal.u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p243p8.k;
import p243p8.l;

/* JADX INFO: loaded from: classes2.dex */
class ClockHandView extends View {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final int f28402A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f28403B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final List<b> f28404C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final int f28405D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final float f28406E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final Paint f28407F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final RectF f28408G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final int f28409H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private float f28410I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f28411J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private double f28412K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private int f28413L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private int f28414M;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f28415q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final TimeInterpolator f28416u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final ValueAnimator f28417v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f28418w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f28419x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f28420y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f28421z;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            animator.end();
        }
    }

    public interface b {
        void a(float f10, boolean z10);
    }

    public ClockHandView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p243p8.b.f42477E);
    }

    private void c(float f10, float f11) {
        this.f28414M = D8.a.a((float) (getWidth() / 2), (float) (getHeight() / 2), f10, f11) > ((float) h(2)) + u.c(getContext(), 12) ? 1 : 2;
    }

    private void d(Canvas canvas) {
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        int iH = h(this.f28414M);
        float f10 = width;
        float f11 = iH;
        float fCos = (((float) Math.cos(this.f28412K)) * f11) + f10;
        float f12 = height;
        float fSin = (f11 * ((float) Math.sin(this.f28412K))) + f12;
        this.f28407F.setStrokeWidth(0.0f);
        canvas.drawCircle(fCos, fSin, this.f28405D, this.f28407F);
        double dSin = Math.sin(this.f28412K);
        double dCos = Math.cos(this.f28412K);
        double d10 = iH - this.f28405D;
        this.f28407F.setStrokeWidth(this.f28409H);
        canvas.drawLine(f10, f12, width + ((int) (dCos * d10)), height + ((int) (d10 * dSin)), this.f28407F);
        canvas.drawCircle(f10, f12, this.f28406E, this.f28407F);
    }

    private int f(float f10, float f11) {
        int degrees = (int) Math.toDegrees(Math.atan2(f11 - (getHeight() / 2), f10 - (getWidth() / 2)));
        int i10 = degrees + 90;
        return i10 < 0 ? degrees + 450 : i10;
    }

    private int h(int i10) {
        return i10 == 2 ? Math.round(this.f28413L * 0.66f) : this.f28413L;
    }

    private Pair<Float, Float> j(float f10) {
        float fG = g();
        if (Math.abs(fG - f10) > 180.0f) {
            if (fG > 180.0f && f10 < 180.0f) {
                f10 += 360.0f;
            }
            if (fG < 180.0f && f10 > 180.0f) {
                fG += 360.0f;
            }
        }
        return new Pair<>(Float.valueOf(fG), Float.valueOf(f10));
    }

    private boolean k(float f10, float f11, boolean z10, boolean z11, boolean z12) {
        float f12 = f(f10, f11);
        boolean z13 = false;
        boolean z14 = g() != f12;
        if (z11 && z14) {
            return true;
        }
        if (!z14 && !z10) {
            return false;
        }
        if (z12 && this.f28418w) {
            z13 = true;
        }
        o(f12, z13);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(ValueAnimator valueAnimator) {
        p(((Float) valueAnimator.getAnimatedValue()).floatValue(), true);
    }

    private void p(float f10, boolean z10) {
        float f11 = f10 % 360.0f;
        this.f28410I = f11;
        this.f28412K = Math.toRadians(f11 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float fH = h(this.f28414M);
        float fCos = width + (((float) Math.cos(this.f28412K)) * fH);
        float fSin = height + (fH * ((float) Math.sin(this.f28412K)));
        RectF rectF = this.f28408G;
        int i10 = this.f28405D;
        rectF.set(fCos - i10, fSin - i10, fCos + i10, fSin + i10);
        Iterator<b> it = this.f28404C.iterator();
        while (it.hasNext()) {
            it.next().a(f11, z10);
        }
        invalidate();
    }

    public void b(b bVar) {
        this.f28404C.add(bVar);
    }

    public RectF e() {
        return this.f28408G;
    }

    public float g() {
        return this.f28410I;
    }

    public int i() {
        return this.f28405D;
    }

    public void m(int i10) {
        this.f28413L = i10;
        invalidate();
    }

    public void n(float f10) {
        o(f10, false);
    }

    public void o(float f10, boolean z10) {
        ValueAnimator valueAnimator = this.f28417v;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z10) {
            p(f10, false);
            return;
        }
        Pair<Float, Float> pairJ = j(f10);
        this.f28417v.setFloatValues(((Float) pairJ.first).floatValue(), ((Float) pairJ.second).floatValue());
        this.f28417v.setDuration(this.f28415q);
        this.f28417v.setInterpolator(this.f28416u);
        this.f28417v.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.timepicker.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                this.f28433a.l(valueAnimator2);
            }
        });
        this.f28417v.addListener(new a());
        this.f28417v.start();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (this.f28417v.isRunning()) {
            return;
        }
        n(g());
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        boolean z11;
        boolean z12;
        int actionMasked = motionEvent.getActionMasked();
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        if (actionMasked == 0) {
            this.f28419x = x10;
            this.f28420y = y10;
            this.f28421z = true;
            this.f28411J = false;
            z10 = true;
            z11 = false;
            z12 = false;
        } else if (actionMasked == 1 || actionMasked == 2) {
            int i10 = (int) (x10 - this.f28419x);
            int i11 = (int) (y10 - this.f28420y);
            this.f28421z = (i10 * i10) + (i11 * i11) > this.f28402A;
            z11 = this.f28411J;
            boolean z13 = actionMasked == 1;
            if (this.f28403B) {
                c(x10, y10);
            }
            z12 = z13;
            z10 = false;
        } else {
            z11 = false;
            z10 = false;
            z12 = false;
        }
        this.f28411J |= k(x10, y10, z11, z10, z12);
        return true;
    }

    void q(boolean z10) {
        if (this.f28403B && !z10) {
            this.f28414M = 1;
        }
        this.f28403B = z10;
        invalidate();
    }

    public ClockHandView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f28417v = new ValueAnimator();
        this.f28404C = new ArrayList();
        Paint paint = new Paint();
        this.f28407F = paint;
        this.f28408G = new RectF();
        this.f28414M = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.f42861L1, i10, k.f42732B);
        this.f28415q = E8.e.f(context, p243p8.b.f42479G, 200);
        this.f28416u = E8.e.g(context, p243p8.b.f42488P, p258q8.a.f45175b);
        this.f28413L = typedArrayObtainStyledAttributes.getDimensionPixelSize(l.f42879N1, 0);
        this.f28405D = typedArrayObtainStyledAttributes.getDimensionPixelSize(l.f42888O1, 0);
        Resources resources = getResources();
        this.f28409H = resources.getDimensionPixelSize(p243p8.d.f42549J);
        this.f28406E = resources.getDimensionPixelSize(p243p8.d.f42547H);
        int color = typedArrayObtainStyledAttributes.getColor(l.f42870M1, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        n(0.0f);
        this.f28402A = ViewConfiguration.get(context).getScaledTouchSlop();
        C1382f0.w0(this, 2);
        typedArrayObtainStyledAttributes.recycle();
    }
}
