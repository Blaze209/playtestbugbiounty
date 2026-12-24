package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.Property;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: compiled from: FloatingActionButtonImplLollipop.java */
/* JADX INFO: loaded from: classes2.dex */
class b extends a {

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private StateListAnimator f27755N;

    b(FloatingActionButton floatingActionButton, I8.b bVar) {
        super(floatingActionButton, bVar);
    }

    private StateListAnimator g0(float f10, float f11, float f12) {
        StateListAnimator stateListAnimator = new StateListAnimator();
        stateListAnimator.addState(a.f27693H, h0(f10, f12));
        stateListAnimator.addState(a.f27694I, h0(f10, f11));
        stateListAnimator.addState(a.f27695J, h0(f10, f11));
        stateListAnimator.addState(a.f27696K, h0(f10, f11));
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofFloat(this.f27722v, "elevation", f10).setDuration(0L));
        arrayList.add(ObjectAnimator.ofFloat(this.f27722v, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, 0.0f).setDuration(100L));
        animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
        animatorSet.setInterpolator(a.f27688C);
        stateListAnimator.addState(a.f27697L, animatorSet);
        stateListAnimator.addState(a.f27698M, h0(0.0f, 0.0f));
        return stateListAnimator;
    }

    private Animator h0(float f10, float f11) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(this.f27722v, "elevation", f10).setDuration(0L)).with(ObjectAnimator.ofFloat(this.f27722v, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, f11).setDuration(100L));
        animatorSet.setInterpolator(a.f27688C);
        return animatorSet;
    }

    @Override // com.google.android.material.floatingactionbutton.a
    void B() {
        d0();
    }

    @Override // com.google.android.material.floatingactionbutton.a
    void E(float f10, float f11, float f12) {
        if (this.f27722v.getStateListAnimator() == this.f27755N) {
            StateListAnimator stateListAnimatorG0 = g0(f10, f11, f12);
            this.f27755N = stateListAnimatorG0;
            this.f27722v.setStateListAnimator(stateListAnimatorG0);
        }
        if (X()) {
            d0();
        }
    }

    @Override // com.google.android.material.floatingactionbutton.a
    boolean J() {
        return false;
    }

    @Override // com.google.android.material.floatingactionbutton.a
    void T(ColorStateList colorStateList) {
        Drawable drawable = this.f27703c;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(H8.b.d(colorStateList));
        } else {
            super.T(colorStateList);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.a
    boolean X() {
        return this.f27723w.d() || !Z();
    }

    @Override // com.google.android.material.floatingactionbutton.a
    public float m() {
        return this.f27722v.getElevation();
    }

    @Override // com.google.android.material.floatingactionbutton.a
    void r(Rect rect) {
        if (this.f27723w.d()) {
            super.r(rect);
        } else if (Z()) {
            rect.set(0, 0, 0, 0);
        } else {
            int sizeDimension = (this.f27710j - this.f27722v.getSizeDimension()) / 2;
            rect.set(sizeDimension, sizeDimension, sizeDimension, sizeDimension);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.a
    void b0() {
    }

    @Override // com.google.android.material.floatingactionbutton.a
    void z() {
    }

    @Override // com.google.android.material.floatingactionbutton.a
    void D(int[] iArr) {
    }
}
