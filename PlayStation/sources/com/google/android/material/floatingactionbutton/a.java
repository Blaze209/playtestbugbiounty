package com.google.android.material.floatingactionbutton;

import J8.n;
import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.FloatEvaluator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.core.view.C1382f0;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: FloatingActionButtonImpl.java */
/* JADX INFO: loaded from: classes2.dex */
class a {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    static final TimeInterpolator f27688C = p258q8.a.f45176c;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final int f27689D = p243p8.b.f42479G;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final int f27690E = p243p8.b.f42488P;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final int f27691F = p243p8.b.f42480H;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final int f27692G = p243p8.b.f42486N;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    static final int[] f27693H = {R.attr.state_pressed, R.attr.state_enabled};

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    static final int[] f27694I = {R.attr.state_hovered, R.attr.state_focused, R.attr.state_enabled};

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    static final int[] f27695J = {R.attr.state_focused, R.attr.state_enabled};

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    static final int[] f27696K = {R.attr.state_hovered, R.attr.state_enabled};

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    static final int[] f27697L = {R.attr.state_enabled};

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    static final int[] f27698M = new int[0];

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private ViewTreeObserver.OnPreDrawListener f27700B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    J8.k f27701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    J8.g f27702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Drawable f27703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Drawable f27704d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f27705e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float f27707g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f27708h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f27709i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f27710j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.android.material.internal.l f27711k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Animator f27712l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private p258q8.h f27713m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private p258q8.h f27714n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f27715o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f27717q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ArrayList<Animator.AnimatorListener> f27719s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ArrayList<Animator.AnimatorListener> f27720t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ArrayList<j> f27721u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final FloatingActionButton f27722v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final I8.b f27723w;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f27706f = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f27716p = 1.0f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f27718r = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Rect f27724x = new Rect();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final RectF f27725y = new RectF();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final RectF f27726z = new RectF();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final Matrix f27699A = new Matrix();

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    class C0332a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f27727a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f27728b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ k f27729c;

