package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.util.ArrayList;

/* JADX INFO: compiled from: StateListAnimator.java */
/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<b> f27869a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f27870b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ValueAnimator f27871c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Animator.AnimatorListener f27872d = new a();

    /* JADX INFO: compiled from: StateListAnimator.java */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            l lVar = l.this;
            if (lVar.f27871c == animator) {
                lVar.f27871c = null;
            }
        }
    }

    /* JADX INFO: compiled from: StateListAnimator.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int[] f27874a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ValueAnimator f27875b;

        b(int[] iArr, ValueAnimator valueAnimator) {
            this.f27874a = iArr;
            this.f27875b = valueAnimator;
        }
    }

    public void a(int[] iArr, ValueAnimator valueAnimator) {
        b bVar = new b(iArr, valueAnimator);
        valueAnimator.addListener(this.f27872d);
        this.f27869a.add(bVar);
    }
}
