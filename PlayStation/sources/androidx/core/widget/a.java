package androidx.core.widget;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.core.view.C1382f0;

/* JADX INFO: compiled from: AutoScrollHelper.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private static final int f16519K = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f16520A;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f16524E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    boolean f16525F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    boolean f16526G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    boolean f16527H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f16528I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f16529J;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final View f16532v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Runnable f16533w;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f16536z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final C0214a f16530q = new C0214a();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Interpolator f16531u = new AccelerateInterpolator();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float[] f16534x = {0.0f, 0.0f};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float[] f16535y = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private float[] f16521B = {0.0f, 0.0f};

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private float[] f16522C = {0.0f, 0.0f};

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private float[] f16523D = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: renamed from: androidx.core.widget.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoScrollHelper.java */
    private static class C0214a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f16537a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f16538b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f16539c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f16540d;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private float f16546j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f16547k;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f16541e = Long.MIN_VALUE;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f16545i = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f16542f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f16543g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f16544h = 0;

        C0214a() {
        }

        private float e(long j10) {
            long j11 = this.f16541e;
            if (j10 < j11) {
                return 0.0f;
            }
            long j12 = this.f16545i;
            if (j12 < 0 || j10 < j12) {
                return a.e((j10 - j11) / this.f16537a, 0.0f, 1.0f) * 0.5f;
            }
            float f10 = this.f16546j;
            return (1.0f - f10) + (f10 * a.e((j10 - j12) / this.f16547k, 0.0f, 1.0f));
        }

        private float g(float f10) {
            return ((-4.0f) * f10 * f10) + (f10 * 4.0f);
        }

        public void a() {
            if (this.f16542f == 0) {
                throw new RuntimeException("Cannot compute scroll delta before calling start()");
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float fG = g(e(jCurrentAnimationTimeMillis));
            long j10 = jCurrentAnimationTimeMillis - this.f16542f;
            this.f16542f = jCurrentAnimationTimeMillis;
            float f10 = j10 * fG;
            this.f16543g = (int) (this.f16539c * f10);
            this.f16544h = (int) (f10 * this.f16540d);
        }

        public int b() {
            return this.f16543g;
        }

        public int c() {
            return this.f16544h;
        }

        public int d() {
            float f10 = this.f16539c;
            return (int) (f10 / Math.abs(f10));
        }

        public int f() {
            float f10 = this.f16540d;
            return (int) (f10 / Math.abs(f10));
        }

        public boolean h() {
            return this.f16545i > 0 && AnimationUtils.currentAnimationTimeMillis() > this.f16545i + ((long) this.f16547k);
        }

        public void i() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f16547k = a.f((int) (jCurrentAnimationTimeMillis - this.f16541e), 0, this.f16538b);
            this.f16546j = e(jCurrentAnimationTimeMillis);
            this.f16545i = jCurrentAnimationTimeMillis;
        }

        public void j(int i10) {
            this.f16538b = i10;
        }

        public void k(int i10) {
            this.f16537a = i10;
        }

        public void l(float f10, float f11) {
            this.f16539c = f10;
            this.f16540d = f11;
        }

        public void m() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f16541e = jCurrentAnimationTimeMillis;
            this.f16545i = -1L;
            this.f16542f = jCurrentAnimationTimeMillis;
            this.f16546j = 0.5f;
            this.f16543g = 0;
            this.f16544h = 0;
        }
    }

    /* JADX INFO: compiled from: AutoScrollHelper.java */
    private class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = a.this;
            if (aVar.f16527H) {
                if (aVar.f16525F) {
                    aVar.f16525F = false;
                    aVar.f16530q.m();
                }
                C0214a c0214a = a.this.f16530q;
                if (c0214a.h() || !a.this.u()) {
                    a.this.f16527H = false;
                    return;
                }
                a aVar2 = a.this;
                if (aVar2.f16526G) {
                    aVar2.f16526G = false;
                    aVar2.c();
                }
                c0214a.a();
                a.this.j(c0214a.b(), c0214a.c());
                C1382f0.f0(a.this.f16532v, this);
            }
        }
    }

    public a(View view) {
        this.f16532v = view;
        float f10 = Resources.getSystem().getDisplayMetrics().density;
        float f11 = (int) ((1575.0f * f10) + 0.5f);
        o(f11, f11);
        float f12 = (int) ((f10 * 315.0f) + 0.5f);
        p(f12, f12);
        l(1);
        n(Float.MAX_VALUE, Float.MAX_VALUE);
        s(0.2f, 0.2f);
        t(1.0f, 1.0f);
        k(f16519K);
        r(500);
        q(500);
    }

    private float d(int i10, float f10, float f11, float f12) {
        float fH = h(this.f16534x[i10], f11, this.f16535y[i10], f10);
        if (fH == 0.0f) {
            return 0.0f;
        }
        float f13 = this.f16521B[i10];
        float f14 = this.f16522C[i10];
        float f15 = this.f16523D[i10];
        float f16 = f13 * f12;
        return fH > 0.0f ? e(fH * f16, f14, f15) : -e((-fH) * f16, f14, f15);
    }

    static float e(float f10, float f11, float f12) {
        if (f10 > f12) {
            return f12;
        }
        return f10 < f11 ? f11 : f10;
    }

    static int f(int i10, int i11, int i12) {
        if (i10 > i12) {
            return i12;
        }
        return i10 < i11 ? i11 : i10;
    }

    private float g(float f10, float f11) {
        if (f11 == 0.0f) {
            return 0.0f;
        }
        int i10 = this.f16536z;
        if (i10 == 0 || i10 == 1) {
            if (f10 < f11) {
                if (f10 >= 0.0f) {
                    return 1.0f - (f10 / f11);
                }
                if (this.f16527H && i10 == 1) {
                    return 1.0f;
                }
            }
        } else if (i10 == 2 && f10 < 0.0f) {
            return f10 / (-f11);
        }
        return 0.0f;
    }

    private float h(float f10, float f11, float f12, float f13) {
        float interpolation;
        float fE = e(f10 * f11, 0.0f, f12);
        float fG = g(f11 - f13, fE) - g(f13, fE);
        if (fG < 0.0f) {
            interpolation = -this.f16531u.getInterpolation(-fG);
        } else {
            if (fG <= 0.0f) {
                return 0.0f;
            }
            interpolation = this.f16531u.getInterpolation(fG);
        }
        return e(interpolation, -1.0f, 1.0f);
    }

    private void i() {
        if (this.f16525F) {
            this.f16527H = false;
        } else {
            this.f16530q.i();
        }
    }

    private void v() {
        int i10;
        if (this.f16533w == null) {
            this.f16533w = new b();
        }
        this.f16527H = true;
        this.f16525F = true;
        if (this.f16524E || (i10 = this.f16520A) <= 0) {
            this.f16533w.run();
        } else {
            C1382f0.g0(this.f16532v, this.f16533w, i10);
        }
        this.f16524E = true;
    }

    public abstract boolean a(int i10);

    public abstract boolean b(int i10);

    void c() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        this.f16532v.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    public abstract void j(int i10, int i11);

    public a k(int i10) {
        this.f16520A = i10;
        return this;
    }

    public a l(int i10) {
        this.f16536z = i10;
        return this;
    }

    public a m(boolean z10) {
        if (this.f16528I && !z10) {
            i();
        }
        this.f16528I = z10;
        return this;
    }

    public a n(float f10, float f11) {
        float[] fArr = this.f16535y;
        fArr[0] = f10;
        fArr[1] = f11;
        return this;
    }

    public a o(float f10, float f11) {
        float[] fArr = this.f16523D;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0016  */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.f16528I) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                i();
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    i();
                }
            }
            return this.f16529J && this.f16527H;
        }
        this.f16526G = true;
        this.f16524E = false;
        this.f16530q.l(d(0, motionEvent.getX(), view.getWidth(), this.f16532v.getWidth()), d(1, motionEvent.getY(), view.getHeight(), this.f16532v.getHeight()));
        if (!this.f16527H && u()) {
            v();
        }
        if (this.f16529J) {
            return false;
        }
    }

    public a p(float f10, float f11) {
        float[] fArr = this.f16522C;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    public a q(int i10) {
        this.f16530q.j(i10);
        return this;
    }

    public a r(int i10) {
        this.f16530q.k(i10);
        return this;
    }

    public a s(float f10, float f11) {
        float[] fArr = this.f16534x;
        fArr[0] = f10;
        fArr[1] = f11;
        return this;
    }

    public a t(float f10, float f11) {
        float[] fArr = this.f16521B;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    boolean u() {
        C0214a c0214a = this.f16530q;
        int iF = c0214a.f();
        int iD = c0214a.d();
        return (iF != 0 && b(iF)) || (iD != 0 && a(iD));
    }
}
