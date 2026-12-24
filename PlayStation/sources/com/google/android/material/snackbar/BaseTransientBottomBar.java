package com.google.android.material.snackbar;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C1382f0;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.internal.u;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseTransientBottomBar<B extends BaseTransientBottomBar<B>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f28089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f28090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f28091c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final TimeInterpolator f28092d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final TimeInterpolator f28093e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final TimeInterpolator f28094f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ViewGroup f28095g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final o f28096h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.material.snackbar.a f28097i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f28098j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Runnable f28099k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f28100l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f28101m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f28102n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f28103o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f28104p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f28105q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f28106r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private List<m<B>> f28107s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Behavior f28108t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final AccessibilityManager f28109u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    com.google.android.material.snackbar.b.InterfaceC0338b f28110v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final TimeInterpolator f28085w = p258q8.a.f45175b;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final TimeInterpolator f28086x = p258q8.a.f45174a;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final TimeInterpolator f28087y = p258q8.a.f45177d;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final boolean f28082A = false;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final int[] f28083B = {p243p8.b.f42495W};

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final String f28084C = BaseTransientBottomBar.class.getSimpleName();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    static final Handler f28088z = new Handler(Looper.getMainLooper(), new h());

    public static class Behavior extends SwipeDismissBehavior<View> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final n f28111l = new n(this);

        /* JADX INFO: Access modifiers changed from: private */
        public void Q(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f28111l.c(baseTransientBottomBar);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        public boolean F(View view) {
            return this.f28111l.a(view);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            this.f28111l.b(coordinatorLayout, view, motionEvent);
            return super.k(coordinatorLayout, view, motionEvent);
        }
    }

    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f28112a;

        a(int i10) {
            this.f28112a = i10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.B(this.f28112a);
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            BaseTransientBottomBar.this.f28096h.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    class c implements ValueAnimator.AnimatorUpdateListener {
        c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            BaseTransientBottomBar.this.f28096h.setScaleX(fFloatValue);
            BaseTransientBottomBar.this.f28096h.setScaleY(fFloatValue);
        }
    }

    class d extends AnimatorListenerAdapter {
        d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.C();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BaseTransientBottomBar.this.f28097i.a(BaseTransientBottomBar.this.f28091c - BaseTransientBottomBar.this.f28089a, BaseTransientBottomBar.this.f28089a);
        }
    }

    class e implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f28117a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f28118b;

        e(int i10) {
            this.f28118b = i10;
            this.f28117a = i10;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (BaseTransientBottomBar.f28082A) {
                C1382f0.Y(BaseTransientBottomBar.this.f28096h, iIntValue - this.f28117a);
            } else {
                BaseTransientBottomBar.this.f28096h.setTranslationY(iIntValue);
            }
            this.f28117a = iIntValue;
        }
    }

    class f extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f28120a;

        f(int i10) {
            this.f28120a = i10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.B(this.f28120a);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BaseTransientBottomBar.this.f28097i.b(0, BaseTransientBottomBar.this.f28090b);
        }
    }

    class g implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f28122a = 0;

        g() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (BaseTransientBottomBar.f28082A) {
                C1382f0.Y(BaseTransientBottomBar.this.f28096h, iIntValue - this.f28122a);
            } else {
                BaseTransientBottomBar.this.f28096h.setTranslationY(iIntValue);
            }
            this.f28122a = iIntValue;
        }
    }

    class h implements Handler.Callback {
        h() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 0) {
                ((BaseTransientBottomBar) message.obj).H();
                return true;
            }
            if (i10 != 1) {
                return false;
            }
            ((BaseTransientBottomBar) message.obj).v(message.arg1);
            return true;
        }
    }

    class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseTransientBottomBar.this.B(3);
        }
    }

    class j implements SwipeDismissBehavior.c {
        j() {
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.c
        public void a(View view) {
            if (view.getParent() != null) {
                view.setVisibility(8);
            }
            BaseTransientBottomBar.this.p(0);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.c
        public void b(int i10) {
            if (i10 == 0) {
                com.google.android.material.snackbar.b.c().k(BaseTransientBottomBar.this.f28110v);
            } else if (i10 == 1 || i10 == 2) {
                com.google.android.material.snackbar.b.c().j(BaseTransientBottomBar.this.f28110v);
            }
        }
    }

    class k implements Runnable {
        k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            o oVar = BaseTransientBottomBar.this.f28096h;
            if (oVar == null) {
                return;
            }
            if (oVar.getParent() != null) {
                BaseTransientBottomBar.this.f28096h.setVisibility(0);
            }
            if (BaseTransientBottomBar.this.f28096h.getAnimationMode() == 1) {
                BaseTransientBottomBar.this.J();
            } else {
                BaseTransientBottomBar.this.L();
            }
        }
    }

    class l extends AnimatorListenerAdapter {
        l() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.C();
        }
    }

    public static class n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.google.android.material.snackbar.b.InterfaceC0338b f28128a;

        public n(SwipeDismissBehavior<?> swipeDismissBehavior) {
            swipeDismissBehavior.M(0.1f);
            swipeDismissBehavior.K(0.6f);
            swipeDismissBehavior.N(0);
        }

        public boolean a(View view) {
            return view instanceof o;
        }

        public void b(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                if (coordinatorLayout.C(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                    com.google.android.material.snackbar.b.c().j(this.f28128a);
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                com.google.android.material.snackbar.b.c().k(this.f28128a);
            }
        }

        public void c(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f28128a = baseTransientBottomBar.f28110v;
        }
    }

    protected static class o extends FrameLayout {

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        private static final View.OnTouchListener f28129E = new a();

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private ColorStateList f28130A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private PorterDuff.Mode f28131B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private Rect f28132C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private boolean f28133D;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private BaseTransientBottomBar<?> f28134q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        J8.k f28135u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f28136v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final float f28137w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final float f28138x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final int f28139y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final int f28140z;

        class a implements View.OnTouchListener {
            a() {
            }

            @Override // android.view.View.OnTouchListener
            @SuppressLint({"ClickableViewAccessibility"})
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        }

        protected o(Context context, AttributeSet attributeSet) {
            super(N8.a.c(context, attributeSet, 0, 0), attributeSet);
            Context context2 = getContext();
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, p243p8.l.f42883N5);
            if (typedArrayObtainStyledAttributes.hasValue(p243p8.l.f42946U5)) {
                C1382f0.v0(this, typedArrayObtainStyledAttributes.getDimensionPixelSize(p243p8.l.f42946U5, 0));
            }
            this.f28136v = typedArrayObtainStyledAttributes.getInt(p243p8.l.f42910Q5, 0);
            if (typedArrayObtainStyledAttributes.hasValue(p243p8.l.f42964W5) || typedArrayObtainStyledAttributes.hasValue(p243p8.l.f42973X5)) {
                this.f28135u = J8.k.e(context2, attributeSet, 0, 0).m();
            }
            this.f28137w = typedArrayObtainStyledAttributes.getFloat(p243p8.l.f42919R5, 1.0f);
            setBackgroundTintList(G8.c.a(context2, typedArrayObtainStyledAttributes, p243p8.l.f42928S5));
            setBackgroundTintMode(u.i(typedArrayObtainStyledAttributes.getInt(p243p8.l.f42937T5, -1), PorterDuff.Mode.SRC_IN));
            this.f28138x = typedArrayObtainStyledAttributes.getFloat(p243p8.l.f42901P5, 1.0f);
            this.f28139y = typedArrayObtainStyledAttributes.getDimensionPixelSize(p243p8.l.f42892O5, -1);
            this.f28140z = typedArrayObtainStyledAttributes.getDimensionPixelSize(p243p8.l.f42955V5, -1);
            typedArrayObtainStyledAttributes.recycle();
            setOnTouchListener(f28129E);
            setFocusable(true);
            if (getBackground() == null) {
                C1382f0.r0(this, c());
            }
        }

        private Drawable c() {
            int iK = p393z8.a.k(this, p243p8.b.f42525s, p243p8.b.f42519m, getBackgroundOverlayColorAlpha());
            J8.k kVar = this.f28135u;
            Drawable drawableO = kVar != null ? BaseTransientBottomBar.o(iK, kVar) : BaseTransientBottomBar.n(iK, getResources());
            if (this.f28130A == null) {
                return androidx.core.graphics.drawable.a.r(drawableO);
            }
            Drawable drawableR = androidx.core.graphics.drawable.a.r(drawableO);
            androidx.core.graphics.drawable.a.o(drawableR, this.f28130A);
            return drawableR;
        }

        private void d(ViewGroup.MarginLayoutParams marginLayoutParams) {
            this.f28132C = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }

        private void setBaseTransientBottomBar(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f28134q = baseTransientBottomBar;
        }

        void b(ViewGroup viewGroup) {
            this.f28133D = true;
            viewGroup.addView(this);
            this.f28133D = false;
        }

        float getActionTextColorAlpha() {
            return this.f28138x;
        }

        int getAnimationMode() {
            return this.f28136v;
        }

        float getBackgroundOverlayColorAlpha() {
            return this.f28137w;
        }

        int getMaxInlineActionWidth() {
            return this.f28140z;
        }

        int getMaxWidth() {
            return this.f28139y;
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onAttachedToWindow() {
            super.onAttachedToWindow();
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f28134q;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.y();
            }
            C1382f0.k0(this);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f28134q;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.z();
            }
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
            super.onLayout(z10, i10, i11, i12, i13);
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f28134q;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.A();
            }
        }

        @Override // android.widget.FrameLayout, android.view.View
        protected void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            if (this.f28139y > 0) {
                int measuredWidth = getMeasuredWidth();
                int i12 = this.f28139y;
                if (measuredWidth > i12) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), i11);
                }
            }
        }

        void setAnimationMode(int i10) {
            this.f28136v = i10;
        }

        @Override // android.view.View
        public void setBackground(Drawable drawable) {
            setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundDrawable(Drawable drawable) {
            if (drawable != null && this.f28130A != null) {
                drawable = androidx.core.graphics.drawable.a.r(drawable.mutate());
                androidx.core.graphics.drawable.a.o(drawable, this.f28130A);
                androidx.core.graphics.drawable.a.p(drawable, this.f28131B);
            }
            super.setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundTintList(ColorStateList colorStateList) {
            this.f28130A = colorStateList;
            if (getBackground() != null) {
                Drawable drawableR = androidx.core.graphics.drawable.a.r(getBackground().mutate());
                androidx.core.graphics.drawable.a.o(drawableR, colorStateList);
                androidx.core.graphics.drawable.a.p(drawableR, this.f28131B);
                if (drawableR != getBackground()) {
                    super.setBackgroundDrawable(drawableR);
                }
            }
        }

        @Override // android.view.View
        public void setBackgroundTintMode(PorterDuff.Mode mode) {
            this.f28131B = mode;
            if (getBackground() != null) {
                Drawable drawableR = androidx.core.graphics.drawable.a.r(getBackground().mutate());
                androidx.core.graphics.drawable.a.p(drawableR, mode);
                if (drawableR != getBackground()) {
                    super.setBackgroundDrawable(drawableR);
                }
            }
        }

        @Override // android.view.View
        public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
            super.setLayoutParams(layoutParams);
            if (this.f28133D || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                return;
            }
            d((ViewGroup.MarginLayoutParams) layoutParams);
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f28134q;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.N();
            }
        }

        @Override // android.view.View
        public void setOnClickListener(View.OnClickListener onClickListener) {
            setOnTouchListener(onClickListener != null ? null : f28129E);
            super.setOnClickListener(onClickListener);
        }
    }

    private void D() {
        this.f28103o = m();
        N();
    }

    private void E(CoordinatorLayout.f fVar) {
        SwipeDismissBehavior<? extends View> swipeDismissBehaviorS = this.f28108t;
        if (swipeDismissBehaviorS == null) {
            swipeDismissBehaviorS = s();
        }
        if (swipeDismissBehaviorS instanceof Behavior) {
            ((Behavior) swipeDismissBehaviorS).Q(this);
        }
        swipeDismissBehaviorS.L(new j());
        fVar.o(swipeDismissBehaviorS);
        if (r() == null) {
            fVar.f15891g = 80;
        }
    }

    private boolean G() {
        return this.f28104p > 0 && !this.f28098j && x();
    }

    private void I() {
        if (F()) {
            k();
            return;
        }
        if (this.f28096h.getParent() != null) {
            this.f28096h.setVisibility(0);
        }
        C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J() {
        ValueAnimator valueAnimatorQ = q(0.0f, 1.0f);
        ValueAnimator valueAnimatorT = t(0.8f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorQ, valueAnimatorT);
        animatorSet.setDuration(this.f28089a);
        animatorSet.addListener(new l());
        animatorSet.start();
    }

    private void K(int i10) {
        ValueAnimator valueAnimatorQ = q(1.0f, 0.0f);
        valueAnimatorQ.setDuration(this.f28090b);
        valueAnimatorQ.addListener(new a(i10));
        valueAnimatorQ.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L() {
        int iU = u();
        if (f28082A) {
            C1382f0.Y(this.f28096h, iU);
        } else {
            this.f28096h.setTranslationY(iU);
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(iU, 0);
        valueAnimator.setInterpolator(this.f28093e);
        valueAnimator.setDuration(this.f28091c);
        valueAnimator.addListener(new d());
        valueAnimator.addUpdateListener(new e(iU));
        valueAnimator.start();
    }

    private void M(int i10) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(0, u());
        valueAnimator.setInterpolator(this.f28093e);
        valueAnimator.setDuration(this.f28091c);
        valueAnimator.addListener(new f(i10));
        valueAnimator.addUpdateListener(new g());
        valueAnimator.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N() {
        ViewGroup.LayoutParams layoutParams = this.f28096h.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            Log.w(f28084C, "Unable to update margins because layout params are not MarginLayoutParams");
            return;
        }
        if (this.f28096h.f28132C == null) {
            Log.w(f28084C, "Unable to update margins because original view margins are not set");
            return;
        }
        if (this.f28096h.getParent() == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int i10 = this.f28096h.f28132C.bottom + (r() != null ? this.f28103o : this.f28100l);
        int i11 = this.f28096h.f28132C.left + this.f28101m;
        int i12 = this.f28096h.f28132C.right + this.f28102n;
        int i13 = this.f28096h.f28132C.top;
        boolean z10 = (marginLayoutParams.bottomMargin == i10 && marginLayoutParams.leftMargin == i11 && marginLayoutParams.rightMargin == i12 && marginLayoutParams.topMargin == i13) ? false : true;
        if (z10) {
            marginLayoutParams.bottomMargin = i10;
            marginLayoutParams.leftMargin = i11;
            marginLayoutParams.rightMargin = i12;
            marginLayoutParams.topMargin = i13;
            this.f28096h.requestLayout();
        }
        if ((z10 || this.f28105q != this.f28104p) && Build.VERSION.SDK_INT >= 29 && G()) {
            this.f28096h.removeCallbacks(this.f28099k);
            this.f28096h.post(this.f28099k);
        }
    }

    private void l(int i10) {
        if (this.f28096h.getAnimationMode() == 1) {
            K(i10);
        } else {
            M(i10);
        }
    }

    private int m() {
        if (r() == null) {
            return 0;
        }
        int[] iArr = new int[2];
        r().getLocationOnScreen(iArr);
        int i10 = iArr[1];
        int[] iArr2 = new int[2];
        this.f28095g.getLocationOnScreen(iArr2);
        return (iArr2[1] + this.f28095g.getHeight()) - i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static GradientDrawable n(int i10, Resources resources) {
        float dimension = resources.getDimension(p243p8.d.f42603s0);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dimension);
        gradientDrawable.setColor(i10);
        return gradientDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static J8.g o(int i10, J8.k kVar) {
        J8.g gVar = new J8.g(kVar);
        gVar.Z(ColorStateList.valueOf(i10));
        return gVar;
    }

    private ValueAnimator q(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f28092d);
        valueAnimatorOfFloat.addUpdateListener(new b());
        return valueAnimatorOfFloat;
    }

    private ValueAnimator t(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f28094f);
        valueAnimatorOfFloat.addUpdateListener(new c());
        return valueAnimatorOfFloat;
    }

    private int u() {
        int height = this.f28096h.getHeight();
        ViewGroup.LayoutParams layoutParams = this.f28096h.getLayoutParams();
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? height + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : height;
    }

    private boolean x() {
        ViewGroup.LayoutParams layoutParams = this.f28096h.getLayoutParams();
        return (layoutParams instanceof CoordinatorLayout.f) && (((CoordinatorLayout.f) layoutParams).f() instanceof SwipeDismissBehavior);
    }

    void A() {
        if (this.f28106r) {
            I();
            this.f28106r = false;
        }
    }

    void B(int i10) {
        com.google.android.material.snackbar.b.c().h(this.f28110v);
        List<m<B>> list = this.f28107s;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f28107s.get(size).a(this, i10);
            }
        }
        ViewParent parent = this.f28096h.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f28096h);
        }
    }

    void C() {
        com.google.android.material.snackbar.b.c().i(this.f28110v);
        List<m<B>> list = this.f28107s;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f28107s.get(size).b(this);
            }
        }
    }

    boolean F() {
        AccessibilityManager accessibilityManager = this.f28109u;
        if (accessibilityManager == null) {
            return true;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1);
        return enabledAccessibilityServiceList != null && enabledAccessibilityServiceList.isEmpty();
    }

    final void H() {
        if (this.f28096h.getParent() == null) {
            ViewGroup.LayoutParams layoutParams = this.f28096h.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.f) {
                E((CoordinatorLayout.f) layoutParams);
            }
            this.f28096h.b(this.f28095g);
            D();
            this.f28096h.setVisibility(4);
        }
        if (C1382f0.R(this.f28096h)) {
            I();
        } else {
            this.f28106r = true;
        }
    }

    void k() {
        this.f28096h.post(new k());
    }

    protected void p(int i10) {
        com.google.android.material.snackbar.b.c().b(this.f28110v, i10);
    }

    public View r() {
        return null;
    }

    protected SwipeDismissBehavior<? extends View> s() {
        return new Behavior();
    }

    final void v(int i10) {
        if (F() && this.f28096h.getVisibility() == 0) {
            l(i10);
        } else {
            B(i10);
        }
    }

    public boolean w() {
        return com.google.android.material.snackbar.b.c().e(this.f28110v);
    }

    void y() {
        WindowInsets rootWindowInsets;
        if (Build.VERSION.SDK_INT < 29 || (rootWindowInsets = this.f28096h.getRootWindowInsets()) == null) {
            return;
        }
        this.f28104p = rootWindowInsets.getMandatorySystemGestureInsets().bottom;
        N();
    }

    void z() {
        if (w()) {
            f28088z.post(new i());
        }
    }

    public static abstract class m<B> {
        public void b(B b10) {
        }

        public void a(B b10, int i10) {
        }
    }
}
