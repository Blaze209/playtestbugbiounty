package K3;

import android.view.Choreographer;
import p358x3.C3290e;
import p358x3.C3296k;

/* JADX INFO: compiled from: LottieValueAnimator.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends a implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private C3296k f4560E;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f4563w = 1.0f;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f4564x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f4565y = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f4566z = 0.0f;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private float f4556A = 0.0f;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f4557B = 0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private float f4558C = -2.14748365E9f;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private float f4559D = 2.14748365E9f;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    protected boolean f4561F = false;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f4562G = false;

    private void K() {
        if (this.f4560E == null) {
            return;
        }
        float f10 = this.f4556A;
        if (f10 < this.f4558C || f10 > this.f4559D) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.f4558C), Float.valueOf(this.f4559D), Float.valueOf(this.f4556A)));
        }
    }

    private float n() {
        C3296k c3296k = this.f4560E;
        if (c3296k == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / c3296k.i()) / Math.abs(this.f4563w);
    }

    private boolean s() {
        return r() < 0.0f;
    }

    public void B() {
        I(-r());
    }

    public void C(C3296k c3296k) {
        boolean z10 = this.f4560E == null;
        this.f4560E = c3296k;
        if (z10) {
            G(Math.max(this.f4558C, c3296k.p()), Math.min(this.f4559D, c3296k.f()));
        } else {
            G((int) c3296k.p(), (int) c3296k.f());
        }
        float f10 = this.f4556A;
        this.f4556A = 0.0f;
        this.f4566z = 0.0f;
        E((int) f10);
        i();
    }

    public void E(float f10) {
        if (this.f4566z == f10) {
            return;
        }
        float fB = i.b(f10, q(), o());
        this.f4566z = fB;
        if (this.f4562G) {
            fB = (float) Math.floor(fB);
        }
        this.f4556A = fB;
        this.f4565y = 0L;
        i();
    }

    public void F(float f10) {
        G(this.f4558C, f10);
    }

    public void G(float f10, float f11) {
        if (f10 > f11) {
            throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f10), Float.valueOf(f11)));
        }
        C3296k c3296k = this.f4560E;
        float fP = c3296k == null ? -3.4028235E38f : c3296k.p();
        C3296k c3296k2 = this.f4560E;
        float f12 = c3296k2 == null ? Float.MAX_VALUE : c3296k2.f();
        float fB = i.b(f10, fP, f12);
        float fB2 = i.b(f11, fP, f12);
        if (fB == this.f4558C && fB2 == this.f4559D) {
            return;
        }
        this.f4558C = fB;
        this.f4559D = fB2;
        E((int) i.b(this.f4556A, fB, fB2));
    }

    public void H(int i10) {
        G(i10, (int) this.f4559D);
    }

    public void I(float f10) {
        this.f4563w = f10;
    }

    public void J(boolean z10) {
        this.f4562G = z10;
    }

    @Override // K3.a
    void a() {
        super.a();
        d(s());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void cancel() {
        a();
        x();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j10) {
        w();
        if (this.f4560E == null || !isRunning()) {
            return;
        }
        if (C3290e.h()) {
            C3290e.b("LottieValueAnimator#doFrame");
        }
        long j11 = this.f4565y;
        float fN = (j11 != 0 ? j10 - j11 : 0L) / n();
        float f10 = this.f4566z;
        if (s()) {
            fN = -fN;
        }
        float f11 = f10 + fN;
        boolean zD = i.d(f11, q(), o());
        float f12 = this.f4566z;
        float fB = i.b(f11, q(), o());
        this.f4566z = fB;
        if (this.f4562G) {
            fB = (float) Math.floor(fB);
        }
        this.f4556A = fB;
        this.f4565y = j10;
        if (!this.f4562G || this.f4566z != f12) {
            i();
        }
        if (!zD) {
            if (getRepeatCount() == -1 || this.f4557B < getRepeatCount()) {
                f();
                this.f4557B++;
                if (getRepeatMode() == 2) {
                    this.f4564x = !this.f4564x;
                    B();
                } else {
                    float fO = s() ? o() : q();
                    this.f4566z = fO;
                    this.f4556A = fO;
                }
                this.f4565y = j10;
            } else {
                float fQ = this.f4563w < 0.0f ? q() : o();
                this.f4566z = fQ;
                this.f4556A = fQ;
                x();
                d(s());
            }
        }
        K();
        if (C3290e.h()) {
            C3290e.c("LottieValueAnimator#doFrame");
        }
    }

    @Override // android.animation.ValueAnimator
    public float getAnimatedFraction() {
        float fQ;
        float fO;
        float fQ2;
        if (this.f4560E == null) {
            return 0.0f;
        }
        if (s()) {
            fQ = o() - this.f4556A;
            fO = o();
            fQ2 = q();
        } else {
            fQ = this.f4556A - q();
            fO = o();
            fQ2 = q();
        }
        return fQ / (fO - fQ2);
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(l());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        C3296k c3296k = this.f4560E;
        if (c3296k == null) {
            return 0L;
        }
        return (long) c3296k.d();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.f4561F;
    }

    public void j() {
        this.f4560E = null;
        this.f4558C = -2.14748365E9f;
        this.f4559D = 2.14748365E9f;
    }

    public void k() {
        x();
        d(s());
    }

    public float l() {
        C3296k c3296k = this.f4560E;
        if (c3296k == null) {
            return 0.0f;
        }
        return (this.f4556A - c3296k.p()) / (this.f4560E.f() - this.f4560E.p());
    }

    public float m() {
        return this.f4556A;
    }

    public float o() {
        C3296k c3296k = this.f4560E;
        if (c3296k == null) {
            return 0.0f;
        }
        float f10 = this.f4559D;
        return f10 == 2.14748365E9f ? c3296k.f() : f10;
    }

    public float q() {
        C3296k c3296k = this.f4560E;
        if (c3296k == null) {
            return 0.0f;
        }
        float f10 = this.f4558C;
        return f10 == -2.14748365E9f ? c3296k.p() : f10;
    }

    public float r() {
        return this.f4563w;
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i10) {
        super.setRepeatMode(i10);
        if (i10 == 2 || !this.f4564x) {
            return;
        }
        this.f4564x = false;
        B();
    }

    public void u() {
        x();
        e();
    }

    public void v() {
        this.f4561F = true;
        h(s());
        E((int) (s() ? o() : q()));
        this.f4565y = 0L;
        this.f4557B = 0;
        w();
    }

    protected void w() {
        if (isRunning()) {
            y(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    protected void x() {
        y(true);
    }

    protected void y(boolean z10) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z10) {
            this.f4561F = false;
        }
    }

    public void z() {
        this.f4561F = true;
        w();
        this.f4565y = 0L;
        if (s() && m() == q()) {
            E(o());
        } else if (!s() && m() == o()) {
            E(q());
        }
        g();
    }
}
