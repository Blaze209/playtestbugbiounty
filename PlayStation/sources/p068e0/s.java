package p068e0;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import java.util.Objects;
import p354x.C3236g0;
import p354x.X;

/* JADX INFO: compiled from: ScreenFlashView.java */
/* JADX INFO: loaded from: classes.dex */
public final class s extends View {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Window f31770q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private X.i f31771u;

    /* JADX INFO: compiled from: ScreenFlashView.java */
    class a implements X.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f31772a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ValueAnimator f31773b;

        a() {
        }

        @Override // x.X.i
        public void a(long j10, final X.j jVar) {
            C3236g0.a("ScreenFlashView", "ScreenFlash#apply");
            this.f31772a = s.this.getBrightness();
            s.this.setBrightness(1.0f);
            ValueAnimator valueAnimator = this.f31773b;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            s sVar = s.this;
            Objects.requireNonNull(jVar);
            this.f31773b = sVar.e(new Runnable() { // from class: e0.r
                @Override // java.lang.Runnable
                public final void run() {
                    jVar.a();
                }
            });
        }

        @Override // x.X.i
        public void clear() {
            C3236g0.a("ScreenFlashView", "ScreenFlash#clearScreenFlashUi");
            ValueAnimator valueAnimator = this.f31773b;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f31773b = null;
            }
            s.this.setAlpha(0.0f);
            s.this.setBrightness(this.f31772a);
        }
    }

    public s(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ValueAnimator e(Runnable runnable) {
        C3236g0.a("ScreenFlashView", "animateToFullOpacity");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(getVisibilityRampUpAnimationDurationMillis());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: e0.q
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f31768a.f(valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new b(runnable));
        valueAnimatorOfFloat.start();
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(ValueAnimator valueAnimator) {
        C3236g0.a("ScreenFlashView", "animateToFullOpacity: value = " + ((Float) valueAnimator.getAnimatedValue()).floatValue());
        setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    private void g(Window window) {
        if (this.f31770q != window) {
            this.f31771u = window == null ? null : new a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getBrightness() {
        Window window = this.f31770q;
        if (window != null) {
            return window.getAttributes().screenBrightness;
        }
        C3236g0.c("ScreenFlashView", "setBrightness: mScreenFlashWindow is null!");
        return Float.NaN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBrightness(float f10) {
        if (this.f31770q == null) {
            C3236g0.c("ScreenFlashView", "setBrightness: mScreenFlashWindow is null!");
            return;
        }
        if (Float.isNaN(f10)) {
            C3236g0.c("ScreenFlashView", "setBrightness: value is NaN!");
            return;
        }
        WindowManager.LayoutParams attributes = this.f31770q.getAttributes();
        attributes.screenBrightness = f10;
        this.f31770q.setAttributes(attributes);
        C3236g0.a("ScreenFlashView", "Brightness set to " + attributes.screenBrightness);
    }

    private void setScreenFlashUiInfo(X.i iVar) {
        C3236g0.a("ScreenFlashView", "setScreenFlashUiInfo: mCameraController is null!");
    }

    public X.i getScreenFlash() {
        return this.f31771u;
    }

    public long getVisibilityRampUpAnimationDurationMillis() {
        return 1000L;
    }

    public void setController(AbstractC2133a abstractC2133a) {
        D.s.b();
    }

    public void setScreenFlashWindow(Window window) {
        D.s.b();
        g(window);
        this.f31770q = window;
        setScreenFlashUiInfo(getScreenFlash());
    }

    public s(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public s(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public s(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        setBackgroundColor(-1);
        setAlpha(0.0f);
        setElevation(Float.MAX_VALUE);
    }

    /* JADX INFO: compiled from: ScreenFlashView.java */
    class b implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f31775a;

        b(Runnable runnable) {
            this.f31775a = runnable;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C3236g0.a("ScreenFlashView", "ScreenFlash#apply: onAnimationEnd");
            Runnable runnable = this.f31775a;
            if (runnable != null) {
                runnable.run();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }
}
