package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C1382f0;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;
import p243p8.f;
import p258q8.h;
import p258q8.i;
import p258q8.j;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Rect f28454c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final RectF f28455d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final RectF f28456e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int[] f28457f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f28458g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f28459h;

    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f28460a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f28461b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f28462c;

        a(boolean z10, View view, View view2) {
            this.f28460a = z10;
            this.f28461b = view;
            this.f28462c = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f28460a) {
                return;
            }
            this.f28461b.setVisibility(4);
            this.f28462c.setAlpha(1.0f);
            this.f28462c.setVisibility(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f28460a) {
                this.f28461b.setVisibility(0);
                this.f28462c.setAlpha(0.0f);
                this.f28462c.setVisibility(4);
            }
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f28464a;

        b(View view) {
            this.f28464a = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f28464a.invalidate();
        }
    }

    class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p363x8.d f28466a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Drawable f28467b;

        c(p363x8.d dVar, Drawable drawable) {
            this.f28466a = dVar;
            this.f28467b = drawable;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f28466a.setCircularRevealOverlayDrawable(null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f28466a.setCircularRevealOverlayDrawable(this.f28467b);
        }
    }

    class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p363x8.d f28469a;

        d(p363x8.d dVar) {
            this.f28469a = dVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            x8.d.e revealInfo = this.f28469a.getRevealInfo();
            revealInfo.f49569c = Float.MAX_VALUE;
            this.f28469a.setRevealInfo(revealInfo);
        }
    }

    protected static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public h f28471a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public j f28472b;

        protected e() {
        }
    }

    public FabTransformationBehavior() {
        this.f28454c = new Rect();
        this.f28455d = new RectF();
        this.f28456e = new RectF();
        this.f28457f = new int[2];
    }

    private ViewGroup K(View view) {
        View viewFindViewById = view.findViewById(f.f42630C);
        if (viewFindViewById != null) {
            return f0(viewFindViewById);
        }
        return ((view instanceof O8.b) || (view instanceof O8.a)) ? f0(((ViewGroup) view).getChildAt(0)) : f0(view);
    }

    private void L(View view, e eVar, i iVar, i iVar2, float f10, float f11, float f12, float f13, RectF rectF) {
        float fS = S(eVar, iVar, f10, f12);
        float fS2 = S(eVar, iVar2, f11, f13);
        Rect rect = this.f28454c;
        view.getWindowVisibleDisplayFrame(rect);
        RectF rectF2 = this.f28455d;
        rectF2.set(rect);
        RectF rectF3 = this.f28456e;
        T(view, rectF3);
        rectF3.offset(fS, fS2);
        rectF3.intersect(rectF2);
        rectF.set(rectF3);
    }

    private void M(View view, RectF rectF) {
        T(view, rectF);
        rectF.offset(this.f28458g, this.f28459h);
    }

    private Pair<i, i> N(float f10, float f11, boolean z10, e eVar) {
        i iVarE;
        i iVarE2;
        if (f10 == 0.0f || f11 == 0.0f) {
            iVarE = eVar.f28471a.e("translationXLinear");
            iVarE2 = eVar.f28471a.e("translationYLinear");
        } else if ((!z10 || f11 >= 0.0f) && (z10 || f11 <= 0.0f)) {
            iVarE = eVar.f28471a.e("translationXCurveDownwards");
            iVarE2 = eVar.f28471a.e("translationYCurveDownwards");
        } else {
            iVarE = eVar.f28471a.e("translationXCurveUpwards");
            iVarE2 = eVar.f28471a.e("translationYCurveUpwards");
        }
        return new Pair<>(iVarE, iVarE2);
    }

    private float O(View view, View view2, j jVar) {
        RectF rectF = this.f28455d;
        RectF rectF2 = this.f28456e;
        M(view, rectF);
        T(view2, rectF2);
        rectF2.offset(-Q(view, view2, jVar), 0.0f);
        return rectF.centerX() - rectF2.left;
    }

    private float P(View view, View view2, j jVar) {
        RectF rectF = this.f28455d;
        RectF rectF2 = this.f28456e;
        M(view, rectF);
        T(view2, rectF2);
        rectF2.offset(0.0f, -R(view, view2, jVar));
        return rectF.centerY() - rectF2.top;
    }

    private float Q(View view, View view2, j jVar) {
        float fCenterX;
        float fCenterX2;
        float f10;
        RectF rectF = this.f28455d;
        RectF rectF2 = this.f28456e;
        M(view, rectF);
        T(view2, rectF2);
        int i10 = jVar.f45194a & 7;
        if (i10 == 1) {
            fCenterX = rectF2.centerX();
            fCenterX2 = rectF.centerX();
        } else {
            if (i10 != 3) {
                if (i10 != 5) {
                    f10 = 0.0f;
                } else {
                    fCenterX = rectF2.right;
                    fCenterX2 = rectF.right;
                }
                return f10 + jVar.f45195b;
            }
            fCenterX = rectF2.left;
            fCenterX2 = rectF.left;
        }
        f10 = fCenterX - fCenterX2;
        return f10 + jVar.f45195b;
    }

    private float R(View view, View view2, j jVar) {
        float fCenterY;
        float fCenterY2;
        float f10;
        RectF rectF = this.f28455d;
        RectF rectF2 = this.f28456e;
        M(view, rectF);
        T(view2, rectF2);
        int i10 = jVar.f45194a & 112;
        if (i10 == 16) {
            fCenterY = rectF2.centerY();
            fCenterY2 = rectF.centerY();
        } else {
            if (i10 != 48) {
                if (i10 != 80) {
                    f10 = 0.0f;
                } else {
                    fCenterY = rectF2.bottom;
                    fCenterY2 = rectF.bottom;
                }
                return f10 + jVar.f45196c;
            }
            fCenterY = rectF2.top;
            fCenterY2 = rectF.top;
        }
        f10 = fCenterY - fCenterY2;
        return f10 + jVar.f45196c;
    }

    private float S(e eVar, i iVar, float f10, float f11) {
        long jC = iVar.c();
        long jD = iVar.d();
        i iVarE = eVar.f28471a.e("expansion");
        return p258q8.a.a(f10, f11, iVar.e().getInterpolation((((iVarE.c() + iVarE.d()) + 17) - jC) / jD));
    }

    private void T(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        int[] iArr = this.f28457f;
        view.getLocationInWindow(iArr);
        rectF.offsetTo(iArr[0], iArr[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    private void U(View view, View view2, boolean z10, boolean z11, e eVar, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ViewGroup viewGroupK;
        ObjectAnimator objectAnimatorOfFloat;
        if (view2 instanceof ViewGroup) {
            if (((view2 instanceof p363x8.d) && p363x8.c.f49562a == 0) || (viewGroupK = K(view2)) == null) {
                return;
            }
            if (z10) {
                if (!z11) {
                    p258q8.d.f45180a.set(viewGroupK, Float.valueOf(0.0f));
                }
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroupK, p258q8.d.f45180a, 1.0f);
            } else {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroupK, p258q8.d.f45180a, 0.0f);
            }
            eVar.f28471a.e("contentFade").a(objectAnimatorOfFloat);
            list.add(objectAnimatorOfFloat);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void V(View view, View view2, boolean z10, boolean z11, e eVar, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimatorOfInt;
        if (view2 instanceof p363x8.d) {
            p363x8.d dVar = (p363x8.d) view2;
            int iD0 = d0(view);
            int i10 = 16777215 & iD0;
            if (z10) {
                if (!z11) {
                    dVar.setCircularRevealScrimColor(iD0);
                }
                objectAnimatorOfInt = ObjectAnimator.ofInt(dVar, p363x8.d.C0581d.f49566a, i10);
            } else {
                objectAnimatorOfInt = ObjectAnimator.ofInt(dVar, p363x8.d.C0581d.f49566a, iD0);
            }
            objectAnimatorOfInt.setEvaluator(p258q8.c.b());
            eVar.f28471a.e("color").a(objectAnimatorOfInt);
            list.add(objectAnimatorOfInt);
        }
    }

    private void W(View view, View view2, boolean z10, e eVar, List<Animator> list) {
        float fQ = Q(view, view2, eVar.f28472b);
        float fR = R(view, view2, eVar.f28472b);
        Pair<i, i> pairN = N(fQ, fR, z10, eVar);
        i iVar = (i) pairN.first;
        i iVar2 = (i) pairN.second;
        Property property = View.TRANSLATION_X;
        if (!z10) {
            fQ = this.f28458g;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fQ);
        Property property2 = View.TRANSLATION_Y;
        if (!z10) {
            fR = this.f28459h;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, fR);
        iVar.a(objectAnimatorOfFloat);
        iVar2.a(objectAnimatorOfFloat2);
        list.add(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat2);
    }

    @TargetApi(21)
    private void X(View view, View view2, boolean z10, boolean z11, e eVar, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimatorOfFloat;
        float fU = C1382f0.u(view2) - C1382f0.u(view);
        if (z10) {
            if (!z11) {
                view2.setTranslationZ(-fU);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, 0.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, -fU);
        }
        eVar.f28471a.e("elevation").a(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void Y(View view, View view2, boolean z10, boolean z11, e eVar, float f10, float f11, List<Animator> list, List<Animator.AnimatorListener> list2) {
        Animator animatorA;
        if (view2 instanceof p363x8.d) {
            p363x8.d dVar = (p363x8.d) view2;
            float fO = O(view, view2, eVar.f28472b);
            float fP = P(view, view2, eVar.f28472b);
            ((FloatingActionButton) view).i(this.f28454c);
            float fWidth = this.f28454c.width() / 2.0f;
            i iVarE = eVar.f28471a.e("expansion");
            if (z10) {
                if (!z11) {
                    dVar.setRevealInfo(new x8.d.e(fO, fP, fWidth));
                }
                if (z11) {
                    fWidth = dVar.getRevealInfo().f49569c;
                }
                animatorA = p363x8.a.a(dVar, fO, fP, D8.a.b(fO, fP, 0.0f, 0.0f, f10, f11));
                animatorA.addListener(new d(dVar));
                b0(view2, iVarE.c(), (int) fO, (int) fP, fWidth, list);
            } else {
                float f12 = dVar.getRevealInfo().f49569c;
                Animator animatorA2 = p363x8.a.a(dVar, fO, fP, fWidth);
                int i10 = (int) fO;
                int i11 = (int) fP;
                b0(view2, iVarE.c(), i10, i11, f12, list);
                a0(view2, iVarE.c(), iVarE.d(), eVar.f28471a.f(), i10, i11, fWidth, list);
                animatorA = animatorA2;
            }
            iVarE.a(animatorA);
            list.add(animatorA);
            list2.add(p363x8.a.b(dVar));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void Z(View view, View view2, boolean z10, boolean z11, e eVar, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimatorOfInt;
        if ((view2 instanceof p363x8.d) && (view instanceof ImageView)) {
            p363x8.d dVar = (p363x8.d) view2;
            Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable == null) {
                return;
            }
            drawable.mutate();
            if (z10) {
                if (!z11) {
                    drawable.setAlpha(255);
                }
                objectAnimatorOfInt = ObjectAnimator.ofInt(drawable, p258q8.e.f45181b, 0);
            } else {
                objectAnimatorOfInt = ObjectAnimator.ofInt(drawable, p258q8.e.f45181b, 255);
            }
            objectAnimatorOfInt.addUpdateListener(new b(view2));
            eVar.f28471a.e("iconFade").a(objectAnimatorOfInt);
            list.add(objectAnimatorOfInt);
            list2.add(new c(dVar, drawable));
        }
    }

    private void a0(View view, long j10, long j11, long j12, int i10, int i11, float f10, List<Animator> list) {
        long j13 = j10 + j11;
        if (j13 < j12) {
            Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view, i10, i11, f10, f10);
            animatorCreateCircularReveal.setStartDelay(j13);
            animatorCreateCircularReveal.setDuration(j12 - j13);
            list.add(animatorCreateCircularReveal);
        }
    }

    private void b0(View view, long j10, int i10, int i11, float f10, List<Animator> list) {
        if (j10 > 0) {
            Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view, i10, i11, f10, f10);
            animatorCreateCircularReveal.setStartDelay(0L);
            animatorCreateCircularReveal.setDuration(j10);
            list.add(animatorCreateCircularReveal);
        }
    }

    private void c0(View view, View view2, boolean z10, boolean z11, e eVar, List<Animator> list, List<Animator.AnimatorListener> list2, RectF rectF) {
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        float fQ = Q(view, view2, eVar.f28472b);
        float fR = R(view, view2, eVar.f28472b);
        Pair<i, i> pairN = N(fQ, fR, z10, eVar);
        i iVar = (i) pairN.first;
        i iVar2 = (i) pairN.second;
        if (z10) {
            if (!z11) {
                view2.setTranslationX(-fQ);
                view2.setTranslationY(-fR);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, 0.0f);
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, 0.0f);
            L(view2, eVar, iVar, iVar2, -fQ, -fR, 0.0f, 0.0f, rectF);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, -fQ);
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, -fR);
        }
        iVar.a(objectAnimatorOfFloat);
        iVar2.a(objectAnimatorOfFloat2);
        list.add(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat2);
    }

    private int d0(View view) {
        ColorStateList colorStateListR = C1382f0.r(view);
        if (colorStateListR != null) {
            return colorStateListR.getColorForState(view.getDrawableState(), colorStateListR.getDefaultColor());
        }
        return 0;
    }

    private ViewGroup f0(View view) {
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    protected AnimatorSet J(View view, View view2, boolean z10, boolean z11) {
        e eVarE0 = e0(view2.getContext(), z10);
        if (z10) {
            this.f28458g = view.getTranslationX();
            this.f28459h = view.getTranslationY();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        X(view, view2, z10, z11, eVarE0, arrayList, arrayList2);
        RectF rectF = this.f28455d;
        c0(view, view2, z10, z11, eVarE0, arrayList, arrayList2, rectF);
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        W(view, view2, z10, eVarE0, arrayList);
        Z(view, view2, z10, z11, eVarE0, arrayList, arrayList2);
        Y(view, view2, z10, z11, eVarE0, fWidth, fHeight, arrayList, arrayList2);
        V(view, view2, z10, z11, eVarE0, arrayList, arrayList2);
        U(view, view2, z10, z11, eVarE0, arrayList, arrayList2);
        AnimatorSet animatorSet = new AnimatorSet();
        p258q8.b.a(animatorSet, arrayList);
        animatorSet.addListener(new a(z10, view2, view));
        int size = arrayList2.size();
        for (int i10 = 0; i10 < size; i10++) {
            animatorSet.addListener(arrayList2.get(i10));
        }
        return animatorSet;
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean e(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (view.getVisibility() == 8) {
            throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        }
        if (!(view2 instanceof FloatingActionButton)) {
            return false;
        }
        int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
        return expandedComponentIdHint == 0 || expandedComponentIdHint == view.getId();
    }

    protected abstract e e0(Context context, boolean z10);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void g(CoordinatorLayout.f fVar) {
        if (fVar.f15892h == 0) {
            fVar.f15892h = 80;
        }
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f28454c = new Rect();
        this.f28455d = new RectF();
        this.f28456e = new RectF();
        this.f28457f = new int[2];
    }
}
