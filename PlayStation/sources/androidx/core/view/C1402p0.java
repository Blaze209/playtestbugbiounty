package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: androidx.core.view.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ViewPropertyAnimatorCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1402p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference<View> f16435a;

    /* JADX INFO: renamed from: androidx.core.view.p0$a */
    /* JADX INFO: compiled from: ViewPropertyAnimatorCompat.java */
    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC1404q0 f16436a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f16437b;

        a(InterfaceC1404q0 interfaceC1404q0, View view) {
            this.f16436a = interfaceC1404q0;
            this.f16437b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f16436a.a(this.f16437b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f16436a.b(this.f16437b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f16436a.c(this.f16437b);
        }
    }

    C1402p0(View view) {
        this.f16435a = new WeakReference<>(view);
    }

    private void i(View view, InterfaceC1404q0 interfaceC1404q0) {
        if (interfaceC1404q0 != null) {
            view.animate().setListener(new a(interfaceC1404q0, view));
        } else {
            view.animate().setListener(null);
        }
    }

    public C1402p0 b(float f10) {
        View view = this.f16435a.get();
        if (view != null) {
            view.animate().alpha(f10);
        }
        return this;
    }

    public void c() {
        View view = this.f16435a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public long d() {
        View view = this.f16435a.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    public C1402p0 f(long j10) {
        View view = this.f16435a.get();
        if (view != null) {
            view.animate().setDuration(j10);
        }
        return this;
    }

    public C1402p0 g(Interpolator interpolator) {
        View view = this.f16435a.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    public C1402p0 h(InterfaceC1404q0 interfaceC1404q0) {
        View view = this.f16435a.get();
        if (view != null) {
            i(view, interfaceC1404q0);
        }
        return this;
    }

    public C1402p0 j(long j10) {
        View view = this.f16435a.get();
        if (view != null) {
            view.animate().setStartDelay(j10);
        }
        return this;
    }

    public C1402p0 k(final InterfaceC1407s0 interfaceC1407s0) {
        final View view = this.f16435a.get();
        if (view != null) {
            view.animate().setUpdateListener(interfaceC1407s0 != null ? new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.core.view.o0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    interfaceC1407s0.a(view);
                }
            } : null);
        }
        return this;
    }

    public void l() {
        View view = this.f16435a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    public C1402p0 m(float f10) {
        View view = this.f16435a.get();
        if (view != null) {
            view.animate().translationY(f10);
        }
        return this;
    }
}
