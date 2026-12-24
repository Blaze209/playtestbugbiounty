package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: androidx.transition.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Fade.java */
/* JADX INFO: loaded from: classes.dex */
public class C1690c extends L {

    /* JADX INFO: renamed from: androidx.transition.c$a */
    /* JADX INFO: compiled from: Fade.java */
    private static class a extends AnimatorListenerAdapter implements AbstractC1698k.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f20923a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f20924b = false;

        a(View view) {
            this.f20923a = view;
        }

        @Override // androidx.transition.AbstractC1698k.f
        public void b(AbstractC1698k abstractC1698k) {
            this.f20923a.setTag(C1695h.f20947d, Float.valueOf(this.f20923a.getVisibility() == 0 ? y.b(this.f20923a) : 0.0f));
        }

        @Override // androidx.transition.AbstractC1698k.f
        public void g(AbstractC1698k abstractC1698k) {
            this.f20923a.setTag(C1695h.f20947d, null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            y.e(this.f20923a, 1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f20923a.hasOverlappingRendering() && this.f20923a.getLayerType() == 0) {
                this.f20924b = true;
                this.f20923a.setLayerType(2, null);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z10) {
            if (this.f20924b) {
                this.f20923a.setLayerType(0, null);
            }
            if (z10) {
                return;
            }
            y.e(this.f20923a, 1.0f);
            y.a(this.f20923a);
        }

        @Override // androidx.transition.AbstractC1698k.f
        public void a(AbstractC1698k abstractC1698k) {
        }

        @Override // androidx.transition.AbstractC1698k.f
        public void d(AbstractC1698k abstractC1698k) {
        }

        @Override // androidx.transition.AbstractC1698k.f
        public void e(AbstractC1698k abstractC1698k) {
        }

        @Override // androidx.transition.AbstractC1698k.f
        public void f(AbstractC1698k abstractC1698k, boolean z10) {
        }
    }

    public C1690c(int i10) {
        q0(i10);
    }

    private Animator r0(View view, float f10, float f11) {
        if (f10 == f11) {
            return null;
        }
        y.e(view, f10);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, y.f21028b, f11);
        a aVar = new a(view);
        objectAnimatorOfFloat.addListener(aVar);
        B().a(aVar);
        return objectAnimatorOfFloat;
    }

    private static float s0(v vVar, float f10) {
        Float f11;
        return (vVar == null || (f11 = (Float) vVar.f21019a.get("android:fade:transitionAlpha")) == null) ? f10 : f11.floatValue();
    }

    @Override // androidx.transition.L, androidx.transition.AbstractC1698k
    public void k(v vVar) {
        super.k(vVar);
        Float fValueOf = (Float) vVar.f21020b.getTag(C1695h.f20947d);
        if (fValueOf == null) {
            fValueOf = vVar.f21020b.getVisibility() == 0 ? Float.valueOf(y.b(vVar.f21020b)) : Float.valueOf(0.0f);
        }
        vVar.f21019a.put("android:fade:transitionAlpha", fValueOf);
    }

    @Override // androidx.transition.L
    public Animator m0(ViewGroup viewGroup, View view, v vVar, v vVar2) {
        y.c(view);
        return r0(view, s0(vVar, 0.0f), 1.0f);
    }

    @Override // androidx.transition.L
    public Animator o0(ViewGroup viewGroup, View view, v vVar, v vVar2) {
        y.c(view);
        Animator animatorR0 = r0(view, s0(vVar, 1.0f), 0.0f);
        if (animatorR0 == null) {
            y.e(view, s0(vVar2, 1.0f));
        }
        return animatorR0;
    }

    public C1690c() {
    }
}
