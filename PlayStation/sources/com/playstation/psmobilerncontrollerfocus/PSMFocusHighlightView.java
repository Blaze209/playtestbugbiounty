package com.playstation.psmobilerncontrollerfocus;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.Keep;
import com.facebook.react.uimanager.C1950e0;
import com.facebook.react.uimanager.EnumC1952f0;
import com.facebook.react.uimanager.InterfaceC1970o0;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p277rc.C3175i;
import p335va.PSMFocusHighlightStyle;

/* JADX INFO: compiled from: PSMFocusHighlight.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0002\b\u0006\u0018\u0000 F2\u00020\u00012\u00020\u0002:\u0001\nB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0016\u0010\u000fJ)\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u001fH\u0014¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010+\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010(R\u0016\u0010-\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010(R\u0016\u00100\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00102\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010/R\u0016\u00104\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010/R\u0016\u00106\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010/R\u0016\u00108\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010/R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010>\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010;R\u0016\u0010@\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010/R\u0016\u0010D\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010E\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010/¨\u0006G"}, d2 = {"Lcom/playstation/psmobilerncontrollerfocus/PSMFocusHighlightView;", "Landroid/view/View;", "Lcom/facebook/react/uimanager/o0;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "skip", "Lqc/E;", "a", "(Z)V", "", "value", "setFillOffsetX", "(F)V", "", "v1", "v2", "v3", "setStrokeAlpha", "(III)V", "setAppearAnimator", "Lcom/playstation/psmobilerncontrollerfocus/g;", "view", "Lva/d;", "style", "Lcom/playstation/psmobilerncontrollerfocus/e$a;", "direction", "b", "(Lcom/playstation/psmobilerncontrollerfocus/g;Lva/d;Lcom/playstation/psmobilerncontrollerfocus/e$a;)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "Lcom/facebook/react/uimanager/f0;", "getPointerEvents", "()Lcom/facebook/react/uimanager/f0;", "Landroid/graphics/RectF;", "q", "Landroid/graphics/RectF;", "fillFrame", "u", "appearFrame", "v", "strokeFrame", "w", "F", "fillRadius", "x", "strokeRadius", "y", "translateX", "z", "translateY", "A", "fillOffsetY", "Landroid/animation/ObjectAnimator;", "B", "Landroid/animation/ObjectAnimator;", "strokeAnimator", "C", "fillAnimator", "D", "fillOffsetX", "", "E", "[I", "strokeAlphas", "appearAnimator", "G", "ppr-mobile_ps-mobile-rn-controller-focus_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PSMFocusHighlightView extends View implements InterfaceC1970o0 {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final float[] f29515H = {0.2f, 0.4f, 0.5f, 0.6f, 0.7f, 0.8f, 1.0f};

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static final float[] f29516I = {0.0f, 0.06f, 0.195f, 0.5f, 0.805f, 0.94f, 1.0f};

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final float[] f29517J = {0.0f, 0.1f, 0.2f, 0.29f, 0.46f, 0.84f};

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private static float f29518K = C1950e0.h(5.0f);

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private static float f29519L = C1950e0.h(2.0f);

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final Paint f29520M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private static final Paint f29521N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private static final Paint f29522O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private static final Paint f29523P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private static final Paint f29524Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private static float f29525R;

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private float fillOffsetY;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private ObjectAnimator strokeAnimator;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private ObjectAnimator fillAnimator;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private float fillOffsetX;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private int[] strokeAlphas;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private float appearAnimator;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private RectF fillFrame;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private RectF appearFrame;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private RectF strokeFrame;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private float fillRadius;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private float strokeRadius;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private float translateX;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private float translateY;

    /* JADX INFO: compiled from: PSMFocusHighlight.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f29539a;

        static {
            int[] iArr = new int[e.a.values().length];
            try {
                iArr[e.a.up.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[e.a.down.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[e.a.left.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[e.a.right.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f29539a = iArr;
        }
    }

    static {
        Paint paint = new Paint();
        paint.setStrokeWidth(f29519L);
        paint.setColor(-65536);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setAntiAlias(true);
        f29520M = paint;
        Paint paint2 = new Paint();
        paint2.setStrokeWidth(f29519L);
        paint2.setColor(-65536);
        paint2.setStyle(style);
        paint2.setAntiAlias(true);
        f29521N = paint2;
        Paint paint3 = new Paint();
        paint3.setStrokeWidth(f29519L);
        paint3.setColor(-65536);
        paint3.setStyle(style);
        paint3.setAntiAlias(true);
        f29522O = paint3;
        Paint paint4 = new Paint();
        paint4.setColor(-65536);
        Paint.Style style2 = Paint.Style.FILL;
        paint4.setStyle(style2);
        paint4.setAntiAlias(true);
        f29523P = paint4;
        Paint paint5 = new Paint();
        paint5.setColor(-65536);
        paint5.setStyle(style2);
        paint5.setAntiAlias(true);
        f29524Q = paint5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PSMFocusHighlightView(Context context) {
        super(context);
        l.g(context, "context");
        this.fillFrame = new RectF();
        this.appearFrame = new RectF();
        this.strokeFrame = new RectF();
        this.strokeAlphas = new int[]{255, 0, 0};
    }

    public final void a(boolean skip) {
        if (skip || !d.f29561a.b()) {
            this.appearAnimator = 1.0f;
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "appearAnimator", 0.0f, 1.0f);
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setDuration(300L);
        }
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setRepeatCount(0);
        }
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        }
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.start();
        }
    }

    public final void b(g view, PSMFocusHighlightStyle style, e.a direction) {
        Shader radialGradient;
        float f10;
        float f11;
        float fHeight;
        float fWidth;
        Float borderRadius;
        l.g(view, "view");
        float fH = C1950e0.h(style != null ? style.getTopInset() : 0.0f);
        float fH2 = C1950e0.h(style != null ? style.getLeftInset() : 0.0f);
        float fH3 = C1950e0.h(style != null ? style.getBottomInset() : 0.0f);
        float fH4 = C1950e0.h(style != null ? style.getRightInset() : 0.0f);
        Float borderRadius2 = style != null ? style.getBorderRadius() : null;
        RectF rectF = new RectF(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        float f12 = (fH4 + fH2) * 0.5f;
        float f13 = (fH3 + fH) * 0.5f;
        rectF.inset(f12, f13);
        rectF.offset(fH2 - f12, fH - f13);
        float f14 = f29518K;
        rectF.inset(-f14, -f14);
        setLeft(Hc.a.c(rectF.left));
        setTop(Hc.a.c(rectF.top));
        setRight(Hc.a.c(rectF.right));
        setBottom(Hc.a.c(rectF.bottom));
        this.strokeFrame.set(0.0f, 0.0f, getWidth(), getHeight());
        RectF rectF2 = this.strokeFrame;
        float f15 = f29519L;
        float f16 = 2;
        rectF2.inset(f15 / f16, f15 / f16);
        this.fillFrame.set(0.0f, 0.0f, getWidth(), getHeight());
        RectF rectF3 = this.fillFrame;
        float f17 = f29518K;
        rectF3.inset(f17, f17);
        this.fillRadius = borderRadius2 == null ? 0.0f : Math.max(0.0f, borderRadius2.floatValue() - f29518K);
        this.strokeRadius = (style == null || (borderRadius = style.getBorderRadius()) == null) ? f29518K + 0.0f : borderRadius.floatValue();
        this.appearFrame = new RectF(this.strokeFrame);
        float fMax = Math.max(getWidth(), getHeight());
        f29525R = fMax;
        this.fillOffsetY = fMax * f16;
        float f18 = f29525R;
        float f19 = 5;
        float f20 = f18 * f19;
        float f21 = f18 * f19;
        a.Companion companion = a.INSTANCE;
        int[] iArrJ0 = C3175i.j0(companion.f());
        float[] fArr = f29515H;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        f29523P.setShader(new LinearGradient(0.0f, 0.0f, f20, f21, iArrJ0, fArr, tileMode));
        int i10 = direction == null ? -1 : b.f29539a[direction.ordinal()];
        if (i10 == -1) {
            radialGradient = new RadialGradient(this.appearFrame.width() / 2.0f, this.appearFrame.height() / 2.0f, Math.max((float) Math.hypot(this.appearFrame.width(), this.appearFrame.height()), 1.0f), C3175i.j0(companion.e()), f29517J, tileMode);
        } else if (i10 == 1) {
            radialGradient = new LinearGradient(this.appearFrame.width() / f16, this.appearFrame.height(), this.appearFrame.width() / f16, f29519L - this.appearFrame.height(), C3175i.j0(companion.e()), f29517J, tileMode);
        } else if (i10 == 2) {
            radialGradient = new LinearGradient(this.appearFrame.width() / f16, 0.0f, this.appearFrame.width() / f16, (this.appearFrame.height() * f16) + f29519L, C3175i.j0(companion.e()), f29517J, tileMode);
        } else if (i10 == 3) {
            radialGradient = new LinearGradient(this.appearFrame.width(), this.appearFrame.height() / f16, f29519L - this.appearFrame.width(), this.appearFrame.height() / f16, C3175i.j0(companion.e()), f29517J, tileMode);
        } else {
            if (i10 != 4) {
                throw new p262qc.l();
            }
            radialGradient = new LinearGradient(0.0f, this.appearFrame.height() / f16, (this.appearFrame.width() * f16) + f29519L, this.appearFrame.height() / f16, C3175i.j0(companion.e()), f29517J, tileMode);
        }
        int i11 = direction == null ? -1 : b.f29539a[direction.ordinal()];
        if (i11 == -1 || i11 == 1 || i11 == 2) {
            f10 = 0.0f;
        } else {
            if (i11 == 3) {
                fWidth = this.appearFrame.width();
            } else {
                if (i11 != 4) {
                    throw new p262qc.l();
                }
                fWidth = -this.appearFrame.width();
            }
            f10 = fWidth / 5.0f;
        }
        this.translateX = f10;
        int i12 = direction == null ? -1 : b.f29539a[direction.ordinal()];
        if (i12 == -1) {
            f11 = 0.0f;
        } else {
            if (i12 == 1) {
                fHeight = this.appearFrame.height();
            } else if (i12 != 2) {
                if (i12 != 3 && i12 != 4) {
                    throw new p262qc.l();
                }
                f11 = 0.0f;
            } else {
                fHeight = -this.appearFrame.height();
            }
            f11 = fHeight / 5.0f;
        }
        this.translateY = f11;
        f29524Q.setShader(radialGradient);
        float width = getWidth() * 0.5f;
        float height = getHeight() * 0.5f;
        float width2 = getHeight() == 0 ? 1.0f : getWidth() / getHeight();
        int[] iArrJ1 = C3175i.j0(companion.g()[0]);
        float[] fArr2 = f29516I;
        SweepGradient sweepGradient = new SweepGradient(width, height, iArrJ1, fArr2);
        SweepGradient sweepGradient2 = new SweepGradient(width, height, C3175i.j0(companion.g()[1]), fArr2);
        SweepGradient sweepGradient3 = new SweepGradient(width, height, C3175i.j0(companion.g()[3]), fArr2);
        Matrix matrix = new Matrix();
        sweepGradient.getLocalMatrix(matrix);
        matrix.postRotate(45.0f, width, height);
        matrix.postScale(width2, 1.0f, width, height);
        sweepGradient.setLocalMatrix(matrix);
        sweepGradient2.setLocalMatrix(matrix);
        sweepGradient3.setLocalMatrix(matrix);
        f29520M.setShader(sweepGradient);
        f29521N.setShader(sweepGradient2);
        f29522O.setShader(sweepGradient3);
        if (d.f29561a.b()) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "fillOffsetX", 6.0f, 0.0f);
            this.fillAnimator = objectAnimatorOfFloat;
            if (objectAnimatorOfFloat != null) {
                objectAnimatorOfFloat.setDuration(5000L);
            }
            ObjectAnimator objectAnimator = this.fillAnimator;
            if (objectAnimator != null) {
                objectAnimator.setRepeatMode(1);
            }
            ObjectAnimator objectAnimator2 = this.fillAnimator;
            if (objectAnimator2 != null) {
                objectAnimator2.setRepeatCount(-1);
            }
            ObjectAnimator objectAnimator3 = this.fillAnimator;
            if (objectAnimator3 != null) {
                objectAnimator3.setInterpolator(new LinearInterpolator());
            }
            ObjectAnimator objectAnimator4 = this.fillAnimator;
            if (objectAnimator4 != null) {
                objectAnimator4.start();
            }
            ObjectAnimator objectAnimatorOfMultiInt = ObjectAnimator.ofMultiInt(this, "strokeAlpha", new int[][]{new int[]{255, 0, 0}, new int[]{255, 255, 0}, new int[]{40, 255, 20}, new int[]{0, 127, 127}, new int[]{50, 50, 255}, new int[]{255, 70, 255}, new int[]{127, 30, 127}, new int[]{170, 0, 127}, new int[]{255, 0, 0}});
            this.strokeAnimator = objectAnimatorOfMultiInt;
            if (objectAnimatorOfMultiInt != null) {
                objectAnimatorOfMultiInt.setDuration(15000L);
            }
            ObjectAnimator objectAnimator5 = this.strokeAnimator;
            if (objectAnimator5 != null) {
                objectAnimator5.setRepeatMode(1);
            }
            ObjectAnimator objectAnimator6 = this.strokeAnimator;
            if (objectAnimator6 != null) {
                objectAnimator6.setRepeatCount(-1);
            }
            ObjectAnimator objectAnimator7 = this.strokeAnimator;
            if (objectAnimator7 != null) {
                objectAnimator7.setInterpolator(new LinearInterpolator());
            }
            ObjectAnimator objectAnimator8 = this.strokeAnimator;
            if (objectAnimator8 != null) {
                objectAnimator8.start();
            }
        }
    }

    @Override // com.facebook.react.uimanager.InterfaceC1970o0
    public EnumC1952f0 getPointerEvents() {
        return EnumC1952f0.NONE;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        l.g(canvas, "canvas");
        super.onDraw(canvas);
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        float f10 = 1.0f - this.appearAnimator;
        float fMax = Math.max(0.0f, (f10 / 0.5f) - 1.0f);
        float fMax2 = Math.max(0.0f, this.appearAnimator - 0.67f) / 0.33f;
        float f11 = 2;
        float fWidth = this.strokeRadius + ((this.appearFrame.width() / f11) * fMax);
        float fHeight = this.strokeRadius + ((this.appearFrame.height() / f11) * fMax);
        canvas.save();
        canvas.translate((-this.fillOffsetX) * f29525R, -this.fillOffsetY);
        RectF rectF = this.fillFrame;
        float f12 = this.fillOffsetX * f29525R;
        float f13 = f29518K;
        rectF.offsetTo(f12 + f13, this.fillOffsetY + f13);
        RectF rectF2 = this.fillFrame;
        float f14 = this.fillRadius;
        canvas.drawRoundRect(rectF2, f14, f14, f29523P);
        canvas.restore();
        canvas.saveLayerAlpha(null, Hc.a.c(255 * f10));
        canvas.translate(this.translateX * f10, this.translateY * f10);
        canvas.drawRoundRect(this.appearFrame, fWidth, fHeight, f29524Q);
        canvas.restore();
        canvas.saveLayerAlpha(null, Hc.a.c(this.strokeAlphas[0] * fMax2));
        RectF rectF3 = this.strokeFrame;
        float f15 = this.strokeRadius;
        canvas.drawRoundRect(rectF3, f15, f15, f29520M);
        canvas.restore();
        canvas.saveLayerAlpha(null, Hc.a.c(this.strokeAlphas[1] * fMax2));
        RectF rectF4 = this.strokeFrame;
        float f16 = this.strokeRadius;
        canvas.drawRoundRect(rectF4, f16, f16, f29521N);
        canvas.restore();
        canvas.saveLayerAlpha(null, Hc.a.c(this.strokeAlphas[2] * fMax2));
        RectF rectF5 = this.strokeFrame;
        float f17 = this.strokeRadius;
        canvas.drawRoundRect(rectF5, f17, f17, f29522O);
        canvas.restore();
        postInvalidateOnAnimation();
    }

    @Keep
    @SuppressLint({"ObjectAnimatorBinding"})
    public final void setAppearAnimator(float value) {
        this.appearAnimator = value;
    }

    @Keep
    @SuppressLint({"ObjectAnimatorBinding"})
    public final void setFillOffsetX(float value) {
        this.fillOffsetX = value;
    }

    @Keep
    @SuppressLint({"ObjectAnimatorBinding"})
    public final void setStrokeAlpha(int v10, int v11, int v12) {
        int[] iArr = this.strokeAlphas;
        iArr[0] = v10;
        iArr[1] = v11;
        iArr[2] = v12;
    }
}
