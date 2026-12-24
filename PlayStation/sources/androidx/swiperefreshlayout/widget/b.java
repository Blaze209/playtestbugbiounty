package androidx.swiperefreshlayout.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import p340w0.f;

/* JADX INFO: compiled from: CircularProgressDrawable.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends Drawable implements Animatable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final c f20779q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f20780u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Resources f20781v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Animator f20782w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    float f20783x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    boolean f20784y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final Interpolator f20778z = new LinearInterpolator();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final Interpolator f20776A = new S0.b();

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final int[] f20777B = {-16777216};

    /* JADX INFO: compiled from: CircularProgressDrawable.java */
    class a implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f20785a;

        a(c cVar) {
            this.f20785a = cVar;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            b.this.n(fFloatValue, this.f20785a);
            b.this.b(fFloatValue, this.f20785a, false);
            b.this.invalidateSelf();
        }
    }

    /* JADX INFO: compiled from: CircularProgressDrawable.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final RectF f20789a = new RectF();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Paint f20790b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Paint f20791c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Paint f20792d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f20793e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f20794f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        float f20795g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        float f20796h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int[] f20797i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f20798j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f20799k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        float f20800l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        float f20801m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f20802n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Path f20803o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        float f20804p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        float f20805q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f20806r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f20807s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f20808t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f20809u;

        c() {
            Paint paint = new Paint();
            this.f20790b = paint;
            Paint paint2 = new Paint();
            this.f20791c = paint2;
            Paint paint3 = new Paint();
            this.f20792d = paint3;
            this.f20793e = 0.0f;
            this.f20794f = 0.0f;
            this.f20795g = 0.0f;
            this.f20796h = 5.0f;
            this.f20804p = 1.0f;
            this.f20808t = 255;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
            paint3.setColor(0);
        }

        void A() {
            this.f20799k = this.f20793e;
            this.f20800l = this.f20794f;
            this.f20801m = this.f20795g;
        }

        void a(Canvas canvas, Rect rect) {
            RectF rectF = this.f20789a;
            float f10 = this.f20805q;
            float fMin = (this.f20796h / 2.0f) + f10;
            if (f10 <= 0.0f) {
                fMin = (Math.min(rect.width(), rect.height()) / 2.0f) - Math.max((this.f20806r * this.f20804p) / 2.0f, this.f20796h / 2.0f);
            }
            rectF.set(rect.centerX() - fMin, rect.centerY() - fMin, rect.centerX() + fMin, rect.centerY() + fMin);
            float f11 = this.f20793e;
            float f12 = this.f20795g;
            float f13 = (f11 + f12) * 360.0f;
            float f14 = ((this.f20794f + f12) * 360.0f) - f13;
            this.f20790b.setColor(this.f20809u);
            this.f20790b.setAlpha(this.f20808t);
            float f15 = this.f20796h / 2.0f;
            rectF.inset(f15, f15);
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, this.f20792d);
            float f16 = -f15;
            rectF.inset(f16, f16);
            canvas.drawArc(rectF, f13, f14, false, this.f20790b);
            b(canvas, f13, f14, rectF);
        }

        void b(Canvas canvas, float f10, float f11, RectF rectF) {
            if (this.f20802n) {
                Path path = this.f20803o;
                if (path == null) {
                    Path path2 = new Path();
                    this.f20803o = path2;
                    path2.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                float fMin = Math.min(rectF.width(), rectF.height()) / 2.0f;
                float f12 = (this.f20806r * this.f20804p) / 2.0f;
                this.f20803o.moveTo(0.0f, 0.0f);
                this.f20803o.lineTo(this.f20806r * this.f20804p, 0.0f);
                Path path3 = this.f20803o;
                float f13 = this.f20806r;
                float f14 = this.f20804p;
                path3.lineTo((f13 * f14) / 2.0f, this.f20807s * f14);
                this.f20803o.offset((fMin + rectF.centerX()) - f12, rectF.centerY() + (this.f20796h / 2.0f));
                this.f20803o.close();
                this.f20791c.setColor(this.f20809u);
                this.f20791c.setAlpha(this.f20808t);
                canvas.save();
                canvas.rotate(f10 + f11, rectF.centerX(), rectF.centerY());
                canvas.drawPath(this.f20803o, this.f20791c);
                canvas.restore();
            }
        }

        int c() {
            return this.f20808t;
        }

        float d() {
            return this.f20794f;
        }

        int e() {
            return this.f20797i[f()];
        }

        int f() {
            return (this.f20798j + 1) % this.f20797i.length;
        }

        float g() {
            return this.f20793e;
        }

        int h() {
            return this.f20797i[this.f20798j];
        }

        float i() {
            return this.f20800l;
        }

        float j() {
            return this.f20801m;
        }

        float k() {
            return this.f20799k;
        }

        void l() {
            t(f());
        }

        void m() {
            this.f20799k = 0.0f;
            this.f20800l = 0.0f;
            this.f20801m = 0.0f;
            y(0.0f);
            v(0.0f);
            w(0.0f);
        }

        void n(int i10) {
            this.f20808t = i10;
        }

        void o(float f10, float f11) {
            this.f20806r = (int) f10;
            this.f20807s = (int) f11;
        }

        void p(float f10) {
            if (f10 != this.f20804p) {
                this.f20804p = f10;
            }
        }

        void q(float f10) {
            this.f20805q = f10;
        }

        void r(int i10) {
            this.f20809u = i10;
        }

        void s(ColorFilter colorFilter) {
            this.f20790b.setColorFilter(colorFilter);
        }

        void t(int i10) {
            this.f20798j = i10;
            this.f20809u = this.f20797i[i10];
        }

        void u(int[] iArr) {
            this.f20797i = iArr;
            t(0);
        }

        void v(float f10) {
            this.f20794f = f10;
        }

        void w(float f10) {
            this.f20795g = f10;
        }

        void x(boolean z10) {
            if (this.f20802n != z10) {
                this.f20802n = z10;
            }
        }

        void y(float f10) {
            this.f20793e = f10;
        }

        void z(float f10) {
            this.f20796h = f10;
            this.f20790b.setStrokeWidth(f10);
        }
    }

    public b(Context context) {
        this.f20781v = ((Context) f.g(context)).getResources();
        c cVar = new c();
        this.f20779q = cVar;
        cVar.u(f20777B);
        k(2.5f);
        m();
    }

    private void a(float f10, c cVar) {
        n(f10, cVar);
        float fFloor = (float) (Math.floor(cVar.j() / 0.8f) + 1.0d);
        cVar.y(cVar.k() + (((cVar.i() - 0.01f) - cVar.k()) * f10));
        cVar.v(cVar.i());
        cVar.w(cVar.j() + ((fFloor - cVar.j()) * f10));
    }

    private int c(float f10, int i10, int i11) {
        int i12 = (i10 >> 24) & 255;
        int i13 = (i10 >> 16) & 255;
        int i14 = (i10 >> 8) & 255;
        int i15 = i10 & 255;
        return ((i12 + ((int) ((((i11 >> 24) & 255) - i12) * f10))) << 24) | ((i13 + ((int) ((((i11 >> 16) & 255) - i13) * f10))) << 16) | ((i14 + ((int) ((((i11 >> 8) & 255) - i14) * f10))) << 8) | (i15 + ((int) (f10 * ((i11 & 255) - i15))));
    }

    private void h(float f10) {
        this.f20780u = f10;
    }

    private void i(float f10, float f11, float f12, float f13) {
        c cVar = this.f20779q;
        float f14 = this.f20781v.getDisplayMetrics().density;
        cVar.z(f11 * f14);
        cVar.q(f10 * f14);
        cVar.t(0);
        cVar.o(f12 * f14, f13 * f14);
    }

    private void m() {
        c cVar = this.f20779q;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new a(cVar));
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(f20778z);
        valueAnimatorOfFloat.addListener(new C0256b(cVar));
        this.f20782w = valueAnimatorOfFloat;
    }

    void b(float f10, c cVar, boolean z10) {
        float interpolation;
        float interpolation2;
        if (this.f20784y) {
            a(f10, cVar);
            return;
        }
        if (f10 != 1.0f || z10) {
            float fJ = cVar.j();
            if (f10 < 0.5f) {
                interpolation = cVar.k();
                interpolation2 = (f20776A.getInterpolation(f10 / 0.5f) * 0.79f) + 0.01f + interpolation;
            } else {
                float fK = cVar.k() + 0.79f;
                interpolation = fK - (((1.0f - f20776A.getInterpolation((f10 - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                interpolation2 = fK;
            }
            float f11 = fJ + (0.20999998f * f10);
            float f12 = (f10 + this.f20783x) * 216.0f;
            cVar.y(interpolation);
            cVar.v(interpolation2);
            cVar.w(f11);
            h(f12);
        }
    }

    public void d(boolean z10) {
        this.f20779q.x(z10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f20780u, bounds.exactCenterX(), bounds.exactCenterY());
        this.f20779q.a(canvas, bounds);
        canvas.restore();
    }

    public void e(float f10) {
        this.f20779q.p(f10);
        invalidateSelf();
    }

    public void f(int... iArr) {
        this.f20779q.u(iArr);
        this.f20779q.t(0);
        invalidateSelf();
    }

    public void g(float f10) {
        this.f20779q.w(f10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f20779q.c();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f20782w.isRunning();
    }

    public void j(float f10, float f11) {
        this.f20779q.y(f10);
        this.f20779q.v(f11);
        invalidateSelf();
    }

    public void k(float f10) {
        this.f20779q.z(f10);
        invalidateSelf();
    }

    public void l(int i10) {
        if (i10 == 0) {
            i(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            i(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    void n(float f10, c cVar) {
        if (f10 > 0.75f) {
            cVar.r(c((f10 - 0.75f) / 0.25f, cVar.h(), cVar.e()));
        } else {
            cVar.r(cVar.h());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f20779q.n(i10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f20779q.s(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f20782w.cancel();
        this.f20779q.A();
        if (this.f20779q.d() != this.f20779q.g()) {
            this.f20784y = true;
            this.f20782w.setDuration(666L);
            this.f20782w.start();
        } else {
            this.f20779q.t(0);
            this.f20779q.m();
            this.f20782w.setDuration(1332L);
            this.f20782w.start();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f20782w.cancel();
        h(0.0f);
        this.f20779q.x(false);
        this.f20779q.t(0);
        this.f20779q.m();
        invalidateSelf();
    }

    /* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CircularProgressDrawable.java */
    class C0256b implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f20787a;

        C0256b(c cVar) {
            this.f20787a = cVar;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            b.this.b(1.0f, this.f20787a, true);
            this.f20787a.A();
            this.f20787a.l();
            b bVar = b.this;
            if (!bVar.f20784y) {
                bVar.f20783x += 1.0f;
                return;
            }
            bVar.f20784y = false;
            animator.cancel();
            animator.setDuration(1332L);
            animator.start();
            this.f20787a.x(false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            b.this.f20783x = 0.0f;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }
    }
}