        C0332a(boolean z10, k kVar) {
            this.f27728b = z10;
            this.f27729c = kVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f27727a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a.this.f27718r = 0;
            a.this.f27712l = null;
            if (this.f27727a) {
                return;
            }
            FloatingActionButton floatingActionButton = a.this.f27722v;
            boolean z10 = this.f27728b;
            floatingActionButton.b(z10 ? 8 : 4, z10);
            k kVar = this.f27729c;
            if (kVar != null) {
                kVar.b();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            a.this.f27722v.b(0, this.f27728b);
            a.this.f27718r = 1;
            a.this.f27712l = animator;
            this.f27727a = false;
        }
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f27731a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ k f27732b;

        b(boolean z10, k kVar) {
            this.f27731a = z10;
            this.f27732b = kVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a.this.f27718r = 0;
            a.this.f27712l = null;
            k kVar = this.f27732b;
            if (kVar != null) {
                kVar.a();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            a.this.f27722v.b(0, this.f27731a);
            a.this.f27718r = 2;
            a.this.f27712l = animator;
        }
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    class c extends p258q8.g {
        c() {
        }

        @Override // android.animation.TypeEvaluator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Matrix evaluate(float f10, Matrix matrix, Matrix matrix2) {
            a.this.f27716p = f10;
            return super.evaluate(f10, matrix, matrix2);
        }
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    class d implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f27735a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f27736b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f27737c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f27738d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ float f27739e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ float f27740f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ float f27741g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Matrix f27742h;

        d(float f10, float f11, float f12, float f13, float f14, float f15, float f16, Matrix matrix) {
            this.f27735a = f10;
            this.f27736b = f11;
            this.f27737c = f12;
            this.f27738d = f13;
            this.f27739e = f14;
            this.f27740f = f15;
            this.f27741g = f16;
            this.f27742h = matrix;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            a.this.f27722v.setAlpha(p258q8.a.b(this.f27735a, this.f27736b, 0.0f, 0.2f, fFloatValue));
            a.this.f27722v.setScaleX(p258q8.a.a(this.f27737c, this.f27738d, fFloatValue));
            a.this.f27722v.setScaleY(p258q8.a.a(this.f27739e, this.f27738d, fFloatValue));
            a.this.f27716p = p258q8.a.a(this.f27740f, this.f27741g, fFloatValue);
            a.this.h(p258q8.a.a(this.f27740f, this.f27741g, fFloatValue), this.f27742h);
            a.this.f27722v.setImageMatrix(this.f27742h);
        }
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    class e implements TypeEvaluator<Float> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        FloatEvaluator f27744a = new FloatEvaluator();

        e() {
        }

        @Override // android.animation.TypeEvaluator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float evaluate(float f10, Float f11, Float f12) {
            float fFloatValue = this.f27744a.evaluate(f10, (Number) f11, (Number) f12).floatValue();
            if (fFloatValue < 0.1f) {
                fFloatValue = 0.0f;
            }
            return Float.valueOf(fFloatValue);
        }
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    class f implements ViewTreeObserver.OnPreDrawListener {
        f() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            a.this.G();
            return true;
        }
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    private class g extends m {
        g() {
            super(a.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.a.m
        protected float a() {
            return 0.0f;
        }
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    private class h extends m {
        h() {
            super(a.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.a.m
        protected float a() {
            a aVar = a.this;
            return aVar.f27707g + aVar.f27708h;
        }
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    private class i extends m {
        i() {
            super(a.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.a.m
        protected float a() {
            a aVar = a.this;
            return aVar.f27707g + aVar.f27709i;
        }
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    interface j {
        void a();

        void b();
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    interface k {
        void a();

        void b();
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    private class l extends m {
        l() {
            super(a.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.a.m
        protected float a() {
            return a.this.f27707g;
        }
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    private abstract class m extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f27751a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f27752b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f27753c;

        private m() {
        }

        protected abstract float a();

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a.this.e0((int) this.f27753c);
            this.f27751a = false;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (!this.f27751a) {
                J8.g gVar = a.this.f27702b;
                this.f27752b = gVar == null ? 0.0f : gVar.u();
                this.f27753c = a();
                this.f27751a = true;
            }
            a aVar = a.this;
            float f10 = this.f27752b;
            aVar.e0((int) (f10 + ((this.f27753c - f10) * valueAnimator.getAnimatedFraction())));
        }

        /* synthetic */ m(a aVar, C0332a c0332a) {
            this();
        }
    }

    a(FloatingActionButton floatingActionButton, I8.b bVar) {
        this.f27722v = floatingActionButton;
        this.f27723w = bVar;
        com.google.android.material.internal.l lVar = new com.google.android.material.internal.l();
        this.f27711k = lVar;
        lVar.a(f27693H, k(new i()));
        lVar.a(f27694I, k(new h()));
        lVar.a(f27695J, k(new h()));
        lVar.a(f27696K, k(new h()));
        lVar.a(f27697L, k(new l()));
        lVar.a(f27698M, k(new g()));
        this.f27715o = floatingActionButton.getRotation();
    }

    private boolean Y() {
        return C1382f0.R(this.f27722v) && !this.f27722v.isInEditMode();
    }

    private void f0(ObjectAnimator objectAnimator) {
        if (Build.VERSION.SDK_INT != 26) {
            return;
        }
        objectAnimator.setEvaluator(new e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(float f10, Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.f27722v.getDrawable();
        if (drawable == null || this.f27717q == 0) {
            return;
        }
        RectF rectF = this.f27725y;
        RectF rectF2 = this.f27726z;
        rectF.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        int i10 = this.f27717q;
        rectF2.set(0.0f, 0.0f, i10, i10);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        int i11 = this.f27717q;
        matrix.postScale(f10, f10, i11 / 2.0f, i11 / 2.0f);
    }

    private AnimatorSet i(p258q8.h hVar, float f10, float f11, float f12) {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f27722v, (Property<FloatingActionButton, Float>) View.ALPHA, f10);
        hVar.e("opacity").a(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f27722v, (Property<FloatingActionButton, Float>) View.SCALE_X, f11);
        hVar.e("scale").a(objectAnimatorOfFloat2);
        f0(objectAnimatorOfFloat2);
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f27722v, (Property<FloatingActionButton, Float>) View.SCALE_Y, f11);
        hVar.e("scale").a(objectAnimatorOfFloat3);
        f0(objectAnimatorOfFloat3);
        arrayList.add(objectAnimatorOfFloat3);
        h(f12, this.f27699A);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(this.f27722v, new p258q8.f(), new c(), new Matrix(this.f27699A));
        hVar.e("iconScale").a(objectAnimatorOfObject);
        arrayList.add(objectAnimatorOfObject);
        AnimatorSet animatorSet = new AnimatorSet();
        p258q8.b.a(animatorSet, arrayList);
        return animatorSet;
    }

    private AnimatorSet j(float f10, float f11, float f12, int i10, int i11) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new d(this.f27722v.getAlpha(), f10, this.f27722v.getScaleX(), f11, this.f27722v.getScaleY(), this.f27716p, f12, new Matrix(this.f27699A)));
        arrayList.add(valueAnimatorOfFloat);
        p258q8.b.a(animatorSet, arrayList);
        animatorSet.setDuration(E8.e.f(this.f27722v.getContext(), i10, this.f27722v.getContext().getResources().getInteger(p243p8.g.f42681b)));
        animatorSet.setInterpolator(E8.e.g(this.f27722v.getContext(), i11, p258q8.a.f45175b));
        return animatorSet;
    }

    private ValueAnimator k(m mVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(f27688C);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(mVar);
        valueAnimator.addUpdateListener(mVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    private ViewTreeObserver.OnPreDrawListener q() {
        if (this.f27700B == null) {
            this.f27700B = new f();
        }
        return this.f27700B;
    }

    void A() {
        J8.g gVar = this.f27702b;
        if (gVar != null) {
            J8.h.f(this.f27722v, gVar);
        }
        if (J()) {
            this.f27722v.getViewTreeObserver().addOnPreDrawListener(q());
        }
    }

    void B() {
        throw null;
    }

    void C() {
        ViewTreeObserver viewTreeObserver = this.f27722v.getViewTreeObserver();
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.f27700B;
        if (onPreDrawListener != null) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            this.f27700B = null;
        }
    }

    void D(int[] iArr) {
        throw null;
    }

    void E(float f10, float f11, float f12) {
        throw null;
    }

    void F(Rect rect) {
        p340w0.f.h(this.f27704d, "Didn't initialize content background");
        if (!X()) {
            this.f27723w.c(this.f27704d);
        } else {
            this.f27723w.c(new InsetDrawable(this.f27704d, rect.left, rect.top, rect.right, rect.bottom));
        }
    }

    void G() {
        float rotation = this.f27722v.getRotation();
        if (this.f27715o != rotation) {
            this.f27715o = rotation;
            b0();
        }
    }

    void H() {
        ArrayList<j> arrayList = this.f27721u;
        if (arrayList != null) {
            Iterator<j> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }
    }

    void I() {
        ArrayList<j> arrayList = this.f27721u;
        if (arrayList != null) {
            Iterator<j> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        }
    }

    boolean J() {
        throw null;
    }

    void K(ColorStateList colorStateList) {
        J8.g gVar = this.f27702b;
        if (gVar != null) {
            gVar.setTintList(colorStateList);
        }
    }

    void L(PorterDuff.Mode mode) {
        J8.g gVar = this.f27702b;
        if (gVar != null) {
            gVar.setTintMode(mode);
        }
    }

    final void M(float f10) {
        if (this.f27707g != f10) {
            this.f27707g = f10;
            E(f10, this.f27708h, this.f27709i);
        }
    }

    void N(boolean z10) {
        this.f27705e = z10;
    }

    final void O(p258q8.h hVar) {
        this.f27714n = hVar;
    }

    final void P(float f10) {
        if (this.f27708h != f10) {
            this.f27708h = f10;
            E(this.f27707g, f10, this.f27709i);
        }
    }

    final void Q(float f10) {
        this.f27716p = f10;
        Matrix matrix = this.f27699A;
        h(f10, matrix);
        this.f27722v.setImageMatrix(matrix);
    }

    final void R(int i10) {
        if (this.f27717q != i10) {
            this.f27717q = i10;
            c0();
        }
    }

    final void S(float f10) {
        if (this.f27709i != f10) {
            this.f27709i = f10;
            E(this.f27707g, this.f27708h, f10);
        }
    }

    void T(ColorStateList colorStateList) {
        Drawable drawable = this.f27703c;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.o(drawable, H8.b.d(colorStateList));
        }
    }

    void U(boolean z10) {
        this.f27706f = z10;
        d0();
    }

    final void V(J8.k kVar) {
        this.f27701a = kVar;
        J8.g gVar = this.f27702b;
        if (gVar != null) {
            gVar.setShapeAppearanceModel(kVar);
        }
        Object obj = this.f27703c;
        if (obj instanceof n) {
            ((n) obj).setShapeAppearanceModel(kVar);
        }
    }

    final void W(p258q8.h hVar) {
        this.f27713m = hVar;
    }

    boolean X() {
        throw null;
    }

    final boolean Z() {
        return !this.f27705e || this.f27722v.getSizeDimension() >= this.f27710j;
    }

    void a0(k kVar, boolean z10) {
        if (y()) {
            return;
        }
        Animator animator = this.f27712l;
        if (animator != null) {
            animator.cancel();
        }
        boolean z11 = this.f27713m == null;
        if (!Y()) {
            this.f27722v.b(0, z10);
            this.f27722v.setAlpha(1.0f);
            this.f27722v.setScaleY(1.0f);
            this.f27722v.setScaleX(1.0f);
            Q(1.0f);
            if (kVar != null) {
                kVar.a();
                return;
            }
            return;
        }
        if (this.f27722v.getVisibility() != 0) {
            this.f27722v.setAlpha(0.0f);
            this.f27722v.setScaleY(z11 ? 0.4f : 0.0f);
            this.f27722v.setScaleX(z11 ? 0.4f : 0.0f);
            Q(z11 ? 0.4f : 0.0f);
        }
        p258q8.h hVar = this.f27713m;
        AnimatorSet animatorSetI = hVar != null ? i(hVar, 1.0f, 1.0f, 1.0f) : j(1.0f, 1.0f, 1.0f, f27689D, f27690E);
        animatorSetI.addListener(new b(z10, kVar));
        ArrayList<Animator.AnimatorListener> arrayList = this.f27719s;
        if (arrayList != null) {
            Iterator<Animator.AnimatorListener> it = arrayList.iterator();
            while (it.hasNext()) {
                animatorSetI.addListener(it.next());
            }
        }
        animatorSetI.start();
    }

    void b0() {
        throw null;
    }

    final void c0() {
        Q(this.f27716p);
    }

    final void d0() {
        Rect rect = this.f27724x;
        r(rect);
        F(rect);
        this.f27723w.a(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void e(Animator.AnimatorListener animatorListener) {
        if (this.f27720t == null) {
            this.f27720t = new ArrayList<>();
        }
        this.f27720t.add(animatorListener);
    }

    void e0(float f10) {
        J8.g gVar = this.f27702b;
        if (gVar != null) {
            gVar.Y(f10);
        }
    }

    void f(Animator.AnimatorListener animatorListener) {
        if (this.f27719s == null) {
            this.f27719s = new ArrayList<>();
        }
        this.f27719s.add(animatorListener);
    }

    void g(j jVar) {
        if (this.f27721u == null) {
            this.f27721u = new ArrayList<>();
        }
        this.f27721u.add(jVar);
    }

    final Drawable l() {
        return this.f27704d;
    }

    float m() {
        throw null;
    }

    boolean n() {
        return this.f27705e;
    }

    final p258q8.h o() {
        return this.f27714n;
    }

    float p() {
        return this.f27708h;
    }

    void r(Rect rect) {
        int iV = v();
        float fM = this.f27706f ? m() + this.f27709i : 0.0f;
        int iMax = Math.max(iV, (int) Math.ceil(fM));
        int iMax2 = Math.max(iV, (int) Math.ceil(fM * 1.5f));
        rect.set(iMax, iMax2, iMax, iMax2);
    }

    float s() {
        return this.f27709i;
    }

    final J8.k t() {
        return this.f27701a;
    }

    final p258q8.h u() {
        return this.f27713m;
    }

    int v() {
        if (this.f27705e) {
            return Math.max((this.f27710j - this.f27722v.getSizeDimension()) / 2, 0);
        }
        return 0;
    }

    void w(k kVar, boolean z10) {
        if (x()) {
            return;
        }
        Animator animator = this.f27712l;
        if (animator != null) {
            animator.cancel();
        }
        if (!Y()) {
            this.f27722v.b(z10 ? 8 : 4, z10);
            if (kVar != null) {
                kVar.b();
                return;
            }
            return;
        }
        p258q8.h hVar = this.f27714n;
        AnimatorSet animatorSetI = hVar != null ? i(hVar, 0.0f, 0.0f, 0.0f) : j(0.0f, 0.4f, 0.4f, f27691F, f27692G);
        animatorSetI.addListener(new C0332a(z10, kVar));
        ArrayList<Animator.AnimatorListener> arrayList = this.f27720t;
        if (arrayList != null) {
            Iterator<Animator.AnimatorListener> it = arrayList.iterator();
            while (it.hasNext()) {
                animatorSetI.addListener(it.next());
            }
        }
        animatorSetI.start();
    }

    boolean x() {
        if (this.f27722v.getVisibility() == 0) {
            return this.f27718r == 1;
        }
        return this.f27718r != 2;
    }

    boolean y() {
        if (this.f27722v.getVisibility() != 0) {
            return this.f27718r == 2;
        }
        return this.f27718r != 1;
    }

    void z() {
        throw null;
    }
}
