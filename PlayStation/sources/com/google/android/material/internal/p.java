package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.transition.AbstractC1698k;
import java.util.Map;

/* JADX INFO: compiled from: TextScale.java */
/* JADX INFO: loaded from: classes2.dex */
public class p extends AbstractC1698k {

    /* JADX INFO: compiled from: TextScale.java */
    class a implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TextView f27898a;

        a(TextView textView) {
            this.f27898a = textView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            this.f27898a.setScaleX(fFloatValue);
            this.f27898a.setScaleY(fFloatValue);
        }
    }

    private void k0(androidx.transition.v vVar) {
        View view = vVar.f21020b;
        if (view instanceof TextView) {
            vVar.f21019a.put("android:textscale:scale", Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // androidx.transition.AbstractC1698k
    public void h(androidx.transition.v vVar) {
        k0(vVar);
    }

    @Override // androidx.transition.AbstractC1698k
    public void k(androidx.transition.v vVar) {
        k0(vVar);
    }

    @Override // androidx.transition.AbstractC1698k
    public Animator o(ViewGroup viewGroup, androidx.transition.v vVar, androidx.transition.v vVar2) {
        if (vVar == null || vVar2 == null || !(vVar.f21020b instanceof TextView)) {
            return null;
        }
        View view = vVar2.f21020b;
        if (!(view instanceof TextView)) {
            return null;
        }
        TextView textView = (TextView) view;
        Map<String, Object> map = vVar.f21019a;
        Map<String, Object> map2 = vVar2.f21019a;
        float fFloatValue = map.get("android:textscale:scale") != null ? ((Float) map.get("android:textscale:scale")).floatValue() : 1.0f;
        float fFloatValue2 = map2.get("android:textscale:scale") != null ? ((Float) map2.get("android:textscale:scale")).floatValue() : 1.0f;
        if (fFloatValue == fFloatValue2) {
            return null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, fFloatValue2);
        valueAnimatorOfFloat.addUpdateListener(new a(textView));
        return valueAnimatorOfFloat;
    }
}
